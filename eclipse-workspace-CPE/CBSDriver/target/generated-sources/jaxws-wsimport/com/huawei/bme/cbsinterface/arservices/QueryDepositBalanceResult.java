
package com.huawei.bme.cbsinterface.arservices;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para QueryDepositBalanceResult complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="QueryDepositBalanceResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="DepositBalanceList" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="AcctKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="CreditID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="DepositType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="InitialAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                   &lt;element name="DepositOrigin" maxOccurs="unbounded" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="TransID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="PaymentMethod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             &lt;element name="PayChannelID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="OperID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                             &lt;element name="DeptID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                             &lt;element name="EntryDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
@XmlType(name = "QueryDepositBalanceResult", propOrder = {
    "depositBalanceList"
})
public class QueryDepositBalanceResult {

    @XmlElement(name = "DepositBalanceList")
    protected List<QueryDepositBalanceResult.DepositBalanceList> depositBalanceList;

    /**
     * Gets the value of the depositBalanceList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the depositBalanceList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDepositBalanceList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryDepositBalanceResult.DepositBalanceList }
     * 
     * 
     */
    public List<QueryDepositBalanceResult.DepositBalanceList> getDepositBalanceList() {
        if (depositBalanceList == null) {
            depositBalanceList = new ArrayList<QueryDepositBalanceResult.DepositBalanceList>();
        }
        return this.depositBalanceList;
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
     *         &lt;element name="CreditID" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="DepositType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="InitialAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *         &lt;element name="DepositOrigin" maxOccurs="unbounded" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="TransID" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="PaymentMethod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   &lt;element name="PayChannelID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="OperID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                   &lt;element name="DeptID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                   &lt;element name="EntryDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        "creditID",
        "depositType",
        "amount",
        "initialAmount",
        "currencyID",
        "depositOrigin"
    })
    public static class DepositBalanceList {

        @XmlElement(name = "AcctKey", required = true)
        protected String acctKey;
        @XmlElement(name = "CreditID", required = true)
        protected String creditID;
        @XmlElement(name = "DepositType", required = true)
        protected String depositType;
        @XmlElement(name = "Amount")
        protected long amount;
        @XmlElement(name = "InitialAmount")
        protected long initialAmount;
        @XmlElement(name = "CurrencyID", required = true)
        protected BigInteger currencyID;
        @XmlElement(name = "DepositOrigin")
        protected List<QueryDepositBalanceResult.DepositBalanceList.DepositOrigin> depositOrigin;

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
         * Obtiene el valor de la propiedad creditID.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCreditID() {
            return creditID;
        }

        /**
         * Define el valor de la propiedad creditID.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCreditID(String value) {
            this.creditID = value;
        }

        /**
         * Obtiene el valor de la propiedad depositType.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getDepositType() {
            return depositType;
        }

        /**
         * Define el valor de la propiedad depositType.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setDepositType(String value) {
            this.depositType = value;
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
         * Obtiene el valor de la propiedad initialAmount.
         * 
         */
        public long getInitialAmount() {
            return initialAmount;
        }

        /**
         * Define el valor de la propiedad initialAmount.
         * 
         */
        public void setInitialAmount(long value) {
            this.initialAmount = value;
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
         * Gets the value of the depositOrigin property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the depositOrigin property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getDepositOrigin().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link QueryDepositBalanceResult.DepositBalanceList.DepositOrigin }
         * 
         * 
         */
        public List<QueryDepositBalanceResult.DepositBalanceList.DepositOrigin> getDepositOrigin() {
            if (depositOrigin == null) {
                depositOrigin = new ArrayList<QueryDepositBalanceResult.DepositBalanceList.DepositOrigin>();
            }
            return this.depositOrigin;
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
         *         &lt;element name="TransID" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="PaymentMethod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="PayChannelID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="OperID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="DeptID" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *         &lt;element name="EntryDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
            "transID",
            "paymentMethod",
            "payChannelID",
            "amount",
            "operID",
            "deptID",
            "entryDate"
        })
        public static class DepositOrigin {

            @XmlElement(name = "TransID", required = true)
            protected String transID;
            @XmlElement(name = "PaymentMethod")
            protected String paymentMethod;
            @XmlElement(name = "PayChannelID")
            protected String payChannelID;
            @XmlElement(name = "Amount")
            protected long amount;
            @XmlElement(name = "OperID")
            protected Long operID;
            @XmlElement(name = "DeptID")
            protected Long deptID;
            @XmlElement(name = "EntryDate", required = true)
            protected String entryDate;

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
             * Obtiene el valor de la propiedad entryDate.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEntryDate() {
                return entryDate;
            }

            /**
             * Define el valor de la propiedad entryDate.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEntryDate(String value) {
                this.entryDate = value;
            }

        }

    }

}
