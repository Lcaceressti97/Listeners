package com.tigo.xsd.ebsreceipt;

import java.math.BigDecimal;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>
 * Java class for RefundAttributes complex type.
 * 
 * <p>
 * The following schema fragment specifies the expected content contained within
 * this class.
 * 
 * <pre>
 * &lt;complexType name="RefundAttributes"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="RefPayMethod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PartyBankAccount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PaymentPriority" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="PayGroup" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PaymentTerm" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="PayAlone" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="DeliveryChannel" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RemitMess1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RemitMess2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="RemitMess3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RefundAttributes", propOrder = { "refPayMethod", "partyBankAccount", "paymentPriority", "payGroup",
		"paymentTerm", "payAlone", "deliveryChannel", "remitMess1", "remitMess2", "remitMess3" })
public class RefundAttributes {

	@XmlElement(name = "RefPayMethod")
	protected String refPayMethod;
	@XmlElement(name = "PartyBankAccount")
	protected String partyBankAccount;
	@XmlElement(name = "PaymentPriority")
	protected BigDecimal paymentPriority;
	@XmlElement(name = "PayGroup")
	protected String payGroup;
	@XmlElement(name = "PaymentTerm")
	protected String paymentTerm;
	@XmlElement(name = "PayAlone")
	protected String payAlone;
	@XmlElement(name = "DeliveryChannel")
	protected String deliveryChannel;
	@XmlElement(name = "RemitMess1")
	protected String remitMess1;
	@XmlElement(name = "RemitMess2")
	protected String remitMess2;
	@XmlElement(name = "RemitMess3")
	protected String remitMess3;

	/**
	 * Gets the value of the refPayMethod property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getRefPayMethod() {
		return refPayMethod;
	}

	/**
	 * Sets the value of the refPayMethod property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setRefPayMethod(String value) {
		this.refPayMethod = value;
	}

	/**
	 * Gets the value of the partyBankAccount property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getPartyBankAccount() {
		return partyBankAccount;
	}

	/**
	 * Sets the value of the partyBankAccount property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setPartyBankAccount(String value) {
		this.partyBankAccount = value;
	}

	/**
	 * Gets the value of the paymentPriority property.
	 * 
	 * @return possible object is {@link BigDecimal }
	 * 
	 */
	public BigDecimal getPaymentPriority() {
		return paymentPriority;
	}

	/**
	 * Sets the value of the paymentPriority property.
	 * 
	 * @param value allowed object is {@link BigDecimal }
	 * 
	 */
	public void setPaymentPriority(BigDecimal value) {
		this.paymentPriority = value;
	}

	/**
	 * Gets the value of the payGroup property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getPayGroup() {
		return payGroup;
	}

	/**
	 * Sets the value of the payGroup property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setPayGroup(String value) {
		this.payGroup = value;
	}

	/**
	 * Gets the value of the paymentTerm property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getPaymentTerm() {
		return paymentTerm;
	}

	/**
	 * Sets the value of the paymentTerm property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setPaymentTerm(String value) {
		this.paymentTerm = value;
	}

	/**
	 * Gets the value of the payAlone property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getPayAlone() {
		return payAlone;
	}

	/**
	 * Sets the value of the payAlone property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setPayAlone(String value) {
		this.payAlone = value;
	}

	/**
	 * Gets the value of the deliveryChannel property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getDeliveryChannel() {
		return deliveryChannel;
	}

	/**
	 * Sets the value of the deliveryChannel property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setDeliveryChannel(String value) {
		this.deliveryChannel = value;
	}

	/**
	 * Gets the value of the remitMess1 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getRemitMess1() {
		return remitMess1;
	}

	/**
	 * Sets the value of the remitMess1 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setRemitMess1(String value) {
		this.remitMess1 = value;
	}

	/**
	 * Gets the value of the remitMess2 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getRemitMess2() {
		return remitMess2;
	}

	/**
	 * Sets the value of the remitMess2 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setRemitMess2(String value) {
		this.remitMess2 = value;
	}

	/**
	 * Gets the value of the remitMess3 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getRemitMess3() {
		return remitMess3;
	}

	/**
	 * Sets the value of the remitMess3 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setRemitMess3(String value) {
		this.remitMess3 = value;
	}

}
