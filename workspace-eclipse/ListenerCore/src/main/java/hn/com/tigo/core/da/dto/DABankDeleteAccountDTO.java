package hn.com.tigo.core.da.dto;

import java.util.Date;

import hn.com.tigo.core.bank.dto.DTO;

public class DABankDeleteAccountDTO extends DTO {

	private String id;
	private long status;
	private Date created;
	private String json;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public long getStatus() {
		return status;
	}

	public void setStatus(long status) {
		this.status = status;
	}

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public String getJson() {
		return json;
	}

	public void setJson(String json) {
		this.json = json;
	}

}
