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
 * Java class for Receipt complex type.
 * 
 * <p>
 * The following schema fragment specifies the expected content contained within
 * this class.
 * 
 * <pre>
 * &lt;complexType name="Receipt"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="ouName" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="synchron" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="recMethod" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="bank" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="bankAcct" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element name="receiptDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="glDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="recNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="recAmount" type="{http://www.w3.org/2001/XMLSchema}decimal"/&gt;
 *         &lt;element name="recActivity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="custAcctNum" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="custAcctDesc" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="custLegacyId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="rateType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="rateDate" type="{http://www.w3.org/2001/XMLSchema}date" minOccurs="0"/&gt;
 *         &lt;element name="rate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="reference" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="comments" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="attributeCat" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="attribute1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="attribute2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="attribute3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="attribute4" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="attribute5" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="attribute6" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="attribute7" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="attribute8" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="attribute9" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="attribute10" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="attribute11" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="attribute12" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="attribute13" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="attribute14" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="attribute15" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Receipt", propOrder = { "ouName", "synchron", "recMethod", "bank", "bankAcct", "receiptDate", "glDate",
		"recNumber", "recAmount", "recActivity", "custAcctNum", "custAcctDesc", "custLegacyId", "rateType", "rateDate",
		"rate", "reference", "comments", "attributeCat", "attribute1", "attribute2", "attribute3", "attribute4",
		"attribute5", "attribute6", "attribute7", "attribute8", "attribute9", "attribute10", "attribute11",
		"attribute12", "attribute13", "attribute14", "attribute15" })
public class Receipt {

	@XmlElement(required = true)
	protected String ouName;
	@XmlElement(required = true)
	protected String synchron;
	@XmlElement(required = true)
	protected String recMethod;
	@XmlElement(required = true)
	protected String bank;
	@XmlElement(required = true)
	protected String bankAcct;
	@XmlSchemaType(name = "date")
	protected XMLGregorianCalendar receiptDate;
	@XmlSchemaType(name = "date")
	protected XMLGregorianCalendar glDate;
	protected String recNumber;
	@XmlElement(required = true)
	protected BigDecimal recAmount;
	protected String recActivity;
	protected String custAcctNum;
	protected String custAcctDesc;
	protected String custLegacyId;
	protected String rateType;
	@XmlSchemaType(name = "date")
	protected XMLGregorianCalendar rateDate;
	protected String rate;
	protected String reference;
	protected String comments;
	protected String attributeCat;
	protected String attribute1;
	protected String attribute2;
	protected String attribute3;
	protected String attribute4;
	protected String attribute5;
	protected String attribute6;
	protected String attribute7;
	protected String attribute8;
	protected String attribute9;
	protected String attribute10;
	protected String attribute11;
	protected String attribute12;
	protected String attribute13;
	protected String attribute14;
	protected String attribute15;

	/**
	 * Gets the value of the ouName property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getOuName() {
		return ouName;
	}

	/**
	 * Sets the value of the ouName property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setOuName(String value) {
		this.ouName = value;
	}

	/**
	 * Gets the value of the synchron property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getSynchron() {
		return synchron;
	}

	/**
	 * Sets the value of the synchron property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setSynchron(String value) {
		this.synchron = value;
	}

	/**
	 * Gets the value of the recMethod property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getRecMethod() {
		return recMethod;
	}

	/**
	 * Sets the value of the recMethod property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setRecMethod(String value) {
		this.recMethod = value;
	}

	/**
	 * Gets the value of the bank property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getBank() {
		return bank;
	}

	/**
	 * Sets the value of the bank property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setBank(String value) {
		this.bank = value;
	}

	/**
	 * Gets the value of the bankAcct property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getBankAcct() {
		return bankAcct;
	}

	/**
	 * Sets the value of the bankAcct property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setBankAcct(String value) {
		this.bankAcct = value;
	}

	/**
	 * Gets the value of the receiptDate property.
	 * 
	 * @return possible object is {@link XMLGregorianCalendar }
	 * 
	 */
	public XMLGregorianCalendar getReceiptDate() {
		return receiptDate;
	}

	/**
	 * Sets the value of the receiptDate property.
	 * 
	 * @param value allowed object is {@link XMLGregorianCalendar }
	 * 
	 */
	public void setReceiptDate(XMLGregorianCalendar value) {
		this.receiptDate = value;
	}

	/**
	 * Gets the value of the glDate property.
	 * 
	 * @return possible object is {@link XMLGregorianCalendar }
	 * 
	 */
	public XMLGregorianCalendar getGlDate() {
		return glDate;
	}

	/**
	 * Sets the value of the glDate property.
	 * 
	 * @param value allowed object is {@link XMLGregorianCalendar }
	 * 
	 */
	public void setGlDate(XMLGregorianCalendar value) {
		this.glDate = value;
	}

	/**
	 * Gets the value of the recNumber property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getRecNumber() {
		return recNumber;
	}

	/**
	 * Sets the value of the recNumber property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setRecNumber(String value) {
		this.recNumber = value;
	}

	/**
	 * Gets the value of the recAmount property.
	 * 
	 * @return possible object is {@link BigDecimal }
	 * 
	 */
	public BigDecimal getRecAmount() {
		return recAmount;
	}

	/**
	 * Sets the value of the recAmount property.
	 * 
	 * @param value allowed object is {@link BigDecimal }
	 * 
	 */
	public void setRecAmount(BigDecimal value) {
		this.recAmount = value;
	}

