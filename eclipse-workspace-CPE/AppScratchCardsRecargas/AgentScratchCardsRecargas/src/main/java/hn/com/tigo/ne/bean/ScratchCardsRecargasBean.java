package hn.com.tigo.ne.bean;

import java.io.FileNotFoundException;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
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
import hn.com.tigo.ne.as400.configuration.AgentsOcepConfiguration;
import hn.com.tigo.ne.common.exceptions.HttpClientException;
import hn.com.tigo.ne.common.nevents.CbsOcepEvent;
import hn.com.tigo.ne.common.utils.AdittionalParams;
import hn.com.tigo.ne.common.utils.ConfigurationService;
import hn.com.tigo.ne.common.utils.GenericTools;
import hn.com.tigo.ne.cpe.controller.HttpConnector;
import hn.com.tigo.ne.jmx.events.PerformanceEvent;
import hn.com.tigo.ne.jmx.monitoring.NotificationManager;
import hn.com.tigo.ne.utils.ScratchCardsRecargasConstants;

/**
 * This class ScratchCardsRecargasBean gets the ScratchCardsEvent where the
 * agent operation flow is performed.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.1
 * @see
 */
public class ScratchCardsRecargasBean implements StreamSink {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(ScratchCardsRecargasBean.class);

	/** Attribute that determine a Constant of COMPONENT. */
	private static final String COMPONENT = "AgentScratchCardsRecargas";

	/** Attribute that determine performanceEvent. */
	private final PerformanceEvent performanceEvent;

	/** Attribute that determine notificationManager. */
	private NotificationManager notificationManager;

	/** Attribute that determine agentsOcepConfiguration. */
	private AgentsOcepConfiguration agentsOcepConfiguration;

	/** Attribute that determine retriesConfiguration. */
	private RetriesConfiguration retriesConfiguration;

	/** Attribute that determine queueConfiguration. */
	private GenericQueueConfiguration queueConfiguration;

