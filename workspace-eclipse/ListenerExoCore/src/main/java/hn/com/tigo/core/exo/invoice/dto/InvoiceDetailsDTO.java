package hn.com.tigo.core.exo.invoice.dto;


public class InvoiceDetailsDTO extends DTO {
	private String uuid; // Tipo DB: VARCHAR2
	private String uuidInvoice; // Tipo DB: VARCHAR2
	private String primaryidentity; // Tipo DB: VARCHAR2
	private String billingcycleid; // Tipo DB: VARCHAR2
	private String billingtype; // Tipo DB: VARCHAR2
	private String custcode; // Tipo DB: VARCHAR2
	private String custid; // Tipo DB: VARCHAR2
	private String custtype; // Tipo DB: VARCHAR2
	private String emailaddr; // Tipo DB: VARCHAR2
	private String smsaddr; // Tipo DB: VARCHAR2
	private String echangerate; // Tipo DB: VARCHAR2
	private String invoiceid; // Tipo DB: VARCHAR2
	private String billmedium; // Tipo DB: VARCHAR2
	private String charge; // Tipo DB: VARCHAR2
	private String prevbill; // Tipo DB: VARCHAR2
	private String billcyclebegin; // Tipo DB: VARCHAR2
	private String billcycleend; // Tipo DB: VARCHAR2

	public final String getUuid() {
		return uuid;
	}
	public final void setUuid(final String uuid) {
		this.uuid = uuid;
	}

	public final String getUuidInvoice() {
		return uuidInvoice;
	}
	public final void setUuidInvoice(final String uuidInvoice) {
		this.uuidInvoice = uuidInvoice;
	}

	public final String getPrimaryidentity() {
		return primaryidentity;
	}
	public final void setPrimaryidentity(final String primaryidentity) {
		this.primaryidentity = primaryidentity;
	}

	public final String getBillingcycleid() {
		return billingcycleid;
	}
	public final void setBillingcycleid(final String billingcycleid) {
		this.billingcycleid = billingcycleid;
	}

	public final String getBillingtype() {
		return billingtype;
	}
	public final void setBillingtype(final String billingtype) {
		this.billingtype = billingtype;
	}

	public final String getCustcode() {
		return custcode;
	}
	public final void setCustcode(final String custcode) {
		this.custcode = custcode;
	}

	public final String getCustid() {
		return custid;
	}
	public final void setCustid(final String custid) {
		this.custid = custid;
	}

	public final String getCusttype() {
		return custtype;
	}
	public final void setCusttype(final String custtype) {
		this.custtype = custtype;
	}

	public final String getEmailaddr() {
		return emailaddr;
	}
	public final void setEmailaddr(final String emailaddr) {
		this.emailaddr = emailaddr;
	}

	public final String getSmsaddr() {
		return smsaddr;
	}
	public final void setSmsaddr(final String smsaddr) {
		this.smsaddr = smsaddr;
	}

	public final String getEchangerate() {
		return echangerate;
	}
	public final void setEchangerate(final String echangerate) {
		this.echangerate = echangerate;
	}

	public final String getInvoiceid() {
		return invoiceid;
	}
	public final void setInvoiceid(final String invoiceid) {
		this.invoiceid = invoiceid;
	}

	public final String getBillmedium() {
		return billmedium;
	}
	public final void setBillmedium(final String billmedium) {
		this.billmedium = billmedium;
	}

	public final String getCharge() {
		return charge;
	}
	public final void setCharge(final String charge) {
		this.charge = charge;
	}

	public final String getPrevbill() {
		return prevbill;
	}
	public final void setPrevbill(final String prevbill) {
		this.prevbill = prevbill;
	}

	public final String getBillcyclebegin() {
		return billcyclebegin;
	}
	public final void setBillcyclebegin(final String billcyclebegin) {
		this.billcyclebegin = billcyclebegin;
	}

	public final String getBillcycleend() {
		return billcycleend;
	}
	public final void setBillcycleend(final String billcycleend) {
		this.billcycleend = billcycleend;
	}

}
