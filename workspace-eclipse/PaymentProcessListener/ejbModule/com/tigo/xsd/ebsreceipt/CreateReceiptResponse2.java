package com.tigo.xsd.ebsreceipt;

import java.math.BigDecimal;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>
 * Java class for CreateReceiptResponse complex type.
 * 
 * <p>
 * The following schema fragment specifies the expected content contained within
 * this class.
 * 
 * <pre>
 * &lt;complexType name="CreateReceiptResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="code" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="description" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="receiptNumber" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="receiptType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="orgName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CreateReceiptResponse", propOrder = { "code", "description", "receiptNumber", "receiptType",
		"orgName" })
public class CreateReceiptResponse2 {

	@XmlElement(required = true)
	protected String code;
	@XmlElement(required = true)
	protected String description;
	protected BigDecimal receiptNumber;
	protected String receiptType;
	protected String orgName;

	/**
	 * Gets the value of the code property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getCode() {
		return code;
	}

	/**
	 * Sets the value of the code property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setCode(String value) {
		this.code = value;
	}

	/**
	 * Gets the value of the description property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * Sets the value of the description property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setDescription(String value) {
		this.description = value;
	}

	/**
	 * Gets the value of the receiptNumber property.
	 * 
	 * @return possible object is {@link BigDecimal }
	 * 
	 */
	public BigDecimal getReceiptNumber() {
		return receiptNumber;
	}

	/**
	 * Sets the value of the receiptNumber property.
	 * 
	 * @param value allowed object is {@link BigDecimal }
	 * 
	 */
	public void setReceiptNumber(BigDecimal value) {
		this.receiptNumber = value;
	}

	/**
	 * Gets the value of the receiptType property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getReceiptType() {
		return receiptType;
	}

	/**
	 * Sets the value of the receiptType property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setReceiptType(String value) {
		this.receiptType = value;
	}

	/**
	 * Gets the value of the orgName property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getOrgName() {
		return orgName;
	}

	/**
	 * Sets the value of the orgName property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setOrgName(String value) {
		this.orgName = value;
	}

}
