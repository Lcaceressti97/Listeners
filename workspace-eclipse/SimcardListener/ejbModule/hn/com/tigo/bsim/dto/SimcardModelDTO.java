package hn.com.tigo.bsim.dto;

import java.util.Date;

public class SimcardModelDTO extends DTO {

	private long id;

	private String simModel;

	private String modelDescription;

	private Long status;

	private Date createdDate;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getSimModel() {
		return simModel;
	}

	public void setSimModel(String simModel) {
		this.simModel = simModel;
	}

	public String getModelDescription() {
		return modelDescription;
	}

	public void setModelDescription(String modelDescription) {
		this.modelDescription = modelDescription;
	}

	public Long getStatus() {
		return status;
	}

	public void setStatus(Long status) {
		this.status = status;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

}
