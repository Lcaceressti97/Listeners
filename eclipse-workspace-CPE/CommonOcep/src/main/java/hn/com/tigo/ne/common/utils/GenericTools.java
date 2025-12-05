package hn.com.tigo.ne.common.utils;

import java.io.Serializable;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import hn.com.tigo.ne.as400.cassandra.CassandraServices;
import hn.com.tigo.ne.as400.cassandra.ConnectionFactory;
import hn.com.tigo.ne.as400.configuration.AgentsOcepConfiguration;
import hn.com.tigo.ne.as400.configuration.EndpointRest;
import hn.com.tigo.ne.as400.configuration.RetriesConfiguration;
import hn.com.tigo.ne.as400.configuration.GenericQueueConfiguration;
import hn.com.tigo.ne.as400.entity.AS400DTO;
import hn.com.tigo.ne.common.exceptions.NotificationEngineException;
import hn.com.tigo.ne.common.jms.GenericQueue;
import hn.com.tigo.ne.common.nevents.CbsOcepEvent;
import hn.com.tigo.ne.common.nevents.ScratchCardsEvent;
import hn.com.tigo.ne.common.nevents.SuperRecargaEvent;

/**
 * GenericTools.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 
 * @see 
 * @since 03-27-2019 03:46:05 PM 2019
 */
/**
 * @author yunir
 *
 */
/**
 * @author yunir
 *
 */
