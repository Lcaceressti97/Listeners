package com.tigo.xsd.ebsreceipt;

import java.math.BigDecimal;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

/**
 * <p>
 * Java class for Apply complex type.
 * 
 * <p>
 * The following schema fragment specifies the expected content contained within
 * this class.
 * 
 * <pre>
 * &lt;complexType name="Apply"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="applyDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="applyTo" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
 *         &lt;element name="invoiceNum" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="refInvoice" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="activity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="amountApplied" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
 *         &lt;element name="allocaRecAmount" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="RefundAttributes" type="{http://www.tigo.com/xsd/EBSReceipt}RefundAttributes" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Apply", propOrder = { "applyDate", "applyTo", "invoiceNum", "refInvoice", "activity", "amountApplied",
		"allocaRecAmount", "refundAttributes" })
public class Apply {

	@XmlSchemaType(name = "date")
	protected XMLGregorianCalendar applyDate;
	@XmlElement(required = true)
	protected BigDecimal applyTo;
	@XmlElement(required = true)
	protected String invoiceNum;
	protected String refInvoice;
	protected String activity;
	@XmlElement(required = true)
	protected BigDecimal amountApplied;
	protected BigDecimal allocaRecAmount;
	@XmlElement(name = "RefundAttributes")
	protected RefundAttributes refundAttributes;

	/**
	 * Gets the value of the applyDate property.
	 * 
	 * @return possible object is {@link XMLGregorianCalendar }
	 * 
	 */
	public XMLGregorianCalendar getApplyDate() {
		return applyDate;
	}

	/**
	 * Sets the value of the applyDate property.
	 * 
	 * @param value allowed object is {@link XMLGregorianCalendar }
	 * 
	 */
	public void setApplyDate(XMLGregorianCalendar value) {
		this.applyDate = value;
	}

	/**
	 * Gets the value of the applyTo property.
	 * 
	 * @return possible object is {@link BigDecimal }
	 * 
	 */
	public BigDecimal getApplyTo() {
		return applyTo;
	}

	/**
	 * Sets the value of the applyTo property.
	 * 
	 * @param value allowed object is {@link BigDecimal }
	 * 
	 */
	public void setApplyTo(BigDecimal value) {
		this.applyTo = value;
	}

	/**
	 * Gets the value of the invoiceNum property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getInvoiceNum() {
		return invoiceNum;
	}

	/**
	 * Sets the value of the invoiceNum property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setInvoiceNum(String value) {
		this.invoiceNum = value;
	}

	/**
	 * Gets the value of the refInvoice property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getRefInvoice() {
		return refInvoice;
	}

	/**
	 * Sets the value of the refInvoice property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setRefInvoice(String value) {
		this.refInvoice = value;
	}

	/**
	 * Gets the value of the activity property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getActivity() {
		return activity;
	}

	/**
	 * Sets the value of the activity property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setActivity(String value) {
		this.activity = value;
	}

	/**
	 * Gets the value of the amountApplied property.
	 * 
	 * @return possible object is {@link BigDecimal }
	 * 
	 */
	public BigDecimal getAmountApplied() {
		return amountApplied;
	}

	/**
	 * Sets the value of the amountApplied property.
	 * 
	 * @param value allowed object is {@link BigDecimal }
	 * 
	 */
	public void setAmountApplied(BigDecimal value) {
		this.amountApplied = value;
	}

	/**
	 * Gets the value of the allocaRecAmount property.
	 * 
	 * @return possible object is {@link BigDecimal }
	 * 
	 */
	public BigDecimal getAllocaRecAmount() {
		return allocaRecAmount;
	}

	/**
	 * Sets the value of the allocaRecAmount property.
	 * 
	 * @param value allowed object is {@link BigDecimal }
	 * 
	 */
	public void setAllocaRecAmount(BigDecimal value) {
		this.allocaRecAmount = value;
	}

	/**
	 * Gets the value of the refundAttributes property.
	 * 
	 * @return possible object is {@link RefundAttributes }
	 * 
	 */
	public RefundAttributes getRefundAttributes() {
		return refundAttributes;
	}

	/**
	 * Sets the value of the refundAttributes property.
	 * 
	 * @param value allowed object is {@link RefundAttributes }
	 * 
	 */
	public void setRefundAttributes(RefundAttributes value) {
		this.refundAttributes = value;
	}

}
