package hn.com.tigo.autoconsumo.dto;

import java.util.Date;

public class AutoConsumoTempDTO extends DTO{
	private Date createdDate;
	private String dateString;
	private String cycle;
	private String status;
	private	String monto;
	private String producId;
	private String chargeCodeType;
	private String subscriber;
	private String message;
	private String addons;
	public Date getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}
	public String getCycle() {
		return cycle;
	}
	public void setCycle(String cycle) {
		this.cycle = cycle;
	}
	public String getMonto() {
		return monto;
	}
	public void setMonto(String monto) {
		this.monto = monto;
	}
	public String getProducId() {
		return producId;
	}
	public void setProducId(String producId) {
		this.producId = producId;
	}
	public String getChargeCodeType() {
		return chargeCodeType;
	}
	public void setChargeCodeType(String chargeCodeType) {
		this.chargeCodeType = chargeCodeType;
	}
	public String getSubscriber() {
		return subscriber;
	}
	public void setSubscriber(String subscriber) {
		this.subscriber = subscriber;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getAddons() {
		return addons;
	}
	public void setAddons(String addons) {
		this.addons = addons;
	}
	public String getDateString() {
		return dateString;
	}
	public void setDateString(String dateString) {
		this.dateString = dateString;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
}
