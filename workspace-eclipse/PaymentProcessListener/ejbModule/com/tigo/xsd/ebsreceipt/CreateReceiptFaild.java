package com.tigo.xsd.ebsreceipt;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>
 * Java class for anonymous complex type.
 * 
 * <p>
 * The following schema fragment specifies the expected content contained within
 * this class.
 * 
 * <pre>
 * &lt;complexType&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="Response" type="{http://www.tigo.com/xsd/EBSReceipt}InformationResponse"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "response" })
@XmlRootElement(name = "CreateReceiptFaild")
public class CreateReceiptFaild {

	@XmlElement(name = "Response", required = true)
	protected InformationResponse response;

	/**
	 * Gets the value of the response property.
	 * 
	 * @return possible object is {@link InformationResponse }
	 * 
	 */
	public InformationResponse getResponse() {
		return response;
	}

	/**
	 * Sets the value of the response property.
	 * 
	 * @param value allowed object is {@link InformationResponse }
	 * 
	 */
	public void setResponse(InformationResponse value) {
		this.response = value;
	}

}
