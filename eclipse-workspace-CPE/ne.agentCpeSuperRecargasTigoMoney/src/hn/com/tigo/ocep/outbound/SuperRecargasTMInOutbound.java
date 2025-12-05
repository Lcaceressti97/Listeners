package hn.com.tigo.ocep.outbound;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.bea.wlevs.adapters.jms.JmsAdapter;
import com.bea.wlevs.ede.api.EventRejectedException;
import com.bea.wlevs.ede.api.StreamSink;
import com.tigo.josm.gateway.services.order.simpleorderrequest.v1.TransferProduct;
import com.tigo.josm.gateway.services.order.simpleorderrequest.v1.TransferProductResponse;

import hn.com.tigo.ocep.client.simpleordercontroller.SimpleOrderController;
import hn.com.tigo.ocep.common.AttributeValuePair;
import hn.com.tigo.ocep.event.CpeOcepEvent;
import hn.com.tigo.ocep.exception.NotificationEngineException;
import hn.com.tigo.ocep.util.Constants;
import hn.com.tigo.ocep.util.PropertiesLoader;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * The Class RecargasTigoMoneyInOutbound.
 *
 * @author ana.sorto
 * @version 1.0.0
 * @since Mar 03, 2018
 */
public class SuperRecargasTMInOutbound extends SimpleOrderController<TransferProduct, TransferProductResponse>
		implements StreamSink {

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(SuperRecargasTMInOutbound.class);

	/** The properties loader. */
	protected PropertiesLoader propertiesLoader;

	/** The queue. */
	protected JmsAdapter queue;

	/**
	 * Instantiates a new recargas tigo money in outbound.
	 */
	public SuperRecargasTMInOutbound() {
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
		CpeOcepEvent event = (CpeOcepEvent) object;
		System.out.println("Init TransferProduct ");

		try {

			final String requestStr = generateRequest(event.getTransactionId(),
					String.valueOf(Constants.CHANNEL_ID_OCEP), event.getSubscriberId(),
					String.valueOf(propertiesLoader.getPropertyInt(PropertiesLoader.PRODUCT_EVENT_ID)),
					event.getEventType(),
					String.valueOf(getAdditionalParams(event.getAdditionalsParams())
							+ includeAdditionalParams(event, event.getProductId())),
					PropertiesLoader.XML_HEADER,
					PropertiesLoader.getBody(obtainValueAddParams(event.getAdditionalsParams(), "AMOUNT")));

			LOGGER.info(requestStr);
			this.invoke(requestStr);
		} catch (NotificationEngineException e) {
			LOGGER.error(e.getMessage(), e);
		}
		System.out.println("final  TransferProduct ");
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

	public static String generateRequest(final String transactionId, final String channelId, final String subscriberId,
			final String productId, final String serviceType, final String additionalParams, final String header,
			final String body) {

		final StringBuilder xmlCommand = new StringBuilder(header);
		xmlCommand.append(body);

		return String.format(xmlCommand.toString(), transactionId, channelId, subscriberId, productId, serviceType,
				additionalParams);
	}

	public static StringBuffer getAdditionalParams(final List<AttributeValuePair> additionalParams) {

		StringBuffer parameters = new StringBuffer();
		for (int i = 0; i < additionalParams.size(); i++) {
			parameters.append(" <parameter>\r\n<name>" + additionalParams.get(i).getAttribute() + "</name>\r\n<value>"
					+ additionalParams.get(i).getValue() + "</value>\r\n</parameter>");
		}

		return parameters;

	}

	private String obtainValueAddParams(List<AttributeValuePair> adittionalParams, String attribute) {
		String value = "";

		for (int i = 0; i < adittionalParams.size(); i++) {
			if (adittionalParams.get(i).getAttribute().equals(attribute)) {
				return adittionalParams.get(i).getValue();
			}
		}

		return value;
	}

	private String includeAdditionalParams(final CpeOcepEvent superRecargaEvent, final long productId) {
		String params = String
				.valueOf(getAdditionalParams(
						generateAdditionalParameters(Constants.EVENTTYPE, superRecargaEvent.getEventType())))
				+ String.valueOf(getAdditionalParams(
						generateAdditionalParameters(Constants.CHANNELID, superRecargaEvent.getChannelId())))
				+ String.valueOf(getAdditionalParams(
						generateAdditionalParameters(Constants.ORDERTYPE, superRecargaEvent.getOrderType())))
				+ String.valueOf(getAdditionalParams(
						generateAdditionalParameters(Constants.PRODUCTID, String.valueOf(productId))))
				+ String.valueOf(getAdditionalParams(
						generateAdditionalParameters(Constants.SUBSCRIBERID, superRecargaEvent.getSubscriberId())))
				+ String.valueOf(
						getAdditionalParams(generateAdditionalParameters(Constants.DATE, superRecargaEvent.getDate())))
				+ String.valueOf(getAdditionalParams(
						generateAdditionalParameters(Constants.TRANSACTIONID, superRecargaEvent.getTransactionId())));
		return params;
	}

	private List<AttributeValuePair> generateAdditionalParameters(final String attribute, final String value) {

		List<AttributeValuePair> additionalsParams = new ArrayList<AttributeValuePair>();
		AttributeValuePair params = new AttributeValuePair();
		params.setAttribute(attribute);
		params.setValue(value);
		additionalsParams.add(params);
		return additionalsParams;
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