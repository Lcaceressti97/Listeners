package hn.com.tigo.core.bank.dto;

import java.util.Date;

public class LogBankServiceDTO extends DTO {
	private String id; // Tipo DB: VARCHAR2
	private Date created; // Tipo DB: DATE
	private String request; // Tipo DB: CLOB
	private String response; // Tipo DB: CLOB
	private long status; // Tipo DB: NUMBER

	public final String getId() {
		return id;
	}
	public final void setId(final String id) {
		this.id = id;
	}

	public final Date getCreated() {
		return created;
	}
	public final void setCreated(final Date created) {
		this.created = created;
	}

	public final String getRequest() {
		return request;
	}
	public final void setRequest(final String request) {
		this.request = request;
	}

	public final String getResponse() {
		return response;
	}
	public final void setResponse(final String response) {
		this.response = response;
	}

	public final long getStatus() {
		return status;
	}
	public final void setStatus(final long status) {
		this.status = status;
	}

}