	/**
	 * Instantiates a new scratch cards recargas bean.
	 */
	public ScratchCardsRecargasBean() {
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
	public void onInsertEvent(Object event) throws EventRejectedException {

		String channelID = GenericTools.obtainValueConfiguration(this.agentsOcepConfiguration, COMPONENT, "channelID");
		String productID = GenericTools.obtainValueConfiguration(this.agentsOcepConfiguration, COMPONENT, "productID");
		String serviceType = GenericTools.obtainValueConfiguration(this.agentsOcepConfiguration, COMPONENT,"serviceType");
		String endpoint = GenericTools.obtainValueConfiguration(this.agentsOcepConfiguration, COMPONENT, "url");

		if (event instanceof CbsOcepEvent) {
			final CbsOcepEvent scratchCardsRecargaEvent = (CbsOcepEvent) event;
			final long timeInit = System.currentTimeMillis();
			try {

				//LOGGER.info("Read message in queue");
				if (obtainValueAddParams(scratchCardsRecargaEvent.getAdditionalsParams(), "transactionId").equals("")) {
					scratchCardsRecargaEvent.getAdditionalsParams()
							.add(setAdditionalParameters("transactionId", UUID.randomUUID().toString()));
				}
				ObjectMapper objectMapper = new ObjectMapper();
				String json = objectMapper.writeValueAsString(event);

				if (GenericTools.getRetries(
						obtainValueAddParams(scratchCardsRecargaEvent.getAdditionalsParams(), "transactionId")) == 0) {
					GenericTools.insertCassandraTransaction(json, scratchCardsRecargaEvent.getSubscriberNumber(),
							obtainValueAddParams(scratchCardsRecargaEvent.getAdditionalsParams(), "transactionId"),
							ScratchCardsRecargasConstants.EVENT);
				}

				if (channelID.equals("")) {
					LOGGER.info("ChannelID not valid");
					GenericTools.updateCassandra(
							obtainValueAddParams(scratchCardsRecargaEvent.getAdditionalsParams(), "transactionId"),
							"-1", "ChannelID not valid");
				} else if (!GenericTools.isNumeric(productID)) {
					LOGGER.info("ProductID not valid");
					GenericTools.updateCassandra(
							obtainValueAddParams(scratchCardsRecargaEvent.getAdditionalsParams(), "transactionId"),
							"-1", "ProductID not valid");
				} else if (serviceType.equals("")) {
					LOGGER.info("ServiceType not valid");
					GenericTools.updateCassandra(
							obtainValueAddParams(scratchCardsRecargaEvent.getAdditionalsParams(), "transactionId"),
							"-1", "ServiceType not valid");
				} else if (endpoint.equals("")) {
					LOGGER.info(endpoint);
					GenericTools.updateCassandra(
							obtainValueAddParams(scratchCardsRecargaEvent.getAdditionalsParams(), "transactionId"),
							"-1",endpoint);
				} else {

					final String requestStr = GenericTools.generateRequest(
							obtainValueAddParams(scratchCardsRecargaEvent.getAdditionalsParams(), "transactionId"),
							channelID, scratchCardsRecargaEvent.getSubscriberNumber(), productID, serviceType,
							String.valueOf(GenericTools.getAdditionalParams(removeSpaceBlank(
									scratchCardsRecargaEvent.getAdditionalsParams()))),
							ScratchCardsRecargasConstants.XML_HEADER,
							ScratchCardsRecargasConstants.getBody(obtainValueAddParams(
									scratchCardsRecargaEvent.getAdditionalsParams(), "RechargeAmount")));
				
					final Map<String, String> properties = new HashMap<String, String>();
					properties.put("Content-Type", "text/xml");
					properties.put("Content-Language", "en-US");
					String response = new HttpConnector(endpoint, properties)
							.invoke(requestStr, StandardCharsets.UTF_8);

					String jsonFinal = objectMapper.writeValueAsString(event);
					GenericTools.insertCassandraTransaction(jsonFinal, scratchCardsRecargaEvent.getSubscriberNumber(),
							obtainValueAddParams(scratchCardsRecargaEvent.getAdditionalsParams(), "transactionId"),
							ScratchCardsRecargasConstants.EVENT);
					String responseCode = GenericTools.responseRest(response, ScratchCardsRecargasConstants.CODE_START,
							ScratchCardsRecargasConstants.CODE_END);
					String responseMessage = GenericTools.responseRest(response,
							ScratchCardsRecargasConstants.MESSAGE_START, ScratchCardsRecargasConstants.MESSAGE_END);
					GenericTools.updateCassandra(
							obtainValueAddParams(scratchCardsRecargaEvent.getAdditionalsParams(), "transactionId"),
							responseCode, responseMessage);
					//LOGGER.info("Update on cassandra Successful");

					this.performanceEvent.setResult(true, System.currentTimeMillis() - timeInit);
				}
			} catch (Exception e) {
				LOGGER.error(e.getMessage(), e);
				if (e instanceof SocketException || e instanceof HttpClientException
						|| e instanceof FileNotFoundException) {
					GenericTools.executeRetriesGeneric(event,
							obtainValueAddParams(scratchCardsRecargaEvent.getAdditionalsParams(), "transactionId"),
							COMPONENT, "CbsOcepEvent", this.retriesConfiguration, this.queueConfiguration);
				}
				CassandraServices.updateTransaction(-2, e.getMessage(), "",
						obtainValueAddParams(scratchCardsRecargaEvent.getAdditionalsParams(), "transactionId"));
			} finally {
				this.notificationManager.receiveEvent(performanceEvent);
				/*LOGGER.info("TPS " + COMPONENT + " :: " + notificationManager.getTPS(performanceEvent.getComponent(),
						performanceEvent.getObjectName()));*/
			}
		}
	}

	/**
	 * Sets the additional parameters.
	 *
	 * @param attribute the attribute
	 * @param value the value
	 * @return the adittional params
	 */
	private AdittionalParams setAdditionalParameters(final String attribute, final String value) {

		AdittionalParams params = new AdittionalParams();
		params.setAttribute(attribute);
		params.setValue(value);
		return params;
	}

	/**
	 * Obtain value add params.
	 *
	 * @param adittionalParams the adittional params
	 * @param attribute the attribute
	 * @return the string
	 */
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
	 * Modified value recharge type.
	 *
	 * @param adittionalParams the adittional params
	 * @param attribute the attribute
	 * @return the list
	 */
   private List<AdittionalParams> removeSpaceBlank(List<AdittionalParams> adittionalParams) {
		
		for (int i = 0; i < adittionalParams.size(); i++) {
					
			AdittionalParams params = new AdittionalParams();
			params.setAttribute(adittionalParams.get(i).getAttribute().replace(" ",""));
			params.setValue(adittionalParams.get(i).getValue());
			adittionalParams.set(i, params);
		}

		return adittionalParams;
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
