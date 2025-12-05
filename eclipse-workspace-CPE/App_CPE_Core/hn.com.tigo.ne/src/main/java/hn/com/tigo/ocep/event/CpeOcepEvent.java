package hn.com.tigo.ocep.event;

/**
 * The Class CpeEvent.
 *
 * @author Joseph Cooper
 * @version 1.0.0
 * @since Jul 5, 2016
 */
public class CpeOcepEvent extends AdditionalsParamsEvent {

    /** The event type. */
    private String eventType; //eventname
    
    /** The channel id. */
    private String channelId;
    
    /** The order type. */
    private String orderType; //subaccount
    
    /** The product id. */
    private int productId;
    
    /** The subscriber id. */
    private String subscriberId; //primaryidentity
    
    /** The date. */
    private String date;
    
    /** The transaction id. */
    private String transactionId;
    
    /**
     * Instantiates a new cpe event.
     */
    public CpeOcepEvent() {
        super();
    }

    /**
     * Sets the event type.
     *
     * @param eventType the new event type
     */
    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    /**
     * Gets the event type.
     *
     * @return the event type
     */
    public String getEventType() {
        return eventType;
    }

    /**
     * Sets the channel id.
     *
     * @param channelId the new channel id
     */
    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }

    /**
     * Gets the channel id.
     *
     * @return the channel id
     */
    public String getChannelId() {
        return channelId;
    }

    /**
     * Sets the order type.
     *
     * @param orderType the new order type
     */
    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    /**
     * Gets the order type.
     *
     * @return the order type
     */
    public String getOrderType() {
        return orderType;
    }

    /**
     * Sets the product id.
     *
     * @param productId the new product id
     */
    public void setProductId(int productId) {
        this.productId = productId;
    }

    /**
     * Gets the product id.
     *
     * @return the product id
     */
    public int getProductId() {
        return productId;
    }

    /**
     * Sets the subscriber id.
     *
     * @param subscriberId the new subscriber id
     */
    public void setSubscriberId(String subscriberId) {
        this.subscriberId = subscriberId;
    }

    /**
     * Gets the subscriber id.
     *
     * @return the subscriber id
     */
    public String getSubscriberId() {
        return subscriberId;
    }

    /**
     * Sets the date.
     *
     * @param date the new date
     */
    public void setDate(String date) {
        this.date = date;
    }

    /**
     * Gets the date.
     *
     * @return the date
     */
    public String getDate() {
        return date;
    }

    /**
     * Sets the transaction id.
     *
     * @param transactionId the new transaction id
     */
    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    /**
     * Gets the transaction id.
     *
     * @return the transaction id
     */
    public String getTransactionId() {
        return transactionId;
    }

    /* (non-Javadoc)
     * @see hn.com.tigo.ne.event.AdditionalsParamsEvent#toString()
     */
    @Override
    public String toString() {
        return String.format("{\"eventType\":\"%s\",\"channelId\":\"%s\",\"orderType\":\"%s\",\"productId\":%d," +
                             "\"subscriberId\":\"%s\",\"date\":\"%s\",\"transactionId\":\"%s\",\"additionalsParams\":\"%s\",[%s]}",
                             this.getEventType(), getChannelId(), getOrderType(), getProductId(), getSubscriberId(),
                             getDate(), getTransactionId(), additionalsToString(this.getAdditionalsParams()),
                             super.toString());
    }


}