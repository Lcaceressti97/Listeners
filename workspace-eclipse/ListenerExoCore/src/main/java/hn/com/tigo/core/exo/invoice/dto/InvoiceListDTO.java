package hn.com.tigo.core.exo.invoice.dto;

import java.util.Date;

public class InvoiceListDTO extends DTO{

	private String uuid;
	private String xmlname;
	private String xml;
	private String company;
	private Date date;
	private int idprocess;
	private String invoicebase64;
	private String jsonstr;
	private String custcode;
	private String custid;
	private String custtype;
	private String emailaddr;
	private String exchangerate;
	private String smsaddr;
	private String billingcycleid;
	private String billingtype;
	private String invoiceId;
	private String billMedium;
	private String change;
	private String responseVoucher;
	
	public InvoiceListDTO() {
	}

	/**
	 * @return the uuid
	 */
	public final String getUuid() {
		return uuid;
	}

	/**
	 * @param uuid the uuid to set
	 */
	public final void setUuid(String uuid) {
		this.uuid = uuid;
	}

	/**
	 * @return the xmlname
	 */
	public final String getXmlname() {
		return xmlname;
	}

	/**
	 * @param xmlname the xmlname to set
	 */
	public final void setXmlname(String xmlname) {
		this.xmlname = xmlname;
	}

	/**
	 * @return the xml
	 */
	public final String getXml() {
		return xml;
	}

	/**
	 * @param xml the xml to set
	 */
	public final void setXml(String xml) {
		this.xml = xml;
	}

	/**
	 * @return the company
	 */
	public final String getCompany() {
		return company;
	}

	/**
	 * @param company the company to set
	 */
	public final void setCompany(String company) {
		this.company = company;
	}

	/**
	 * @return the idprocess
	 */
	public final int getIdprocess() {
		return idprocess;
	}

	/**
	 * @param idprocess the idprocess to set
	 */
	public final void setIdprocess(int idprocess) {
		this.idprocess = idprocess;
	}

	/**
	 * @return the invoicebase64
	 */
	public final String getInvoicebase64() {
		return invoicebase64;
	}

	/**
	 * @param invoicebase64 the invoicebase64 to set
	 */
	public final void setInvoicebase64(String invoicebase64) {
		this.invoicebase64 = invoicebase64;
	}

	/**
	 * @return the date
	 */
	public final Date getDate() {
		return new Date(this.date.getTime());
	}

	/**
	 * @param date the date to set
	 */
	public final void setDate(Date date) {
		this.date = new Date(date.getTime());
	}

	/**
	 * @return the jsonstr
	 */
	public final String getJsonstr() {
		return jsonstr;
	}

	/**
	 * @param jsonstr the jsonstr to set
	 */
	public final void setJsonstr(String jsonstr) {
		this.jsonstr = jsonstr;
	}

	/**
	 * @return the custcode
	 */
	public final String getCustcode() {
		return custcode;
	}

	/**
	 * @param custcode the custcode to set
	 */
	public final void setCustcode(String custcode) {
		this.custcode = custcode;
	}

	/**
	 * @return the custid
	 */
	public final String getCustid() {
		return custid;
	}

	/**
	 * @param custid the custid to set
	 */
	public final void setCustid(String custid) {
		this.custid = custid;
	}

	/**
	 * @return the custtype
	 */
	public final String getCusttype() {
		return custtype;
	}

	/**
	 * @param custtype the custtype to set
	 */
	public final void setCusttype(String custtype) {
		this.custtype = custtype;
	}

	/**
	 * @return the emailaddr
	 */
	public final String getEmailaddr() {
		return emailaddr;
	}

	/**
	 * @param emailaddr the emailaddr to set
	 */
	public final void setEmailaddr(String emailaddr) {
		this.emailaddr = emailaddr;
	}

	/**
	 * @return the exchangerate
	 */
	public final String getExchangerate() {
		return exchangerate;
	}

	/**
	 * @param exchangerate the exchangerate to set
	 */
	public final void setExchangerate(String exchangerate) {
		this.exchangerate = exchangerate;
	}

	/**
	 * @return the smsaddr
	 */
	public final String getSmsaddr() {
		return smsaddr;
	}

	/**
	 * @param smsaddr the smsaddr to set
	 */
	public final void setSmsaddr(String smsaddr) {
		this.smsaddr = smsaddr;
	}

	/**
	 * @return the billingcycleid
	 */
	public final String getBillingcycleid() {
		return billingcycleid;
	}

	/**
	 * @param billingcycleid the billingcycleid to set
	 */
	public final void setBillingcycleid(String billingcycleid) {
		this.billingcycleid = billingcycleid;
	}

	/**
	 * @return the billingtype
	 */
	public final String getBillingtype() {
		return billingtype;
	}

	/**
	 * @param billingtype the billingtype to set
	 */
	public final void setBillingtype(String billingtype) {
		this.billingtype = billingtype;
	}

	/**
	 * @return the invoiceId
	 */
	public final String getInvoiceId() {
		return invoiceId;
	}

	/**
	 * @param invoiceId the invoiceId to set
	 */
	public final void setInvoiceId(String invoiceId) {
		this.invoiceId = invoiceId;
	}

	/**
	 * @return the billMedium
	 */
	public final String getBillMedium() {
		return billMedium;
	}

	/**
	 * @param billMedium the billMedium to set
	 */
	public final void setBillMedium(String billMedium) {
		this.billMedium = billMedium;
	}

	/**
	 * @return the change
	 */
	public final String getChange() {
		return change;
	}

	/**
	 * @param change the change to set
	 */
	public final void setChange(String change) {
		this.change = change;
	}

	/**
	 * @return the responseVoucher
	 */
	public final String getResponseVoucher() {
		return responseVoucher;
	}

	/**
	 * @param responseVoucher the responseVoucher to set
	 */
	public final void setResponseVoucher(String responseVoucher) {
		this.responseVoucher = responseVoucher;
	}
	
}
