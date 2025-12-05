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
import hn.com.tigo.ne.utils.DataLowConsumeConstants;

/**
 * This class DataLowConsumeBean gets the 80Event and 100Event where the agent
 * operation flow is performed.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.1
 * @see
 */
public class DataLowConsumeBean implements StreamSink {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(DataLowConsumeBean.class);

	/** Attribute that determine a Constant of COMPONENT. */
	private static final String COMPONENT = "AgentDataLowConsume";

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
	 * Instantiates a new Data Low Consume bean.
	 */
	public DataLowConsumeBean() {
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

		if (event instanceof CbsOcepEvent) {
			final CbsOcepEvent dataLowConsumeEvent = (CbsOcepEvent) event;
			final long timeInit = System.currentTimeMillis();
			try {

				if (dataLowConsumeEvent.getNotificationType().equals("Low balance 20Percent")) {
					String typeComponent = COMPONENT + "80";
					getBean(typeComponent, dataLowConsumeEvent, event, timeInit);
				} else if (dataLowConsumeEvent.getNotificationType().contains("Low balance 0")) {
					String typeComponent = COMPONENT + "100";
					getBean(typeComponent, dataLowConsumeEvent, event, timeInit);
				}

			} catch (Exception e) {
				LOGGER.error(e.getMessage(), e);
				if (e instanceof SocketException || e instanceof HttpClientException
						|| e instanceof FileNotFoundException) {
					GenericTools.executeRetriesGeneric(event,
							obtainValueAddParams(dataLowConsumeEvent.getAdditionalsParams(), "transactionId"),
							COMPONENT, "CbsOcepEvent", this.retriesConfiguration, this.queueConfiguration);
				}
				CassandraServices.updateTransaction(-2, e.getMessage(), "",
						obtainValueAddParams(dataLowConsumeEvent.getAdditionalsParams(), "transactionId"));
			} finally {
				this.notificationManager.receiveEvent(performanceEvent);
				/*LOGGER.info("TPS " + COMPONENT + " :: " + notificationManager.getTPS(performanceEvent.getComponent(),
						performanceEvent.getObjectName()));*/
			}
		}
	}

	/**
	 * Gets the bean.
	 *
	 * @param typeComponent the type component
	 * @param dataLowConsumeEvent the data low consume event
	 * @param event the event
	 * @param timeInit the time init
	 * @return the bean
	 * @throws Exception the exception
	 */
	private void getBean(String typeComponent, CbsOcepEvent dataLowConsumeEvent, Object event, long timeInit)
			throws Exception {

		String channelID = GenericTools.obtainValueConfiguration(this.agentsOcepConfiguration, typeComponent,
				"channelID");
		String productID = GenericTools.obtainValueConfiguration(this.agentsOcepConfiguration, typeComponent,
				"productID");
		String serviceType = GenericTools.obtainValueConfiguration(this.agentsOcepConfiguration, typeComponent,
				"serviceType");
		String endpoint = GenericTools.obtainValueConfiguration(this.agentsOcepConfiguration, typeComponent, "url");

		//LOGGER.info("Read message in queue");
		if (obtainValueAddParams(dataLowConsumeEvent.getAdditionalsParams(), "transactionId").equals("")) {
			dataLowConsumeEvent.getAdditionalsParams()
					.add(setAdditionalParameters("transactionId", UUID.randomUUID().toString()));
		}
		ObjectMapper objectMapper = new ObjectMapper();
		String json = objectMapper.writeValueAsString(event);

		if (GenericTools
				.getRetries(obtainValueAddParams(dataLowConsumeEvent.getAdditionalsParams(), "transactionId")) == 0) {
			GenericTools.insertCassandraTransaction(json, dataLowConsumeEvent.getSubscriberNumber(),
					obtainValueAddParams(dataLowConsumeEvent.getAdditionalsParams(), "transactionId"),
					DataLowConsumeConstants.EVENT);
		}

		if (channelID.equals("")) {
			LOGGER.info("ChannelID not valid");
			GenericTools.updateCassandra(
					obtainValueAddParams(dataLowConsumeEvent.getAdditionalsParams(), "transactionId"), "-1",
					"ChannelID not valid");
		} else if (!GenericTools.isNumeric(productID)) {
			LOGGER.info("ProductID not valid");
			GenericTools.updateCassandra(
					obtainValueAddParams(dataLowConsumeEvent.getAdditionalsParams(), "transactionId"), "-1",
					"ProductID not valid");
		} else if (serviceType.equals("")) {
			LOGGER.info("ServiceType not valid");
			GenericTools.updateCassandra(
					obtainValueAddParams(dataLowConsumeEvent.getAdditionalsParams(), "transactionId"), "-1",
					"ServiceType not valid");
		} else if (endpoint.equals("")) {
			LOGGER.info(endpoint);
			GenericTools.updateCassandra(
					obtainValueAddParams(dataLowConsumeEvent.getAdditionalsParams(), "transactionId"), "-1", endpoint);
		} else {

			final String requestStr = GenericTools.generateRequest(
					obtainValueAddParams(dataLowConsumeEvent.getAdditionalsParams(), "transactionId"), channelID,
					dataLowConsumeEvent.getSubscriberNumber(), productID, serviceType,
					String.valueOf(GenericTools.getAdditionalParams(
							removeSpaceBlank(dataLowConsumeEvent.getAdditionalsParams()))),
					DataLowConsumeConstants.XML_HEADER, DataLowConsumeConstants.getBody(
							obtainValueAddParams(dataLowConsumeEvent.getAdditionalsParams(), "RechargeAmount")));
			//LOGGER.info(requestStr);
			final Map<String, String> properties = new HashMap<String, String>();
			properties.put("Content-Type", "text/xml");
			properties.put("Content-Language", "en-US");
			String response = new HttpConnector(endpoint, properties).invoke(requestStr, StandardCharsets.UTF_8);

			String jsonFinal = objectMapper.writeValueAsString(event);
			GenericTools.insertCassandraTransaction(jsonFinal, dataLowConsumeEvent.getSubscriberNumber(),
					obtainValueAddParams(dataLowConsumeEvent.getAdditionalsParams(), "transactionId"),
					DataLowConsumeConstants.EVENT);
			String responseCode = GenericTools.responseRest(response, DataLowConsumeConstants.CODE_START,
					DataLowConsumeConstants.CODE_END);
			String responseMessage = GenericTools.responseRest(response, DataLowConsumeConstants.MESSAGE_START,
					DataLowConsumeConstants.MESSAGE_END);
			GenericTools.updateCassandra(
					obtainValueAddParams(dataLowConsumeEvent.getAdditionalsParams(), "transactionId"), responseCode,
					responseMessage);
			//LOGGER.info("Update on cassandra Successful");

			this.performanceEvent.setResult(true, System.currentTimeMillis() - timeInit);
		}
	}

	/**
	 * Sets the additional parameters.
	 *
	 * @param attribute
	 *            the attribute
	 * @param value
	 *            the value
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
	 * @param adittionalParams
	 *            the adittional params
	 * @param attribute
	 *            the attribute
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
	 * Removes the space blank.
	 *
	 * @param adittionalParams the adittional params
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