	/**
	 * Gets the value of the recActivity property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getRecActivity() {
		return recActivity;
	}

	/**
	 * Sets the value of the recActivity property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setRecActivity(String value) {
		this.recActivity = value;
	}

	/**
	 * Gets the value of the custAcctNum property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getCustAcctNum() {
		return custAcctNum;
	}

	/**
	 * Sets the value of the custAcctNum property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setCustAcctNum(String value) {
		this.custAcctNum = value;
	}

	/**
	 * Gets the value of the custAcctDesc property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getCustAcctDesc() {
		return custAcctDesc;
	}

	/**
	 * Sets the value of the custAcctDesc property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setCustAcctDesc(String value) {
		this.custAcctDesc = value;
	}

	/**
	 * Gets the value of the custLegacyId property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getCustLegacyId() {
		return custLegacyId;
	}

	/**
	 * Sets the value of the custLegacyId property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setCustLegacyId(String value) {
		this.custLegacyId = value;
	}

	/**
	 * Gets the value of the rateType property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getRateType() {
		return rateType;
	}

	/**
	 * Sets the value of the rateType property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setRateType(String value) {
		this.rateType = value;
	}

	/**
	 * Gets the value of the rateDate property.
	 * 
	 * @return possible object is {@link XMLGregorianCalendar }
	 * 
	 */
	public XMLGregorianCalendar getRateDate() {
		return rateDate;
	}

	/**
	 * Sets the value of the rateDate property.
	 * 
	 * @param value allowed object is {@link XMLGregorianCalendar }
	 * 
	 */
	public void setRateDate(XMLGregorianCalendar value) {
		this.rateDate = value;
	}

	/**
	 * Gets the value of the rate property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getRate() {
		return rate;
	}

	/**
	 * Sets the value of the rate property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setRate(String value) {
		this.rate = value;
	}

	/**
	 * Gets the value of the reference property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getReference() {
		return reference;
	}

	/**
	 * Sets the value of the reference property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setReference(String value) {
		this.reference = value;
	}

	/**
	 * Gets the value of the comments property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getComments() {
		return comments;
	}

	/**
	 * Sets the value of the comments property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setComments(String value) {
		this.comments = value;
	}

	/**
	 * Gets the value of the attributeCat property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getAttributeCat() {
		return attributeCat;
	}

	/**
	 * Sets the value of the attributeCat property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setAttributeCat(String value) {
		this.attributeCat = value;
	}

	/**
	 * Gets the value of the attribute1 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getAttribute1() {
		return attribute1;
	}

	/**
	 * Sets the value of the attribute1 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setAttribute1(String value) {
		this.attribute1 = value;
	}

	/**
	 * Gets the value of the attribute2 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getAttribute2() {
		return attribute2;
	}

	/**
	 * Sets the value of the attribute2 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setAttribute2(String value) {
		this.attribute2 = value;
	}

	/**
	 * Gets the value of the attribute3 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getAttribute3() {
		return attribute3;
	}

	/**
	 * Sets the value of the attribute3 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setAttribute3(String value) {
		this.attribute3 = value;
	}

	/**
	 * Gets the value of the attribute4 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getAttribute4() {
		return attribute4;
	}

	/**
	 * Sets the value of the attribute4 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setAttribute4(String value) {
		this.attribute4 = value;
	}

	/**
	 * Gets the value of the attribute5 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getAttribute5() {
		return attribute5;
	}

	/**
	 * Sets the value of the attribute5 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setAttribute5(String value) {
		this.attribute5 = value;
	}

	/**
	 * Gets the value of the attribute6 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getAttribute6() {
		return attribute6;
	}

	/**
	 * Sets the value of the attribute6 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setAttribute6(String value) {
		this.attribute6 = value;
	}

	/**
	 * Gets the value of the attribute7 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getAttribute7() {
		return attribute7;
	}

	/**
	 * Sets the value of the attribute7 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setAttribute7(String value) {
		this.attribute7 = value;
	}

	/**
	 * Gets the value of the attribute8 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getAttribute8() {
		return attribute8;
	}

	/**
	 * Sets the value of the attribute8 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setAttribute8(String value) {
		this.attribute8 = value;
	}

	/**
	 * Gets the value of the attribute9 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getAttribute9() {
		return attribute9;
	}

	/**
	 * Sets the value of the attribute9 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setAttribute9(String value) {
		this.attribute9 = value;
	}

	/**
	 * Gets the value of the attribute10 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getAttribute10() {
		return attribute10;
	}

	/**
	 * Sets the value of the attribute10 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setAttribute10(String value) {
		this.attribute10 = value;
	}

	/**
	 * Gets the value of the attribute11 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getAttribute11() {
		return attribute11;
	}

	/**
	 * Sets the value of the attribute11 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setAttribute11(String value) {
		this.attribute11 = value;
	}

	/**
	 * Gets the value of the attribute12 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getAttribute12() {
		return attribute12;
	}

	/**
	 * Sets the value of the attribute12 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setAttribute12(String value) {
		this.attribute12 = value;
	}

	/**
	 * Gets the value of the attribute13 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getAttribute13() {
		return attribute13;
	}

	/**
	 * Sets the value of the attribute13 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setAttribute13(String value) {
		this.attribute13 = value;
	}

	/**
	 * Gets the value of the attribute14 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getAttribute14() {
		return attribute14;
	}

	/**
	 * Sets the value of the attribute14 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setAttribute14(String value) {
		this.attribute14 = value;
	}

	/**
	 * Gets the value of the attribute15 property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getAttribute15() {
		return attribute15;
	}

	/**
	 * Sets the value of the attribute15 property.
	 * 
	 * @param value allowed object is {@link String }
	 * 
	 */
	public void setAttribute15(String value) {
		this.attribute15 = value;
	}

}