public class GenericTools implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine a Constant of LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(GenericTools.class);

	/**
	 * Execute retries.
	 *
	 * @param event the event
	 * @param transactionId the transaction id
	 * @param component the component
	 * @param retriesConfiguration the retries configuration
	 * @param queueConfiguration the queue configuration
	 */
	public static void executeRetries(final Object event, final String transactionId, final String component,
			RetriesConfiguration retriesConfiguration, final GenericQueueConfiguration queueConfiguration) {

		Date date = new Date();
		Date dateFinal = expirationDateMessage(entryDateMessage(getTimeTransaction(transactionId)),
				obtainTimeOut(retriesConfiguration, component));
		if (date.before(dateFinal)) {
			try {

				final int retry = getRetries(transactionId);
				if (retry < obtainRetries(retriesConfiguration, component)) {
					CassandraServices.updateRetries(retry + 1, transactionId);
					selectionEvent(event, component, queueConfiguration);
				}
			} catch (NotificationEngineException e) {
				LOGGER.error(e.getMessage(), e);
			}
		}
	}
	
	
	/**
	 * Execute retries generic.
	 *
	 * @param event the event
	 * @param transactionId the transaction id
	 * @param component the component
	 * @param typeEvent the type event
	 * @param retriesConfiguration the retries configuration
	 * @param queueConfiguration the queue configuration
	 */
	public static void executeRetriesGeneric(final Object event, final String transactionId, final String component,
			final String typeEvent, RetriesConfiguration retriesConfiguration, final GenericQueueConfiguration queueConfiguration) {

		Date date = new Date();
		Date dateFinal = expirationDateMessage(entryDateMessage(getTimeTransaction(transactionId)),
				obtainTimeOut(retriesConfiguration, component));
		if (date.before(dateFinal)) {
			try {

				final int retry = getRetries(transactionId);
				if (retry < obtainRetries(retriesConfiguration, component)) {
					CassandraServices.updateRetries(retry + 1, transactionId);
					selectionEventGeneric(event, component, typeEvent, queueConfiguration);
				}
			} catch (NotificationEngineException e) {
				LOGGER.error(e.getMessage(), e);
			}
		}
	}

	/**
	 * Selection event.
	 *
	 * @param event the event
	 * @param component the component
	 * @param queueConfiguration the queue configuration
	 * @throws NotificationEngineException the notification engine exception
	 */
	private static void selectionEvent(final Object event, final String component,
			final GenericQueueConfiguration queueConfiguration) throws NotificationEngineException {

		if (component.equals("ScratchCards_SRAgent")) {
			final ScratchCardsEvent scratchCardsEvent = (ScratchCardsEvent) event;
			final GenericQueue queue = new GenericQueue(queueConfiguration, component);
			queue.onInsertScratchCardsEvent(scratchCardsEvent);
		} else if (component.equals("SuperRecargaCPEAgent")) {
			final SuperRecargaEvent superRecargaEvent = (SuperRecargaEvent) event;
			final GenericQueue queue = new GenericQueue(queueConfiguration, component);
			queue.onInsertSuperRecargaEvent(superRecargaEvent);
		} 
	}
	
	/**
	 * Selection event generic.
	 *
	 * @param event the event
	 * @param component the component
	 * @param typeEvent the type event
	 * @param queueConfiguration the queue configuration
	 * @throws NotificationEngineException the notification engine exception
	 */
	private static void selectionEventGeneric(final Object event, final String component, final String typeEvent,
			final GenericQueueConfiguration queueConfiguration) throws NotificationEngineException {

		if (typeEvent.equals("ScratchCardsEvent")) {
			final ScratchCardsEvent scratchCardsEvent = (ScratchCardsEvent) event;
			final GenericQueue queue = new GenericQueue(queueConfiguration, component);
			queue.onInsertScratchCardsEvent(scratchCardsEvent);
		} else if (typeEvent.equals("SuperRecargaEvent")) {
			final SuperRecargaEvent superRecargaEvent = (SuperRecargaEvent) event;
			final GenericQueue queue = new GenericQueue(queueConfiguration, component);
			queue.onInsertSuperRecargaEvent(superRecargaEvent);
		} else if (typeEvent.equals("CbsOcepEvent")) {
			final CbsOcepEvent cbsOcepEvent = (CbsOcepEvent) event;
			final GenericQueue queue = new GenericQueue(queueConfiguration, component);
			queue.onInsertCbsOcepEvent(cbsOcepEvent);
		}
	}

	/**
	 * Gets the retries.
	 *
	 * @param transactionId the transaction id
	 * @return the retries
	 */
	public static int getRetries(final String transactionId) {
		final List<AS400DTO> result = CassandraServices.getGetTransaction(transactionId);
		if (result != null && !result.isEmpty()) {
			return result.get(0).getRetries();
		}
		return 0;
	}

	/**
	 * Gets the time transaction.
	 *
	 * @param transactionId the transaction id
	 * @return the time transaction
	 */
	public static String getTimeTransaction(final String transactionId) {
		final List<AS400DTO> result = CassandraServices.getGetTransaction(transactionId);
		if (result != null && !result.isEmpty()) {
			return result.get(0).getTimeTransaction();
		}
		return null;
	}

	/**
	 * Obtain retries.
	 *
	 * @param retriesConfiguration the retries configuration
	 * @param component the component
	 * @return the int
	 */
	public static int obtainRetries(final RetriesConfiguration retriesConfiguration, final String component) {

		for (int i = 0; i < retriesConfiguration.getRetryConfiguration().size(); i++) {
			if (retriesConfiguration.getRetryConfiguration().get(i).getName().equals(component)) {
				if (!(retriesConfiguration.getRetryConfiguration().get(i).getRetries() == 0)) {
					return retriesConfiguration.getRetryConfiguration().get(i).getRetries();
				}
			}
		}
		return 0;
	}

	/**
	 * Obtain time out.
	 *
	 * @param retriesConfiguration the retries configuration
	 * @param component the component
	 * @return the long
	 */
	public static long obtainTimeOut(final RetriesConfiguration retriesConfiguration, final String component) {

		for (int i = 0; i < retriesConfiguration.getRetryConfiguration().size(); i++) {
			if (retriesConfiguration.getRetryConfiguration().get(i).getName().equals(component)) {
				if (!(retriesConfiguration.getRetryConfiguration().get(i).getTimeOut() == 0)) {
					return retriesConfiguration.getRetryConfiguration().get(i).getTimeOut();
				}
			}
		}
		return 0;
	}

	/**
	 * Entry date message.
	 *
	 * @param value the value
	 * @return the date
	 */
	public static Date entryDateMessage(String value) {

		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		try {
			Date convertDate = dateFormat.parse(value);
			return convertDate;
		} catch (ParseException e) {
			LOGGER.error(e.getMessage(), e);
		}
		return null;
	}

	/**
	 * Expiration date message.
	 *
	 * @param date the date
	 * @param timeOut the time out
	 * @return the date
	 */
	public static Date expirationDateMessage(Date date, long timeOut) {

		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		calendar.add(Calendar.MILLISECOND, Integer.parseInt(String.valueOf(timeOut)));
		Date dateOut = calendar.getTime();
		return dateOut;
	}

	/**
	 * Obtain url.
	 *
	 * @param endpoint the endpoint
	 * @param component the component
	 * @return the string
	 */
	public static String obtainUrl(final EndpointRest endpoint, final String component) {

		String response = null;
		for (int i = 0; i < endpoint.getEndpoints().size(); i++) {
			if (endpoint.getEndpoints().get(i).getName().equals(component)) {
				if (!(endpoint.getEndpoints().get(i).getUrl() == null
						|| endpoint.getEndpoints().get(i).getUrl().equals(""))) {
					return endpoint.getEndpoints().get(i).getUrl();
				} else {
					response = "Url not valid";
				}
			} else {
				response = "Name not valid";
			}
		}
		return response;
	}
	
	
	/**
	 * Obtain value configuration.
	 *
	 * @param agentsOcepConfiguration the agents ocep configuration
	 * @param component the component
	 * @param attribute the attribute
	 * @return the string
	 */
	public static String obtainValueConfiguration(AgentsOcepConfiguration agentsOcepConfiguration, String component,
			String attribute) {

		for (int i = 0; i < agentsOcepConfiguration.getAgentsConfiguration().size(); i++) {
			if (agentsOcepConfiguration.getAgentsConfiguration().get(i).getName().equals(component)) {
				switch (attribute) {
				case "channelID":
					return agentsOcepConfiguration.getAgentsConfiguration().get(i).getParamsConfiguration()
							.getChannelID();
				case "productID":
					return agentsOcepConfiguration.getAgentsConfiguration().get(i).getParamsConfiguration()
							.getProductID();
				case "serviceType":
					return agentsOcepConfiguration.getAgentsConfiguration().get(i).getParamsConfiguration()
							.getServiceType();
				case "url":
					return agentsOcepConfiguration.getAgentsConfiguration().get(i).getParamsConfiguration().getUrl();
				}
			}
		}

		return "";
	}
	
	/**
	 * Checks if is numeric.
	 *
	 * @param productId the product id
	 * @return true, if is numeric
	 */
	public static boolean isNumeric(String productId) {
		try {
			Long.parseLong(productId);
			return true;
		} catch (NumberFormatException nfe) {
			return false;
		}
	}

	/**
	 * Response rest.
	 *
	 * @param response the response
	 * @param chainStart the chain start
	 * @param chainEnd the chain end
	 * @return the string
	 */
	public static String responseRest(final String response, final String chainStart, final String chainEnd) {

		int responseStar = response.indexOf(chainStart);
		responseStar = responseStar + (chainStart).length();
		int responseEnd = response.indexOf(chainEnd);
		String responseType = response.substring(responseStar, responseEnd);
		return responseType;
	}
	
	/**
	 * Generate request.
	 *
	 * @param transactionId the transaction id
	 * @param channelId the channel id
	 * @param subscriberId the subscriber id
	 * @param productId the product id
	 * @param serviceType the service type
	 * @param additionalParams the additional params
	 * @param header the header
	 * @param body the body
	 * @return the string
	 */
	public static String generateRequest(final String transactionId, final String channelId, final String subscriberId,
			final String productId, final String serviceType, final String additionalParams, final String header,
			final String body) {

		final StringBuilder xmlCommand = new StringBuilder(header);
		xmlCommand.append(body);

		return String.format(xmlCommand.toString(), transactionId, channelId, subscriberId, productId, serviceType,
				additionalParams);
	}
	
	/**
	 * Gets the additional params.
	 *
	 * @param additionalParams the additional params
	 * @return the additional params
	 */
	public static StringBuffer getAdditionalParams(final List<AdittionalParams> additionalParams) {

		StringBuffer parameters = new StringBuffer();
		for (int i = 0; i < additionalParams.size(); i++) {
			parameters.append(" <parameter>\r\n<name>" + additionalParams.get(i).getAttribute() + "</name>\r\n<value>"
					+ additionalParams.get(i).getValue() + "</value>\r\n</parameter>");
		}

		return parameters;

	}
		
	/**
	 * Insert cassandra transaction.
	 *
	 * @param json the json
	 * @param subscriberId the subscriber id
	 * @param transactionId the transaction id
	 * @param event the event
	 * @throws UnknownHostException the unknown host exception
	 */
	public static void insertCassandraTransaction(final String json, final String subscriberId , final String transactionId, final String event)
			throws UnknownHostException {
		final AS400DTO entity = new AS400DTO(ConnectionFactory.getCon());
		entity.setAdditionalsParams(json);
		entity.setAnnex("");
		entity.setEvent(event);
		entity.setExternalTransaction("");
		entity.setHostIp(InetAddress.getLocalHost().getHostAddress());
		entity.setResponseCode(-1);
		entity.setResponseDescription("");
		entity.setRetries(0);
		entity.setSubevent("");
		entity.setSubscirber(subscriberId);
		entity.setSubscriberType("");
		entity.setTransaction(transactionId);
		entity.setTypePlan("");
		CassandraServices.createTransaction(entity);
	}
	
	/**
	 * Update cassandra.
	 *
	 * @param transactionId the transaction id
	 * @param responseCode the response code
	 * @param responseMessage the response message
	 */
	public static void updateCassandra(final String transactionId, final String responseCode,
			final String responseMessage) {
		CassandraServices.updateTransaction(Integer.parseInt(responseCode), responseMessage, "",
				transactionId);
	}
}
