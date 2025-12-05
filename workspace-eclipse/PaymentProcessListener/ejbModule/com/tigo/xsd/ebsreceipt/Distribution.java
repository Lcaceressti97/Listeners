package com.tigo.xsd.ebsreceipt;

import java.math.BigDecimal;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>
 * Java class for Distribution complex type.
 * 
 * <p>
 * The following schema fragment specifies the expected content contained within
 * this class.
 * 
 * <pre>
 * &lt;complexType name="Distribution"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="percentage" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="distAmount" type="{http://www.w3.org/2001/XMLSchema}decimal" minOccurs="0"/&gt;
 *         &lt;element name="glAccount" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="distComments" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="distAttributeCat" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="distAttribute1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="distAttribute2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="distAttribute3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="distAttribute4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="distAttribute5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="distAttribute6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="distAttribute7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="distAttribute8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="distAttribute9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="distAttribute10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="distAttribute11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="distAttribute12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="distAttribute13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="distAttribute14" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="distAttribute15" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Distribution", propOrder = { "percentage", "distAmount", "glAccount", "distComments",
		"distAttributeCat", "distAttribute1", "distAttribute2", "distAttribute3", "distAttribute4", "distAttribute5",
		"distAttribute6", "distAttribute7", "distAttribute8", "distAttribute9", "distAttribute10", "distAttribute11",
		"distAttribute12", "distAttribute13", "distAttribute14", "distAttribute15" })
public class Distribution {

	protected BigDecimal percentage;
	protected BigDecimal distAmount;
	@XmlElement(required = true)
	protected String glAccount;
	protected String distComments;
	protected String distAttributeCat;
	protected String distAttribute1;
	protected String distAttribute2;
	protected String distAttribute3;
	protected String distAttribute4;
	protected String distAttribute5;
	protected String distAttribute6;
	protected String distAttribute7;
	protected String distAttribute8;
	protected String distAttribute9;
	protected String distAttribute10;
	protected String distAttribute11;
	protected String distAttribute12;
	protected String distAttribute13;
	protected String distAttribute14;
	protected String distAttribute15;

	/**
	 * Gets the value of the percentage property.
	 * 
	 * @return possible object is {@link BigDecimal }
	 * 
	 */
	public BigDecimal getPercentage() {
		return percentage;
	}

	/**
	 * Sets the value of the percentage property.
	 * 
	 * @param value allowed object is {@link BigDecimal }
	 * 
	 */
	public void setPercentage(BigDecimal value) {
		this.percentage = value;
	}

	/**
	 * Gets the value of the distAmount property.
	 * 
	 * @return possible object is {@link BigDecimal }
	 * 
	 */
	public BigDecimal getDistAmount() {
		return distAmount;
	}

	/**
	 * Sets the value of the distAmount property.
	 * 
	 * @param value allowed object is {@link BigDecimal }
	 * 
	 */
	public void setDistAmount(BigDecimal value) {
		this.distAmount = value;
	}

	/**
	 * Gets the value of the glAccount property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getGlAccount() {
		return glAccount;
	}

	/**
	 * Sets the value of the glAccount property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setGlAccount(String value) {
		this.glAccount = value;
	}

	/**
	 * Gets the value of the distComments property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getDistComments() {
		return distComments;
	}

	/**
	 * Sets the value of the distComments property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setDistComments(String value) {
		this.distComments = value;
	}

	/**
	 * Gets the value of the distAttributeCat property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getDistAttributeCat() {
		return distAttributeCat;
	}

	/**
	 * Sets the value of the distAttributeCat property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setDistAttributeCat(String value) {
		this.distAttributeCat = value;
	}

	/**
	 * Gets the value of the distAttribute1 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getDistAttribute1() {
		return distAttribute1;
	}

	/**
	 * Sets the value of the distAttribute1 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setDistAttribute1(String value) {
		this.distAttribute1 = value;
	}

	/**
	 * Gets the value of the distAttribute2 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getDistAttribute2() {
		return distAttribute2;
	}

	/**
	 * Sets the value of the distAttribute2 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setDistAttribute2(String value) {
		this.distAttribute2 = value;
	}

	/**
	 * Gets the value of the distAttribute3 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getDistAttribute3() {
		return distAttribute3;
	}

	/**
	 * Sets the value of the distAttribute3 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setDistAttribute3(String value) {
		this.distAttribute3 = value;
	}

	/**
	 * Gets the value of the distAttribute4 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getDistAttribute4() {
		return distAttribute4;
	}

	/**
	 * Sets the value of the distAttribute4 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setDistAttribute4(String value) {
		this.distAttribute4 = value;
	}

	/**
	 * Gets the value of the distAttribute5 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getDistAttribute5() {
		return distAttribute5;
	}

	/**
	 * Sets the value of the distAttribute5 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setDistAttribute5(String value) {
		this.distAttribute5 = value;
	}

	/**
	 * Gets the value of the distAttribute6 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getDistAttribute6() {
		return distAttribute6;
	}

	/**
	 * Sets the value of the distAttribute6 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setDistAttribute6(String value) {
		this.distAttribute6 = value;
	}

	/**
	 * Gets the value of the distAttribute7 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getDistAttribute7() {
		return distAttribute7;
	}

	/**
	 * Sets the value of the distAttribute7 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setDistAttribute7(String value) {
		this.distAttribute7 = value;
	}

	/**
	 * Gets the value of the distAttribute8 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getDistAttribute8() {
		return distAttribute8;
	}

	/**
	 * Sets the value of the distAttribute8 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setDistAttribute8(String value) {
		this.distAttribute8 = value;
	}

	/**
	 * Gets the value of the distAttribute9 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getDistAttribute9() {
		return distAttribute9;
	}

	/**
	 * Sets the value of the distAttribute9 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setDistAttribute9(String value) {
		this.distAttribute9 = value;
	}

	/**
	 * Gets the value of the distAttribute10 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getDistAttribute10() {
		return distAttribute10;
	}

	/**
	 * Sets the value of the distAttribute10 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setDistAttribute10(String value) {
		this.distAttribute10 = value;
	}

	/**
	 * Gets the value of the distAttribute11 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getDistAttribute11() {
		return distAttribute11;
	}

	/**
	 * Sets the value of the distAttribute11 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setDistAttribute11(String value) {
		this.distAttribute11 = value;
	}

	/**
	 * Gets the value of the distAttribute12 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getDistAttribute12() {
		return distAttribute12;
	}

	/**
	 * Sets the value of the distAttribute12 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setDistAttribute12(String value) {
		this.distAttribute12 = value;
	}

	/**
	 * Gets the value of the distAttribute13 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getDistAttribute13() {
		return distAttribute13;
	}

	/**
	 * Sets the value of the distAttribute13 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setDistAttribute13(String value) {
		this.distAttribute13 = value;
	}

	/**
	 * Gets the value of the distAttribute14 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getDistAttribute14() {
		return distAttribute14;
	}

	/**
	 * Sets the value of the distAttribute14 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setDistAttribute14(String value) {
		this.distAttribute14 = value;
	}

	/**
	 * Gets the value of the distAttribute15 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getDistAttribute15() {
		return distAttribute15;
	}

	/**
	 * Sets the value of the distAttribute15 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setDistAttribute15(String value) {
		this.distAttribute15 = value;
	}

}
