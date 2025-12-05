package hn.com.tigo.ocep.event;

public class MutacionCRMOcepEvent extends AdditionalsParamsEvent {

    private String subscriber;
    private String status;
    private String annex;
    private String eventType;
    
    public MutacionCRMOcepEvent() {
        super();
    }
    
    public void setSubscriber(String subscriber) {
        this.subscriber = subscriber;
    }

    public String getSubscriber() {
        return subscriber;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setAnnex(String annex) {
        this.annex = annex;
    }

    public String getAnnex() {
        return annex;
    }
    
    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }
    
    @Override
    public String toString() {
        return
            String.format("{\"subscriber\":\"%s\",\"status\":\"%s\",\"annex\":\"%s\",\"eventType\":\"%s\",\"addtionalParams\":\"%s\",[%s]}",
                          this.getSubscriber(),this.getStatus(),this.getAnnex(), this.getEventType(), 
                          additionalsToString(this.getAdditionalsParams()), super.toString());
    }
}
