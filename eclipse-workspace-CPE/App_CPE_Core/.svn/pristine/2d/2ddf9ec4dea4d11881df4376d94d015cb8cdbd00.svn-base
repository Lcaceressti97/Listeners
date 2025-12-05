package hn.com.tigo.ocep.entity;

import java.util.Date;

public class ComponentLog {
    
    public ComponentLog() {
        
    }
    
    public ComponentLog(int action, String responseCode, String responseDesc, String dataReq, String dataRes, String source){
        this.action = action;
        this.responseCode = responseCode;
        this.responseDesc = responseDesc;
        this.dataReq = dataReq;
        this.dataRes = dataRes;
        this.source = source;
    }
    
    private int id;
    private String subscriberID;
    private int component;
    private int action;
    private String responseCode;
    private String responseDesc;
    private String dataReq;
    private String dataRes;
    private Date registerDate;
    private String source;
    private String sourceData;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSubscriberID() {
        return subscriberID;
    }

    public void setSubscriberID(String subscriberID) {
        this.subscriberID = subscriberID;
    }

    public int getComponent() {
        return component;
    }

    public void setComponent(int component) {
        this.component = component;
    }

    public int getAction() {
        return action;
    }

    public void setAction(int action) {
        this.action = action;
    }

    public String getResponseCode() {
        return responseCode;
    }

    public void setResponseCode(String responseCode) {
        this.responseCode = responseCode;
    }

    public String getResponseDesc() {
        return responseDesc;
    }

    public void setResponseDesc(String responseDesc) {
        this.responseDesc = responseDesc;
    }

    public String getDataReq() {
        return dataReq;
    }

    public void setDataReq(String dataReq) {
        this.dataReq = dataReq;
    }

    public String getDataRes() {
        return dataRes;
    }

    public void setDataRes(String dataRes) {
        this.dataRes = dataRes;
    }

    public Date getRegisterDate() {
        return registerDate;
    }

    public void setRegisterDate(Date registerDate) {
        this.registerDate = registerDate;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getSourceData() {
        return sourceData;
    }

    public void setSourceData(String sourceData) {
        this.sourceData = sourceData;
    }
    
    @Override
    public String toString() {
        return String.format("{\"id\":\"%s\",\"subscriberId\":\"%s\",\"component\":\"%s\",\"action\":%s,\"responseCode\":\"%s\"," +
                             "\"responseDesc\":\"%s\",\"dataReq\":\"%s\",\"dataRes\":\"%s\",\"registracionDate\":\"%s\"," +
                             "\"source\":\"%s\",\"sourceData\":\"%s\"",
                             this.getId(), this.getSubscriberID(), this.getComponent(), this.getAction(), this.getResponseCode(),
                             this.getResponseDesc(), this.getDataReq(), this.getDataRes(), this.getRegisterDate(),
                             this.getSource(), this.getSourceData());
    }
}
