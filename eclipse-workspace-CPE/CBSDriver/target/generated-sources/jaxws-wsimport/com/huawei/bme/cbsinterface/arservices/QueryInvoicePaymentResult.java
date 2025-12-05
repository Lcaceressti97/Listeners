
package com.huawei.bme.cbsinterface.arservices;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.huawei.cbs.ar.wsservice.arcommon.BankInfo;


/**
 * <p>Clase Java para QueryInvoicePaymentResult complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="QueryInvoicePaymentResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="InvoicePaymentInfo" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="PaymentTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="PaymentAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="ApplyAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                   &lt;element name="TransID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="TransType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="ExtPayType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="PaymentMethod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="CardInfo" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="CardPinNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             &lt;element name="CardSequence" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="BankInfo" type="{http://cbs.huawei.com/ar/wsservice/arcommon}BankInfo" minOccurs="0"/>
 *                   &lt;element name="PayChannelID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="AccessMode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="OperID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                   &lt;element name="DeptID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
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
@XmlType(name = "QueryInvoicePaymentResult", propOrder = {
    "invoicePaymentInfo"
})
public class QueryInvoicePaymentResult {

    @XmlElement(name = "InvoicePaymentInfo")
    protected List<QueryInvoicePaymentResult.InvoicePaymentInfo> invoicePaymentInfo;

    /**
     * Gets the value of the invoicePaymentInfo property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the invoicePaymentInfo property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getInvoicePaymentInfo().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryInvoicePaymentResult.InvoicePaymentInfo }
     * 
     * 
     */
    public List<QueryInvoicePaymentResult.InvoicePaymentInfo> getInvoicePaymentInfo() {
        if (invoicePaymentInfo == null) {
            invoicePaymentInfo = new ArrayList<QueryInvoicePaymentResult.InvoicePaymentInfo>();
        }
        return this.invoicePaymentInfo;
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
     *         &lt;element name="PaymentTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="PaymentAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="ApplyAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *         &lt;element name="TransID" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="TransType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="ExtPayType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="PaymentMethod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="CardInfo" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="CardPinNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   &lt;element name="CardSequence" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *         &lt;element name="BankInfo" type="{http://cbs.huawei.com/ar/wsservice/arcommon}BankInfo" minOccurs="0"/>
     *         &lt;element name="PayChannelID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="AccessMode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="OperID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *         &lt;element name="DeptID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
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
        "paymentTime",
        "paymentAmount",
        "applyAmount",
        "currencyID",
        "transID",
        "transType",
        "extPayType",
        "paymentMethod",
        "cardInfo",
        "bankInfo",
        "payChannelID",
        "accessMode",
        "status",
        "operID",
        "deptID"
    })
    public static class InvoicePaymentInfo {

        @XmlElement(name = "PaymentTime", required = true)
        protected String paymentTime;
        @XmlElement(name = "PaymentAmount")
        protected long paymentAmount;
        @XmlElement(name = "ApplyAmount")
        protected long applyAmount;
        @XmlElement(name = "CurrencyID", required = true)
        protected BigInteger currencyID;
        @XmlElement(name = "TransID", required = true)
        protected String transID;
        @XmlElement(name = "TransType")
        protected String transType;
        @XmlElement(name = "ExtPayType")
        protected String extPayType;
        @XmlElement(name = "PaymentMethod")
        protected String paymentMethod;
        @XmlElement(name = "CardInfo")
        protected QueryInvoicePaymentResult.InvoicePaymentInfo.CardInfo cardInfo;
        @XmlElement(name = "BankInfo")
        protected BankInfo bankInfo;
        @XmlElement(name = "PayChannelID")
        protected String payChannelID;
        @XmlElement(name = "AccessMode")
        protected String accessMode;
        @XmlElement(name = "Status", required = true)
        protected String status;
        @XmlElement(name = "OperID")
        protected Long operID;
        @XmlElement(name = "DeptID")
        protected Long deptID;

        /**
         * Obtiene el valor de la propiedad paymentTime.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPaymentTime() {
            return paymentTime;
        }

        /**
         * Define el valor de la propiedad paymentTime.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPaymentTime(String value) {
            this.paymentTime = value;
        }

        /**
         * Obtiene el valor de la propiedad paymentAmount.
         * 
         */
        public long getPaymentAmount() {
            return paymentAmount;
        }

        /**
         * Define el valor de la propiedad paymentAmount.
         * 
         */
        public void setPaymentAmount(long value) {
            this.paymentAmount = value;
        }

        /**
         * Obtiene el valor de la propiedad applyAmount.
         * 
         */
        public long getApplyAmount() {
            return applyAmount;
        }

        /**
         * Define el valor de la propiedad applyAmount.
         * 
         */
        public void setApplyAmount(long value) {
            this.applyAmount = value;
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
         * Obtiene el valor de la propiedad transID.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTransID() {
            return transID;
        }

        /**
         * Define el valor de la propiedad transID.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTransID(String value) {
            this.transID = value;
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
         * Obtiene el valor de la propiedad extPayType.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getExtPayType() {
            return extPayType;
        }

        /**
         * Define el valor de la propiedad extPayType.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setExtPayType(String value) {
            this.extPayType = value;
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
         * Obtiene el valor de la propiedad cardInfo.
         * 
         * @return
         *     possible object is
         *     {@link QueryInvoicePaymentResult.InvoicePaymentInfo.CardInfo }
         *     
         */
        public QueryInvoicePaymentResult.InvoicePaymentInfo.CardInfo getCardInfo() {
            return cardInfo;
        }

        /**
         * Define el valor de la propiedad cardInfo.
         * 
         * @param value
         *     allowed object is
         *     {@link QueryInvoicePaymentResult.InvoicePaymentInfo.CardInfo }
         *     
         */
        public void setCardInfo(QueryInvoicePaymentResult.InvoicePaymentInfo.CardInfo value) {
            this.cardInfo = value;
        }

        /**
         * Obtiene el valor de la propiedad bankInfo.
         * 
         * @return
         *     possible object is
         *     {@link BankInfo }
         *     
         */
        public BankInfo getBankInfo() {
            return bankInfo;
        }

        /**
         * Define el valor de la propiedad bankInfo.
         * 
         * @param value
         *     allowed object is
         *     {@link BankInfo }
         *     
         */
        public void setBankInfo(BankInfo value) {
            this.bankInfo = value;
        }

        /**
         * Obtiene el valor de la propiedad payChannelID.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPayChannelID() {
            return payChannelID;
        }

        /**
         * Define el valor de la propiedad payChannelID.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPayChannelID(String value) {
            this.payChannelID = value;
        }

        /**
         * Obtiene el valor de la propiedad accessMode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAccessMode() {
            return accessMode;
        }

        /**
         * Define el valor de la propiedad accessMode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAccessMode(String value) {
            this.accessMode = value;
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
         * Obtiene el valor de la propiedad operID.
         * 
         * @return
         *     possible object is
         *     {@link Long }
         *     
         */
        public Long getOperID() {
            return operID;
        }

        /**
         * Define el valor de la propiedad operID.
         * 
         * @param value
         *     allowed object is
         *     {@link Long }
         *     
         */
        public void setOperID(Long value) {
            this.operID = value;
        }

        /**
         * Obtiene el valor de la propiedad deptID.
         * 
         * @return
         *     possible object is
         *     {@link Long }
         *     
         */
        public Long getDeptID() {
            return deptID;
        }

        /**
         * Define el valor de la propiedad deptID.
         * 
         * @param value
         *     allowed object is
         *     {@link Long }
         *     
         */
        public void setDeptID(Long value) {
            this.deptID = value;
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
         *         &lt;element name="CardPinNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="CardSequence" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
            "cardPinNumber",
            "cardSequence"
        })
        public static class CardInfo {

            @XmlElement(name = "CardPinNumber")
            protected String cardPinNumber;
            @XmlElement(name = "CardSequence")
            protected String cardSequence;

            /**
             * Obtiene el valor de la propiedad cardPinNumber.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCardPinNumber() {
                return cardPinNumber;
            }

            /**
             * Define el valor de la propiedad cardPinNumber.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCardPinNumber(String value) {
                this.cardPinNumber = value;
            }

            /**
             * Obtiene el valor de la propiedad cardSequence.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCardSequence() {
                return cardSequence;
            }

            /**
             * Define el valor de la propiedad cardSequence.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCardSequence(String value) {
                this.cardSequence = value;
            }

        }

    }

}
