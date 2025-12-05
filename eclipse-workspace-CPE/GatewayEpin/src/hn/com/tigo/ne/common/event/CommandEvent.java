package hn.com.tigo.ne.common.event;

import hn.com.tigo.ocep.event.AdditionalsParamsEvent;

public class CommandEvent extends AdditionalsParamsEvent {
    private String service_type;
    private String txn_id;
    private String sender_msisdn;

 
    private String retailer_id;
    private String subscriber_msisdnm;
    private String recharge_amount;
    private String notificationType;
    private String retailer_domain;
    private String c2s_datetime;
    private String retailer_hierarchy;
    private String retailer_prev_balance;
    private String retailer_post_balance;
    
    public CommandEvent() {
        super();
    }


    public void setTxn_id(String txn_id) {
        this.txn_id = txn_id;
    }

    public String getTxn_id() {
        return txn_id;
    }

    public void setSender_msisdn(String sender_msisdn) {
        this.sender_msisdn = sender_msisdn;
    }

    public String getSender_msisdn() {
        return sender_msisdn;
    }

    public void setRetailer_id(String retailer_id) {
        this.retailer_id = retailer_id;
    }

    public String getRetailer_id() {
        return retailer_id;
    }

    public void setSubscriber_msisdnm(String subscriber_msisdnm) {
        this.subscriber_msisdnm = subscriber_msisdnm;
    }

    public String getSubscriber_msisdnm() {
        return subscriber_msisdnm;
    }

    public void setRecharge_amount(String recharge_amount) {
        this.recharge_amount = recharge_amount;
    }

    public String getRecharge_amount() {
        return recharge_amount;
    }

    public void setNotificationType(String notificationType) {
        this.notificationType = notificationType;
    }

    public String getNotificationType() {
        return notificationType;
    }

    public void setRetailer_domain(String retailer_domain) {
        this.retailer_domain = retailer_domain;
    }

    public String getRetailer_domain() {
        return retailer_domain;
    }

    public void setC2s_datetime(String c2s_datetime) {
        this.c2s_datetime = c2s_datetime;
    }

    public String getC2s_datetime() {
        return c2s_datetime;
    }

    public void setRetailer_hierarchy(String retailer_hierarchy) {
        this.retailer_hierarchy = retailer_hierarchy;
    }

    public String getRetailer_hierarchy() {
        return retailer_hierarchy;
    }

    public void setRetailer_prev_balance(String retailer_prev_balance) {
        this.retailer_prev_balance = retailer_prev_balance;
    }

    public String getRetailer_prev_balance() {
        return retailer_prev_balance;
    }

    public void setRetailer_post_balance(String retailer_post_balance) {
        this.retailer_post_balance = retailer_post_balance;
    }

    public String getRetailer_post_balance() {
        return retailer_post_balance;
    }
    
    public void setService_type(String service_type) {
        this.service_type = service_type;
    }

    public String getService_type() {
        return service_type;
    }
}
