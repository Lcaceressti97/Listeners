package hn.com.tigo.ocep.event;

public class ChangeStatusMDWOcepEvent extends AdditionalsParamsEvent {

    private String subscriber;
    private String status;
    private String target;
    
    public ChangeStatusMDWOcepEvent() {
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
    
    public String getTarget() {
        return target;
    }

    public void setTarget(String target) {
        this.target = target;
    }
    
    @Override
    public String toString() {
        return
            String.format("{\"subscriber\":\"%s\",\"status\":\"%s\",\"target\":\"%s\",\"addtionalParams\":\"%s\",[%s]}",
                          this.getSubscriber(),this.getStatus(),this.getTarget(),
                          additionalsToString(this.getAdditionalsParams()), super.toString());
    }
}
