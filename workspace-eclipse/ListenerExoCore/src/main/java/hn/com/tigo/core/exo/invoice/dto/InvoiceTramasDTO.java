package hn.com.tigo.core.exo.invoice.dto;


public class InvoiceTramasDTO extends DTO {
	private String uuid; // Tipo DB: VARCHAR2
	private String uuidInvoice; // Tipo DB: VARCHAR2
	private String fileName; // Tipo DB: VARCHAR2
	private String jsonXml; // Tipo DB: CLOB
	private String xml; // Tipo DB: CLOB
	private String responsevoucherservices; // Tipo DB: CLOB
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
	 * @return the uuidInvoice
	 */
	public final String getUuidInvoice() {
		return uuidInvoice;
	}
	/**
	 * @param uuidInvoice the uuidInvoice to set
	 */
	public final void setUuidInvoice(String uuidInvoice) {
		this.uuidInvoice = uuidInvoice;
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
	 * @return the jsonXml
	 */
	public final String getJsonXml() {
		return jsonXml;
	}
	/**
	 * @param jsonXml the jsonXml to set
	 */
	public final void setJsonXml(String jsonXml) {
		this.jsonXml = jsonXml;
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
	 * @return the responsevoucherservices
	 */
	public final String getResponsevoucherservices() {
		return responsevoucherservices;
	}
	/**
	 * @param responsevoucherservices the responsevoucherservices to set
	 */
	public final void setResponsevoucherservices(String responsevoucherservices) {
		this.responsevoucherservices = responsevoucherservices;
	}

}
