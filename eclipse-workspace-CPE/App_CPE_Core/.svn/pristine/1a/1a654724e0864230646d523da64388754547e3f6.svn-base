package hn.com.tigo.ocep.event;

public class NotificationOcepEvent extends AdditionalsParamsEvent{
    
    private String transactionId;
    private String eventType;  
    private String subscriberFrom;
    private String subscriberTo;
    private String message;

    public NotificationOcepEvent() {
        super();
    }
    
    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getEventType() {
        return eventType;
    }


    public void setSubscriberFrom(String susbcriberFrom) {
        this.subscriberFrom = susbcriberFrom;
    }

    public String getSubscriberFrom() {
        return subscriberFrom;
    }

    public void setSubscriberTo(String subscriberTo) {
        this.subscriberTo = subscriberTo;
    }

    public String getSubscriberTo() {
        return subscriberTo;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
    
    @Override
    public String toString() {
        return String.format("{\"transactionId\":\"%s\",\"eventType\":\"%s\",\"subscriberFrom\":\"%s\",\"subscriberTo\":\"%s\",\"message\":\"%s\",\"additionalsParams\":\"%s\",[%s]}",
                             this.getTransactionId(),this.getEventType(), getSubscriberFrom(), getSubscriberTo(), getMessage(), additionalsToString(this.getAdditionalsParams()), super.toString());
    }
}
