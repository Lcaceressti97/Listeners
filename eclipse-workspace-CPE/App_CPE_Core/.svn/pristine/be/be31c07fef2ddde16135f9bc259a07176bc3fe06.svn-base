package hn.com.tigo.ocep.event;


/**
 * The Class CBSEvent.
 *
 * @author Joseph Cooper
 * @version 1.0.0
 * @since Jul 5, 2016
 */
public class CBSOcepEvent extends AdditionalsParamsEvent{
    
    /** The subscriber number. */
    private String subscriberNumber;
    
    /** The primary offering name. */
    private String primaryOfferingName;
    
    /** The notification type. */
    private String notificationType;
    
    /** The core balance. */
    private double coreBalance;
    
    /**
     * Instantiates a new CBS event.
     */
    public CBSOcepEvent() {
        super();
    }
    
    /**
     * Gets the subscriber number.
     *
     * @return the subscriber number
     */
    public String getSubscriberNumber() {
        return subscriberNumber;
    }

    /**
     * Sets the subscriber number.
     *
     * @param subscriberNumber the new subscriber number
     */
    public void setSubscriberNumber(String subscriberNumber) {
        this.subscriberNumber = subscriberNumber;
    }

    /**
     * Gets the notification type.
     *
     * @return the notification type
     */
    public String getNotificationType() {
        return notificationType;
    }

    /**
     * Sets the notification type.
     *
     * @param notificationType the new notification type
     */
    public void setNotificationType(String notificationType) {
        this.notificationType = notificationType;
    }

    /**
     * Gets the core balance.
     *
     * @return the core balance
     */
    public double getCoreBalance() {
        return coreBalance;
    }

    /**
     * Sets the core balance.
     *
     * @param coreBalance the new core balance
     */
    public void setCoreBalance(double coreBalance) {
        this.coreBalance = coreBalance;
    }

    /**
     * Gets the primary offering name.
     *
     * @return the primary offering name
     */
    public String getPrimaryOfferingName() {
        return primaryOfferingName;
    }

    /**
     * Sets the primary offering name.
     *
     * @param primaryOfferingName the new primary offering name
     */
    public void setPrimaryOfferingName(String primaryOfferingName) {
        this.primaryOfferingName = primaryOfferingName;
    }
    
    /* (non-Javadoc)
     * @see hn.com.tigo.ne.event.AdditionalsParamsEvent#toString()
     */
    @Override
    public String toString() {
        return String.format("{\"subscriberNumber\":\"%s\",\"primaryOfferingName\":\"%s\",\"notificationType\":\"%s\",\"coreBalance\":%f," +
                            "\"additionalsParams\":\"%s\",[%s]}",
                             this.getSubscriberNumber(), this.getPrimaryOfferingName(), this.getNotificationType(), this.getCoreBalance(),
                             additionalsToString(this.getAdditionalsParams()), super.toString());
    }
}
