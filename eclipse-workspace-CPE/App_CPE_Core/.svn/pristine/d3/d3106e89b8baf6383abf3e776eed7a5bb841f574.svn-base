package hn.com.tigo.ocep.event;

public class PlaningOcepEvent extends AdditionalsParamsEvent {
    
    private String transactionType;
    private String sequence;
    private String phoneNumber;
    private String oldPhoneNumber;
    private String endDate;
    private String anexo;                                                          
    private String action;
    private String planId;
    private String startDate;
    
    public PlaningOcepEvent() {
        super();
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public String getSequence() {
        return sequence;
    }

    public void setSequence(String sequence) {
        this.sequence = sequence;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getOldPhoneNumber() {
        return oldPhoneNumber;
    }

    public void setOldPhoneNumber(String oldPhoneNumber) {
        this.oldPhoneNumber = oldPhoneNumber;
    }

    public String getAnexo() {
        return anexo;
    }

    public void setAnexo(String anexo) {
        this.anexo = anexo;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getPlanId() {
        return planId;
    }

    public void setPlanId(String planId) {
        this.planId = planId;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }
    
    @Override
    public String toString() {
        return
            String.format("{\"subscriber\":\"%s\",\"Anexo\":\"%s\",\"Action\":\"%s\",\"addtionalParams\":\"%s\",[%s]}",
                          this.getPhoneNumber(),this.getAnexo(), this.getAction(), 
                          additionalsToString(this.getAdditionalsParams()), super.toString());
    }
}