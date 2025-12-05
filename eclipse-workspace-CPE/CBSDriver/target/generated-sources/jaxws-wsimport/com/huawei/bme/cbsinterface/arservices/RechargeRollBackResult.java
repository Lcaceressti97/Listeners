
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
 * <p>Clase Java para RechargeRollBackResult complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="RechargeRollBackResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="RechargeSerialNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="BalanceRollBack" type="{http://cbs.huawei.com/ar/wsservice/arcommon}BalanceChgInfo" maxOccurs="unbounded" minOccurs="0"/>
 *         &lt;element name="LoanRollBack" type="{http://cbs.huawei.com/ar/wsservice/arcommon}LoanChgInfo" minOccurs="0"/>
 *         &lt;element name="BonusRollBack" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="FreeUnitItemList" maxOccurs="unbounded" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="FreeUnitID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="FreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="FreeUnitTypeName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="MeasureUnitName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             &lt;element name="RollBonusAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="EffectiveTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="ExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="BalanceList" maxOccurs="unbounded" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="BalanceType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="BalanceID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             &lt;element name="BalanceTypeName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="RollBonusAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
 *         &lt;element name="LifeCycleRollBack" minOccurs="0">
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
 *                   &lt;element name="RollBackValidity" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
@XmlType(name = "RechargeRollBackResult", propOrder = {
    "rechargeSerialNo",
    "balanceRollBack",
    "loanRollBack",
    "bonusRollBack",
    "lifeCycleRollBack"
})
public class RechargeRollBackResult {

    @XmlElement(name = "RechargeSerialNo", required = true)
    protected String rechargeSerialNo;
    @XmlElement(name = "BalanceRollBack")
    protected List<BalanceChgInfo> balanceRollBack;
    @XmlElement(name = "LoanRollBack")
    protected LoanChgInfo loanRollBack;
    @XmlElement(name = "BonusRollBack")
    protected RechargeRollBackResult.BonusRollBack bonusRollBack;
    @XmlElement(name = "LifeCycleRollBack")
    protected RechargeRollBackResult.LifeCycleRollBack lifeCycleRollBack;

    /**
     * Obtiene el valor de la propiedad rechargeSerialNo.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRechargeSerialNo() {
        return rechargeSerialNo;
    }

    /**
     * Define el valor de la propiedad rechargeSerialNo.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRechargeSerialNo(String value) {
        this.rechargeSerialNo = value;
    }

    /**
     * Gets the value of the balanceRollBack property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the balanceRollBack property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBalanceRollBack().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BalanceChgInfo }
     * 
     * 
     */
    public List<BalanceChgInfo> getBalanceRollBack() {
        if (balanceRollBack == null) {
            balanceRollBack = new ArrayList<BalanceChgInfo>();
        }
        return this.balanceRollBack;
    }

    /**
     * Obtiene el valor de la propiedad loanRollBack.
     * 
     * @return
     *     possible object is
     *     {@link LoanChgInfo }
     *     
     */
    public LoanChgInfo getLoanRollBack() {
        return loanRollBack;
    }

    /**
     * Define el valor de la propiedad loanRollBack.
     * 
     * @param value
     *     allowed object is
     *     {@link LoanChgInfo }
     *     
     */
    public void setLoanRollBack(LoanChgInfo value) {
        this.loanRollBack = value;
    }

    /**
     * Obtiene el valor de la propiedad bonusRollBack.
     * 
     * @return
     *     possible object is
     *     {@link RechargeRollBackResult.BonusRollBack }
     *     
     */
    public RechargeRollBackResult.BonusRollBack getBonusRollBack() {
        return bonusRollBack;
    }

    /**
     * Define el valor de la propiedad bonusRollBack.
     * 
     * @param value
     *     allowed object is
     *     {@link RechargeRollBackResult.BonusRollBack }
     *     
     */
    public void setBonusRollBack(RechargeRollBackResult.BonusRollBack value) {
        this.bonusRollBack = value;
    }

    /**
     * Obtiene el valor de la propiedad lifeCycleRollBack.
     * 
     * @return
     *     possible object is
     *     {@link RechargeRollBackResult.LifeCycleRollBack }
     *     
     */
    public RechargeRollBackResult.LifeCycleRollBack getLifeCycleRollBack() {
        return lifeCycleRollBack;
    }

