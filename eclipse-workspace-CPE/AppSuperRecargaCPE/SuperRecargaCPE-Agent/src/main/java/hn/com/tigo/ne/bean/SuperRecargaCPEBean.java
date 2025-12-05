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
import hn.com.tigo.ne.as400.configuration.EndpointRest;
import hn.com.tigo.ne.as400.configuration.GenericQueueConfiguration;
import hn.com.tigo.ne.as400.configuration.RetriesConfiguration;
import hn.com.tigo.ne.as400.configuration.SuperRecargaCPEConfiguration;
import hn.com.tigo.ne.common.exceptions.HttpClientException;
import hn.com.tigo.ne.common.nevents.SuperRecargaEvent;
import hn.com.tigo.ne.common.utils.AdittionalParams;
import hn.com.tigo.ne.common.utils.ConfigurationService;
import hn.com.tigo.ne.common.utils.GenericTools;
import hn.com.tigo.ne.cpe.controller.HttpConnector;
import hn.com.tigo.ne.jmx.events.PerformanceEvent;
import hn.com.tigo.ne.jmx.monitoring.NotificationManager;
import hn.com.tigo.ne.utils.SuperRecargaConstants;

/**
 * This class SuperRecargaCPEBean gets the ScratchCardsEvent where the agent operation flow is performed.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 04-10-2019 05:42:32 PM 2019
 */
public class SuperRecargaCPEBean implements StreamSink {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(SuperRecargaCPEBean.class);

	/** Attribute that determine a Constant of COMPONENT. */
	private static final String COMPONENT = "SuperRecargaCPEAgent";

	/** Attribute that determine performanceEvent. */
	private final PerformanceEvent performanceEvent;

	/** Attribute that determine notificationManager. */
	private NotificationManager notificationManager;

	/** Attribute that determine endpoint. */
	private EndpointRest endpoint;

	/** Attribute that determine superRecargaCpeConfiguration. */
	private SuperRecargaCPEConfiguration superRecargaCpeConfiguration;

	/** Attribute that determine retriesConfiguration. */
	private RetriesConfiguration retriesConfiguration;

	/** Attribute that determine queueConfiguration. */
	private GenericQueueConfiguration queueConfiguration;

	/**
	 * Instantiates a new super recarga CPE bean.
	 */
	public SuperRecargaCPEBean() {
		this.endpoint = ConfigurationService.getEndpoint();
		this.superRecargaCpeConfiguration = ConfigurationService.getSuperRecargaCPEConfiguration();
		this.retriesConfiguration = ConfigurationService.getRetriesConfiguration();
		this.queueConfiguration = ConfigurationService.getGenericQueueConfiguration();
		this.performanceEvent = new PerformanceEvent();
		this.performanceEvent.setComponent(COMPONENT);
		this.performanceEvent.setObjectName(COMPONENT);
	}

