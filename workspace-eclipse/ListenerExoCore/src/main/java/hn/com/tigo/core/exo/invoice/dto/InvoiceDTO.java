package hn.com.tigo.core.exo.invoice.dto;

import java.util.*;


public class InvoiceDTO extends DTO {
	private String uuid; // Tipo DB: VARCHAR2
	private String invoicebase64; // Tipo DB: CLOB
	private String idvoucher; // Tipo DB: VARCHAR2
	private String idreference; // Tipo DB: VARCHAR2
	private String idtransaction; // Tipo DB: VARCHAR2
	private String rtnCompany; // Tipo DB: VARCHAR2
	private String businessnameCompany; // Tipo DB: VARCHAR2
	private String emailCompany; // Tipo DB: VARCHAR2
	private String phonesCompany; // Tipo DB: VARCHAR2
	private String address; // Tipo DB: VARCHAR2
	private String numberdei; // Tipo DB: VARCHAR2
	private String cai; // Tipo DB: VARCHAR2
	private String deadLine; // Tipo DB: VARCHAR2
	private String documentTitle; // Tipo DB: VARCHAR2
	private String literal; // Tipo DB: VARCHAR2
	private String literalAmount; // Tipo DB: VARCHAR2
	private String company; // Tipo DB: VARCHAR2
	private long subscribersRows; // Tipo DB: NUMBER
	private long status; // Tipo DB: NUMBER
	private Date created; // Tipo DB: DATE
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
	 * @return the idvoucher
	 */
	public final String getIdvoucher() {
		return idvoucher;
	}
	/**
	 * @param idvoucher the idvoucher to set
	 */
	public final void setIdvoucher(String idvoucher) {
		this.idvoucher = idvoucher;
	}
	/**
	 * @return the idreference
	 */
	public final String getIdreference() {
		return idreference;
	}
	/**
	 * @param idreference the idreference to set
	 */
	public final void setIdreference(String idreference) {
		this.idreference = idreference;
	}
	/**
	 * @return the idtransaction
	 */
	public final String getIdtransaction() {
		return idtransaction;
	}
	/**
	 * @param idtransaction the idtransaction to set
	 */
	public final void setIdtransaction(String idtransaction) {
		this.idtransaction = idtransaction;
	}
	/**
	 * @return the rtnCompany
	 */
	public final String getRtnCompany() {
		return rtnCompany;
	}
	/**
	 * @param rtnCompany the rtnCompany to set
	 */
	public final void setRtnCompany(String rtnCompany) {
		this.rtnCompany = rtnCompany;
	}
	/**
	 * @return the businessnameCompany
	 */
	public final String getBusinessnameCompany() {
		return businessnameCompany;
	}
	/**
	 * @param businessnameCompany the businessnameCompany to set
	 */
	public final void setBusinessnameCompany(String businessnameCompany) {
		this.businessnameCompany = businessnameCompany;
	}
	/**
	 * @return the emailCompany
	 */
	public final String getEmailCompany() {
		return emailCompany;
	}
	/**
	 * @param emailCompany the emailCompany to set
	 */
	public final void setEmailCompany(String emailCompany) {
		this.emailCompany = emailCompany;
	}
	/**
	 * @return the phonesCompany
	 */
	public final String getPhonesCompany() {
		return phonesCompany;
	}
	/**
	 * @param phonesCompany the phonesCompany to set
	 */
	public final void setPhonesCompany(String phonesCompany) {
		this.phonesCompany = phonesCompany;
	}
	/**
	 * @return the address
	 */
	public final String getAddress() {
		return address;
	}
	/**
	 * @param address the address to set
	 */
	public final void setAddress(String address) {
		this.address = address;
	}
	/**
	 * @return the numberdei
	 */
	public final String getNumberdei() {
		return numberdei;
	}
	/**
	 * @param numberdei the numberdei to set
	 */
	public final void setNumberdei(String numberdei) {
		this.numberdei = numberdei;
	}
	/**
	 * @return the cai
	 */
	public final String getCai() {
		return cai;
	}
	/**
	 * @param cai the cai to set
	 */
	public final void setCai(String cai) {
		this.cai = cai;
	}
	/**
	 * @return the deadLine
	 */
	public final String getDeadLine() {
		return deadLine;
	}
	/**
	 * @param deadLine the deadLine to set
	 */
	public final void setDeadLine(String deadLine) {
		this.deadLine = deadLine;
	}
	/**
	 * @return the documentTitle
	 */
	public final String getDocumentTitle() {
		return documentTitle;
	}
	/**
	 * @param documentTitle the documentTitle to set
	 */
	public final void setDocumentTitle(String documentTitle) {
		this.documentTitle = documentTitle;
	}
	/**
	 * @return the literal
	 */
	public final String getLiteral() {
		return literal;
	}
	/**
	 * @param literal the literal to set
	 */
	public final void setLiteral(String literal) {
		this.literal = literal;
	}
	/**
	 * @return the literalAmount
	 */
	public final String getLiteralAmount() {
		return literalAmount;
	}
	/**
	 * @param literalAmount the literalAmount to set
	 */
	public final void setLiteralAmount(String literalAmount) {
		this.literalAmount = literalAmount;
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
	 * @return the subscribersRows
	 */
	public final long getSubscribersRows() {
		return subscribersRows;
	}
	/**
	 * @param subscribersRows the subscribersRows to set
	 */
	public final void setSubscribersRows(long subscribersRows) {
		this.subscribersRows = subscribersRows;
	}
	/**
	 * @return the status
	 */
	public final long getStatus() {
		return status;
	}
	/**
	 * @param status the status to set
	 */
	public final void setStatus(long status) {
		this.status = status;
	}
	/**
	 * @return the created
	 */
	public final Date getCreated() {
		return created;
	}
	/**
	 * @param created the created to set
	 */
	public final void setCreated(Date created) {
		this.created = created;
	}

}
