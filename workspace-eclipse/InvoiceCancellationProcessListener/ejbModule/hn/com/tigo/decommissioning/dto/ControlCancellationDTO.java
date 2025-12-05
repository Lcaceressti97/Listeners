package hn.com.tigo.decommissioning.dto;

import java.util.Date;

public class ControlCancellationDTO extends DTO {

	private Long id;

	private Long idPrefecture;

	private Long typeCancellation;

	private String description;

	private String userCreate;

	private Date created;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getIdPrefecture() {
		return idPrefecture;
	}

	public void setIdPrefecture(Long idPrefecture) {
		this.idPrefecture = idPrefecture;
	}

	public Long getTypeCancellation() {
		return typeCancellation;
	}

	public void setTypeCancellation(Long typeCancellation) {
		this.typeCancellation = typeCancellation;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getUserCreate() {
		return userCreate;
	}

	public void setUserCreate(String userCreate) {
		this.userCreate = userCreate;
	}


	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

}
