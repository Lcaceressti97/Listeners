package com.tigo.xsd.ebsreceipt;

import java.util.ArrayList;
import java.util.List;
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
 *         &lt;element name="UserInformation" type="{http://www.tigo.com/xsd/EBSReceipt}User"/&gt;
 *         &lt;element name="Receipt" type="{http://www.tigo.com/xsd/EBSReceipt}Receipt"/&gt;
 *         &lt;element name="Distribution" type="{http://www.tigo.com/xsd/EBSReceipt}Distribution" maxOccurs="unbounded" minOccurs="0"/&gt;
 *         &lt;element name="Apply" type="{http://www.tigo.com/xsd/EBSReceipt}Apply" maxOccurs="unbounded" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "userInformation", "receipt", "distribution", "apply" })
@XmlRootElement(name = "CreateReceiptRequest")
public class CreateReceiptRequest {

	@XmlElement(name = "UserInformation", required = true)
	protected User userInformation;
	@XmlElement(name = "Receipt", required = true)
	protected Receipt receipt;
	@XmlElement(name = "Distribution")
	protected List<Distribution> distribution;
	@XmlElement(name = "Apply")
	protected List<Apply> apply;

	/**
	 * Gets the value of the userInformation property.
	 * 
	 * @return possible object is {@link User }
	 * 
	 */
	public User getUserInformation() {
		return userInformation;
	}

	/**
	 * Sets the value of the userInformation property.
	 * 
	 * @param value allowed object is {@link User }
	 * 
	 */
	public void setUserInformation(User value) {
		this.userInformation = value;
	}

	/**
	 * Gets the value of the receipt property.
	 * 
	 * @return possible object is {@link Receipt }
	 * 
	 */
	public Receipt getReceipt() {
		return receipt;
	}

	/**
	 * Sets the value of the receipt property.
	 * 
	 * @param value allowed object is {@link Receipt }
	 * 
	 */
	public void setReceipt(Receipt value) {
		this.receipt = value;
	}

	/**
	 * Gets the value of the distribution property.
	 * 
	 * <p>
	 * This accessor method returns a reference to the live list, not a snapshot.
	 * Therefore any modification you make to the returned list will be present
	 * inside the JAXB object. This is why there is not a <CODE>set</CODE> method
	 * for the distribution property.
	 * 
	 * <p>
	 * For example, to add a new item, do as follows:
	 * 
	 * <pre>
	 * getDistribution().add(newItem);
	 * </pre>
	 * 
	 * 
	 * <p>
	 * Objects of the following type(s) are allowed in the list {@link Distribution
	 * }
	 * 
	 * 
	 */
	public List<Distribution> getDistribution() {
		if (distribution == null) {
			distribution = new ArrayList<Distribution>();
		}
		return this.distribution;
	}

	/**
	 * Gets the value of the apply property.
	 * 
	 * <p>
	 * This accessor method returns a reference to the live list, not a snapshot.
	 * Therefore any modification you make to the returned list will be present
	 * inside the JAXB object. This is why there is not a <CODE>set</CODE> method
	 * for the apply property.
	 * 
	 * <p>
	 * For example, to add a new item, do as follows:
	 * 
	 * <pre>
	 * getApply().add(newItem);
	 * </pre>
	 * 
	 * 
	 * <p>
	 * Objects of the following type(s) are allowed in the list {@link Apply }
	 * 
	 * 
	 */
	public List<Apply> getApply() {
		if (apply == null) {
			apply = new ArrayList<Apply>();
		}
		return this.apply;
	}

}
