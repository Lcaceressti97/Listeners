
package com.huawei.bme.cbsinterface.arservices;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.huawei.cbs.ar.wsservice.arcommon.AcctBalance;


/**
 * <p>Clase Java para QueryBalanceResult complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="QueryBalanceResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="AcctList" maxOccurs="2">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="AcctKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="BalanceResult" type="{http://cbs.huawei.com/ar/wsservice/arcommon}AcctBalance" maxOccurs="unbounded"/>
 *                   &lt;element name="OutStandingList" maxOccurs="unbounded" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="BillCycleID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="BillCycleBeginTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="BillCycleEndTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="DueDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="OutStandingDetail" maxOccurs="unbounded">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="OutStandingAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
 *                   &lt;element name="AccountCredit" maxOccurs="unbounded" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="CreditLimitType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             &lt;element name="CreditLimitTypeName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             &lt;element name="TotalCreditAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="TotalUsageAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="TotalRemainAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                             &lt;element name="CreditAmountInfo" maxOccurs="unbounded" minOccurs="0">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="CreditInstID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="LimitClass" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="EffectiveTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="ExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "QueryBalanceResult", propOrder = {
    "acctList"
})
public class QueryBalanceResult {

    @XmlElement(name = "AcctList", required = true)
    protected List<QueryBalanceResult.AcctList> acctList;

    /**
     * Gets the value of the acctList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the acctList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAcctList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryBalanceResult.AcctList }
     * 
     * 
     */
    public List<QueryBalanceResult.AcctList> getAcctList() {
        if (acctList == null) {
            acctList = new ArrayList<QueryBalanceResult.AcctList>();
        }
        return this.acctList;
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
     *         &lt;element name="BalanceResult" type="{http://cbs.huawei.com/ar/wsservice/arcommon}AcctBalance" maxOccurs="unbounded"/>
     *         &lt;element name="OutStandingList" maxOccurs="unbounded" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="BillCycleID" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="BillCycleBeginTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="BillCycleEndTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="DueDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="OutStandingDetail" maxOccurs="unbounded">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="OutStandingAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
     *         &lt;element name="AccountCredit" maxOccurs="unbounded" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="CreditLimitType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   &lt;element name="CreditLimitTypeName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   &lt;element name="TotalCreditAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="TotalUsageAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="TotalRemainAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                   &lt;element name="CreditAmountInfo" maxOccurs="unbounded" minOccurs="0">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="CreditInstID" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="LimitClass" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="EffectiveTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="ExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        "acctKey",
        "balanceResult",
        "outStandingList",
        "accountCredit"
    })
    public static class AcctList {

        @XmlElement(name = "AcctKey", required = true)
        protected String acctKey;
        @XmlElement(name = "BalanceResult", required = true)
        protected List<AcctBalance> balanceResult;
        @XmlElement(name = "OutStandingList")
        protected List<QueryBalanceResult.AcctList.OutStandingList> outStandingList;
        @XmlElement(name = "AccountCredit")
        protected List<QueryBalanceResult.AcctList.AccountCredit> accountCredit;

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
         * Gets the value of the balanceResult property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the balanceResult property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getBalanceResult().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link AcctBalance }
         * 
         * 
         */
        public List<AcctBalance> getBalanceResult() {
            if (balanceResult == null) {
                balanceResult = new ArrayList<AcctBalance>();
            }
            return this.balanceResult;
        }

        /**
         * Gets the value of the outStandingList property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the outStandingList property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getOutStandingList().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link QueryBalanceResult.AcctList.OutStandingList }
         * 
         * 
         */
        public List<QueryBalanceResult.AcctList.OutStandingList> getOutStandingList() {
            if (outStandingList == null) {
                outStandingList = new ArrayList<QueryBalanceResult.AcctList.OutStandingList>();
            }
            return this.outStandingList;
        }

        /**
         * Gets the value of the accountCredit property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the accountCredit property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getAccountCredit().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link QueryBalanceResult.AcctList.AccountCredit }
         * 
         * 
         */
        public List<QueryBalanceResult.AcctList.AccountCredit> getAccountCredit() {
            if (accountCredit == null) {
                accountCredit = new ArrayList<QueryBalanceResult.AcctList.AccountCredit>();
            }
            return this.accountCredit;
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
         *         &lt;element name="CreditLimitType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="CreditLimitTypeName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="TotalCreditAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="TotalUsageAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="TotalRemainAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *         &lt;element name="CreditAmountInfo" maxOccurs="unbounded" minOccurs="0">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="CreditInstID" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="LimitClass" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="EffectiveTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="ExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
            "creditLimitType",
            "creditLimitTypeName",
            "totalCreditAmount",
            "totalUsageAmount",
            "totalRemainAmount",
            "currencyID",
            "creditAmountInfo"
        })
        public static class AccountCredit {

            @XmlElement(name = "CreditLimitType")
            protected String creditLimitType;
            @XmlElement(name = "CreditLimitTypeName")
            protected String creditLimitTypeName;
            @XmlElement(name = "TotalCreditAmount")
            protected long totalCreditAmount;
            @XmlElement(name = "TotalUsageAmount")
            protected long totalUsageAmount;
            @XmlElement(name = "TotalRemainAmount")
            protected long totalRemainAmount;
            @XmlElement(name = "CurrencyID", required = true)
            protected BigInteger currencyID;
            @XmlElement(name = "CreditAmountInfo")
            protected List<QueryBalanceResult.AcctList.AccountCredit.CreditAmountInfo> creditAmountInfo;

            /**
             * Obtiene el valor de la propiedad creditLimitType.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCreditLimitType() {
                return creditLimitType;
            }

            /**
             * Define el valor de la propiedad creditLimitType.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCreditLimitType(String value) {
                this.creditLimitType = value;
            }

            /**
             * Obtiene el valor de la propiedad creditLimitTypeName.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCreditLimitTypeName() {
                return creditLimitTypeName;
            }

            /**
             * Define el valor de la propiedad creditLimitTypeName.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCreditLimitTypeName(String value) {
                this.creditLimitTypeName = value;
            }

            /**
             * Obtiene el valor de la propiedad totalCreditAmount.
             * 
             */
            public long getTotalCreditAmount() {
                return totalCreditAmount;
            }

            /**
             * Define el valor de la propiedad totalCreditAmount.
             * 
             */
            public void setTotalCreditAmount(long value) {
                this.totalCreditAmount = value;
            }

            /**
             * Obtiene el valor de la propiedad totalUsageAmount.
             * 
             */
            public long getTotalUsageAmount() {
                return totalUsageAmount;
            }

            /**
             * Define el valor de la propiedad totalUsageAmount.
             * 
             */
            public void setTotalUsageAmount(long value) {
                this.totalUsageAmount = value;
            }

            /**
             * Obtiene el valor de la propiedad totalRemainAmount.
             * 
             */
            public long getTotalRemainAmount() {
                return totalRemainAmount;
            }

            /**
             * Define el valor de la propiedad totalRemainAmount.
             * 
             */
            public void setTotalRemainAmount(long value) {
                this.totalRemainAmount = value;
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
             * Gets the value of the creditAmountInfo property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the JAXB object.
             * This is why there is not a <CODE>set</CODE> method for the creditAmountInfo property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getCreditAmountInfo().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link QueryBalanceResult.AcctList.AccountCredit.CreditAmountInfo }
             * 
             * 
             */
            public List<QueryBalanceResult.AcctList.AccountCredit.CreditAmountInfo> getCreditAmountInfo() {
                if (creditAmountInfo == null) {
                    creditAmountInfo = new ArrayList<QueryBalanceResult.AcctList.AccountCredit.CreditAmountInfo>();
                }
                return this.creditAmountInfo;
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
             *         &lt;element name="CreditInstID" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="LimitClass" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="EffectiveTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="ExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
                "creditInstID",
                "limitClass",
                "amount",
                "effectiveTime",
                "expireTime"
            })
            public static class CreditAmountInfo {

                @XmlElement(name = "CreditInstID")
                protected long creditInstID;
                @XmlElement(name = "LimitClass", required = true)
                protected String limitClass;
                @XmlElement(name = "Amount")
                protected long amount;
                @XmlElement(name = "EffectiveTime", required = true)
                protected String effectiveTime;
                @XmlElement(name = "ExpireTime", required = true)
                protected String expireTime;

                /**
                 * Obtiene el valor de la propiedad creditInstID.
                 * 
                 */
                public long getCreditInstID() {
                    return creditInstID;
                }

                /**
                 * Define el valor de la propiedad creditInstID.
                 * 
                 */
                public void setCreditInstID(long value) {
                    this.creditInstID = value;
                }

                /**
                 * Obtiene el valor de la propiedad limitClass.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getLimitClass() {
                    return limitClass;
                }

                /**
                 * Define el valor de la propiedad limitClass.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setLimitClass(String value) {
                    this.limitClass = value;
                }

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
                 * Obtiene el valor de la propiedad effectiveTime.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getEffectiveTime() {
                    return effectiveTime;
                }

                /**
                 * Define el valor de la propiedad effectiveTime.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setEffectiveTime(String value) {
                    this.effectiveTime = value;
                }

                /**
                 * Obtiene el valor de la propiedad expireTime.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getExpireTime() {
                    return expireTime;
                }

                /**
                 * Define el valor de la propiedad expireTime.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setExpireTime(String value) {
                    this.expireTime = value;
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
         *         &lt;element name="BillCycleID" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="BillCycleBeginTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="BillCycleEndTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="DueDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="OutStandingDetail" maxOccurs="unbounded">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="OutStandingAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
            "billCycleID",
            "billCycleBeginTime",
            "billCycleEndTime",
            "dueDate",
            "outStandingDetail"
        })
        public static class OutStandingList {

            @XmlElement(name = "BillCycleID", required = true)
            protected String billCycleID;
            @XmlElement(name = "BillCycleBeginTime", required = true)
            protected String billCycleBeginTime;
            @XmlElement(name = "BillCycleEndTime", required = true)
            protected String billCycleEndTime;
            @XmlElement(name = "DueDate", required = true)
            protected String dueDate;
            @XmlElement(name = "OutStandingDetail", required = true)
            protected List<QueryBalanceResult.AcctList.OutStandingList.OutStandingDetail> outStandingDetail;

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
             * Gets the value of the outStandingDetail property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the JAXB object.
             * This is why there is not a <CODE>set</CODE> method for the outStandingDetail property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getOutStandingDetail().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link QueryBalanceResult.AcctList.OutStandingList.OutStandingDetail }
             * 
             * 
             */
            public List<QueryBalanceResult.AcctList.OutStandingList.OutStandingDetail> getOutStandingDetail() {
                if (outStandingDetail == null) {
                    outStandingDetail = new ArrayList<QueryBalanceResult.AcctList.OutStandingList.OutStandingDetail>();
                }
                return this.outStandingDetail;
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
             *         &lt;element name="OutStandingAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
                "outStandingAmount",
                "currencyID"
            })
            public static class OutStandingDetail {

                @XmlElement(name = "OutStandingAmount")
                protected long outStandingAmount;
                @XmlElement(name = "CurrencyID", required = true)
                protected BigInteger currencyID;

                /**
                 * Obtiene el valor de la propiedad outStandingAmount.
                 * 
                 */
                public long getOutStandingAmount() {
                    return outStandingAmount;
                }

                /**
                 * Define el valor de la propiedad outStandingAmount.
                 * 
                 */
                public void setOutStandingAmount(long value) {
                    this.outStandingAmount = value;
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

            }

        }

    }

}
