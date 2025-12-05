package hn.com.tigo.ne.bean;

import java.io.FileNotFoundException;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.bea.wlevs.ede.api.EventRejectedException;
import com.bea.wlevs.ede.api.StreamSink;
import com.fasterxml.jackson.databind.ObjectMapper;

import hn.com.tigo.ne.as400.cassandra.CassandraServices;
import hn.com.tigo.ne.as400.configuration.GenericQueueConfiguration;
import hn.com.tigo.ne.as400.configuration.RetriesConfiguration;
import hn.com.tigo.ne.as400.configuration.StatusChangeConfiguration;
import hn.com.tigo.ne.as400.configuration.StatusChangeDTO;
import hn.com.tigo.ne.common.exceptions.HttpClientException;
import hn.com.tigo.ne.common.nevents.CbsOcepEvent;
import hn.com.tigo.ne.common.utils.ConfigurationService;
import hn.com.tigo.ne.common.utils.GenericTools;
import hn.com.tigo.ne.cpe.controller.HttpConnector;
import hn.com.tigo.ne.jmx.events.PerformanceEvent;
import hn.com.tigo.ne.jmx.monitoring.NotificationManager;
import hn.com.tigo.ne.utils.AgentStatusChangeConstants;
import hn.com.tigo.ne.utils.AgentStatusChangeTools;

/**
 * This class StatusChangeBean gets the CbsOcepEvent where the agent operation
 * flow is performed.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.1
 * @see
 */
public class StatusChangeBean implements StreamSink {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(StatusChangeBean.class);

	/** Attribute that determine a Constant of COMPONENT. */
	private static final String COMPONENT = "AgentStatusChange";

	/** Attribute that determine performanceEvent. */
	private final PerformanceEvent performanceEvent;

	/** Attribute that determine notificationManager. */
	private NotificationManager notificationManager;

	/** Attribute that determine statusChangeConfiguration. */
	private StatusChangeConfiguration statusChangeConfiguration;

	/** Attribute that determine retriesConfiguration. */
	private RetriesConfiguration retriesConfiguration;

	/** Attribute that determine queueConfiguration. */
	private GenericQueueConfiguration queueConfiguration;

