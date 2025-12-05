package hn.com.tigo.core.da.dto;

import java.util.Date;

import hn.com.tigo.core.bank.dto.DTO;

public class DACardInfoDTO extends DTO{

	private String id;
	private String name;
	private String noCard;
	private String typeCard;
	private String modalityCard;
	private long year;
	private long month;
	private String issuingBank;
	private String processorBank;
	private long groupPayment;
	private String cycle;
	private Date created;
	private long status;
	private String acctcode;
	private String subscriberId;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getNoCard() {
		return noCard;
	}

	public void setNoCard(String noCard) {
		this.noCard = noCard;
	}

	public String getTypeCard() {
		return typeCard;
	}

	public void setTypeCard(String typeCard) {
		this.typeCard = typeCard;
	}

	public String getModalityCard() {
		return modalityCard;
	}

	public void setModalityCard(String modalityCard) {
		this.modalityCard = modalityCard;
	}

	public long getYear() {
		return year;
	}

	public void setYear(long year) {
		this.year = year;
	}

	public long getMonth() {
		return month;
	}

	public void setMonth(long month) {
		this.month = month;
	}

	public String getIssuingBank() {
		return issuingBank;
	}

	public void setIssuingBank(String issuingBank) {
		this.issuingBank = issuingBank;
	}

	public String getProcessorBank() {
		return processorBank;
	}

	public void setProcessorBank(String processorBank) {
		this.processorBank = processorBank;
	}

	public long getGroupPayment() {
		return groupPayment;
	}

	public void setGroupPayment(long groupPayment) {
		this.groupPayment = groupPayment;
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

	public long getStatus() {
		return status;
	}

	public void setStatus(long status) {
		this.status = status;
	}

	public String getAcctcode() {
		return acctcode;
	}

	public void setAcctcode(String acctcode) {
		this.acctcode = acctcode;
	}

	public String getSubscriberId() {
		return subscriberId;
	}

	public void setSubscriberId(String subscriberId) {
		this.subscriberId = subscriberId;
	}

}
