package hn.com.tigo.queue.dto;

import java.util.Date;

/**
 * This class is responsible for mapping the Generation Repor tInv obtained from
 * the database.
 *
 * @author Laurent G. Caceres
 * @version 1.0.0
 * @since 16/09/2024
 */
public class GenerationReportInvDTO extends DTO {

	private Long id;

	private String fileName;

	private String description;

	private String reportInv;

	private Long status;

	private Date created;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getReportInv() {
		return reportInv;
	}

	public void setReportInv(String reportInv) {
		this.reportInv = reportInv;
	}

	public Long getStatus() {
		return status;
	}

	public void setStatus(Long status) {
		this.status = status;
	}

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	
}
