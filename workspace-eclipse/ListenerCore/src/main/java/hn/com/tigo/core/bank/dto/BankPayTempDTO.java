package hn.com.tigo.core.bank.dto;

import java.util.*;

public class BankPayTempDTO extends DTO {
    private String id;
    private String idBankWrite;
	private String commentPay;
    private String paramId;
    private String documentNumber;
    private String subscriberId;
    private String paramAmount;
    private String trama;
    private String tramaConso;
	private String paymentId;
	private String errorBank;
    private Date created;
    private int status;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIdBankWrite() {
		return idBankWrite;
	}

	public void setIdBankWrite(String idBankWrite) {
		this.idBankWrite = idBankWrite;
	}

	public String getCommentPay() {
		return commentPay;
	}

	public String getErrorBank() {
		return errorBank;
	}

	public void setErrorBank(String errorBank) {
		this.errorBank = errorBank;
	}

	public void setCommentPay(String commentPay) {
		this.commentPay = commentPay;
	}

	public String getParamId() {
		return paramId;
	}

	public void setParamId(String paramId) {
		this.paramId = paramId;
	}

	public String getDocumentNumber() {
		return documentNumber;
	}

	public void setDocumentNumber(String documentNumber) {
		this.documentNumber = documentNumber;
	}

	public String getSubscriberId() {
		return subscriberId;
	}

	public void setSubscriberId(String subscriberId) {
		this.subscriberId = subscriberId;
	}

	public String getParamAmount() {
		return paramAmount;
	}

	public void setParamAmount(String paramAmount) {
		this.paramAmount = paramAmount;
	}

	public String getTrama() {
		return trama;
	}

	public void setTrama(String trama) {
		this.trama = trama;
	}

	public String getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}
	
    public Date getCreated() {
        return created;
    }

    public void setCreated(Date created) {
        this.created = created;
    }
    
    public String getTramaConso() {
		return tramaConso;
	}

	public void setTramaConso(String tramaConso) {
		this.tramaConso = tramaConso;
	}

	public final int getStatus() {
		return status;
	}

	public final void setStatus(int status) {
		this.status = status;
	}
	
}
