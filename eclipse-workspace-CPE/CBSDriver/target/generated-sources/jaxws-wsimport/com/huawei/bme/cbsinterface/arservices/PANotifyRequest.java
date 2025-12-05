
package com.huawei.bme.cbsinterface.arservices;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para PANotifyRequest complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="PANotifyRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="PAId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="CustId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="AcctId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="SubId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PriIdentify" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PAType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="PADate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="PAAmt" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="InvoiceDetailInfoList" type="{http://www.huawei.com/bme/cbsinterface/arservices}PADetailInfo" maxOccurs="unbounded"/>
 *         &lt;element name="PAInvoiceList" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="InvoiceNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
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
@XmlType(name = "PANotifyRequest", propOrder = {
    "paId",
    "custId",
    "acctId",
    "subId",
    "priIdentify",
    "paType",
    "paDate",
    "paAmt",
    "invoiceDetailInfoList",
    "paInvoiceList",
    "regionId",
    "regionCode",
    "beId",
    "beCode"
})
public class PANotifyRequest {

    @XmlElement(name = "PAId", required = true)
    protected String paId;
    @XmlElement(name = "CustId", required = true)
    protected String custId;
    @XmlElement(name = "AcctId", required = true)
    protected String acctId;
    @XmlElement(name = "SubId")
    protected String subId;
    @XmlElement(name = "PriIdentify")
    protected String priIdentify;
    @XmlElement(name = "PAType", required = true)
    protected String paType;
    @XmlElement(name = "PADate", required = true)
    protected String paDate;
    @XmlElement(name = "PAAmt", required = true)
    protected String paAmt;
    @XmlElement(name = "InvoiceDetailInfoList", required = true)
    protected List<PADetailInfo> invoiceDetailInfoList;
    @XmlElement(name = "PAInvoiceList")
    protected List<PANotifyRequest.PAInvoiceList> paInvoiceList;
    @XmlElement(name = "RegionId", required = true)
    protected String regionId;
    @XmlElement(name = "RegionCode", required = true)
    protected String regionCode;
    @XmlElement(name = "BeId", required = true)
    protected String beId;
    @XmlElement(name = "BeCode", required = true)
    protected String beCode;

    /**
     * Obtiene el valor de la propiedad paId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAId() {
        return paId;
    }

    /**
     * Define el valor de la propiedad paId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAId(String value) {
        this.paId = value;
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
     * Obtiene el valor de la propiedad paType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAType() {
        return paType;
    }

    /**
     * Define el valor de la propiedad paType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAType(String value) {
        this.paType = value;
    }

    /**
     * Obtiene el valor de la propiedad paDate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPADate() {
        return paDate;
    }

    /**
     * Define el valor de la propiedad paDate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPADate(String value) {
        this.paDate = value;
    }

    /**
     * Obtiene el valor de la propiedad paAmt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPAAmt() {
        return paAmt;
    }

    /**
     * Define el valor de la propiedad paAmt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPAAmt(String value) {
        this.paAmt = value;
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
     * {@link PADetailInfo }
     * 
     * 
     */
    public List<PADetailInfo> getInvoiceDetailInfoList() {
        if (invoiceDetailInfoList == null) {
            invoiceDetailInfoList = new ArrayList<PADetailInfo>();
        }
        return this.invoiceDetailInfoList;
    }

    /**
     * Gets the value of the paInvoiceList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the paInvoiceList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPAInvoiceList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PANotifyRequest.PAInvoiceList }
     * 
     * 
     */
    public List<PANotifyRequest.PAInvoiceList> getPAInvoiceList() {
        if (paInvoiceList == null) {
            paInvoiceList = new ArrayList<PANotifyRequest.PAInvoiceList>();
        }
        return this.paInvoiceList;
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


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="InvoiceNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *       &lt;/sequence>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "invoiceNo"
    })
    public static class PAInvoiceList {

        @XmlElement(name = "InvoiceNo")
        protected String invoiceNo;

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

    }

}
