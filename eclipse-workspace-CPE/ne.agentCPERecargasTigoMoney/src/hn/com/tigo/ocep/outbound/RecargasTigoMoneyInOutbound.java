package hn.com.tigo.ocep.outbound;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import com.bea.wlevs.adapters.jms.JmsAdapter;
import com.bea.wlevs.ede.api.EventRejectedException;
import com.bea.wlevs.ede.api.StreamSink;
import com.tigo.josm.gateway.services.order.simpleorderrequest.v1.TransferProduct;
import com.tigo.josm.gateway.services.order.simpleorderrequest.v1.TransferProductResponse;

import hn.com.tigo.ocep.client.simpleordercontroller.SimpleOrderController;
import hn.com.tigo.ocep.common.AttributeValuePair;
import hn.com.tigo.ocep.event.CBSOcepEvent;
import hn.com.tigo.ocep.exception.NotificationEngineException;
import hn.com.tigo.ocep.util.Constants;
import hn.com.tigo.ocep.util.PropertiesLoader;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * The Class RecargasTigoMoneyInOutbound.
 *
 * @author Joseph Cooper
 * @version 1.0.0
 * @since Jan 16, 2018
 */
public class RecargasTigoMoneyInOutbound extends SimpleOrderController<TransferProduct, TransferProductResponse>
		implements StreamSink {

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(RecargasTigoMoneyInOutbound.class);

	/** The properties loader. */
	protected PropertiesLoader propertiesLoader;

	/** The queue. */
	protected JmsAdapter queue;

	/**
	 * Instantiates a new recargas tigo money in outbound.
	 */
	public RecargasTigoMoneyInOutbound() {
		super();
		this.propertiesLoader = PropertiesLoader.getInstance();
		this.endPointService = propertiesLoader.getProperty(PropertiesLoader.TT_SERVICE);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.bea.wlevs.ede.api.StreamSink#onInsertEvent(java.lang.Object)
	 */
	@Override
	public void onInsertEvent(Object object) throws EventRejectedException {
		CBSOcepEvent event = (CBSOcepEvent) object;
		String transactionId = UUID.randomUUID().toString();
		String serviceType = event.getAttributeValue("SERVICE_TYPE") == null ? Constants.EMPTY
				: event.getAttributeValue("SERVICE_TYPE");
		String txnId = event.getAttributeValue("TXN_ID") == null ? Constants.EMPTY : event.getAttributeValue("TXN_ID");

		LOGGER.info("Evento Recarga Tigo Money procesado (TXN_ID=" + txnId + " ExternalTransactionId=" + transactionId + ")");

		try {

			final String requestStr = generateRequest(transactionId, String.valueOf(Constants.CHANNEL_ID_OCEP),
					event.getSubscriberNumber(),
					String.valueOf(propertiesLoader.getPropertyInt(PropertiesLoader.PRODUCT_EVENT_ID)), serviceType,
					String.valueOf(getAdditionalParams(removeSpaceBlank(event.getAdditionalsParams()))),
					PropertiesLoader.XML_HEADER,
					PropertiesLoader.getBody(obtainValueAddParams(event.getAdditionalsParams(), "RechargeAmount")));
			LOGGER.info(requestStr);

			this.invoke(requestStr);
		} catch (NotificationEngineException e) {
			LOGGER.error(e.getMessage(), e);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.ne.common.controller.EventWSClientController#invoke(java.lang.
	 * String)
	 */
	@Override
	public String invoke(String xmlRequest) throws NotificationEngineException {
		return super.invokeService(xmlRequest, Constants.EMPTY);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.ne.common.controller.EventWSClientController#setHttpProperties()
	 */
	@Override
	public void setHttpProperties() {

		final Map<String, String> properties = new HashMap<String, String>();
		properties.put(Constants.CONTENT_TYPE_PROPERTY, Constants.CONTENT_TYPE_PROPERTY_VALUE);
		properties.put("Content-Language", "en-US");
		this._httpProperties = properties;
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
	public static StringBuffer getAdditionalParams(final List<AttributeValuePair> additionalParams) {

		StringBuffer parameters = new StringBuffer();
		for (int i = 0; i < additionalParams.size(); i++) {
			parameters.append(" <parameter>\r\n<name>" + additionalParams.get(i).getAttribute() + "</name>\r\n<value>"
					+ additionalParams.get(i).getValue() + "</value>\r\n</parameter>");
		}

		return parameters;

	}

	/**
	 * Obtain value add params.
	 *
	 * @param adittionalParams the adittional params
	 * @param attribute the attribute
	 * @return the string
	 */
	private String obtainValueAddParams(List<AttributeValuePair> adittionalParams, String attribute) {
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
	private List<AttributeValuePair> removeSpaceBlank(List<AttributeValuePair> adittionalParams) {

		for (int i = 0; i < adittionalParams.size(); i++) {

			AttributeValuePair params = new AttributeValuePair();
			params.setAttribute(adittionalParams.get(i).getAttribute().replace(" ", ""));
			params.setValue(adittionalParams.get(i).getValue());
			adittionalParams.set(i, params);
		}

		return adittionalParams;
	}

	/**
	 * Gets the queue.
	 *
	 * @return the queue
	 */
	public JmsAdapter getQueue() {
		return queue;
	}

	/**
	 * Sets the queue.
	 *
	 * @param queue
	 *            the new queue
	 */
	public void setQueue(JmsAdapter queue) {
		this.queue = queue;
	}
}