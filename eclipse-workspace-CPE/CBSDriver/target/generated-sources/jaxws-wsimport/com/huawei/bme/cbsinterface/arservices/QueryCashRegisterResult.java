
package com.huawei.bme.cbsinterface.arservices;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para QueryCashRegisterResult complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="QueryCashRegisterResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CashRegisterInfo" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="OperID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="CashInfo" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="TotalCashAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="InitAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="AdjustAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="TransfetoSafeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="CashTransactonAmout" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="Transdetail" maxOccurs="unbounded" minOccurs="0">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="TransactionTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="TransactionInfo" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="TotalTransactionAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="TransactionList" maxOccurs="unbounded" minOccurs="0">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="TransactionAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="PaymentMethodID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="Transdetail" maxOccurs="unbounded" minOccurs="0">
 *                                         &lt;complexType>
 *                                           &lt;complexContent>
 *                                             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                               &lt;sequence>
 *                                                 &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                                 &lt;element name="TransactionTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                               &lt;/sequence>
 *                                             &lt;/restriction>
 *                                           &lt;/complexContent>
 *                                         &lt;/complexType>
 *                                       &lt;/element>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="Status">
 *                     &lt;simpleType>
 *                       &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *                         &lt;length value="1"/>
 *                       &lt;/restriction>
 *                     &lt;/simpleType>
 *                   &lt;/element>
 *                   &lt;element name="OpenTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="CloseTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "QueryCashRegisterResult", propOrder = {
    "cashRegisterInfo"
})
public class QueryCashRegisterResult {

    @XmlElement(name = "CashRegisterInfo")
    protected List<QueryCashRegisterResult.CashRegisterInfo> cashRegisterInfo;

