
package com.huawei.bme.cbsinterface.arservices;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.huawei.cbs.ar.wsservice.arcommon.BalanceChgInfo;
import com.huawei.cbs.ar.wsservice.arcommon.LoanChgInfo;


/**
 * <p>Clase Java para TransferBalanceResult complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="TransferBalanceResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Transferor" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="BalanceChgInfo" type="{http://cbs.huawei.com/ar/wsservice/arcommon}BalanceChgInfo" maxOccurs="unbounded"/>
 *                   &lt;element name="HandlingChargeAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                   &lt;element name="LifeCycleChgInfo" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="OldLifeCycleStatus" maxOccurs="unbounded">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="StatusName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="StatusExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="StatusIndex" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="NewLifeCycleStatus" maxOccurs="unbounded">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="StatusName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="StatusExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="StatusIndex" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="ChgValidity" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
 *         &lt;element name="Transferee" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="BalanceChgInfo" type="{http://cbs.huawei.com/ar/wsservice/arcommon}BalanceChgInfo" maxOccurs="unbounded"/>
 *                   &lt;element name="HandlingChargeAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                   &lt;element name="LoanChgInfo" type="{http://cbs.huawei.com/ar/wsservice/arcommon}LoanChgInfo" minOccurs="0"/>
 *                   &lt;element name="LifeCycleChgInfo" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="OldLifeCycleStatus" maxOccurs="unbounded">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="StatusName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="StatusExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="StatusIndex" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="NewLifeCycleStatus" maxOccurs="unbounded">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="StatusName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="StatusExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="StatusIndex" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="ChgValidity" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
@XmlType(name = "TransferBalanceResult", propOrder = {
    "transferor",
    "transferee"
})
public class TransferBalanceResult {

    @XmlElement(name = "Transferor")
    protected TransferBalanceResult.Transferor transferor;
    @XmlElement(name = "Transferee")
    protected TransferBalanceResult.Transferee transferee;

    /**
     * Obtiene el valor de la propiedad transferor.
     * 
     * @return
     *     possible object is
     *     {@link TransferBalanceResult.Transferor }
     *     
     */
    public TransferBalanceResult.Transferor getTransferor() {
        return transferor;
    }

    /**
     * Define el valor de la propiedad transferor.
     * 
     * @param value
     *     allowed object is
     *     {@link TransferBalanceResult.Transferor }
     *     
     */
    public void setTransferor(TransferBalanceResult.Transferor value) {
        this.transferor = value;
    }

    /**
     * Obtiene el valor de la propiedad transferee.
     * 
     * @return
     *     possible object is
     *     {@link TransferBalanceResult.Transferee }
     *     
     */
    public TransferBalanceResult.Transferee getTransferee() {
        return transferee;
    }

    /**
     * Define el valor de la propiedad transferee.
     * 
     * @param value
     *     allowed object is
     *     {@link TransferBalanceResult.Transferee }
     *     
     */
    public void setTransferee(TransferBalanceResult.Transferee value) {
        this.transferee = value;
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
     *         &lt;element name="BalanceChgInfo" type="{http://cbs.huawei.com/ar/wsservice/arcommon}BalanceChgInfo" maxOccurs="unbounded"/>
     *         &lt;element name="HandlingChargeAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *         &lt;element name="LoanChgInfo" type="{http://cbs.huawei.com/ar/wsservice/arcommon}LoanChgInfo" minOccurs="0"/>
     *         &lt;element name="LifeCycleChgInfo" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="OldLifeCycleStatus" maxOccurs="unbounded">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="StatusName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="StatusExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="StatusIndex" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="NewLifeCycleStatus" maxOccurs="unbounded">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="StatusName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="StatusExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="StatusIndex" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="ChgValidity" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
        "balanceChgInfo",
        "handlingChargeAmt",
        "currencyID",
        "loanChgInfo",
        "lifeCycleChgInfo"
    })
    public static class Transferee {

        @XmlElement(name = "BalanceChgInfo", required = true)
        protected List<BalanceChgInfo> balanceChgInfo;
        @XmlElement(name = "HandlingChargeAmt")
        protected Long handlingChargeAmt;
        @XmlElement(name = "CurrencyID")
        protected BigInteger currencyID;
        @XmlElement(name = "LoanChgInfo")
        protected LoanChgInfo loanChgInfo;
        @XmlElement(name = "LifeCycleChgInfo")
        protected TransferBalanceResult.Transferee.LifeCycleChgInfo lifeCycleChgInfo;

        /**
         * Gets the value of the balanceChgInfo property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the balanceChgInfo property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getBalanceChgInfo().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link BalanceChgInfo }
         * 
         * 
         */
        public List<BalanceChgInfo> getBalanceChgInfo() {
            if (balanceChgInfo == null) {
                balanceChgInfo = new ArrayList<BalanceChgInfo>();
            }
            return this.balanceChgInfo;
        }

        /**
         * Obtiene el valor de la propiedad handlingChargeAmt.
         * 
         * @return
         *     possible object is
         *     {@link Long }
         *     
         */
        public Long getHandlingChargeAmt() {
            return handlingChargeAmt;
        }

        /**
         * Define el valor de la propiedad handlingChargeAmt.
         * 
         * @param value
         *     allowed object is
         *     {@link Long }
         *     
         */
        public void setHandlingChargeAmt(Long value) {
            this.handlingChargeAmt = value;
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
         * Obtiene el valor de la propiedad loanChgInfo.
         * 
         * @return
         *     possible object is
         *     {@link LoanChgInfo }
         *     
         */
        public LoanChgInfo getLoanChgInfo() {
            return loanChgInfo;
        }

        /**
         * Define el valor de la propiedad loanChgInfo.
         * 
         * @param value
         *     allowed object is
         *     {@link LoanChgInfo }
         *     
         */
        public void setLoanChgInfo(LoanChgInfo value) {
            this.loanChgInfo = value;
        }

        /**
         * Obtiene el valor de la propiedad lifeCycleChgInfo.
         * 
         * @return
         *     possible object is
         *     {@link TransferBalanceResult.Transferee.LifeCycleChgInfo }
         *     
         */
        public TransferBalanceResult.Transferee.LifeCycleChgInfo getLifeCycleChgInfo() {
            return lifeCycleChgInfo;
        }

        /**
         * Define el valor de la propiedad lifeCycleChgInfo.
         * 
         * @param value
         *     allowed object is
         *     {@link TransferBalanceResult.Transferee.LifeCycleChgInfo }
         *     
         */
        public void setLifeCycleChgInfo(TransferBalanceResult.Transferee.LifeCycleChgInfo value) {
            this.lifeCycleChgInfo = value;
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
         *         &lt;element name="OldLifeCycleStatus" maxOccurs="unbounded">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="StatusName" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="StatusExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="StatusIndex" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="NewLifeCycleStatus" maxOccurs="unbounded">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="StatusName" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="StatusExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="StatusIndex" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="ChgValidity" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
            "oldLifeCycleStatus",
            "newLifeCycleStatus",
            "chgValidity"
        })
        public static class LifeCycleChgInfo {

            @XmlElement(name = "OldLifeCycleStatus", required = true)
            protected List<TransferBalanceResult.Transferee.LifeCycleChgInfo.OldLifeCycleStatus> oldLifeCycleStatus;
            @XmlElement(name = "NewLifeCycleStatus", required = true)
            protected List<TransferBalanceResult.Transferee.LifeCycleChgInfo.NewLifeCycleStatus> newLifeCycleStatus;
            @XmlElement(name = "ChgValidity", required = true)
            protected BigInteger chgValidity;

            /**
             * Gets the value of the oldLifeCycleStatus property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the JAXB object.
             * This is why there is not a <CODE>set</CODE> method for the oldLifeCycleStatus property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getOldLifeCycleStatus().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link TransferBalanceResult.Transferee.LifeCycleChgInfo.OldLifeCycleStatus }
             * 
             * 
             */
            public List<TransferBalanceResult.Transferee.LifeCycleChgInfo.OldLifeCycleStatus> getOldLifeCycleStatus() {
                if (oldLifeCycleStatus == null) {
                    oldLifeCycleStatus = new ArrayList<TransferBalanceResult.Transferee.LifeCycleChgInfo.OldLifeCycleStatus>();
                }
                return this.oldLifeCycleStatus;
            }

            /**
             * Gets the value of the newLifeCycleStatus property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the JAXB object.
             * This is why there is not a <CODE>set</CODE> method for the newLifeCycleStatus property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getNewLifeCycleStatus().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link TransferBalanceResult.Transferee.LifeCycleChgInfo.NewLifeCycleStatus }
             * 
             * 
             */
            public List<TransferBalanceResult.Transferee.LifeCycleChgInfo.NewLifeCycleStatus> getNewLifeCycleStatus() {
                if (newLifeCycleStatus == null) {
                    newLifeCycleStatus = new ArrayList<TransferBalanceResult.Transferee.LifeCycleChgInfo.NewLifeCycleStatus>();
                }
                return this.newLifeCycleStatus;
            }

            /**
             * Obtiene el valor de la propiedad chgValidity.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getChgValidity() {
                return chgValidity;
            }

            /**
             * Define el valor de la propiedad chgValidity.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setChgValidity(BigInteger value) {
                this.chgValidity = value;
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
             *         &lt;element name="StatusName" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="StatusExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="StatusIndex" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
                "statusName",
                "statusExpireTime",
                "statusIndex"
            })
            public static class NewLifeCycleStatus {

                @XmlElement(name = "StatusName", required = true)
                protected String statusName;
                @XmlElement(name = "StatusExpireTime", required = true)
                protected String statusExpireTime;
                @XmlElement(name = "StatusIndex", required = true)
                protected String statusIndex;

                /**
                 * Obtiene el valor de la propiedad statusName.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getStatusName() {
                    return statusName;
                }

                /**
                 * Define el valor de la propiedad statusName.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setStatusName(String value) {
                    this.statusName = value;
                }

                /**
                 * Obtiene el valor de la propiedad statusExpireTime.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getStatusExpireTime() {
                    return statusExpireTime;
                }

                /**
                 * Define el valor de la propiedad statusExpireTime.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setStatusExpireTime(String value) {
                    this.statusExpireTime = value;
                }

                /**
                 * Obtiene el valor de la propiedad statusIndex.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getStatusIndex() {
                    return statusIndex;
                }

                /**
                 * Define el valor de la propiedad statusIndex.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setStatusIndex(String value) {
                    this.statusIndex = value;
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
             *         &lt;element name="StatusName" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="StatusExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="StatusIndex" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
                "statusName",
                "statusExpireTime",
                "statusIndex"
            })
            public static class OldLifeCycleStatus {

                @XmlElement(name = "StatusName", required = true)
                protected String statusName;
                @XmlElement(name = "StatusExpireTime", required = true)
                protected String statusExpireTime;
                @XmlElement(name = "StatusIndex", required = true)
                protected String statusIndex;

                /**
                 * Obtiene el valor de la propiedad statusName.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getStatusName() {
                    return statusName;
                }

                /**
                 * Define el valor de la propiedad statusName.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setStatusName(String value) {
                    this.statusName = value;
                }

                /**
                 * Obtiene el valor de la propiedad statusExpireTime.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getStatusExpireTime() {
                    return statusExpireTime;
                }

                /**
                 * Define el valor de la propiedad statusExpireTime.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setStatusExpireTime(String value) {
                    this.statusExpireTime = value;
                }

                /**
                 * Obtiene el valor de la propiedad statusIndex.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getStatusIndex() {
                    return statusIndex;
                }

                /**
                 * Define el valor de la propiedad statusIndex.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setStatusIndex(String value) {
                    this.statusIndex = value;
                }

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
     *         &lt;element name="BalanceChgInfo" type="{http://cbs.huawei.com/ar/wsservice/arcommon}BalanceChgInfo" maxOccurs="unbounded"/>
     *         &lt;element name="HandlingChargeAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *         &lt;element name="LifeCycleChgInfo" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="OldLifeCycleStatus" maxOccurs="unbounded">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="StatusName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="StatusExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="StatusIndex" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="NewLifeCycleStatus" maxOccurs="unbounded">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="StatusName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="StatusExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="StatusIndex" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="ChgValidity" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
        "balanceChgInfo",
        "handlingChargeAmt",
        "currencyID",
        "lifeCycleChgInfo"
    })
    public static class Transferor {

        @XmlElement(name = "BalanceChgInfo", required = true)
        protected List<BalanceChgInfo> balanceChgInfo;
        @XmlElement(name = "HandlingChargeAmt")
        protected Long handlingChargeAmt;
        @XmlElement(name = "CurrencyID")
        protected BigInteger currencyID;
        @XmlElement(name = "LifeCycleChgInfo")
        protected TransferBalanceResult.Transferor.LifeCycleChgInfo lifeCycleChgInfo;

        /**
         * Gets the value of the balanceChgInfo property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the balanceChgInfo property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getBalanceChgInfo().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link BalanceChgInfo }
         * 
         * 
         */
        public List<BalanceChgInfo> getBalanceChgInfo() {
            if (balanceChgInfo == null) {
                balanceChgInfo = new ArrayList<BalanceChgInfo>();
            }
            return this.balanceChgInfo;
        }

        /**
         * Obtiene el valor de la propiedad handlingChargeAmt.
         * 
         * @return
         *     possible object is
         *     {@link Long }
         *     
         */
        public Long getHandlingChargeAmt() {
            return handlingChargeAmt;
        }

        /**
         * Define el valor de la propiedad handlingChargeAmt.
         * 
         * @param value
         *     allowed object is
         *     {@link Long }
         *     
         */
        public void setHandlingChargeAmt(Long value) {
            this.handlingChargeAmt = value;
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
         * Obtiene el valor de la propiedad lifeCycleChgInfo.
         * 
         * @return
         *     possible object is
         *     {@link TransferBalanceResult.Transferor.LifeCycleChgInfo }
         *     
         */
        public TransferBalanceResult.Transferor.LifeCycleChgInfo getLifeCycleChgInfo() {
            return lifeCycleChgInfo;
        }

        /**
         * Define el valor de la propiedad lifeCycleChgInfo.
         * 
         * @param value
         *     allowed object is
         *     {@link TransferBalanceResult.Transferor.LifeCycleChgInfo }
         *     
         */
        public void setLifeCycleChgInfo(TransferBalanceResult.Transferor.LifeCycleChgInfo value) {
            this.lifeCycleChgInfo = value;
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
         *         &lt;element name="OldLifeCycleStatus" maxOccurs="unbounded">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="StatusName" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="StatusExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="StatusIndex" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="NewLifeCycleStatus" maxOccurs="unbounded">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="StatusName" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="StatusExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="StatusIndex" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="ChgValidity" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
            "oldLifeCycleStatus",
            "newLifeCycleStatus",
            "chgValidity"
        })
        public static class LifeCycleChgInfo {

            @XmlElement(name = "OldLifeCycleStatus", required = true)
            protected List<TransferBalanceResult.Transferor.LifeCycleChgInfo.OldLifeCycleStatus> oldLifeCycleStatus;
            @XmlElement(name = "NewLifeCycleStatus", required = true)
            protected List<TransferBalanceResult.Transferor.LifeCycleChgInfo.NewLifeCycleStatus> newLifeCycleStatus;
            @XmlElement(name = "ChgValidity", required = true)
            protected BigInteger chgValidity;

            /**
             * Gets the value of the oldLifeCycleStatus property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the JAXB object.
             * This is why there is not a <CODE>set</CODE> method for the oldLifeCycleStatus property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getOldLifeCycleStatus().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link TransferBalanceResult.Transferor.LifeCycleChgInfo.OldLifeCycleStatus }
             * 
             * 
             */
            public List<TransferBalanceResult.Transferor.LifeCycleChgInfo.OldLifeCycleStatus> getOldLifeCycleStatus() {
                if (oldLifeCycleStatus == null) {
                    oldLifeCycleStatus = new ArrayList<TransferBalanceResult.Transferor.LifeCycleChgInfo.OldLifeCycleStatus>();
                }
                return this.oldLifeCycleStatus;
            }

            /**
             * Gets the value of the newLifeCycleStatus property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the JAXB object.
             * This is why there is not a <CODE>set</CODE> method for the newLifeCycleStatus property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getNewLifeCycleStatus().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link TransferBalanceResult.Transferor.LifeCycleChgInfo.NewLifeCycleStatus }
             * 
             * 
             */
            public List<TransferBalanceResult.Transferor.LifeCycleChgInfo.NewLifeCycleStatus> getNewLifeCycleStatus() {
                if (newLifeCycleStatus == null) {
                    newLifeCycleStatus = new ArrayList<TransferBalanceResult.Transferor.LifeCycleChgInfo.NewLifeCycleStatus>();
                }
                return this.newLifeCycleStatus;
            }

            /**
             * Obtiene el valor de la propiedad chgValidity.
             * 
             * @return
             *     possible object is
             *     {@link BigInteger }
             *     
             */
            public BigInteger getChgValidity() {
                return chgValidity;
            }

            /**
             * Define el valor de la propiedad chgValidity.
             * 
             * @param value
             *     allowed object is
             *     {@link BigInteger }
             *     
             */
            public void setChgValidity(BigInteger value) {
                this.chgValidity = value;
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
             *         &lt;element name="StatusName" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="StatusExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="StatusIndex" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
                "statusName",
                "statusExpireTime",
                "statusIndex"
            })
            public static class NewLifeCycleStatus {

                @XmlElement(name = "StatusName", required = true)
                protected String statusName;
                @XmlElement(name = "StatusExpireTime", required = true)
                protected String statusExpireTime;
                @XmlElement(name = "StatusIndex", required = true)
                protected String statusIndex;

                /**
                 * Obtiene el valor de la propiedad statusName.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getStatusName() {
                    return statusName;
                }

                /**
                 * Define el valor de la propiedad statusName.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setStatusName(String value) {
                    this.statusName = value;
                }

                /**
                 * Obtiene el valor de la propiedad statusExpireTime.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getStatusExpireTime() {
                    return statusExpireTime;
                }

                /**
                 * Define el valor de la propiedad statusExpireTime.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setStatusExpireTime(String value) {
                    this.statusExpireTime = value;
                }

                /**
                 * Obtiene el valor de la propiedad statusIndex.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getStatusIndex() {
                    return statusIndex;
                }

                /**
                 * Define el valor de la propiedad statusIndex.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setStatusIndex(String value) {
                    this.statusIndex = value;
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
             *         &lt;element name="StatusName" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="StatusExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="StatusIndex" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
                "statusName",
                "statusExpireTime",
                "statusIndex"
            })
            public static class OldLifeCycleStatus {

                @XmlElement(name = "StatusName", required = true)
                protected String statusName;
                @XmlElement(name = "StatusExpireTime", required = true)
                protected String statusExpireTime;
                @XmlElement(name = "StatusIndex", required = true)
                protected String statusIndex;

                /**
                 * Obtiene el valor de la propiedad statusName.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getStatusName() {
                    return statusName;
                }

                /**
                 * Define el valor de la propiedad statusName.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setStatusName(String value) {
                    this.statusName = value;
                }

                /**
                 * Obtiene el valor de la propiedad statusExpireTime.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getStatusExpireTime() {
                    return statusExpireTime;
                }

                /**
                 * Define el valor de la propiedad statusExpireTime.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setStatusExpireTime(String value) {
                    this.statusExpireTime = value;
                }

                /**
                 * Obtiene el valor de la propiedad statusIndex.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getStatusIndex() {
                    return statusIndex;
                }

                /**
                 * Define el valor de la propiedad statusIndex.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setStatusIndex(String value) {
                    this.statusIndex = value;
                }

            }

        }

    }

}
