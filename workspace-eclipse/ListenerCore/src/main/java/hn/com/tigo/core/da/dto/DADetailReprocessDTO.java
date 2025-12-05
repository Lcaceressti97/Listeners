package hn.com.tigo.core.da.dto;

import java.util.Date;

import hn.com.tigo.core.bank.dto.DTO;

public class DADetailReprocessDTO extends DTO {

	private String uuid;
	private String idReprocess;
	private String client;
	private String account;
	private String subscriber;
	private String cycle;
	private Date created;

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getIdReprocess() {
		return idReprocess;
	}

	public void setIdReprocess(String idReprocess) {
		this.idReprocess = idReprocess;
	}

	public String getClient() {
		return client;
	}

	public void setClient(String client) {
		this.client = client;
	}

	public String getAccount() {
		return account;
	}

	public void setAccount(String account) {
		this.account = account;
	}

	public String getSubscriber() {
		return subscriber;
	}

	public void setSubscriber(String subscriber) {
		this.subscriber = subscriber;
	}

	public String getCycle() {
		return cycle;
	}

	public void setCycle(String cycle) {
		this.cycle = cycle;
	}

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

}
