package hn.com.tigo.ocep.outbound;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import com.bea.wlevs.adapters.jms.JmsAdapter;
import com.bea.wlevs.ede.api.EventRejectedException;
import com.bea.wlevs.ede.api.StreamSink;
import com.tigo.josm.gateway.services.order.additionalparameterdto.v1.AdditionalParameters;
import com.tigo.josm.gateway.services.order.additionalparameterdto.v1.Parameter;
import com.tigo.josm.gateway.services.order.simpleorderrequest.v1.SimpleOrderRequest;
import com.tigo.josm.gateway.services.order.simpleorderrequest.v1.TransferProduct;
import com.tigo.josm.gateway.services.order.simpleorderrequest.v1.TransferProductResponse;

import hn.com.tigo.ocep.client.simpleordercontroller.SimpleOrderController;
import hn.com.tigo.ocep.event.CBSOcepEvent;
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
public class T0T5TigoMoneyInOutbound extends SimpleOrderController<TransferProduct, TransferProductResponse> implements StreamSink {

    /** The Constant LOGGER. */
    private static final Log LOGGER = LogFactory.getFactory().getInstance(T0T5TigoMoneyInOutbound.class);
	
	/** The connect timeout. */
	private int connectTimeout;
	
	/** The read timeout. */
	private int readTimeout;
    
    /** The properties loader. */
    protected PropertiesLoader propertiesLoader;
    
    /** The queue. */
    protected JmsAdapter queue;

    /**
     * Instantiates a new recargas tigo money in outbound.
     */
    public T0T5TigoMoneyInOutbound() {
        super();
        this.propertiesLoader = PropertiesLoader.getInstance();
        this.endPointService = propertiesLoader.getProperty(PropertiesLoader.EXECUTE_ORDER);
        this.connectTimeout = propertiesLoader.getPropertyInt(PropertiesLoader.CONNECTION_TIMEOUT);
        this.readTimeout =   propertiesLoader.getPropertyInt(PropertiesLoader.READ_TIMEOUT);
    }

    /* (non-Javadoc)
     * @see com.bea.wlevs.ede.api.StreamSink#onInsertEvent(java.lang.Object)
     */
    @Override
    public void onInsertEvent(Object object) throws EventRejectedException {
    	CBSOcepEvent event = (CBSOcepEvent) object;
    	System.out.println("Init TransferProduct ");
    	TransferProduct request = new TransferProduct();
        AdditionalParameters additionalParameters = new AdditionalParameters();
        SimpleOrderRequest simpleOrderRequest = new SimpleOrderRequest();
        simpleOrderRequest.setChannelId(Constants.CHANNEL_ID);
        simpleOrderRequest.setSubscriberId(event.getSubscriberNumber());
        final int productId = propertiesLoader.getPropertyInt(PropertiesLoader.PRODUCT_ID);
        simpleOrderRequest.setProductId(productId);
        simpleOrderRequest.setQuantity(Constants.QUANTITY);
        String transactionId = String.format("NE-%s", UUID.randomUUID().toString());
        simpleOrderRequest.setExternalTransacionId(transactionId);
        simpleOrderRequest.setComment(Constants.COMMENT_CPE);
        
        LOGGER.info("Evento T0T5 Tigo Money procesado (ExternalTransactionId: "+transactionId+")");
        additionalParameters.getParameter().add(createParameterValue(Constants.PRODUCT_EVENT_ID_TOKEN, getEventType(event.getNotificationType())));
        
        simpleOrderRequest.setAdditionalParameters(additionalParameters);
		request.setSimpleOrderRequest(simpleOrderRequest);
		try{
	        String requestStr = createGeneralRequest(request);
	        System.out.println(requestStr);
	        this.invoke(requestStr);
		} catch (NotificationEngineException e) {
			LOGGER.error(e.getMessage(), e);
		}
		System.out.println("final  TransferProduct ");
    }
    
	/**
	 * Creates a parameter value.
	 *
	 * @param name the parameter name.
	 * @param value the parameter value.
	 * @return the additional parameters
	 */
	private static Parameter createParameterValue(final String name, final String value) {
		Parameter parameter = new Parameter();
		parameter.setKey(name);
		parameter.setValue(value);
		return parameter;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.ne.common.controller.EventWSClientController#invoke(java.lang.String)
	 */
	@Override
	public String invoke(String xmlRequest) throws NotificationEngineException {
		return super.invokeService(xmlRequest, Constants.EMPTY);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.ne.common.controller.EventWSClientController#setHttpProperties()
	 */
	@Override
	public void setHttpProperties() {
		Map<String, String> headers = new HashMap<String, String>();
		headers.put(Constants.SOCKET_TIMEOUT_PROPERTY, String.valueOf(readTimeout));
		headers.put(Constants.CONNECTION_TIMEOUT_PROPERTY, String.valueOf(connectTimeout));
		headers.put(Constants.CONTENT_TYPE_PROPERTY, Constants.CONTENT_TYPE_PROPERTY_VALUE);
		headers.put(Constants.CONNECTION_PROPERTY, Constants.CONNECTION_PROPERTY_VALUE);
		this._httpProperties = headers;
	}
	
	/**
	 * Gets the event type.
	 *
	 * @param notificationType the notification type
	 * @return the event type
	 */
	private String getEventType(final String notificationType ){
		String eventType=null;
		String[] listEvent = propertiesLoader.getProperty(PropertiesLoader.LIST_EVENT_TYPE).split(";");
		for (String event : listEvent) {
			String[] dataEvet = event.split(",");
			if (dataEvet[0].equalsIgnoreCase(notificationType)){
				eventType=dataEvet[1].trim();
				break;
			}
		}
		return eventType;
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
     * @param queue the new queue
     */
    public void setQueue(JmsAdapter queue) {
        this.queue = queue;
    }
}