    /**
     * Define el valor de la propiedad lifeCycleRollBack.
     * 
     * @param value
     *     allowed object is
     *     {@link RechargeRollBackResult.LifeCycleRollBack }
     *     
     */
    public void setLifeCycleRollBack(RechargeRollBackResult.LifeCycleRollBack value) {
        this.lifeCycleRollBack = value;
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
     *         &lt;element name="FreeUnitItemList" maxOccurs="unbounded" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="FreeUnitID" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="FreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="FreeUnitTypeName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="MeasureUnitName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   &lt;element name="RollBonusAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="EffectiveTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="ExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *         &lt;element name="BalanceList" maxOccurs="unbounded" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="BalanceType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="BalanceID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   &lt;element name="BalanceTypeName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="RollBonusAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
        "freeUnitItemList",
        "balanceList"
    })
    public static class BonusRollBack {

        @XmlElement(name = "FreeUnitItemList")
        protected List<RechargeRollBackResult.BonusRollBack.FreeUnitItemList> freeUnitItemList;
        @XmlElement(name = "BalanceList")
        protected List<RechargeRollBackResult.BonusRollBack.BalanceList> balanceList;

        /**
         * Gets the value of the freeUnitItemList property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the freeUnitItemList property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getFreeUnitItemList().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link RechargeRollBackResult.BonusRollBack.FreeUnitItemList }
         * 
         * 
         */
        public List<RechargeRollBackResult.BonusRollBack.FreeUnitItemList> getFreeUnitItemList() {
            if (freeUnitItemList == null) {
                freeUnitItemList = new ArrayList<RechargeRollBackResult.BonusRollBack.FreeUnitItemList>();
            }
            return this.freeUnitItemList;
        }

        /**
         * Gets the value of the balanceList property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the balanceList property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getBalanceList().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link RechargeRollBackResult.BonusRollBack.BalanceList }
         * 
         * 
         */
        public List<RechargeRollBackResult.BonusRollBack.BalanceList> getBalanceList() {
            if (balanceList == null) {
                balanceList = new ArrayList<RechargeRollBackResult.BonusRollBack.BalanceList>();
            }
            return this.balanceList;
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
         *         &lt;element name="BalanceType" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="BalanceID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="BalanceTypeName" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="RollBonusAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
            "balanceType",
            "balanceID",
            "balanceTypeName",
            "rollBonusAmt",
            "currencyID",
            "effectiveTime",
            "expireTime"
        })
        public static class BalanceList {

            @XmlElement(name = "BalanceType", required = true)
            protected String balanceType;
            @XmlElement(name = "BalanceID")
            protected String balanceID;
            @XmlElement(name = "BalanceTypeName", required = true)
            protected String balanceTypeName;
            @XmlElement(name = "RollBonusAmt")
            protected long rollBonusAmt;
            @XmlElement(name = "CurrencyID", required = true)
            protected BigInteger currencyID;
            @XmlElement(name = "EffectiveTime", required = true)
            protected String effectiveTime;
            @XmlElement(name = "ExpireTime", required = true)
            protected String expireTime;

            /**
             * Obtiene el valor de la propiedad balanceType.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBalanceType() {
                return balanceType;
            }

            /**
             * Define el valor de la propiedad balanceType.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBalanceType(String value) {
                this.balanceType = value;
            }

            /**
             * Obtiene el valor de la propiedad balanceID.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBalanceID() {
                return balanceID;
            }

            /**
             * Define el valor de la propiedad balanceID.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBalanceID(String value) {
                this.balanceID = value;
            }

            /**
             * Obtiene el valor de la propiedad balanceTypeName.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getBalanceTypeName() {
                return balanceTypeName;
            }

            /**
             * Define el valor de la propiedad balanceTypeName.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setBalanceTypeName(String value) {
                this.balanceTypeName = value;
            }

            /**
             * Obtiene el valor de la propiedad rollBonusAmt.
             * 
             */
            public long getRollBonusAmt() {
                return rollBonusAmt;
            }

            /**
             * Define el valor de la propiedad rollBonusAmt.
             * 
             */
            public void setRollBonusAmt(long value) {
                this.rollBonusAmt = value;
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
         *         &lt;element name="FreeUnitID" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="FreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="FreeUnitTypeName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="MeasureUnitName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="RollBonusAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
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
            "freeUnitID",
            "freeUnitType",
            "freeUnitTypeName",
            "measureUnit",
            "measureUnitName",
            "rollBonusAmt",
            "effectiveTime",
            "expireTime"
        })
        public static class FreeUnitItemList {

            @XmlElement(name = "FreeUnitID", required = true)
            protected String freeUnitID;
            @XmlElement(name = "FreeUnitType", required = true)
            protected String freeUnitType;
            @XmlElement(name = "FreeUnitTypeName")
            protected String freeUnitTypeName;
            @XmlElement(name = "MeasureUnit", required = true)
            protected String measureUnit;
            @XmlElement(name = "MeasureUnitName")
            protected String measureUnitName;
            @XmlElement(name = "RollBonusAmt", required = true, type = Long.class, nillable = true)
            protected Long rollBonusAmt;
            @XmlElement(name = "EffectiveTime", required = true)
            protected String effectiveTime;
            @XmlElement(name = "ExpireTime", required = true)
            protected String expireTime;

            /**
             * Obtiene el valor de la propiedad freeUnitID.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFreeUnitID() {
                return freeUnitID;
            }

            /**
             * Define el valor de la propiedad freeUnitID.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFreeUnitID(String value) {
                this.freeUnitID = value;
            }

            /**
             * Obtiene el valor de la propiedad freeUnitType.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFreeUnitType() {
                return freeUnitType;
            }

            /**
             * Define el valor de la propiedad freeUnitType.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFreeUnitType(String value) {
                this.freeUnitType = value;
            }

            /**
             * Obtiene el valor de la propiedad freeUnitTypeName.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getFreeUnitTypeName() {
                return freeUnitTypeName;
            }

            /**
             * Define el valor de la propiedad freeUnitTypeName.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setFreeUnitTypeName(String value) {
                this.freeUnitTypeName = value;
            }

            /**
             * Obtiene el valor de la propiedad measureUnit.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMeasureUnit() {
                return measureUnit;
            }

            /**
             * Define el valor de la propiedad measureUnit.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMeasureUnit(String value) {
                this.measureUnit = value;
            }

            /**
             * Obtiene el valor de la propiedad measureUnitName.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getMeasureUnitName() {
                return measureUnitName;
            }

            /**
             * Define el valor de la propiedad measureUnitName.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setMeasureUnitName(String value) {
                this.measureUnitName = value;
            }

            /**
             * Obtiene el valor de la propiedad rollBonusAmt.
             * 
             * @return
             *     possible object is
             *     {@link Long }
             *     
             */
            public Long getRollBonusAmt() {
                return rollBonusAmt;
            }

            /**
             * Define el valor de la propiedad rollBonusAmt.
             * 
             * @param value
             *     allowed object is
             *     {@link Long }
             *     
             */
            public void setRollBonusAmt(Long value) {
                this.rollBonusAmt = value;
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
     *         &lt;element name="RollBackValidity" type="{http://www.w3.org/2001/XMLSchema}integer"/>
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
        "rollBackValidity"
    })
    public static class LifeCycleRollBack {

        @XmlElement(name = "OldLifeCycleStatus", required = true)
        protected List<RechargeRollBackResult.LifeCycleRollBack.OldLifeCycleStatus> oldLifeCycleStatus;
        @XmlElement(name = "NewLifeCycleStatus", required = true)
        protected List<RechargeRollBackResult.LifeCycleRollBack.NewLifeCycleStatus> newLifeCycleStatus;
        @XmlElement(name = "RollBackValidity", required = true)
        protected BigInteger rollBackValidity;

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
         * {@link RechargeRollBackResult.LifeCycleRollBack.OldLifeCycleStatus }
         * 
         * 
         */
        public List<RechargeRollBackResult.LifeCycleRollBack.OldLifeCycleStatus> getOldLifeCycleStatus() {
            if (oldLifeCycleStatus == null) {
                oldLifeCycleStatus = new ArrayList<RechargeRollBackResult.LifeCycleRollBack.OldLifeCycleStatus>();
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
         * {@link RechargeRollBackResult.LifeCycleRollBack.NewLifeCycleStatus }
         * 
         * 
         */
        public List<RechargeRollBackResult.LifeCycleRollBack.NewLifeCycleStatus> getNewLifeCycleStatus() {
            if (newLifeCycleStatus == null) {
                newLifeCycleStatus = new ArrayList<RechargeRollBackResult.LifeCycleRollBack.NewLifeCycleStatus>();
            }
            return this.newLifeCycleStatus;
        }

        /**
         * Obtiene el valor de la propiedad rollBackValidity.
         * 
         * @return
         *     possible object is
         *     {@link BigInteger }
         *     
         */
        public BigInteger getRollBackValidity() {
            return rollBackValidity;
        }

        /**
         * Define el valor de la propiedad rollBackValidity.
         * 
         * @param value
         *     allowed object is
         *     {@link BigInteger }
         *     
         */
        public void setRollBackValidity(BigInteger value) {
            this.rollBackValidity = value;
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
