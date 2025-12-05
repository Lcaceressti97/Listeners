package hn.com.tigo.ocep.event;

public class ScheduleOcepEvent extends AdditionalsParamsEvent{
    
    public ScheduleOcepEvent() {
        super();
    }
    
    private String msisdn;
    
    @Override
    public String toString() {
        return String.format("{\"msisdn\":\"%s\",\"additionalsParams\":\"%s\",[%s]}",
                             this.getMsisdn(), additionalsToString(this.getAdditionalsParams()), super.toString());
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }
    
}
