
package com.huawei.bme.cbsinterface.arservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para PADetailInfo complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="PADetailInfo">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="PADetailID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="AgreedPaidDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="AgreedPaidAmt" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="PaymentMethod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CurrencyId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InvoiceNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Remark" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PADetailInfo", propOrder = {
    "paDetailID",
    "agreedPaidDate",
    "agreedPaidAmt",
    "paymentMethod",
    "currencyId",
    "invoiceNo",
    "remark"
})
public class PADetailInfo {

    @XmlElement(name = "PADetailID", required = true)
    protected String paDetailID;
    @XmlElement(name = "AgreedPaidDate", required = true)
    protected String agreedPaidDate;
    @XmlElement(name = "AgreedPaidAmt", required = true)
    protected String agreedPaidAmt;
    @XmlElement(name = "PaymentMethod")
    protected String paymentMethod;
    @XmlElement(name = "CurrencyId")
    protected String currencyId;
    @XmlElement(name = "InvoiceNo")
    protected String invoiceNo;
    @XmlElement(name = "Remark")
    protected String remark;

    /**
     * Obtiene el valor de la propiedad paDetailID.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPADetailID() {
        return paDetailID;
    }

    /**
     * Define el valor de la propiedad paDetailID.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPADetailID(String value) {
        this.paDetailID = value;
    }

    /**
     * Obtiene el valor de la propiedad agreedPaidDate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAgreedPaidDate() {
        return agreedPaidDate;
    }

    /**
     * Define el valor de la propiedad agreedPaidDate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAgreedPaidDate(String value) {
        this.agreedPaidDate = value;
    }

    /**
     * Obtiene el valor de la propiedad agreedPaidAmt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAgreedPaidAmt() {
        return agreedPaidAmt;
    }

    /**
     * Define el valor de la propiedad agreedPaidAmt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAgreedPaidAmt(String value) {
        this.agreedPaidAmt = value;
    }

    /**
     * Obtiene el valor de la propiedad paymentMethod.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaymentMethod() {
        return paymentMethod;
    }

    /**
     * Define el valor de la propiedad paymentMethod.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaymentMethod(String value) {
        this.paymentMethod = value;
    }

    /**
     * Obtiene el valor de la propiedad currencyId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCurrencyId() {
        return currencyId;
    }

    /**
     * Define el valor de la propiedad currencyId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCurrencyId(String value) {
        this.currencyId = value;
    }

    /**
     * Obtiene el valor de la propiedad invoiceNo.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInvoiceNo() {
        return invoiceNo;
    }

    /**
     * Define el valor de la propiedad invoiceNo.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInvoiceNo(String value) {
        this.invoiceNo = value;
    }

    /**
     * Obtiene el valor de la propiedad remark.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRemark() {
        return remark;
    }

    /**
     * Define el valor de la propiedad remark.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRemark(String value) {
        this.remark = value;
    }

}
