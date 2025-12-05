package hn.com.tigo.ebs.dto;

import java.util.Date;

/**
 * Class EbsProvisioningDTO.
 * 
 * @author Laurent G. Caceres
 * @since 13/12/2024
 */
public class EbsProvisioningDTO extends DTO {

	/** Attribute that determine id. */
	private long id; // Tipo DB: NUMBER

	/** Attribute that determine fileId. */
	private long fileId; // Tipo DB: NUMBER

	/** Attribute that determine fileDate. */
	private Date fileDate; // Tipo DB: DATE

	/** Attribute that determine status. */
	private String status; // Tipo DB: CHAR

	/** Attribute that determine description. */
	private String description; // Tipo DB: VARCHAR2

	/** Attribute that determine provisioningDate. */
	private Date provisioningDate; // Tipo DB: Date

	/** Attribute that determine quantityLines. */
	private int quantityLines; // Tipo DB: NUMBER

	/** Attribute that determine detail. */
	private String detail; // Tipo DB: VARCHAR2

	/** Attribute that determine result. */
	private String result; // Tipo DB: VARCHAR2

	/** Attribute that determine creationDate. */
	private Date creationDate; // Tipo DB: DATE

	/** Attribute that determine retryNumber. */
	private int retryNumber; // Tipo DB: NUMBER

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public long getFileId() {
		return fileId;
	}

	public void setFileId(long fileId) {
		this.fileId = fileId;
	}

	public Date getFileDate() {
		return fileDate;
	}

	public void setFileDate(Date fileDate) {
		this.fileDate = fileDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Date getProvisioningDate() {
		return provisioningDate;
	}

	public void setProvisioningDate(Date provisioningDate) {
		this.provisioningDate = provisioningDate;
	}

	public int getQuantityLines() {
		return quantityLines;
	}

	public void setQuantityLines(int quantityLines) {
		this.quantityLines = quantityLines;
	}

	public String getDetail() {
		return detail;
	}

	public void setDetail(String detail) {
		this.detail = detail;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public Date getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(Date creationDate) {
		this.creationDate = creationDate;
	}

	public int getRetryNumber() {
		return retryNumber;
	}

	public void setRetryNumber(int retryNumber) {
		this.retryNumber = retryNumber;
	}

}
