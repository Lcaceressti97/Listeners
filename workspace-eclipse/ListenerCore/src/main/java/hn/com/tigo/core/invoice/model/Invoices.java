package hn.com.tigo.core.invoice.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Id;

//import com.datastax.driver.mapping.annotations.Column;
//import com.datastax.driver.mapping.annotations.Table;
//
//import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;
//import hn.com.tigo.cpe.cassandra.common.ConnectionManager;
//import hn.com.tigo.cpe.cassandra.dao.EntityBase;

//@Table(keyspace = InvoiceConstantListener.KEY_SPACE, name = InvoiceConstantListener.TABLE_INVOICE)
public class Invoices //extends EntityBase<Invoices> implements Serializable{
{
	/**
	 * serialVersionUID of to Invoices
	 */
//	private static final long serialVersionUID = 1L;
//	
//	@Id
//	@Column(name = "uuid")
//	String uuid;
//	
//	@Column(name = "xmlname")
//	String xmlname;
//	
//	@Column(name = "xml")
//	String xml;
//	
//	@Column(name = "company")
//	String company;
//	
//	@Column(name = "cycle")
//	int cycle;
//	
//	@Column(name = "date")
//	Date date;
//	
//	@Column(name = "idprocess")
//	int idprocess;
//	
//	@Column(name = "invoicebase64")
//	String invoicebase64;
//	
//	@Column(name = "jsonstr")
//	String jsonstr;
//	
//	@Column(name = "custcode")
//	String custcode;
//	
//	@Column(name = "custid")
//	String custid;
//	
//	@Column(name = "custtype")
//	String custtype;
//	
//	@Column(name = "emailaddr")
//	String emailaddr;
//	
//	@Column(name = "exchangerate")
//	String exchangerate;
//	
//	@Column(name = "smsaddr")
//	String smsaddr;
//	
//	@Column(name = "billingcycleid")
//	String billingcycleid;
//	
//	@Column(name = "billingtype")
//	String billingtype;
//	
//	public Invoices() {
//		super();
//	}
//
//	public Invoices(final ConnectionManager connectionManager) {
//		super(connectionManager, Invoices.class);
//	}
//
//	/**
//	 * @return the uuid
//	 */
//	public final String getUuid() {
//		return uuid;
//	}
//
//	/**
//	 * @param uuid the uuid to set
//	 */
//	public final void setUuid(String uuid) {
//		this.uuid = uuid;
//	}
//
//	/**
//	 * @return the xmlname
//	 */
//	public final String getXmlname() {
//		return xmlname;
//	}
//
//	/**
//	 * @param xmlname the xmlname to set
//	 */
//	public final void setXmlname(String xmlname) {
//		this.xmlname = xmlname;
//	}
//
//	/**
//	 * @return the xml
//	 */
//	public final String getXml() {
//		return xml;
//	}
//
//	/**
//	 * @param xml the xml to set
//	 */
//	public final void setXml(String xml) {
//		this.xml = xml;
//	}
//
//	/**
//	 * @return the company
//	 */
//	public final String getCompany() {
//		return company;
//	}
//
//	/**
//	 * @param company the company to set
//	 */
//	public final void setCompany(String company) {
//		this.company = company;
//	}
//
//	/**
//	 * @return the idprocess
//	 */
//	public final int getIdprocess() {
//		return idprocess;
//	}
//
//	/**
//	 * @param idprocess the idprocess to set
//	 */
//	public final void setIdprocess(int idprocess) {
//		this.idprocess = idprocess;
//	}
//
//	/**
//	 * @return the invoicebase64
//	 */
//	public final String getInvoicebase64() {
//		return invoicebase64;
//	}
//
//	/**
//	 * @param invoicebase64 the invoicebase64 to set
//	 */
//	public final void setInvoicebase64(String invoicebase64) {
//		this.invoicebase64 = invoicebase64;
//	}
//
//	/**
//	 * @return the cycle
//	 */
//	public final int getCycle() {
//		return cycle;
//	}
//
//	/**
//	 * @param cycle the cycle to set
//	 */
//	public final void setCycle(int cycle) {
//		this.cycle = cycle;
//	}
//
//	/**
//	 * @return the date
//	 */
//	public final Date getDate() {
//		return new Date(this.date.getTime());
//	}
//
//	/**
//	 * @param date the date to set
//	 */
//	public final void setDate(Date date) {
//		this.date = new Date(date.getTime());
//	}
//
//	/**
//	 * @return the jsonstr
//	 */
//	public final String getJsonstr() {
//		return jsonstr;
//	}
//
//	/**
//	 * @param jsonstr the jsonstr to set
//	 */
//	public final void setJsonstr(String jsonstr) {
//		this.jsonstr = jsonstr;
//	}
//
//	/**
//	 * @return the custcode
//	 */
//	public final String getCustcode() {
//		return custcode;
//	}
//
//	/**
//	 * @param custcode the custcode to set
//	 */
//	public final void setCustcode(String custcode) {
//		this.custcode = custcode;
//	}
//
//	/**
//	 * @return the custid
//	 */
//	public final String getCustid() {
//		return custid;
//	}
//
//	/**
//	 * @param custid the custid to set
//	 */
//	public final void setCustid(String custid) {
//		this.custid = custid;
//	}
//
//	/**
//	 * @return the custtype
//	 */
//	public final String getCusttype() {
//		return custtype;
//	}
//
//	/**
//	 * @param custtype the custtype to set
//	 */
//	public final void setCusttype(String custtype) {
//		this.custtype = custtype;
//	}
//
//	/**
//	 * @return the emailaddr
//	 */
//	public final String getEmailaddr() {
//		return emailaddr;
//	}
//
//	/**
//	 * @param emailaddr the emailaddr to set
//	 */
//	public final void setEmailaddr(String emailaddr) {
//		this.emailaddr = emailaddr;
//	}
//
//	/**
//	 * @return the exchangerate
//	 */
//	public final String getExchangerate() {
//		return exchangerate;
//	}
//
//	/**
//	 * @param exchangerate the exchangerate to set
//	 */
//	public final void setExchangerate(String exchangerate) {
//		this.exchangerate = exchangerate;
//	}
//
//	/**
//	 * @return the smsaddr
//	 */
//	public final String getSmsaddr() {
//		return smsaddr;
//	}
//
//	/**
//	 * @param smsaddr the smsaddr to set
//	 */
//	public final void setSmsaddr(String smsaddr) {
//		this.smsaddr = smsaddr;
//	}
//
//	/**
//	 * @return the billingcycleid
//	 */
//	public final String getBillingcycleid() {
//		return billingcycleid;
//	}
//
//	/**
//	 * @param billingcycleid the billingcycleid to set
//	 */
//	public final void setBillingcycleid(String billingcycleid) {
//		this.billingcycleid = billingcycleid;
//	}
//
//	/**
//	 * @return the billingtype
//	 */
//	public final String getBillingtype() {
//		return billingtype;
//	}
//
//	/**
//	 * @param billingtype the billingtype to set
//	 */
//	public final void setBillingtype(String billingtype) {
//		this.billingtype = billingtype;
//	}
	
}
