
package com.huawei.bme.cbsinterface.arservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para InvoiceDetailInfo complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="InvoiceDetailInfo">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="InvoiceDetailId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="InvoiceId" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
 *         &lt;element name="InvoiceNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="TransType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="CustId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="AcctId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="SubId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PriIdentify" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BillCycleId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ServiceType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DueDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InvoiceAmt" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="BalanceAmt" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="LateFeeAmt" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InvoiceDate" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
 *         &lt;element name="LastUpdateDate" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
 *         &lt;element name="RegionId" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
 *         &lt;element name="RegionCode" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
 *         &lt;element name="BeId" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
 *         &lt;element name="BeCode" type="{http://www.w3.org/2001/XMLSchema}anyType"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "InvoiceDetailInfo", propOrder = {
    "invoiceDetailId",
    "invoiceId",
    "invoiceNo",
    "transType",
    "custId",
    "acctId",
    "subId",
    "priIdentify",
    "billCycleId",
    "serviceType",
    "dueDate",
    "invoiceAmt",
    "balanceAmt",
    "lateFeeAmt",
    "invoiceDate",
    "lastUpdateDate",
    "regionId",
    "regionCode",
    "beId",
    "beCode"
})
public class InvoiceDetailInfo {

    @XmlElement(name = "InvoiceDetailId", required = true)
    protected String invoiceDetailId;
    @XmlElement(name = "InvoiceId", required = true)
    protected Object invoiceId;
    @XmlElement(name = "InvoiceNo", required = true)
    protected String invoiceNo;
    @XmlElement(name = "TransType", required = true)
    protected String transType;
    @XmlElement(name = "CustId", required = true)
    protected String custId;
    @XmlElement(name = "AcctId", required = true)
    protected String acctId;
    @XmlElement(name = "SubId")
    protected String subId;
    @XmlElement(name = "PriIdentify")
    protected String priIdentify;
    @XmlElement(name = "BillCycleId")
    protected String billCycleId;
    @XmlElement(name = "ServiceType")
    protected String serviceType;
    @XmlElement(name = "DueDate")
    protected String dueDate;
    @XmlElement(name = "InvoiceAmt", required = true)
    protected String invoiceAmt;
    @XmlElement(name = "BalanceAmt", required = true)
    protected String balanceAmt;
    @XmlElement(name = "LateFeeAmt")
    protected String lateFeeAmt;
    @XmlElement(name = "InvoiceDate", required = true)
    protected Object invoiceDate;
    @XmlElement(name = "LastUpdateDate", required = true)
    protected Object lastUpdateDate;
    @XmlElement(name = "RegionId", required = true)
    protected Object regionId;
    @XmlElement(name = "RegionCode", required = true)
    protected Object regionCode;
    @XmlElement(name = "BeId", required = true)
    protected Object beId;
    @XmlElement(name = "BeCode", required = true)
    protected Object beCode;

    /**
     * Obtiene el valor de la propiedad invoiceDetailId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInvoiceDetailId() {
        return invoiceDetailId;
    }

    /**
     * Define el valor de la propiedad invoiceDetailId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInvoiceDetailId(String value) {
        this.invoiceDetailId = value;
    }

    /**
     * Obtiene el valor de la propiedad invoiceId.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getInvoiceId() {
        return invoiceId;
    }

    /**
     * Define el valor de la propiedad invoiceId.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setInvoiceId(Object value) {
        this.invoiceId = value;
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
     * Obtiene el valor de la propiedad transType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTransType() {
        return transType;
    }

    /**
     * Define el valor de la propiedad transType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTransType(String value) {
        this.transType = value;
    }

    /**
     * Obtiene el valor de la propiedad custId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCustId() {
        return custId;
    }

    /**
     * Define el valor de la propiedad custId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCustId(String value) {
        this.custId = value;
    }

    /**
     * Obtiene el valor de la propiedad acctId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAcctId() {
        return acctId;
    }

    /**
     * Define el valor de la propiedad acctId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAcctId(String value) {
        this.acctId = value;
    }

    /**
     * Obtiene el valor de la propiedad subId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSubId() {
        return subId;
    }

    /**
     * Define el valor de la propiedad subId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSubId(String value) {
        this.subId = value;
    }

    /**
     * Obtiene el valor de la propiedad priIdentify.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPriIdentify() {
        return priIdentify;
    }

    /**
     * Define el valor de la propiedad priIdentify.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPriIdentify(String value) {
        this.priIdentify = value;
    }

    /**
     * Obtiene el valor de la propiedad billCycleId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBillCycleId() {
        return billCycleId;
    }

    /**
     * Define el valor de la propiedad billCycleId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBillCycleId(String value) {
        this.billCycleId = value;
    }

    /**
     * Obtiene el valor de la propiedad serviceType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getServiceType() {
        return serviceType;
    }

    /**
     * Define el valor de la propiedad serviceType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setServiceType(String value) {
        this.serviceType = value;
    }

    /**
     * Obtiene el valor de la propiedad dueDate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDueDate() {
        return dueDate;
    }

    /**
     * Define el valor de la propiedad dueDate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDueDate(String value) {
        this.dueDate = value;
    }

    /**
     * Obtiene el valor de la propiedad invoiceAmt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInvoiceAmt() {
        return invoiceAmt;
    }

    /**
     * Define el valor de la propiedad invoiceAmt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInvoiceAmt(String value) {
        this.invoiceAmt = value;
    }

    /**
     * Obtiene el valor de la propiedad balanceAmt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBalanceAmt() {
        return balanceAmt;
    }

    /**
     * Define el valor de la propiedad balanceAmt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBalanceAmt(String value) {
        this.balanceAmt = value;
    }

    /**
     * Obtiene el valor de la propiedad lateFeeAmt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLateFeeAmt() {
        return lateFeeAmt;
    }

    /**
     * Define el valor de la propiedad lateFeeAmt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLateFeeAmt(String value) {
        this.lateFeeAmt = value;
    }

    /**
     * Obtiene el valor de la propiedad invoiceDate.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getInvoiceDate() {
        return invoiceDate;
    }

    /**
     * Define el valor de la propiedad invoiceDate.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setInvoiceDate(Object value) {
        this.invoiceDate = value;
    }

    /**
     * Obtiene el valor de la propiedad lastUpdateDate.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getLastUpdateDate() {
        return lastUpdateDate;
    }

    /**
     * Define el valor de la propiedad lastUpdateDate.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setLastUpdateDate(Object value) {
        this.lastUpdateDate = value;
    }

    /**
     * Obtiene el valor de la propiedad regionId.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getRegionId() {
        return regionId;
    }

    /**
     * Define el valor de la propiedad regionId.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setRegionId(Object value) {
        this.regionId = value;
    }

    /**
     * Obtiene el valor de la propiedad regionCode.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getRegionCode() {
        return regionCode;
    }

    /**
     * Define el valor de la propiedad regionCode.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setRegionCode(Object value) {
        this.regionCode = value;
    }

    /**
     * Obtiene el valor de la propiedad beId.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getBeId() {
        return beId;
    }

    /**
     * Define el valor de la propiedad beId.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setBeId(Object value) {
        this.beId = value;
    }

    /**
     * Obtiene el valor de la propiedad beCode.
     * 
     * @return
     *     possible object is
     *     {@link Object }
     *     
     */
    public Object getBeCode() {
        return beCode;
    }

    /**
     * Define el valor de la propiedad beCode.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setBeCode(Object value) {
        this.beCode = value;
    }

}
