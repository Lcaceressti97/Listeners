package hn.com.tigo.core.invoice.dto;

import java.util.Date;

public class OceProcessDetailDTO extends DTO{
    private long id;
    private String idOcepProcess;
    private Date created;
    private String error;
    private long status;
    private String primaryIdentity;
    private String acctCode;
    private String accountInfo1;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getIdOcepProcess() {
        return idOcepProcess;
    }

    public void setIdOcepProcess(String idOcepProcess) {
        this.idOcepProcess = idOcepProcess;
    }

    public Date getCreated() {
        return created;
    }

    public void setCreated(Date created) {
        this.created = created;
    }

    public long getStatus() {
        return status;
    }

    public void setStatus(long status) {
        this.status = status;
    }

    public String getPrimaryIdentity() {
        return primaryIdentity;
    }

    public void setPrimaryIdentity(String primaryIdentity) {
        this.primaryIdentity = primaryIdentity;
    }

    public String getAcctCode() {
        return acctCode;
    }

    public void setAcctCode(String acctCode) {
        this.acctCode = acctCode;
    }

    public String getAccountInfo1() {
        return accountInfo1;
    }

    public void setAccountInfo1(String accountInfo1) {
        this.accountInfo1 = accountInfo1;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }
}
