package hn.com.tigo.ocep.event;

public class ZeroBalanceOcepEvent extends AdditionalsParamsEvent {

    private String date;
    private String triggerHour;
    private String triggerType;
    private String subscriber;
    private String amount;
    
    public ZeroBalanceOcepEvent() {
        super();
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTriggerType() {
        return triggerType;
    }

    public void setTriggerType(String triggerType) {
        this.triggerType = triggerType;
    }

    public String getSubscriber() {
        return subscriber;
    }

    public void setSubscriber(String subscriber) {
        this.subscriber = subscriber;
    }

    @Override
    public String toString() {
        return String.format("{\"date\":\"%s\",\"hour\":\"%s\",\"triggerType\":\"%s\",\"subscriber\":%s,\"amount\":\"%s\",[%s]",
                             this.getDate(), getTriggerHour(), getTriggerType(), getSubscriber(), getAmount(),
                             super.toString());
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }


    public String getTriggerHour() {
        return triggerHour;
    }

    public void setTriggerHour(String triggerHour) {
        this.triggerHour = triggerHour;
    }
  
}