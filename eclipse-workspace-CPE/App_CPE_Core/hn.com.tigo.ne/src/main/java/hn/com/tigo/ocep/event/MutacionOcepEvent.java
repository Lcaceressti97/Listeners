package hn.com.tigo.ocep.event;


public class MutacionOcepEvent extends AdditionalsParamsEvent {

    private String subscriber;
    private String status;
    private String annex;
    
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
    
    @Override
    public String toString() {
        return
            String.format("{\"subscriber\":\"%s\",\"status\":\"%s\",\"annex\":\"%s\",\"addtionalParams\":\"%s\",[%s]}",
                          this.getSubscriber(),this.getStatus(),this.getAnnex(), 
                          additionalsToString(this.getAdditionalsParams()), super.toString());
    }
    
}