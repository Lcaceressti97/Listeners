package hn.com.tigo.ne.bean;

import java.io.FileNotFoundException;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.bea.wlevs.ede.api.EventRejectedException;
import com.bea.wlevs.ede.api.StreamSink;
import com.fasterxml.jackson.databind.ObjectMapper;

import hn.com.tigo.ne.as400.cassandra.CassandraServices;
import hn.com.tigo.ne.as400.configuration.AgentsOcepConfiguration;
import hn.com.tigo.ne.as400.configuration.EndpointRest;
import hn.com.tigo.ne.as400.configuration.GenericQueueConfiguration;
import hn.com.tigo.ne.as400.configuration.RetriesConfiguration;
import hn.com.tigo.ne.common.exceptions.HttpClientException;
import hn.com.tigo.ne.common.nevents.SuperRecargaEvent;
import hn.com.tigo.ne.common.utils.AdittionalParams;
import hn.com.tigo.ne.common.utils.ConfigurationService;
import hn.com.tigo.ne.common.utils.GenericTools;
import hn.com.tigo.ne.cpe.controller.HttpConnector;
import hn.com.tigo.ne.jmx.events.PerformanceEvent;
import hn.com.tigo.ne.jmx.monitoring.NotificationManager;
import hn.com.tigo.ne.utils.AgentAsteriscoDarCPEConstants;

/**
 * This class AsteriscoDarCPEBean gets the SuperRecargaEvent where the agent
 * operation flow is performed.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.1
 * @see
 */
public class AsteriscoDarCPEBean implements StreamSink {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(AsteriscoDarCPEBean.class);

	/** Attribute that determine a Constant of COMPONENT. */
	private static final String COMPONENT = "AgentAsteriscoDarCPE";

	/** Attribute that determine performanceEvent. */
	private final PerformanceEvent performanceEvent;

	/** Attribute that determine notificationManager. */
	private NotificationManager notificationManager;

	/** Attribute that determine retriesConfiguration. */
	private RetriesConfiguration retriesConfiguration;

	/** Attribute that determine queueConfiguration. */
	private GenericQueueConfiguration queueConfiguration;

	/** Attribute that determine agentsOcepConfiguration. */
	private AgentsOcepConfiguration agentsOcepConfiguration;

