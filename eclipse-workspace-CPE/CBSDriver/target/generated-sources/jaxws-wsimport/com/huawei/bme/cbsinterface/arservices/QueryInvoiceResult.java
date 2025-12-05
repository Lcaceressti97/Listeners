
package com.huawei.bme.cbsinterface.arservices;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.huawei.cbs.ar.wsservice.arcommon.SimpleProperty;


/**
 * <p>Clase Java para QueryInvoiceResult complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="QueryInvoiceResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="InvoiceInfo" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="AcctKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="CustKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="SubKey" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="PrimaryIdentity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="NPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="TransType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="InvoiceID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="InvoiceNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="BillCycleID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="BillCycleBeginTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="BillCycleEndTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="InvoiceAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="OpenAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                   &lt;element name="InvoiceDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="DueDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="SettleDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="InvoiceDetail" maxOccurs="unbounded">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="InvoiceID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="ServiceCategory" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="OpenAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                             &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="AdditionalProperty" type="{http://cbs.huawei.com/ar/wsservice/arcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "QueryInvoiceResult", propOrder = {
    "invoiceInfo"
})
public class QueryInvoiceResult {

    @XmlElement(name = "InvoiceInfo")
    protected List<QueryInvoiceResult.InvoiceInfo> invoiceInfo;

    /**
     * Gets the value of the invoiceInfo property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the invoiceInfo property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getInvoiceInfo().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryInvoiceResult.InvoiceInfo }
     * 
     * 
     */
    public List<QueryInvoiceResult.InvoiceInfo> getInvoiceInfo() {
        if (invoiceInfo == null) {
            invoiceInfo = new ArrayList<QueryInvoiceResult.InvoiceInfo>();
        }
        return this.invoiceInfo;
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
     *         &lt;element name="AcctKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="CustKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="SubKey" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="PrimaryIdentity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="NPE" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="TransType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="InvoiceID" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="InvoiceNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="BillCycleID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="BillCycleBeginTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="BillCycleEndTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="InvoiceAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="OpenAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *         &lt;element name="InvoiceDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="DueDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="SettleDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="InvoiceDetail" maxOccurs="unbounded">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="InvoiceID" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="ServiceCategory" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="OpenAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                   &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="AdditionalProperty" type="{http://cbs.huawei.com/ar/wsservice/arcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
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
        "acctKey",
        "custKey",
        "subKey",
        "primaryIdentity",
        "npe",
        "transType",
        "invoiceID",
        "invoiceNo",
        "billCycleID",
        "billCycleBeginTime",
        "billCycleEndTime",
        "invoiceAmount",
        "openAmount",
        "currencyID",
        "invoiceDate",
        "dueDate",
        "settleDate",
        "status",
        "invoiceDetail"
    })
    public static class InvoiceInfo {

        @XmlElement(name = "AcctKey", required = true)
        protected String acctKey;
        @XmlElement(name = "CustKey", required = true)
        protected String custKey;
        @XmlElement(name = "SubKey")
        protected String subKey;
        @XmlElement(name = "PrimaryIdentity")
        protected String primaryIdentity;
        @XmlElement(name = "NPE")
        protected String npe;
        @XmlElement(name = "TransType", required = true)
        protected String transType;
        @XmlElement(name = "InvoiceID")
        protected long invoiceID;
        @XmlElement(name = "InvoiceNo", required = true)
        protected String invoiceNo;
        @XmlElement(name = "BillCycleID")
        protected String billCycleID;
        @XmlElement(name = "BillCycleBeginTime")
        protected String billCycleBeginTime;
        @XmlElement(name = "BillCycleEndTime")
        protected String billCycleEndTime;
        @XmlElement(name = "InvoiceAmount")
        protected long invoiceAmount;
        @XmlElement(name = "OpenAmount")
        protected long openAmount;
        @XmlElement(name = "CurrencyID", required = true)
        protected BigInteger currencyID;
        @XmlElement(name = "InvoiceDate", required = true)
        protected String invoiceDate;
        @XmlElement(name = "DueDate", required = true)
        protected String dueDate;
        @XmlElement(name = "SettleDate")
        protected String settleDate;
        @XmlElement(name = "Status", required = true)
        protected String status;
        @XmlElement(name = "InvoiceDetail", required = true)
        protected List<QueryInvoiceResult.InvoiceInfo.InvoiceDetail> invoiceDetail;

        /**
         * Obtiene el valor de la propiedad acctKey.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAcctKey() {
            return acctKey;
        }

        /**
         * Define el valor de la propiedad acctKey.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAcctKey(String value) {
            this.acctKey = value;
        }

        /**
         * Obtiene el valor de la propiedad custKey.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCustKey() {
            return custKey;
        }

        /**
         * Define el valor de la propiedad custKey.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCustKey(String value) {
            this.custKey = value;
        }

        /**
         * Obtiene el valor de la propiedad subKey.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSubKey() {
            return subKey;
        }

        /**
         * Define el valor de la propiedad subKey.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSubKey(String value) {
            this.subKey = value;
        }

        /**
         * Obtiene el valor de la propiedad primaryIdentity.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPrimaryIdentity() {
            return primaryIdentity;
        }

        /**
         * Define el valor de la propiedad primaryIdentity.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPrimaryIdentity(String value) {
            this.primaryIdentity = value;
        }

        /**
         * Obtiene el valor de la propiedad npe.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getNPE() {
            return npe;
        }

        /**
         * Define el valor de la propiedad npe.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setNPE(String value) {
            this.npe = value;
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
         * Obtiene el valor de la propiedad invoiceID.
         * 
         */
        public long getInvoiceID() {
            return invoiceID;
        }

        /**
         * Define el valor de la propiedad invoiceID.
         * 
         */
        public void setInvoiceID(long value) {
            this.invoiceID = value;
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
         * Obtiene el valor de la propiedad billCycleID.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBillCycleID() {
            return billCycleID;
        }

        /**
         * Define el valor de la propiedad billCycleID.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBillCycleID(String value) {
            this.billCycleID = value;
        }

        /**
         * Obtiene el valor de la propiedad billCycleBeginTime.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBillCycleBeginTime() {
            return billCycleBeginTime;
        }

        /**
         * Define el valor de la propiedad billCycleBeginTime.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBillCycleBeginTime(String value) {
            this.billCycleBeginTime = value;
        }

        /**
         * Obtiene el valor de la propiedad billCycleEndTime.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBillCycleEndTime() {
            return billCycleEndTime;
        }

        /**
         * Define el valor de la propiedad billCycleEndTime.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBillCycleEndTime(String value) {
            this.billCycleEndTime = value;
        }

        /**
         * Obtiene el valor de la propiedad invoiceAmount.
         * 
         */
        public long getInvoiceAmount() {
            return invoiceAmount;
        }

        /**
         * Define el valor de la propiedad invoiceAmount.
         * 
         */
        public void setInvoiceAmount(long value) {
            this.invoiceAmount = value;
        }

        /**
         * Obtiene el valor de la propiedad openAmount.
         * 
         */
        public long getOpenAmount() {
            return openAmount;
        }

        /**
         * Define el valor de la propiedad openAmount.
         * 
         */
        public void setOpenAmount(long value) {
            this.openAmount = value;
        }

        /**
         * Obtiene el valor de la propiedad currencyID.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getCurrencyID() {
            return currencyID;
        }

        /**
         * Define el valor de la propiedad currencyID.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setCurrencyID(BigInteger value) {
            this.currencyID = value;
        }

        /**
         * Obtiene el valor de la propiedad invoiceDate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getInvoiceDate() {
            return invoiceDate;
        }

        /**
         * Define el valor de la propiedad invoiceDate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setInvoiceDate(String value) {
            this.invoiceDate = value;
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
         * Obtiene el valor de la propiedad settleDate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSettleDate() {
            return settleDate;
        }

        /**
         * Define el valor de la propiedad settleDate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSettleDate(String value) {
            this.settleDate = value;
        }

        /**
         * Obtiene el valor de la propiedad status.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getStatus() {
            return status;
        }

        /**
         * Define el valor de la propiedad status.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setStatus(String value) {
            this.status = value;
        }

        /**
         * Gets the value of the invoiceDetail property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the invoiceDetail property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getInvoiceDetail().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link QueryInvoiceResult.InvoiceInfo.InvoiceDetail }
         * 
         * 
         */
        public List<QueryInvoiceResult.InvoiceInfo.InvoiceDetail> getInvoiceDetail() {
            if (invoiceDetail == null) {
                invoiceDetail = new ArrayList<QueryInvoiceResult.InvoiceInfo.InvoiceDetail>();
            }
            return this.invoiceDetail;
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
         *         &lt;element name="InvoiceID" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="ServiceCategory" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="OpenAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *         &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="AdditionalProperty" type="{http://cbs.huawei.com/ar/wsservice/arcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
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
            "invoiceID",
            "serviceCategory",
            "chargeCode",
            "chargeAmount",
            "openAmount",
            "currencyID",
            "status",
            "additionalProperty"
        })
        public static class InvoiceDetail {

            @XmlElement(name = "InvoiceID")
            protected long invoiceID;
            @XmlElement(name = "ServiceCategory", required = true)
            protected String serviceCategory;
            @XmlElement(name = "ChargeCode", required = true)
            protected String chargeCode;
            @XmlElement(name = "ChargeAmount")
            protected long chargeAmount;
            @XmlElement(name = "OpenAmount")
            protected long openAmount;
            @XmlElement(name = "CurrencyID", required = true)
            protected BigInteger currencyID;
            @XmlElement(name = "Status", required = true)
            protected String status;
            @XmlElement(name = "AdditionalProperty")
            protected List<SimpleProperty> additionalProperty;

            /**
             * Obtiene el valor de la propiedad invoiceID.
             * 
             */
            public long getInvoiceID() {
                return invoiceID;
            }

            /**
             * Define el valor de la propiedad invoiceID.
             * 
             */
            public void setInvoiceID(long value) {
                this.invoiceID = value;
            }

            /**
             * Obtiene el valor de la propiedad serviceCategory.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getServiceCategory() {
                return serviceCategory;
            }

            /**
             * Define el valor de la propiedad serviceCategory.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setServiceCategory(String value) {
                this.serviceCategory = value;
            }

            /**
             * Obtiene el valor de la propiedad chargeCode.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getChargeCode() {
                return chargeCode;
            }

            /**
             * Define el valor de la propiedad chargeCode.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setChargeCode(String value) {
                this.chargeCode = value;
            }

            /**
             * Obtiene el valor de la propiedad chargeAmount.
             * 
             */
            public long getChargeAmount() {
                return chargeAmount;
            }

            /**
             * Define el valor de la propiedad chargeAmount.
             * 
             */
            public void setChargeAmount(long value) {
                this.chargeAmount = value;
            }

            /**
             * Obtiene el valor de la propiedad openAmount.
             * 
             */
            public long getOpenAmount() {
                return openAmount;
            }

            /**
             * Define el valor de la propiedad openAmount.
             * 
             */
            public void setOpenAmount(long value) {
                this.openAmount = value;
            }

            /**
             * Obtiene el valor de la propiedad currencyID.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getCurrencyID() {
                return currencyID;
            }

            /**
             * Define el valor de la propiedad currencyID.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setCurrencyID(BigInteger value) {
                this.currencyID = value;
            }

            /**
             * Obtiene el valor de la propiedad status.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getStatus() {
                return status;
            }

            /**
             * Define el valor de la propiedad status.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setStatus(String value) {
                this.status = value;
            }

            /**
             * Gets the value of the additionalProperty property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the JAXB object.
             * This is why there is not a <CODE>set</CODE> method for the additionalProperty property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getAdditionalProperty().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link SimpleProperty }
             * 
             * 
             */
            public List<SimpleProperty> getAdditionalProperty() {
                if (additionalProperty == null) {
                    additionalProperty = new ArrayList<SimpleProperty>();
                }
                return this.additionalProperty;
            }

        }

    }

}
