package com.stefanini.tigo.money.entities;

import java.io.Serializable;

import javax.persistence.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


/**
 * The persistent class for the TAG_TRIGGER_CONFIGURATION database table.
 * 
 */
@Entity
@Table(name="TAG_TRIGGER_CONFIGURATION")
@NamedQuery(name="TagTriggerConfiguration.findAll", query="SELECT t FROM TagTriggerConfiguration t ORDER BY t.configurationId")
/*@NamedQueries({
	@NamedQuery(name="TagTriggerConfiguration.findAll", query="SELECT t FROM TagTriggerConfiguration t"),
	@NamedQuery(name="TagTriggerConfiguration.findlist", query="SELECT t FROM TagTriggerConfiguration t WHERE t.configurationName= :configurationName") })*/
public class TagTriggerConfiguration implements Serializable {
	private static final long serialVersionUID = 1L;

	private BigDecimal active;

	private BigDecimal amount;
	
	@Id
	@Column(name="CONFIGURATION_ID")	
	@SequenceGenerator(name = "TT_CONFIGURATIONID_GENERATOR", sequenceName = "SEQ_TTCONFIGURATION", allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TT_CONFIGURATIONID_GENERATOR")
	private BigDecimal configurationId;

	@Column(name="CONFIGURATION_NAME")
	private String configurationName;

	@Column(name="CONFIGURATION_TYPE")
	private String configurationType;

	@Column(name="ERROR_MESSAGE")
	private String errorMessage;

	@Column(name="EXPIRATION_DAYS")
	private BigDecimal expirationDays;

	@Column(name="FINAL_MESSAGE")
	private String finalMessage;

	@Column(name="MSISDN_PDV")
	private BigDecimal msisdnPdv;

	@Column(name="MSISDN_SENDER")
	private BigDecimal msisdnSender;

	private String pin;

	@Column(name="PREVIOUS_MESSAGE")
	private String previousMessage;

	@Column(name="PRODUCT_ID")
	private BigDecimal productId;
	

	public BigDecimal getActive() {
		return this.active;
	}

	public void setActive(BigDecimal active) {
		this.active = active;
	}

	public BigDecimal getAmount() {
		return this.amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	public BigDecimal getConfigurationId() {
		return this.configurationId;
	}

	public void setConfigurationId(BigDecimal configurationId) {
		this.configurationId = configurationId;
	}

	public String getConfigurationName() {
		return this.configurationName;
	}

	public void setConfigurationName(String configurationName) {
		this.configurationName = configurationName;
	}

	public String getConfigurationType() {
		return this.configurationType;
	}

	public void setConfigurationType(String configurationType) {
		this.configurationType = configurationType;
	}

	public String getErrorMessage() {
		return this.errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public BigDecimal getExpirationDays() {
		return this.expirationDays;
	}

	public void setExpirationDays(BigDecimal expirationDays) {
		this.expirationDays = expirationDays;
	}

	public String getFinalMessage() {
		return this.finalMessage;
	}

	public void setFinalMessage(String finalMessage) {
		this.finalMessage = finalMessage;
	}

	public BigDecimal getMsisdnPdv() {
		return this.msisdnPdv;
	}

	public void setMsisdnPdv(BigDecimal msisdnPdv) {
		this.msisdnPdv = msisdnPdv;
	}

	public BigDecimal getMsisdnSender() {
		return this.msisdnSender;
	}

	public void setMsisdnSender(BigDecimal msisdnSender) {
		this.msisdnSender = msisdnSender;
	}

	public String getPin() {
		return this.pin;
	}

	public void setPin(String pin) {
		this.pin = pin;
	}

	public String getPreviousMessage() {
		return this.previousMessage;
	}

	public void setPreviousMessage(String previousMessage) {
		this.previousMessage = previousMessage;
	}

	public BigDecimal getProductId() {
		return this.productId;
	}

	public void setProductId(BigDecimal productId) {
		this.productId = productId;
	}
	
	

	@Override
	public String toString() {
		return "TagTriggerConfiguration [active=" + active + ", amount="
				+ amount + ", configurationId=" + configurationId
				+ ", configurationName=" + configurationName
				+ ", configurationType=" + configurationType
				+ ", errorMessage=" + errorMessage + ", expirationDays="
				+ expirationDays + ", finalMessage=" + finalMessage
				+ ", msisdnPdv=" + msisdnPdv + ", msisdnSender=" + msisdnSender
				+ ", pin=" + pin + ", previousMessage=" + previousMessage
				+ ", productId=" + productId + "]";
	}

}