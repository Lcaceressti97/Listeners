package hn.com.tigo.core.da.dto;

import java.util.Date;

import hn.com.tigo.core.bank.dto.DTO;

public class DAGroupPaymentDTO extends DTO {

	private String id;
	private Date created;
	private String acctFather;
	private String acctSons;
	private long status;
	private String amountFather;
	private String amountSons;
	private String taxAmountFather;
	private String taxAmountSons;
	private long groupPayment;
	private String noCard;
	private String IdBankProcess;
	private String subscriberId;
	private String invoiceId;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}

	public String getAcctFather() {
		return acctFather;
	}

	public void setAcctFather(String acctFather) {
		this.acctFather = acctFather;
	}

	public String getAcctSons() {
		return acctSons;
	}

	public void setAcctSons(String acctSons) {
		this.acctSons = acctSons;
	}

	public long getStatus() {
		return status;
	}

	public void setStatus(long status) {
		this.status = status;
	}

	public String getAmountFather() {
		return amountFather;
	}

	public void setAmountFather(String amountFather) {
		this.amountFather = amountFather;
	}

	public String getAmountSons() {
		return amountSons;
	}

	public void setAmountSons(String amountSons) {
		this.amountSons = amountSons;
	}

	public String getTaxAmountFather() {
		return taxAmountFather;
	}

	public void setTaxAmountFather(String taxAmountFather) {
		this.taxAmountFather = taxAmountFather;
	}

	public String getTaxAmountSons() {
		return taxAmountSons;
	}

	public void setTaxAmountSons(String taxAmountSons) {
		this.taxAmountSons = taxAmountSons;
	}

	public long getGroupPayment() {
		return groupPayment;
	}

	public void setGroupPayment(long groupPayment) {
		this.groupPayment = groupPayment;
	}

	public String getNoCard() {
		return noCard;
	}

	public void setNoCard(String noCard) {
		this.noCard = noCard;
	}

	public String getIdBankProcess() {
		return IdBankProcess;
	}

	public void setIdBankProcess(String idBankProcess) {
		IdBankProcess = idBankProcess;
	}

	public String getSubscriberId() {
		return subscriberId;
	}

	public void setSubscriberId(String subscriberId) {
		this.subscriberId = subscriberId;
	}

	public String getInvoiceId() {
		return invoiceId;
	}

	public void setInvoiceId(String invoiceId) {
		this.invoiceId = invoiceId;
	}

}
