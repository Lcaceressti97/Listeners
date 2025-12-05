package hn.com.tigo.digital.supermarket.eventnotification.dto;

import java.util.Date;

public class UnannouncedEventDto {

	private Long trxid;

	private String clientId;

	private String emailList;

	private String phoneList;

	private String eventNumber;

	private Date eventDate;
	
	private Integer thread;
	
	private Integer retryNum;



	public Integer getThread() {
		return thread;
	}

	public void setThread(Integer thread) {
		this.thread = thread;
	}

	public Integer getRetryNum() {
		return retryNum;
	}

	public void setRetryNum(Integer retryNum) {
		this.retryNum = retryNum;
	}

	public Long getTrxid() {
		return trxid;
	}

	public void setTrxid(Long trxid) {
		this.trxid = trxid;
	}

	public String getClientId() {
		return clientId;
	}

	public void setClientId(String clientId) {
		this.clientId = clientId;
	}

	public String getEmailList() {
		return emailList;
	}

	public void setEmailList(String emailList) {
		this.emailList = emailList;
	}

	public String getPhoneList() {
		return phoneList;
	}

	public void setPhoneList(String phoneList) {
		this.phoneList = phoneList;
	}

	public String getEventNumber() {
		return eventNumber;
	}

	public void setEventNumber(String eventNumber) {
		this.eventNumber = eventNumber;
	}

	public Date getEventDate() {
		return eventDate;
	}

	public void setEventDate(Date eventDate) {
		this.eventDate = eventDate;
	}
}
