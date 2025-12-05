package hn.com.tigo.printInvoice.dto;

import java.util.Date;

/**
 * Class InvoiceList.
 * 
 * @author Kerim Fortin
 * @since 25/11/2020
 */
public class InvoiceListResumeDTO extends DTO {
    /** Attribute that determine uuid. */
    private String uuid; // Tipo DB: NVARCHAR2
    
    /** Attribute that determine billingcycleid. */
    private String billingcycleid; // Tipo DB: NVARCHAR2
    
    /** Attribute that determine billingtype. */
    private String billingtype; // Tipo DB: NVARCHAR2
    
    /** Attribute that determine company. */
    private String company; // Tipo DB: NVARCHAR2
    
    /** Attribute that determine custcode. */
    private String custcode; // Tipo DB: NVARCHAR2
    
    /** Attribute that determine emailaddr. */
    private String emailaddr; // Tipo DB: NVARCHAR2
    
    /** Attribute that determine exchangerate. */
    private String exchangerate; // Tipo DB: NVARCHAR2
    
    /** Attribute that determine idprocess. */
    private long idprocess; // Tipo DB: NUMBER
    
    /** Attribute that determine invoicebase64. */
    private String invoicebase64; // Tipo DB: CLOB
    
    /** Attribute that determine smsaddr. */
    private String smsaddr; // Tipo DB: NVARCHAR2
    
    /** Attribute that determine created. */
    private Date created;

    /** Attribute that determine primaryidentity. */
    private String primaryidentity; // Tipo DB: VARCHAR2
 
    /** Attribute that determine billCycleBegin. */
    private String billCycleBegin; // Tipo DB: VARCHAR2
    
    /** Attribute that determine billCyleEnd. */
    private String billCyleEnd; // Tipo DB: VARCHAR2
    
    /** Attribute that determine name. */
    private String name; // Tipo DB: VARCHAR2
    
    /** Attribute that determine address. */
    private String address; // Tipo DB: VARCHAR2
    
    /** Attribute that determine acctCode. */
    private String acctCode; // Tipo DB: VARCHAR2
    
    /** Attribute that determine invoiceDate. */
    private String invoiceDate; // Tipo DB: VARCHAR2
    
    private String totalAmount;
    
    private String issueDate;
    
    private String accounts;
    
    private String idInvoice;
    
    private String billingGroup;
    
    private int processResume;

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getBillingcycleid() {
        return billingcycleid;
    }

    public void setBillingcycleid(String billingcycleid) {
        this.billingcycleid = billingcycleid;
    }

    public String getBillingtype() {
        return billingtype;
    }

    public void setBillingtype(String billingtype) {
        this.billingtype = billingtype;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getCustcode() {
        return custcode;
    }

    public void setCustcode(String custcode) {
        this.custcode = custcode;
    }

    public String getEmailaddr() {
        return emailaddr;
    }

    public void setEmailaddr(String emailaddr) {
        this.emailaddr = emailaddr;
    }

    public String getExchangerate() {
        return exchangerate;
    }

    public void setExchangerate(String exchangerate) {
        this.exchangerate = exchangerate;
    }

    public long getIdprocess() {
        return idprocess;
    }

    public void setIdprocess(long idprocess) {
        this.idprocess = idprocess;
    }

    public String getInvoicebase64() {
        return invoicebase64;
    }

    public void setInvoicebase64(String invoicebase64) {
        this.invoicebase64 = invoicebase64;
    }

    public String getSmsaddr() {
        return smsaddr;
    }

    public void setSmsaddr(String smsaddr) {
        this.smsaddr = smsaddr;
    }

    public Date getCreated() {
        return created;
    }

    public void setCreated(Date created) {
        this.created = created;
    }

    public String getPrimaryidentity() {
        return primaryidentity;
    }

    public void setPrimaryidentity(String primaryidentity) {
        this.primaryidentity = primaryidentity;
    }

    public String getBillCycleBegin() {
        return billCycleBegin;
    }

    public void setBillCycleBegin(String billCycleBegin) {
        this.billCycleBegin = billCycleBegin;
    }

    public String getBillCyleEnd() {
        return billCyleEnd;
    }

    public void setBillCyleEnd(String billCyleEnd) {
        this.billCyleEnd = billCyleEnd;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAcctCode() {
        return acctCode;
    }

    public void setAcctCode(String acctCode) {
        this.acctCode = acctCode;
    }

    public String getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(String invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

	public String getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(String totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getIssueDate() {
		return issueDate;
	}

	public void setIssueDate(String issueDate) {
		this.issueDate = issueDate;
	}

	public String getAccounts() {
		return accounts;
	}

	public void setAccounts(String accounts) {
		this.accounts = accounts;
	}

	public String getIdInvoice() {
		return idInvoice;
	}

	public void setIdInvoice(String idInvoice) {
		this.idInvoice = idInvoice;
	}

	public String getBillingGroup() {
		return billingGroup;
	}

	public void setBillingGroup(String billingGroup) {
		this.billingGroup = billingGroup;
	}

	public int getProcessResume() {
		return processResume;
	}

	public void setProcessResume(int processResume) {
		this.processResume = processResume;
	}
}
