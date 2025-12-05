
package com.huawei.bme.cbsinterface.arservices;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para TransNotifyRequest complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="TransNotifyRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="TransId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="CustId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="AcctId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="SubId" type="{http://www.w3.org/2001/XMLSchema}anyType" minOccurs="0"/>
 *         &lt;element name="PriIdentify" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TransType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="TransDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="TransAmt" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="OriginalTransId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ParentInvoiceId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ReversalReason" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="InvoiceDetailInfoList" type="{http://www.huawei.com/bme/cbsinterface/arservices}InvoiceDetailInfo" maxOccurs="unbounded"/>
 *         &lt;element name="RegionId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="RegionCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="BeId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="BeCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TransNotifyRequest", propOrder = {
    "transId",
    "custId",
    "acctId",
    "subId",
    "priIdentify",
    "transType",
    "transDate",
    "transAmt",
    "originalTransId",
    "parentInvoiceId",
    "reversalReason",
    "invoiceDetailInfoList",
    "regionId",
    "regionCode",
    "beId",
    "beCode"
})
public class TransNotifyRequest {

    @XmlElement(name = "TransId", required = true)
    protected String transId;
    @XmlElement(name = "CustId", required = true)
    protected String custId;
    @XmlElement(name = "AcctId", required = true)
    protected String acctId;
    @XmlElement(name = "SubId")
    protected Object subId;
    @XmlElement(name = "PriIdentify")
    protected String priIdentify;
    @XmlElement(name = "TransType", required = true)
    protected String transType;
    @XmlElement(name = "TransDate", required = true)
    protected String transDate;
    @XmlElement(name = "TransAmt", required = true)
    protected String transAmt;
    @XmlElement(name = "OriginalTransId")
    protected String originalTransId;
    @XmlElement(name = "ParentInvoiceId")
    protected String parentInvoiceId;
    @XmlElement(name = "ReversalReason")
    protected String reversalReason;
    @XmlElement(name = "InvoiceDetailInfoList", required = true)
    protected List<InvoiceDetailInfo> invoiceDetailInfoList;
    @XmlElement(name = "RegionId", required = true)
    protected String regionId;
    @XmlElement(name = "RegionCode", required = true)
    protected String regionCode;
    @XmlElement(name = "BeId", required = true)
    protected String beId;
    @XmlElement(name = "BeCode", required = true)
    protected String beCode;

    /**
     * Obtiene el valor de la propiedad transId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTransId() {
        return transId;
    }

    /**
     * Define el valor de la propiedad transId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTransId(String value) {
        this.transId = value;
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
     *     {@link Object }
     *     
     */
    public Object getSubId() {
        return subId;
    }

    /**
     * Define el valor de la propiedad subId.
     * 
     * @param value
     *     allowed object is
     *     {@link Object }
     *     
     */
    public void setSubId(Object value) {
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
     * Obtiene el valor de la propiedad transDate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTransDate() {
        return transDate;
    }

    /**
     * Define el valor de la propiedad transDate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTransDate(String value) {
        this.transDate = value;
    }

    /**
     * Obtiene el valor de la propiedad transAmt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTransAmt() {
        return transAmt;
    }

    /**
     * Define el valor de la propiedad transAmt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTransAmt(String value) {
        this.transAmt = value;
    }

    /**
     * Obtiene el valor de la propiedad originalTransId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOriginalTransId() {
        return originalTransId;
    }

    /**
     * Define el valor de la propiedad originalTransId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOriginalTransId(String value) {
        this.originalTransId = value;
    }

    /**
     * Obtiene el valor de la propiedad parentInvoiceId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getParentInvoiceId() {
        return parentInvoiceId;
    }

    /**
     * Define el valor de la propiedad parentInvoiceId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setParentInvoiceId(String value) {
        this.parentInvoiceId = value;
    }

    /**
     * Obtiene el valor de la propiedad reversalReason.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReversalReason() {
        return reversalReason;
    }

    /**
     * Define el valor de la propiedad reversalReason.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReversalReason(String value) {
        this.reversalReason = value;
    }

    /**
     * Gets the value of the invoiceDetailInfoList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the invoiceDetailInfoList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getInvoiceDetailInfoList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link InvoiceDetailInfo }
     * 
     * 
     */
    public List<InvoiceDetailInfo> getInvoiceDetailInfoList() {
        if (invoiceDetailInfoList == null) {
            invoiceDetailInfoList = new ArrayList<InvoiceDetailInfo>();
        }
        return this.invoiceDetailInfoList;
    }

    /**
     * Obtiene el valor de la propiedad regionId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRegionId() {
        return regionId;
    }

    /**
     * Define el valor de la propiedad regionId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRegionId(String value) {
        this.regionId = value;
    }

    /**
     * Obtiene el valor de la propiedad regionCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRegionCode() {
        return regionCode;
    }

    /**
     * Define el valor de la propiedad regionCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRegionCode(String value) {
        this.regionCode = value;
    }

    /**
     * Obtiene el valor de la propiedad beId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBeId() {
        return beId;
    }

    /**
     * Define el valor de la propiedad beId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBeId(String value) {
        this.beId = value;
    }

    /**
     * Obtiene el valor de la propiedad beCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBeCode() {
        return beCode;
    }

    /**
     * Define el valor de la propiedad beCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBeCode(String value) {
        this.beCode = value;
    }

}
