package hn.com.tigo.core.invoice.model;

import java.util.List;

public class NotifyMessageDTO {

    /**
     * Attribute that determine eventType.
     */
    private String eventType;

    /**
     * Attribute that determine source.
     */
    private String channelId;

    /**
     * Attribute that determine orderType.
     */
    private String orderType;

    /**
     * Attribute that determine productId.
     */
    private int productId;

    /**
     * Attribute that determine subscriberId.
     */
    private String subscriber;
    
    /**
     * Attribute that determine subscriberId.
     */
    private String subscriberId;

    /**
     * Attribute that determine date.
     */
    private String date;

    /**
     * Attribute that determine transactionId.
     */
    private String transactionId;
    
    private String cycle;

    /**
     * Attribute that determine additionalsParams.
     */
    private List<AttributeValuePair> additionalsParams;

    /**
     * Method responsible to gets the event type.
     *
     * @return the event type
     */
    public String getEventType() {
        return eventType;
    }

    /**
     * Method responsible to sets the event type.
     *
     * @param eventType the new event type
     */
    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    /**
     * Method responsible to gets the channel Id.
     *
     * @return the channelId
     */
    public String getChannelId() {
        return channelId;
    }

    /**
     * Method responsible to sets the channel Id.
     *
     * @param channelId the new source
     */
    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }

    /**
     * Method responsible to gets the order type.
     *
     * @return the order type
     */
    public String getOrderType() {
        return orderType;
    }

    /**
     * Method responsible to sets the order type.
     *
     * @param orderType the new order type
     */
    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    /**
     * Method responsible to gets the product id.
     *
     * @return the product id
     */
    public int getProductId() {
        return productId;
    }

    /**
     * Method responsible to sets the product id.
     *
     * @param productId the new product id
     */
    public void setProductId(int productId) {
        this.productId = productId;
    }


    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    /**
     * Method responsible to gets the transaction id.
     *
     * @return the transaction id
     */
    public String getTransactionId() {
        return transactionId;
    }

    /**
     * Method responsible to sets the transaction id.
     *
     * @param transactionId the new transaction id
     */
    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public List<AttributeValuePair> getAdditionalsParams() {
        return additionalsParams;
    }

    public void setAdditionalsParams(List<AttributeValuePair> additionalsParams) {
        this.additionalsParams = additionalsParams;
    }

	/**
	 * @return the cycle
	 */
	public final String getCycle() {
		return cycle;
	}

	/**
	 * @param cycle the cycle to set
	 */
	public final void setCycle(String cycle) {
		this.cycle = cycle;
	}

	public final String getSubscriber() {
		return subscriber;
	}

	public final void setSubscriber(String subscriber) {
		this.subscriber = subscriber;
	}

	public final String getSubscriberId() {
		return subscriberId;
	}

	public final void setSubscriberId(String subscriberId) {
		this.subscriberId = subscriberId;
	}
	
	

}