	/**
	 * Instantiates a new bean.
	 */
	public AsteriscoDarCPEBean() {
		this.agentsOcepConfiguration = ConfigurationService.getAgentsOcepConfiguration();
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
	@Override
	public void onInsertEvent(Object event) throws EventRejectedException {

		String channelID = GenericTools.obtainValueConfiguration(this.agentsOcepConfiguration, COMPONENT, "channelID");
		String productID = GenericTools.obtainValueConfiguration(this.agentsOcepConfiguration, COMPONENT, "productID");
		String endpoint = GenericTools.obtainValueConfiguration(this.agentsOcepConfiguration, COMPONENT, "url");

		if (event instanceof SuperRecargaEvent) {
			final SuperRecargaEvent superRecargaEvent = (SuperRecargaEvent) event;
			final long timeInit = System.currentTimeMillis();
			try {

				//LOGGER.info("Read message in queue");
				final long prodIdBk = superRecargaEvent.getProductId();
				ObjectMapper objectMapper = new ObjectMapper();
				String json = objectMapper.writeValueAsString(event);

				if (GenericTools.getRetries(superRecargaEvent.getTransactionId()) == 0) {
					GenericTools.insertCassandraTransaction(json, superRecargaEvent.getSubscriberId(),
							superRecargaEvent.getTransactionId(), AgentAsteriscoDarCPEConstants.EVENT);
				}
				if (channelID.equals("")) {
					LOGGER.info("ChannelID not valid");
					GenericTools.updateCassandra(superRecargaEvent.getTransactionId(), "-1", "ChannelID not valid");
				} else if (!GenericTools.isNumeric(productID)) {
					LOGGER.info("ProductID not valid");
					GenericTools.updateCassandra(superRecargaEvent.getTransactionId(), "-1", "ProductID not valid");
				} else {
					final String requestStr = GenericTools.generateRequest(superRecargaEvent.getTransactionId(),
							channelID, superRecargaEvent.getSubscriberId(),
							productID, superRecargaEvent.getEventType(),
							String.valueOf(GenericTools.getAdditionalParams(superRecargaEvent.getAdditionalsParams())
									+ includeAdditionalParams(superRecargaEvent, prodIdBk)),
							AgentAsteriscoDarCPEConstants.XML_HEADER, AgentAsteriscoDarCPEConstants
									.getBody(obtainValueAddParams(superRecargaEvent.getAdditionalsParams(), "AMOUNT")));
					
					final Map<String, String> properties = new HashMap<String, String>();
					properties.put("Content-Type", "text/xml");
					properties.put("Content-Language", "en-US");
					String response = new HttpConnector(endpoint, properties)
							.invoke(requestStr, StandardCharsets.UTF_8);

					String jsonFinal = objectMapper.writeValueAsString(event);
					GenericTools.insertCassandraTransaction(jsonFinal, superRecargaEvent.getSubscriberId(),
							superRecargaEvent.getTransactionId(), AgentAsteriscoDarCPEConstants.EVENT);
					String responseCode = GenericTools.responseRest(response, AgentAsteriscoDarCPEConstants.CODE_START,
							AgentAsteriscoDarCPEConstants.CODE_END);
					String responseMessage = GenericTools.responseRest(response,
							AgentAsteriscoDarCPEConstants.MESSAGE_START, AgentAsteriscoDarCPEConstants.MESSAGE_END);
					GenericTools.updateCassandra(superRecargaEvent.getTransactionId(), responseCode, responseMessage);
					//LOGGER.info("Update on cassandra Successful");

					this.performanceEvent.setResult(true, System.currentTimeMillis() - timeInit);
				}
			} catch (Exception e) {
				LOGGER.error(e.getMessage(), e);
				if (e instanceof SocketException || e instanceof HttpClientException
						|| e instanceof FileNotFoundException) {
					GenericTools.executeRetriesGeneric(event, superRecargaEvent.getTransactionId(), COMPONENT,
							"SuperRecargaEvent", this.retriesConfiguration, this.queueConfiguration);
				}
				CassandraServices.updateTransaction(-2, e.getMessage(), "", superRecargaEvent.getTransactionId());
			} finally {
				this.notificationManager.receiveEvent(performanceEvent);
				/*LOGGER.info("TPS " + COMPONENT + " :: " + notificationManager.getTPS(performanceEvent.getComponent(),
						performanceEvent.getObjectName()));*/
			}
		}
	}

	/**
	 * Include additional params.
	 *
	 * @param superRecargaEvent
	 *            the super recarga event
	 */
	private String includeAdditionalParams(final SuperRecargaEvent superRecargaEvent, final long productId) {
		String params = String
				.valueOf(GenericTools.getAdditionalParams(generateAdditionalParameters(
						AgentAsteriscoDarCPEConstants.EVENTTYPE, superRecargaEvent.getEventType())))
				+ String.valueOf(GenericTools.getAdditionalParams(generateAdditionalParameters(
						AgentAsteriscoDarCPEConstants.CHANNELID, superRecargaEvent.getChannelId())))
				+ String.valueOf(GenericTools.getAdditionalParams(generateAdditionalParameters(
						AgentAsteriscoDarCPEConstants.ORDERTYPE, superRecargaEvent.getOrderType())))
				+ String.valueOf(GenericTools.getAdditionalParams(generateAdditionalParameters(
						AgentAsteriscoDarCPEConstants.PRODUCTID, String.valueOf(productId))))
				+ String.valueOf(GenericTools.getAdditionalParams(generateAdditionalParameters(
						AgentAsteriscoDarCPEConstants.SUBSCRIBERID, superRecargaEvent.getSubscriberId())))
				+ String.valueOf(GenericTools.getAdditionalParams(
						generateAdditionalParameters(AgentAsteriscoDarCPEConstants.DATE, superRecargaEvent.getDate())))
				+ String.valueOf(GenericTools.getAdditionalParams(generateAdditionalParameters(
						AgentAsteriscoDarCPEConstants.TRANSACTIONID, superRecargaEvent.getTransactionId())));
		return params;
	}

	/**
	 * Inclusion additional parameters.
	 *
	 * @param superRecargaEvent
	 *            the super recarga event
	 * @param attribute
	 *            the attribute
	 * @param value
	 *            the value
	 * @return
	 */
	private List<AdittionalParams> generateAdditionalParameters(final String attribute, final String value) {

		List<AdittionalParams> additionalsParams = new ArrayList<AdittionalParams>();
		AdittionalParams params = new AdittionalParams();
		params.setAttribute(attribute);
		params.setValue(value);
		additionalsParams.add(params);
		return additionalsParams;
	}

	private String obtainValueAddParams(List<AdittionalParams> adittionalParams, String attribute) {
		String value = "";

		for (int i = 0; i < adittionalParams.size(); i++) {
			if (adittionalParams.get(i).getAttribute().equals(attribute)) {
				return adittionalParams.get(i).getValue();
			}
		}

		return value;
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
	 * @param notificationManager
	 *            the new notification manager
	 */
	public void setNotificationManager(NotificationManager notificationManager) {
		this.notificationManager = notificationManager;
	}

}