	/**
	 * Instantiates a new status change bean.
	 */
	public StatusChangeBean() {
		this.statusChangeConfiguration = ConfigurationService.getStatusChangeConfiguration();
		this.retriesConfiguration = ConfigurationService.getRetriesConfiguration();
		this.queueConfiguration = ConfigurationService.getGenericQueueConfiguration();
		this.performanceEvent = new PerformanceEvent();
		this.performanceEvent.setComponent(COMPONENT);
		this.performanceEvent.setObjectName(COMPONENT);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.bea.wlevs.ede.api.StreamSink#onInsertEvent(java.lang.Object)
	 */
	public void onInsertEvent(Object event) throws EventRejectedException {

		if (event instanceof CbsOcepEvent) {
			final CbsOcepEvent cbsOcepEvent = (CbsOcepEvent) event;
			final long timeInit = System.currentTimeMillis();
			try {

				String opType = AgentStatusChangeTools.obtainValueAddParams(cbsOcepEvent.getAdditionalsParams(),
						AgentStatusChangeConstants.OPTYPE);
				String oldStatusDetail = AgentStatusChangeTools.obtainValueAddParams(
						cbsOcepEvent.getAdditionalsParams(), AgentStatusChangeConstants.OLD_STATUS_DETAIL);

				StatusChangeDTO statusChangeDTO = AgentStatusChangeTools
						.getConfiguration(this.statusChangeConfiguration, opType, oldStatusDetail);

				LOGGER.info(opType);
				LOGGER.info(oldStatusDetail);

				if (statusChangeDTO != null) {

					String channelID = statusChangeDTO.getChannelId();
					String productID = statusChangeDTO.getProductId();
					String quantity = statusChangeDTO.getQuantity();
					String comment = statusChangeDTO.getComment();
					String endpoint = statusChangeDTO.getEndpoint();

					if (AgentStatusChangeTools.obtainValueAddParams(cbsOcepEvent.getAdditionalsParams(),
							AgentStatusChangeConstants.TRANSACTION_ID).equals("")) {
						cbsOcepEvent.getAdditionalsParams().add(AgentStatusChangeTools.setAdditionalParameters(
								AgentStatusChangeConstants.TRANSACTION_ID, UUID.randomUUID().toString()));
					}
					ObjectMapper objectMapper = new ObjectMapper();
					String json = objectMapper.writeValueAsString(event);

					if (GenericTools.getRetries(AgentStatusChangeTools.obtainValueAddParams(
							cbsOcepEvent.getAdditionalsParams(), AgentStatusChangeConstants.TRANSACTION_ID)) == 0) {
						GenericTools
								.insertCassandraTransaction(json, cbsOcepEvent.getSubscriberNumber(),
										AgentStatusChangeTools.obtainValueAddParams(cbsOcepEvent.getAdditionalsParams(),
												AgentStatusChangeConstants.TRANSACTION_ID),
										AgentStatusChangeConstants.EVENT);
					}

					if (channelID.equals("")) {
						LOGGER.info("ChannelID not valid");
						GenericTools
								.updateCassandra(
										AgentStatusChangeTools.obtainValueAddParams(cbsOcepEvent.getAdditionalsParams(),
												AgentStatusChangeConstants.TRANSACTION_ID),
										"-1", "ChannelID not valid");
					} else if (!GenericTools.isNumeric(productID)) {
						LOGGER.info("ProductID not valid");
						GenericTools
								.updateCassandra(
										AgentStatusChangeTools.obtainValueAddParams(cbsOcepEvent.getAdditionalsParams(),
												AgentStatusChangeConstants.TRANSACTION_ID),
										"-1", "ProductID not valid");
					} else if (!GenericTools.isNumeric(quantity)) {
						LOGGER.info("quantity not valid");
						GenericTools.updateCassandra(
								AgentStatusChangeTools.obtainValueAddParams(cbsOcepEvent.getAdditionalsParams(),
										AgentStatusChangeConstants.TRANSACTION_ID),
								"-1", "quantity not valid");
					} else {

						final StringBuilder externalTransactionTmp = new StringBuilder();
						externalTransactionTmp.append("NE-");
						externalTransactionTmp.append(AgentStatusChangeTools.obtainValueAddParams(
								cbsOcepEvent.getAdditionalsParams(), AgentStatusChangeConstants.TRANSACTION_ID));
						String externalTransaction = externalTransactionTmp.toString();

						final String requestStr;
						if (endpoint.contains(AgentStatusChangeConstants.EXECUTE_COMPLEX_ORDER)) {

							requestStr = AgentStatusChangeTools.generateRequestComplex(channelID,
									cbsOcepEvent.getSubscriberNumber(), productID, quantity, externalTransaction,
									comment,
									String.valueOf(AgentStatusChangeTools.getAdditionalParams(
											statusChangeDTO.getAdditionalsParams(),
											objectMapper.writeValueAsString(cbsOcepEvent.getAdditionalsParams()),
											cbsOcepEvent.getSubscriberNumber())),
									AgentStatusChangeConstants.XML_HEADER_COMPLEX,
									AgentStatusChangeConstants.XML_BODY_COMPLEX);
							LOGGER.info(requestStr);
						} else {

							requestStr = AgentStatusChangeTools.generateRequestSimple(channelID,
									cbsOcepEvent.getSubscriberNumber(), productID, quantity, externalTransaction,
									comment,
									String.valueOf(AgentStatusChangeTools.getAdditionalParams(
											statusChangeDTO.getAdditionalsParams(),
											objectMapper.writeValueAsString(cbsOcepEvent.getAdditionalsParams()),
											cbsOcepEvent.getSubscriberNumber())),
									AgentStatusChangeConstants.XML_HEADER_SIMPLE,
									AgentStatusChangeConstants.XML_BODY_SIMPLE);
							LOGGER.info(requestStr);
						}
						final Map<String, String> properties = new HashMap<String, String>();
						properties.put(AgentStatusChangeConstants.CONTENT_TYPE, AgentStatusChangeConstants.TEXT_XML);
						properties.put(AgentStatusChangeConstants.CONTENT_LANGUAGE, AgentStatusChangeConstants.EN_US);
						String response = new HttpConnector(endpoint, properties).invoke(requestStr,
								StandardCharsets.UTF_8);
						LOGGER.info(response);
						String jsonFinal = objectMapper.writeValueAsString(event);
						GenericTools
								.insertCassandraTransaction(jsonFinal, cbsOcepEvent.getSubscriberNumber(),
										AgentStatusChangeTools.obtainValueAddParams(cbsOcepEvent.getAdditionalsParams(),
												AgentStatusChangeConstants.TRANSACTION_ID),
										AgentStatusChangeConstants.EVENT);

						if (response.contains(AgentStatusChangeConstants.RESPONSE_DESCRIPTION)) {

							AgentStatusChangeTools.saveResponse(cbsOcepEvent, response,
									AgentStatusChangeConstants.CODE_START, AgentStatusChangeConstants.CODE_END,
									AgentStatusChangeConstants.MESSAGE_START, AgentStatusChangeConstants.MESSAGE_END);
						} else {
							AgentStatusChangeTools.saveResponse(cbsOcepEvent, response,
									AgentStatusChangeConstants.CODE_FAIL_START,
									AgentStatusChangeConstants.CODE_FAIL_END,
									AgentStatusChangeConstants.MESSAGE_FAIL_START,
									AgentStatusChangeConstants.MESSAGE_FAIL_END);
						}
						LOGGER.info("Update on cassandra Successful");
						this.performanceEvent.setResult(true, System.currentTimeMillis() - timeInit);
					}
				}
			} catch (Exception e) {
				LOGGER.error(e.getMessage(), e);
				if (e instanceof SocketException || e instanceof HttpClientException
						|| e instanceof FileNotFoundException) {
					GenericTools.executeRetriesGeneric(event,
							AgentStatusChangeTools.obtainValueAddParams(cbsOcepEvent.getAdditionalsParams(),
									AgentStatusChangeConstants.TRANSACTION_ID),
							COMPONENT, "CbsOcepEvent", this.retriesConfiguration, this.queueConfiguration);
				}
				CassandraServices.updateTransaction(-2, e.getMessage(), "", AgentStatusChangeTools.obtainValueAddParams(
						cbsOcepEvent.getAdditionalsParams(), AgentStatusChangeConstants.TRANSACTION_ID));
			} finally {
				this.notificationManager.receiveEvent(performanceEvent);
				LOGGER.info("TPS " + COMPONENT + " :: " + notificationManager.getTPS(performanceEvent.getComponent(),
						performanceEvent.getObjectName()));

			}
		}
	}

	/**
	 * Gets the notification manager.
	 *
	 * @return the notification manager
	 */
	public NotificationManager getNotificationManager() {
		return notificationManager;
	}

	/**
	 * Sets the notification manager.
	 *
	 * @param notificationManager the new notification manager
	 */
	public void setNotificationManager(NotificationManager notificationManager) {
		this.notificationManager = notificationManager;
	}

}
