package hn.com.tigo.ocep.event;

public class RechargeOcepEvent extends AdditionalsParamsEvent {

    private String rechargeDate;
    private String rechargeTime;
    private String rechargeType;
    private String subscriber;
    private String free_seconds;
    private String core_balance;
    private String p_balance_1;
    private String p_balance_2;
    private String recharge_amount;
    private String batch_number;

    public RechargeOcepEvent() {
        super();
    }

    public void setRechargeDate(String rechargeDate) {
        this.rechargeDate = rechargeDate;
    }

    public String getRechargeDate() {
        return rechargeDate;
    }

    public void setRechargeTime(String rechargeTime) {
        this.rechargeTime = rechargeTime;
    }

    public String getRechargeTime() {
        return rechargeTime;
    }

    public void setRechargeType(String rechargeType) {
        this.rechargeType = rechargeType;
    }

    public String getRechargeType() {
        return rechargeType;
    }

    public void setSubscriber(String subscriber) {
        this.subscriber = subscriber;
    }

    public String getSubscriber() {
        return subscriber;
    }

    public void setFree_seconds(String free_seconds) {
        this.free_seconds = free_seconds;
    }

    public String getFree_seconds() {
        return free_seconds;
    }

    public void setCore_balance(String core_balance) {
        this.core_balance = core_balance;
    }

    public String getCore_balance() {
        return core_balance;
    }

    public void setP_balance_1(String p_balance_1) {
        this.p_balance_1 = p_balance_1;
    }

    public String getP_balance_1() {
        return p_balance_1;
    }

    public void setP_balance_2(String p_balance_2) {
        this.p_balance_2 = p_balance_2;
    }

    public String getP_balance_2() {
        return p_balance_2;
    }

    public void setRecharge_amount(String recharge_amount) {
        this.recharge_amount = recharge_amount;
    }

    public String getRecharge_amount() {
        return recharge_amount;
    }

    public void setBatch_number(String batch_number) {
        this.batch_number = batch_number;
    }

    public String getBatch_number() {
        return batch_number;
    }

    @Override
    public String toString() {
        return
            String.format("{\"rechargeDate\":\"%s\",\"rechargeTime\":\"%s\",\"rechargeType\":\"%s\",\"subscriber\":[%s]\"," +
                          "free_seconds\":\"%s\",\"core_balance\":\"%s\",\"p_balance_1\":\"%s\",\"p_balance_2\":\"%s\"," +
                        "\"recharge_amount\":\"%s\",\"batch_number\":\"%s\", [%s]}",
                          this.getRechargeDate(), this.getRechargeTime(), this.getRechargeType(), this.getSubscriber(),
                          this.getFree_seconds(), this.getCore_balance(), this.getP_balance_1(), this.getP_balance_2(),
                          this.getRecharge_amount(), this.getBatch_number(), super.toString());
    }
    
}