    /**
     * Gets the value of the cashRegisterInfo property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the cashRegisterInfo property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getCashRegisterInfo().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryCashRegisterResult.CashRegisterInfo }
     * 
     * 
     */
    public List<QueryCashRegisterResult.CashRegisterInfo> getCashRegisterInfo() {
        if (cashRegisterInfo == null) {
            cashRegisterInfo = new ArrayList<QueryCashRegisterResult.CashRegisterInfo>();
        }
        return this.cashRegisterInfo;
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
     *         &lt;element name="OperID" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="CashInfo" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="TotalCashAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="InitAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="AdjustAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="TransfetoSafeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="CashTransactonAmout" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="Transdetail" maxOccurs="unbounded" minOccurs="0">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="TransactionTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
     *         &lt;element name="TransactionInfo" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="TotalTransactionAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="TransactionList" maxOccurs="unbounded" minOccurs="0">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="TransactionAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="PaymentMethodID" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="Transdetail" maxOccurs="unbounded" minOccurs="0">
     *                               &lt;complexType>
     *                                 &lt;complexContent>
     *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                     &lt;sequence>
     *                                       &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                                       &lt;element name="TransactionTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                     &lt;/sequence>
     *                                   &lt;/restriction>
     *                                 &lt;/complexContent>
     *                               &lt;/complexType>
     *                             &lt;/element>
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
     *         &lt;element name="Status">
     *           &lt;simpleType>
     *             &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string">
     *               &lt;length value="1"/>
     *             &lt;/restriction>
     *           &lt;/simpleType>
     *         &lt;/element>
     *         &lt;element name="OpenTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="CloseTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "operID",
        "currencyID",
        "cashInfo",
        "transactionInfo",
        "status",
        "openTime",
        "closeTime"
    })
    public static class CashRegisterInfo {

        @XmlElement(name = "OperID")
        protected long operID;
        @XmlElement(name = "CurrencyID")
        protected long currencyID;
        @XmlElement(name = "CashInfo")
        protected QueryCashRegisterResult.CashRegisterInfo.CashInfo cashInfo;
        @XmlElement(name = "TransactionInfo")
        protected QueryCashRegisterResult.CashRegisterInfo.TransactionInfo transactionInfo;
        @XmlElement(name = "Status", required = true)
        protected String status;
        @XmlElement(name = "OpenTime", required = true)
        protected String openTime;
        @XmlElement(name = "CloseTime")
        protected String closeTime;

        /**
         * Obtiene el valor de la propiedad operID.
         * 
         */
        public long getOperID() {
            return operID;
        }

        /**
         * Define el valor de la propiedad operID.
         * 
         */
        public void setOperID(long value) {
            this.operID = value;
        }

        /**
         * Obtiene el valor de la propiedad currencyID.
         * 
         */
        public long getCurrencyID() {
            return currencyID;
        }

        /**
         * Define el valor de la propiedad currencyID.
         * 
         */
        public void setCurrencyID(long value) {
            this.currencyID = value;
        }

        /**
         * Obtiene el valor de la propiedad cashInfo.
         * 
         * @return
         *     possible object is
         *     {@link QueryCashRegisterResult.CashRegisterInfo.CashInfo }
         *     
         */
        public QueryCashRegisterResult.CashRegisterInfo.CashInfo getCashInfo() {
            return cashInfo;
        }

        /**
         * Define el valor de la propiedad cashInfo.
         * 
         * @param value
         *     allowed object is
         *     {@link QueryCashRegisterResult.CashRegisterInfo.CashInfo }
         *     
         */
        public void setCashInfo(QueryCashRegisterResult.CashRegisterInfo.CashInfo value) {
            this.cashInfo = value;
        }

        /**
         * Obtiene el valor de la propiedad transactionInfo.
         * 
         * @return
         *     possible object is
         *     {@link QueryCashRegisterResult.CashRegisterInfo.TransactionInfo }
         *     
         */
        public QueryCashRegisterResult.CashRegisterInfo.TransactionInfo getTransactionInfo() {
            return transactionInfo;
        }

        /**
         * Define el valor de la propiedad transactionInfo.
         * 
         * @param value
         *     allowed object is
         *     {@link QueryCashRegisterResult.CashRegisterInfo.TransactionInfo }
         *     
         */
        public void setTransactionInfo(QueryCashRegisterResult.CashRegisterInfo.TransactionInfo value) {
            this.transactionInfo = value;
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
         * Obtiene el valor de la propiedad openTime.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getOpenTime() {
            return openTime;
        }

        /**
         * Define el valor de la propiedad openTime.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setOpenTime(String value) {
            this.openTime = value;
        }

        /**
         * Obtiene el valor de la propiedad closeTime.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCloseTime() {
            return closeTime;
        }

        /**
         * Define el valor de la propiedad closeTime.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCloseTime(String value) {
            this.closeTime = value;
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
         *         &lt;element name="TotalCashAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="InitAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="AdjustAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="TransfetoSafeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="CashTransactonAmout" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="Transdetail" maxOccurs="unbounded" minOccurs="0">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="TransactionTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
            "totalCashAmount",
            "initAmount",
            "adjustAmount",
            "transfetoSafeAmount",
            "cashTransactonAmout",
            "transdetail"
        })
        public static class CashInfo {

            @XmlElement(name = "TotalCashAmount")
            protected long totalCashAmount;
            @XmlElement(name = "InitAmount")
            protected long initAmount;
            @XmlElement(name = "AdjustAmount")
            protected long adjustAmount;
            @XmlElement(name = "TransfetoSafeAmount")
            protected long transfetoSafeAmount;
            @XmlElement(name = "CashTransactonAmout")
            protected long cashTransactonAmout;
            @XmlElement(name = "Transdetail")
            protected List<QueryCashRegisterResult.CashRegisterInfo.CashInfo.Transdetail> transdetail;

            /**
             * Obtiene el valor de la propiedad totalCashAmount.
             * 
             */
            public long getTotalCashAmount() {
                return totalCashAmount;
            }

            /**
             * Define el valor de la propiedad totalCashAmount.
             * 
             */
            public void setTotalCashAmount(long value) {
                this.totalCashAmount = value;
            }

            /**
             * Obtiene el valor de la propiedad initAmount.
             * 
             */
            public long getInitAmount() {
                return initAmount;
            }

            /**
             * Define el valor de la propiedad initAmount.
             * 
             */
            public void setInitAmount(long value) {
                this.initAmount = value;
            }

            /**
             * Obtiene el valor de la propiedad adjustAmount.
             * 
             */
            public long getAdjustAmount() {
                return adjustAmount;
            }

            /**
             * Define el valor de la propiedad adjustAmount.
             * 
             */
            public void setAdjustAmount(long value) {
                this.adjustAmount = value;
            }

            /**
             * Obtiene el valor de la propiedad transfetoSafeAmount.
             * 
             */
            public long getTransfetoSafeAmount() {
                return transfetoSafeAmount;
            }

            /**
             * Define el valor de la propiedad transfetoSafeAmount.
             * 
             */
            public void setTransfetoSafeAmount(long value) {
                this.transfetoSafeAmount = value;
            }

            /**
             * Obtiene el valor de la propiedad cashTransactonAmout.
             * 
             */
            public long getCashTransactonAmout() {
                return cashTransactonAmout;
            }

            /**
             * Define el valor de la propiedad cashTransactonAmout.
             * 
             */
            public void setCashTransactonAmout(long value) {
                this.cashTransactonAmout = value;
            }

            /**
             * Gets the value of the transdetail property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the JAXB object.
             * This is why there is not a <CODE>set</CODE> method for the transdetail property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getTransdetail().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link QueryCashRegisterResult.CashRegisterInfo.CashInfo.Transdetail }
             * 
             * 
             */
            public List<QueryCashRegisterResult.CashRegisterInfo.CashInfo.Transdetail> getTransdetail() {
                if (transdetail == null) {
                    transdetail = new ArrayList<QueryCashRegisterResult.CashRegisterInfo.CashInfo.Transdetail>();
                }
                return this.transdetail;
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
             *         &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="TransactionTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
                "amount",
                "transactionTime"
            })
            public static class Transdetail {

                @XmlElement(name = "Amount")
                protected long amount;
                @XmlElement(name = "TransactionTime", required = true)
                protected String transactionTime;

                /**
                 * Obtiene el valor de la propiedad amount.
                 * 
                 */
                public long getAmount() {
                    return amount;
                }

                /**
                 * Define el valor de la propiedad amount.
                 * 
                 */
                public void setAmount(long value) {
                    this.amount = value;
                }

                /**
                 * Obtiene el valor de la propiedad transactionTime.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTransactionTime() {
                    return transactionTime;
                }

                /**
                 * Define el valor de la propiedad transactionTime.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTransactionTime(String value) {
                    this.transactionTime = value;
                }

            }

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
         *         &lt;element name="TotalTransactionAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="TransactionList" maxOccurs="unbounded" minOccurs="0">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="TransactionAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="PaymentMethodID" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="Transdetail" maxOccurs="unbounded" minOccurs="0">
         *                     &lt;complexType>
         *                       &lt;complexContent>
         *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                           &lt;sequence>
         *                             &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                             &lt;element name="TransactionTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        @XmlType(name = "", propOrder = {
            "totalTransactionAmount",
            "transactionList"
        })
        public static class TransactionInfo {

            @XmlElement(name = "TotalTransactionAmount")
            protected long totalTransactionAmount;
            @XmlElement(name = "TransactionList")
            protected List<QueryCashRegisterResult.CashRegisterInfo.TransactionInfo.TransactionList> transactionList;

            /**
             * Obtiene el valor de la propiedad totalTransactionAmount.
             * 
             */
            public long getTotalTransactionAmount() {
                return totalTransactionAmount;
            }

            /**
             * Define el valor de la propiedad totalTransactionAmount.
             * 
             */
            public void setTotalTransactionAmount(long value) {
                this.totalTransactionAmount = value;
            }

            /**
             * Gets the value of the transactionList property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the JAXB object.
             * This is why there is not a <CODE>set</CODE> method for the transactionList property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getTransactionList().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link QueryCashRegisterResult.CashRegisterInfo.TransactionInfo.TransactionList }
             * 
             * 
             */
            public List<QueryCashRegisterResult.CashRegisterInfo.TransactionInfo.TransactionList> getTransactionList() {
                if (transactionList == null) {
                    transactionList = new ArrayList<QueryCashRegisterResult.CashRegisterInfo.TransactionInfo.TransactionList>();
                }
                return this.transactionList;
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
             *         &lt;element name="TransactionAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="PaymentMethodID" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="Transdetail" maxOccurs="unbounded" minOccurs="0">
             *           &lt;complexType>
             *             &lt;complexContent>
             *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                 &lt;sequence>
             *                   &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *                   &lt;element name="TransactionTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
                "transactionAmount",
                "paymentMethodID",
                "transdetail"
            })
            public static class TransactionList {

                @XmlElement(name = "TransactionAmount")
                protected long transactionAmount;
                @XmlElement(name = "PaymentMethodID")
                protected long paymentMethodID;
                @XmlElement(name = "Transdetail")
                protected List<QueryCashRegisterResult.CashRegisterInfo.TransactionInfo.TransactionList.Transdetail> transdetail;

                /**
                 * Obtiene el valor de la propiedad transactionAmount.
                 * 
                 */
                public long getTransactionAmount() {
                    return transactionAmount;
                }

                /**
                 * Define el valor de la propiedad transactionAmount.
                 * 
                 */
                public void setTransactionAmount(long value) {
                    this.transactionAmount = value;
                }

                /**
                 * Obtiene el valor de la propiedad paymentMethodID.
                 * 
                 */
                public long getPaymentMethodID() {
                    return paymentMethodID;
                }

                /**
                 * Define el valor de la propiedad paymentMethodID.
                 * 
                 */
                public void setPaymentMethodID(long value) {
                    this.paymentMethodID = value;
                }

                /**
                 * Gets the value of the transdetail property.
                 * 
                 * <p>
                 * This accessor method returns a reference to the live list,
                 * not a snapshot. Therefore any modification you make to the
                 * returned list will be present inside the JAXB object.
                 * This is why there is not a <CODE>set</CODE> method for the transdetail property.
                 * 
                 * <p>
                 * For example, to add a new item, do as follows:
                 * <pre>
                 *    getTransdetail().add(newItem);
                 * </pre>
                 * 
                 * 
                 * <p>
                 * Objects of the following type(s) are allowed in the list
                 * {@link QueryCashRegisterResult.CashRegisterInfo.TransactionInfo.TransactionList.Transdetail }
                 * 
                 * 
                 */
                public List<QueryCashRegisterResult.CashRegisterInfo.TransactionInfo.TransactionList.Transdetail> getTransdetail() {
                    if (transdetail == null) {
                        transdetail = new ArrayList<QueryCashRegisterResult.CashRegisterInfo.TransactionInfo.TransactionList.Transdetail>();
                    }
                    return this.transdetail;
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
                 *         &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
                 *         &lt;element name="TransactionTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
                    "amount",
                    "transactionTime"
                })
                public static class Transdetail {

                    @XmlElement(name = "Amount")
                    protected long amount;
                    @XmlElement(name = "TransactionTime", required = true)
                    protected String transactionTime;

                    /**
                     * Obtiene el valor de la propiedad amount.
                     * 
                     */
                    public long getAmount() {
                        return amount;
                    }

                    /**
                     * Define el valor de la propiedad amount.
                     * 
                     */
                    public void setAmount(long value) {
                        this.amount = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad transactionTime.
                     * 
                     * @return
                     *     possible object is
                     *     {@link String }
                     *     
                     */
                    public String getTransactionTime() {
                        return transactionTime;
                    }

                    /**
                     * Define el valor de la propiedad transactionTime.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link String }
                     *     
                     */
                    public void setTransactionTime(String value) {
                        this.transactionTime = value;
                    }

                }

            }

        }

    }

}