	/* (non-Javadoc)
	 * @see com.bea.wlevs.ede.api.StreamSink#onInsertEvent(java.lang.Object)
	 */
	@Override
	public void onInsertEvent(Object event) throws EventRejectedException {

		if (event instanceof SuperRecargaEvent) {
			final SuperRecargaEvent superRecargaEvent = (SuperRecargaEvent) event;
			final long timeInit = System.currentTimeMillis();
			try {

				LOGGER.info("Read message in queue");
				final long prodIdBk = superRecargaEvent.getProductId();
				superRecargaEvent.setProductId(0);
				ObjectMapper objectMapper = new ObjectMapper();
				String json = objectMapper.writeValueAsString(event);

				if (GenericTools.getRetries(superRecargaEvent.getTransactionId()) == 0) {
					GenericTools.insertCassandraTransaction(json, superRecargaEvent.getSubscriberId(),
							superRecargaEvent.getTransactionId(), SuperRecargaConstants.EVENT);
				}
				if (!GenericTools.isNumeric(this.superRecargaCpeConfiguration.getProductID())) {
					LOGGER.info("ProductID not valid");
					GenericTools.updateCassandra(superRecargaEvent.getTransactionId(), "-1", "ProductID not valid");
				} else {

					superRecargaEvent.setProductId(Long.parseLong(this.superRecargaCpeConfiguration.getProductID()));
					final String requestStr = GenericTools.generateRequest(superRecargaEvent.getTransactionId(),
							superRecargaEvent.getChannelId(), superRecargaEvent.getSubscriberId(),
							this.superRecargaCpeConfiguration.getProductID(), superRecargaEvent.getEventType(),
							String.valueOf(GenericTools.getAdditionalParams(superRecargaEvent.getAdditionalsParams())
									+ includeAdditionalParams(superRecargaEvent, prodIdBk)),
							SuperRecargaConstants.XML_HEADER, SuperRecargaConstants.XML_BODY);					

					final Map<String, String> properties = new HashMap<String, String>();
					properties.put("Content-Type", "text/xml");
					properties.put("Content-Language", "en-US");
					String response = new HttpConnector(GenericTools.obtainUrl(this.endpoint, COMPONENT), properties)
							.invoke(requestStr, StandardCharsets.UTF_8);

					String jsonFinal = objectMapper.writeValueAsString(event);
					GenericTools.insertCassandraTransaction(jsonFinal, superRecargaEvent.getSubscriberId(),
							superRecargaEvent.getTransactionId(), SuperRecargaConstants.EVENT);
					String responseCode = GenericTools.responseRest(response, SuperRecargaConstants.CODE_START,
							SuperRecargaConstants.CODE_END);
					String responseMessage = GenericTools.responseRest(response, SuperRecargaConstants.MESSAGE_START,
							SuperRecargaConstants.MESSAGE_END);
					GenericTools.updateCassandra(superRecargaEvent.getTransactionId(), responseCode, responseMessage);
					LOGGER.info("Update on cassandra Successful");

					this.performanceEvent.setResult(true, System.currentTimeMillis() - timeInit);
				}
			} catch (Exception e) {
				LOGGER.error(e.getMessage(), e);
				if (e instanceof SocketException || e instanceof HttpClientException
						|| e instanceof FileNotFoundException) {
					GenericTools.executeRetries(event, superRecargaEvent.getTransactionId(), COMPONENT,
							this.retriesConfiguration, this.queueConfiguration);
				}
				CassandraServices.updateTransaction(-2, e.getMessage(), "", superRecargaEvent.getTransactionId());
			} finally {
				this.notificationManager.receiveEvent(performanceEvent);
				LOGGER.info("TPS " + COMPONENT + " :: " + notificationManager.getTPS(performanceEvent.getComponent(),
						performanceEvent.getObjectName()));
			}
		}
	}

	/**
	 * Include additional params.
	 *
	 * @param superRecargaEvent the super recarga event
	 */
	private String includeAdditionalParams(final SuperRecargaEvent superRecargaEvent, final long productId) {
		String params = String.valueOf(GenericTools.getAdditionalParams(generateAdditionalParameters(SuperRecargaConstants.EVENTTYPE,superRecargaEvent.getEventType())))+
		String.valueOf(GenericTools.getAdditionalParams(generateAdditionalParameters(SuperRecargaConstants.CHANNELID,superRecargaEvent.getChannelId())))+
		String.valueOf(GenericTools.getAdditionalParams(generateAdditionalParameters(SuperRecargaConstants.ORDERTYPE,superRecargaEvent.getOrderType())))+
		String.valueOf(GenericTools.getAdditionalParams(generateAdditionalParameters(SuperRecargaConstants.PRODUCTID,String.valueOf(productId))))+
		String.valueOf(GenericTools.getAdditionalParams(generateAdditionalParameters(SuperRecargaConstants.SUBSCRIBERID,superRecargaEvent.getSubscriberId())))+
		String.valueOf(GenericTools.getAdditionalParams(generateAdditionalParameters(SuperRecargaConstants.DATE,superRecargaEvent.getDate())))+
		String.valueOf(GenericTools.getAdditionalParams(generateAdditionalParameters(SuperRecargaConstants.TRANSACTIONID,superRecargaEvent.getTransactionId())))+
		String.valueOf(GenericTools.getAdditionalParams(generateAdditionalParameters(SuperRecargaConstants.ID,superRecargaEvent.getId())));
		return params;
	}
	
	/**
	 * Inclusion additional parameters.
	 *
	 * @param superRecargaEvent the super recarga event
	 * @param attribute the attribute
	 * @param value the value
	 * @return 
	 */
	private List<AdittionalParams> generateAdditionalParameters(final String attribute,
			final String value) {

		List<AdittionalParams> additionalsParams = new ArrayList<AdittionalParams>();
		AdittionalParams params = new AdittionalParams();
		params.setAttribute(attribute);
		params.setValue(value);
		additionalsParams.add(params);
		return additionalsParams;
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
