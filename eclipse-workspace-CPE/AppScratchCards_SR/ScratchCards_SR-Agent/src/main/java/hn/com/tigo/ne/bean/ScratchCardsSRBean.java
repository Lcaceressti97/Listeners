package hn.com.tigo.ne.bean;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.bea.wlevs.ede.api.StreamSink;
import com.fasterxml.jackson.databind.ObjectMapper;

import hn.com.tigo.ne.as400.cassandra.CassandraServices;
import hn.com.tigo.ne.as400.configuration.EndpointRest;
import hn.com.tigo.ne.as400.configuration.AgentsOcepConfiguration;
import hn.com.tigo.ne.common.nevents.ScratchCardsEvent;
import hn.com.tigo.ne.common.utils.ConfigurationService;
import hn.com.tigo.ne.common.utils.GenericTools;
import hn.com.tigo.ne.cpe.controller.HttpConnector;
import hn.com.tigo.ne.jmx.events.PerformanceEvent;
import hn.com.tigo.ne.jmx.monitoring.NotificationManager;
import hn.com.tigo.ne.utils.ScratchCardsSRConstants;

/**
 * This class ScratchCardsSRBean gets the ScratchCardsEvent where the agent operation flow is performed.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 03-19-2019 05:07:46 PM 2019
 */
public class ScratchCardsSRBean implements StreamSink {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(ScratchCardsSRBean.class);

	/** Attribute that determine a Constant of COMPONENT. */
	private static final String COMPONENT = "ScratchCards_SRAgent";

	/** Attribute that determine endpoint. */
	private EndpointRest endpoint;

	/** Attribute that determine performanceEvent. */
	private final PerformanceEvent performanceEvent;

	/** Attribute that determine notificationManager. */
	private NotificationManager notificationManager;

	/** Attribute that determine scratchCardsSRConfiguration. */
	private AgentsOcepConfiguration scratchCardsSRConfiguration;
	/**
	 * Instantiates a new scratch cards SR bean.
	 */
	public ScratchCardsSRBean() {
		this.endpoint = ConfigurationService.getEndpoint();
		this.scratchCardsSRConfiguration = ConfigurationService.getScratchCards_SRConfiguration();
		this.performanceEvent = new PerformanceEvent();
		this.performanceEvent.setComponent(COMPONENT);
		this.performanceEvent.setObjectName(COMPONENT);
	}

	/* (non-Javadoc)
	 * @see com.bea.wlevs.ede.api.StreamSink#onInsertEvent(java.lang.Object)
	 */
	public void onInsertEvent(Object event) {
		if (event instanceof ScratchCardsEvent) {
			final ScratchCardsEvent scratchCardsEvent = (ScratchCardsEvent) event;
			final long timeInit = System.currentTimeMillis();
			try {

				LOGGER.info("Read message in queue");
				scratchCardsEvent.setTransactionId(UUID.randomUUID().toString());
				scratchCardsEvent.setChannelId(this.scratchCardsSRConfiguration.getChannelID());
				scratchCardsEvent.setProductId(0);
				ObjectMapper objectMapper = new ObjectMapper();
				String json = objectMapper.writeValueAsString(event);
				GenericTools.insertCassandraTransaction(json, scratchCardsEvent.getSubscriberId(),
						scratchCardsEvent.getTransactionId(), ScratchCardsSRConstants.EVENT);

				if (this.scratchCardsSRConfiguration.getChannelID() == null
						|| this.scratchCardsSRConfiguration.getChannelID().equals("")) {
					LOGGER.info("ChannelID not valid");
					GenericTools.updateCassandra(scratchCardsEvent.getTransactionId(), "-1", "ChannelID not valid");
				} else if (!GenericTools.isNumeric(this.scratchCardsSRConfiguration.getProductID())) {
					LOGGER.info("ProductID not valid");
					GenericTools.updateCassandra(scratchCardsEvent.getTransactionId(), "-1", "ProductID not valid");
				} else if (this.scratchCardsSRConfiguration.getServiceType() == null
						|| this.scratchCardsSRConfiguration.getServiceType().equals("")) {
					LOGGER.info("ServiceType not valid");
					GenericTools.updateCassandra(scratchCardsEvent.getTransactionId(), "-1", "ServiceType not valid");
				} else if (GenericTools.obtainUrl(this.endpoint, COMPONENT).contains("not valid")) {
					LOGGER.info(GenericTools.obtainUrl(this.endpoint, COMPONENT));
					GenericTools.updateCassandra(scratchCardsEvent.getTransactionId(), "-1",
							GenericTools.obtainUrl(this.endpoint, COMPONENT));
				} else {

					scratchCardsEvent.setProductId(Long.parseLong(this.scratchCardsSRConfiguration.getProductID()));
					final String requestStr = GenericTools.generateRequest(scratchCardsEvent.getTransactionId(),
							this.scratchCardsSRConfiguration.getChannelID(), scratchCardsEvent.getSubscriberId(),
							this.scratchCardsSRConfiguration.getProductID(),
							scratchCardsEvent.getAdditionalsParams().get(0).getRechargeAmount(),
							this.scratchCardsSRConfiguration.getServiceType(),
							ScratchCardsSRConstants.XML_HEADER, ScratchCardsSRConstants.XML_BODY);

					LOGGER.info(requestStr);

					final Map<String, String> properties = new HashMap<String, String>();
					properties.put("Content-Type", "text/xml");
					properties.put("Content-Language", "en-US");
					String response = new HttpConnector(GenericTools.obtainUrl(this.endpoint, COMPONENT), properties)
							.invoke(requestStr, StandardCharsets.UTF_8);

					String jsonFinal = objectMapper.writeValueAsString(event);
					GenericTools.insertCassandraTransaction(jsonFinal, scratchCardsEvent.getSubscriberId(),
							scratchCardsEvent.getTransactionId(), ScratchCardsSRConstants.EVENT);
					String responseCode = GenericTools.responseRest(response, ScratchCardsSRConstants.CODE_START,
							ScratchCardsSRConstants.CODE_END);
					String responseMessage = GenericTools.responseRest(response, ScratchCardsSRConstants.MESSAGE_START,
							ScratchCardsSRConstants.MESSAGE_END);
					LOGGER.info(responseMessage);
					GenericTools.updateCassandra(scratchCardsEvent.getTransactionId(), responseCode, responseMessage);
					LOGGER.info("Update on cassandra Successful");
					this.performanceEvent.setResult(true, System.currentTimeMillis() - timeInit);
				}
			} catch (Exception e) {
				LOGGER.error(e.getMessage(), e);
				CassandraServices.updateTransaction(-2, e.getMessage(), "", scratchCardsEvent.getTransactionId());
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
