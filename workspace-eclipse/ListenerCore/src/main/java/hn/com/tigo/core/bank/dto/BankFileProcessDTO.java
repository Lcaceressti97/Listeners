package hn.com.tigo.core.bank.dto;

import java.util.*;

public class BankFileProcessDTO extends DTO {
	private String id; // Tipo DB: VARCHAR2
	private long bankid; // Tipo DB: NUMBER
	private String billingCycleId; // Tipo DB: VARCHAR2
	private Date datetime; // Tipo DB: DATE
	private String sequence; // Tipo DB: VARCHAR2
	private Date created; // Tipo DB: DATE
	private String file_name; // Tipo DB: VARCHAR2
	private long rowsFile; // Tipo DB: NUMBER
	private String amount; // Tipo DB: NUMBER
	private long status; // Tipo DB: NUMBER
	private String fileNameConso;
	/**
	 * @return the id
	 */
	public final String getId() {
		return id;
	}
	/**
	 * @param id the id to set
	 */
	public final void setId(String id) {
		this.id = id;
	}
	/**
	 * @return the bankid
	 */
	public final long getBankid() {
		return bankid;
	}
	/**
	 * @param bankid the bankid to set
	 */
	public final void setBankid(long bankid) {
		this.bankid = bankid;
	}
	/**
	 * @return the billingCycleId
	 */
	public final String getBillingCycleId() {
		return billingCycleId;
	}
	/**
	 * @param billingCycleId the billingCycleId to set
	 */
	public final void setBillingCycleId(String billingCycleId) {
		this.billingCycleId = billingCycleId;
	}
	/**
	 * @return the datetime
	 */
	public final Date getDatetime() {
		return datetime;
	}
	/**
	 * @param datetime the datetime to set
	 */
	public final void setDatetime(Date datetime) {
		this.datetime = datetime;
	}
	/**
	 * @return the sequence
	 */
	public final String getSequence() {
		return sequence;
	}
	/**
	 * @param sequence the sequence to set
	 */
	public final void setSequence(String sequence) {
		this.sequence = sequence;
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
	/**
	 * @return the file_name
	 */
	public final String getFile_name() {
		return file_name;
	}
	/**
	 * @param file_name the file_name to set
	 */
	public final void setFile_name(String file_name) {
		this.file_name = file_name;
	}
	/**
	 * @return the rowsFile
	 */
	public final long getRowsFile() {
		return rowsFile;
	}
	/**
	 * @param rowsFile the rowsFile to set
	 */
	public final void setRowsFile(long rowsFile) {
		this.rowsFile = rowsFile;
	}
	/**
	 * @return the amount
	 */
	public final String getAmount() {
		return amount;
	}
	/**
	 * @param amount the amount to set
	 */
	public final void setAmount(String amount) {
		this.amount = amount;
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
	 * @return the fileNameConso
	 */
	public final String getFileNameConso() {
		return fileNameConso;
	}
	/**
	 * @param fileNameConso the fileNameConso to set
	 */
	public final void setFileNameConso(String fileNameConso) {
		this.fileNameConso = fileNameConso;
	}

}
