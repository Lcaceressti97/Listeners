package hn.com.tigo.decommissioning.dto;

import java.util.Date;

public class ErrorTypeControlDTO extends DTO {

	private Long id;

	private Long typeError;

	private String description;

	private Date created;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getTypeError() {
		return typeError;
	}

	public void setTypeError(Long typeError) {
		this.typeError = typeError;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

}
