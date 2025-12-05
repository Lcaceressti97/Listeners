package hn.com.tigo.ocep.event;

public class CRMOcepEvent extends AdditionalsParamsEvent {

    private String subscriber;
    private String annex;
    private String eventType;
    
    public CRMOcepEvent() {
        super();
    }
    
    public void setSubscriber(String subscriber) {
        this.subscriber = subscriber;
    }

    public String getSubscriber() {
        return subscriber;
    }
   
    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getAnnex() {
        return annex;
    }

    public void setAnnex(String annex) {
        this.annex = annex;
    }
    
    @Override
    public String toString() {
        return
            String.format("{\"subscriber\":\"%s\",\"annex\":\"%s\",\"eventType\":\"%s\",\"addtionalParams\":\"%s\",[%s]}",
                          this.getSubscriber(),this.getAnnex(), this.getEventType(), 
                          additionalsToString(this.getAdditionalsParams()), super.toString());
    }
}
