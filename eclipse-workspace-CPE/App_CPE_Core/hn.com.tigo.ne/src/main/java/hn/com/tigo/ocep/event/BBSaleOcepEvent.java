package hn.com.tigo.ocep.event;

public class BBSaleOcepEvent extends AdditionalsParamsEvent {
    
    private String subscriberId;
    private String annex;
    private String codePlan;
    private String highDate;
    private String downDate;
    private String notificationDate;
    private String action;
    private String process;
    
    
    public String getSubscriberId() {
        return subscriberId;
    }

    public void setSubscriberId(String subscriberId) {
        this.subscriberId = subscriberId;
    }

    public String getAnnex() {
        return annex;
    }

    public void setAnnex(String annex) {
        this.annex = annex;
    }

    public String getCodePlan() {
        return codePlan;
    }

    public void setCodePlan(String codePlan) {
        this.codePlan = codePlan;
    }

    public String getHighDate() {
        return highDate;
    }

    public void setHighDate(String highDate) {
        this.highDate = highDate;
    }

    public String getDownDate() {
        return downDate;
    }

    public void setDownDate(String downDate) {
        this.downDate = downDate;
    }

    public String getNotificationDate() {
        return notificationDate;
    }

    public void setNotificationDate(String notificationDate) {
        this.notificationDate = notificationDate;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getProcess() {
        return process;
    }

    public void setProcess(String process) {
        this.process = process;
    }
    
    @Override
    public String toString() {
        return String.format("{\"subscriberId\":\"%s\",\"annex\":\"%s\",\"codePlan\":\"%s\",\"highDate\":%s,\"downDate\":\"%s\"," +
             "\"notificationDate\":\"%s\",\"action\":\"%s\",\"process\":\"%s\",\"additionalsParams\":\"%s\",[%s]}",
             subscriberId, annex, codePlan, highDate, downDate,
             notificationDate, action, process, 
             additionalsToString(this.getAdditionalsParams()), super.toString());
    }
    
}
