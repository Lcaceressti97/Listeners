package hn.com.tigo.printInvoice.dto;

import java.util.Date;

/**
 * ListenerDistFileModel.
 *
 * @author Leonardo Vijil <mailto:lvijil@hngsystems.com />
 * @version 1.0.0
 * @see
 * @since 11-20-2019 10:16:06 AM 2019
 */
public class ListenerDistFileDTO extends DTO{

	/** Attribute that determine id. */
	private long id;
	
	/** Attribute that determine idProcessFile. */
	private long idProcessFile;
	
	/** Attribute that determine idDist. */
	private long idDist;
	
	/** Attribute that determine dateInit. */
	private Date dateInit;
	
	/** Attribute that determine dateEnd. */
	private Date dateEnd;
	
	/** Attribute that determine fileName. */
	private String fileName;

	/** Attribute that determine status. */
	private long status;
	
	/** Attribute that determine error. */
	private String error;

	/** Attribute that determine createdDate. */
	private Date createdDate;
	
	/** Attribute that determine processDate. */
	private Date processDate;
	
	/** Attribute that determine xml. */
	private String xml;
	
	private String subTotal;
	
	private String total;
	
	private String custCode;
	
	private String invoiceId;
	
	private String primaryIdentity;
	private String notifyJson;
	private long notifyStatus;
	private long unified;
	private String noFactura;
	private String cai;
	private String deadLine;
	private String deiNumberStart;
	private String deiNumberEnd;
	private String acctCode;
	private String uuid;
	private String routeId;
	private String billingCycleId;
	private int pagNum;
	private String depto;
	private String muni;
	private String address;
	private String accountInfo5;

	/**
	 * Instantiates a new Listener Process File model.
	 */
	public ListenerDistFileDTO() {
	}

	/**
	 * @return the id
	 */
	public final long getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public final void setId(long id) {
		this.id = id;
	}

	/**
	 * @return the idProcessFile
	 */
	public final long getIdProcessFile() {
		return idProcessFile;
	}

	/**
	 * @param idProcessFile the idProcessFile to set
	 */
	public final void setIdProcessFile(long idProcessFile) {
		this.idProcessFile = idProcessFile;
	}

	/**
	 * @return the idDist
	 */
	public final long getIdDist() {
		return idDist;
	}

	/**
	 * @param idDist the idDist to set
	 */
	public final void setIdDist(long idDist) {
		this.idDist = idDist;
	}

	/**
	 * @return the dateInit
	 */
	public final Date getDateInit() {
		return dateInit;
	}

	/**
	 * @param dateInit the dateInit to set
	 */
	public final void setDateInit(Date dateInit) {
		this.dateInit = dateInit;
	}

	/**
	 * @return the dateEnd
	 */
	public final Date getDateEnd() {
		return dateEnd;
	}

	/**
	 * @param dateEnd the dateEnd to set
	 */
	public final void setDateEnd(Date dateEnd) {
		this.dateEnd = dateEnd;
	}


	/**
	 * @return the fileName
	 */
	public final String getFileName() {
		return fileName;
	}

	/**
	 * @param fileName the fileName to set
	 */
	public final void setFileName(String fileName) {
		this.fileName = fileName;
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
	 * @return the error
	 */
	public final String getError() {
		return error;
	}

	/**
	 * @param error the error to set
	 */
	public final void setError(String error) {
		this.error = error;
	}

	/**
	 * @return the createdDate
	 */
	public final Date getCreatedDate() {
		return createdDate;
	}

	/**
	 * @param createdDate the createdDate to set
	 */
	public final void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	/**
	 * @return the processDate
	 */
	public final Date getProcessDate() {
		return processDate;
	}

	/**
	 * @param processDate the processDate to set
	 */
	public final void setProcessDate(Date processDate) {
		this.processDate = processDate;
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
	 * @return the subTotal
	 */
	public final String getSubTotal() {
		return subTotal;
	}

	/**
	 * @param subTotal the subTotal to set
	 */
	public final void setSubTotal(String subTotal) {
		this.subTotal = subTotal;
	}

	/**
	 * @return the total
	 */
	public final String getTotal() {
		return total;
	}

	/**
	 * @param total the total to set
	 */
	public final void setTotal(String total) {
		this.total = total;
	}

	/**
	 * @return the custCode
	 */
	public final String getCustCode() {
		return custCode;
	}

	/**
	 * @param custCode the custCode to set
	 */
	public final void setCustCode(String custCode) {
		this.custCode = custCode;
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
	 * @return the primaryIdentity
	 */
	public final String getPrimaryIdentity() {
		return primaryIdentity;
	}
	
	

	/**
	 * @param primaryIdentity the primaryIdentity to set
	 */
	public final void setPrimaryIdentity(String primaryIdentity) {
		this.primaryIdentity = primaryIdentity;
	}

	/**
	 * @return the notifyJson
	 */
	public final String getNotifyJson() {
		return notifyJson;
	}

	/**
	 * @param notifyJson the notifyJson to set
	 */
	public final void setNotifyJson(String notifyJson) {
		this.notifyJson = notifyJson;
	}

	/**
	 * @return the notifyStatus
	 */
	public final long getNotifyStatus() {
		return notifyStatus;
	}

	/**
	 * @param notifyStatus the notifyStatus to set
	 */
	public final void setNotifyStatus(long notifyStatus) {
		this.notifyStatus = notifyStatus;
	}

	/**
	 * @return the unified
	 */
	public final long getUnified() {
		return unified;
	}

	/**
	 * @param unified the unified to set
	 */
	public final void setUnified(long unified) {
		this.unified = unified;
	}

	public String getNoFactura() {
		return noFactura;
	}

	public void setNoFactura(String noFactura) {
		this.noFactura = noFactura;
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
	 * @return the deiNumberStart
	 */
	public final String getDeiNumberStart() {
		return deiNumberStart;
	}

	/**
	 * @param deiNumberStart the deiNumberStart to set
	 */
	public final void setDeiNumberStart(String deiNumberStart) {
		this.deiNumberStart = deiNumberStart;
	}

	/**
	 * @return the deiNumberEnd
	 */
	public final String getDeiNumberEnd() {
		return deiNumberEnd;
	}

	/**
	 * @param deiNumberEnd the deiNumberEnd to set
	 */
	public final void setDeiNumberEnd(String deiNumberEnd) {
		this.deiNumberEnd = deiNumberEnd;
	}

	public String getAcctCode() {
		return acctCode;
	}

	public void setAcctCode(String acctCode) {
		this.acctCode = acctCode;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public final String getRouteId() {
		return routeId;
	}

	public final void setRouteId(String routeId) {
		this.routeId = routeId;
	}

	public final String getBillingCycleId() {
		return billingCycleId;
	}

	public final void setBillingCycleId(String billingCycleId) {
		this.billingCycleId = billingCycleId;
	}

	public int getPagNum() {
		return pagNum;
	}

	public void setPagNum(int pagNum) {
		this.pagNum = pagNum;
	}

	public String getDepto() {
		return depto;
	}

	public void setDepto(String depto) {
		this.depto = depto;
	}

	public String getMuni() {
		return muni;
	}

	public void setMuni(String muni) {
		this.muni = muni;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getAccountInfo5() {
		return accountInfo5;
	}

	public void setAccountInfo5(String accountInfo5) {
		this.accountInfo5 = accountInfo5;
	}
	
}
