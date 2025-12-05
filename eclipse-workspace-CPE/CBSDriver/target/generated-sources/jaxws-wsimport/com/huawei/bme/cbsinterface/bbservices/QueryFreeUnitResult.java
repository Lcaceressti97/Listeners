
package com.huawei.bme.cbsinterface.bbservices;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para QueryFreeUnitResult complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="QueryFreeUnitResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="FreeUnitItem" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="FreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="FreeUnitTypeName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="MeasureUnitName" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="TotalInitialAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="TotalUnusedAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="FreeUnitItemDetail" maxOccurs="unbounded">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="FreeUnitInstanceID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="InitialAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="CurrentAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                             &lt;element name="EffectiveTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="ExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="FreeUnitOrigin" minOccurs="0">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="OriginType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;choice>
 *                                         &lt;element name="OfferingKey">
 *                                           &lt;complexType>
 *                                             &lt;complexContent>
 *                                               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                                 &lt;sequence>
 *                                                   &lt;choice>
 *                                                     &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                                                     &lt;element name="OfferingCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                                   &lt;/choice>
 *                                                   &lt;element name="OfferingName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                                   &lt;element name="PurchaseSeq" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                                 &lt;/sequence>
 *                                               &lt;/restriction>
 *                                             &lt;/complexContent>
 *                                           &lt;/complexType>
 *                                         &lt;/element>
 *                                         &lt;element name="PlanID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;/choice>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="RollOverFlag" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="LastRollOveredTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                             &lt;element name="ReservationAmount" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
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
@XmlType(name = "QueryFreeUnitResult", propOrder = {
    "freeUnitItem"
})
public class QueryFreeUnitResult {

    @XmlElement(name = "FreeUnitItem")
    protected List<QueryFreeUnitResult.FreeUnitItem> freeUnitItem;

    /**
     * Gets the value of the freeUnitItem property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the freeUnitItem property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getFreeUnitItem().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryFreeUnitResult.FreeUnitItem }
     * 
     * 
     */
    public List<QueryFreeUnitResult.FreeUnitItem> getFreeUnitItem() {
        if (freeUnitItem == null) {
            freeUnitItem = new ArrayList<QueryFreeUnitResult.FreeUnitItem>();
        }
        return this.freeUnitItem;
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
     *         &lt;element name="FreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="FreeUnitTypeName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="MeasureUnitName" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="TotalInitialAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="TotalUnusedAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="FreeUnitItemDetail" maxOccurs="unbounded">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="FreeUnitInstanceID" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="InitialAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="CurrentAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                   &lt;element name="EffectiveTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="ExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="FreeUnitOrigin" minOccurs="0">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="OriginType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;choice>
     *                               &lt;element name="OfferingKey">
     *                                 &lt;complexType>
     *                                   &lt;complexContent>
     *                                     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                                       &lt;sequence>
     *                                         &lt;choice>
     *                                           &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                                           &lt;element name="OfferingCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                                         &lt;/choice>
     *                                         &lt;element name="OfferingName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                                         &lt;element name="PurchaseSeq" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                                       &lt;/sequence>
     *                                     &lt;/restriction>
     *                                   &lt;/complexContent>
     *                                 &lt;/complexType>
     *                               &lt;/element>
     *                               &lt;element name="PlanID" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;/choice>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="RollOverFlag" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="LastRollOveredTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                   &lt;element name="ReservationAmount" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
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
        "freeUnitType",
        "freeUnitTypeName",
        "measureUnit",
        "measureUnitName",
        "totalInitialAmount",
        "totalUnusedAmount",
        "freeUnitItemDetail"
    })
    public static class FreeUnitItem {

        @XmlElement(name = "FreeUnitType", required = true)
        protected String freeUnitType;
        @XmlElement(name = "FreeUnitTypeName", required = true)
        protected String freeUnitTypeName;
        @XmlElement(name = "MeasureUnit", required = true)
        protected String measureUnit;
        @XmlElement(name = "MeasureUnitName", required = true)
        protected String measureUnitName;
        @XmlElement(name = "TotalInitialAmount")
        protected long totalInitialAmount;
        @XmlElement(name = "TotalUnusedAmount")
        protected long totalUnusedAmount;
        @XmlElement(name = "FreeUnitItemDetail", required = true)
        protected List<QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail> freeUnitItemDetail;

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
         * Obtiene el valor de la propiedad totalInitialAmount.
         * 
         */
        public long getTotalInitialAmount() {
            return totalInitialAmount;
        }

        /**
         * Define el valor de la propiedad totalInitialAmount.
         * 
         */
        public void setTotalInitialAmount(long value) {
            this.totalInitialAmount = value;
        }

        /**
         * Obtiene el valor de la propiedad totalUnusedAmount.
         * 
         */
        public long getTotalUnusedAmount() {
            return totalUnusedAmount;
        }

        /**
         * Define el valor de la propiedad totalUnusedAmount.
         * 
         */
        public void setTotalUnusedAmount(long value) {
            this.totalUnusedAmount = value;
        }

        /**
         * Gets the value of the freeUnitItemDetail property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the freeUnitItemDetail property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getFreeUnitItemDetail().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail }
         * 
         * 
         */
        public List<QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail> getFreeUnitItemDetail() {
            if (freeUnitItemDetail == null) {
                freeUnitItemDetail = new ArrayList<QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail>();
            }
            return this.freeUnitItemDetail;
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
         *         &lt;element name="FreeUnitInstanceID" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="InitialAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="CurrentAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *         &lt;element name="EffectiveTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="ExpireTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="FreeUnitOrigin" minOccurs="0">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="OriginType" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;choice>
         *                     &lt;element name="OfferingKey">
         *                       &lt;complexType>
         *                         &lt;complexContent>
         *                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                             &lt;sequence>
         *                               &lt;choice>
         *                                 &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *                                 &lt;element name="OfferingCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                               &lt;/choice>
         *                               &lt;element name="OfferingName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                               &lt;element name="PurchaseSeq" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                             &lt;/sequence>
         *                           &lt;/restriction>
         *                         &lt;/complexContent>
         *                       &lt;/complexType>
         *                     &lt;/element>
         *                     &lt;element name="PlanID" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;/choice>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="RollOverFlag" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="LastRollOveredTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *         &lt;element name="ReservationAmount" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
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
            "freeUnitInstanceID",
            "initialAmount",
            "currentAmount",
            "effectiveTime",
            "expireTime",
            "freeUnitOrigin",
            "rollOverFlag",
            "lastRollOveredTime",
            "reservationAmount"
        })
        public static class FreeUnitItemDetail {

            @XmlElement(name = "FreeUnitInstanceID")
            protected long freeUnitInstanceID;
            @XmlElement(name = "InitialAmount")
            protected long initialAmount;
            @XmlElement(name = "CurrentAmount")
            protected long currentAmount;
            @XmlElement(name = "EffectiveTime", required = true)
            protected String effectiveTime;
            @XmlElement(name = "ExpireTime", required = true)
            protected String expireTime;
            @XmlElement(name = "FreeUnitOrigin")
            protected QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail.FreeUnitOrigin freeUnitOrigin;
            @XmlElement(name = "RollOverFlag", required = true)
            protected String rollOverFlag;
            @XmlElement(name = "LastRollOveredTime")
            protected String lastRollOveredTime;
            @XmlElement(name = "ReservationAmount")
            protected Long reservationAmount;

            /**
             * Obtiene el valor de la propiedad freeUnitInstanceID.
             * 
             */
            public long getFreeUnitInstanceID() {
                return freeUnitInstanceID;
            }

            /**
             * Define el valor de la propiedad freeUnitInstanceID.
             * 
             */
            public void setFreeUnitInstanceID(long value) {
                this.freeUnitInstanceID = value;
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
             * Obtiene el valor de la propiedad currentAmount.
             * 
             */
            public long getCurrentAmount() {
                return currentAmount;
            }

            /**
             * Define el valor de la propiedad currentAmount.
             * 
             */
            public void setCurrentAmount(long value) {
                this.currentAmount = value;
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

            /**
             * Obtiene el valor de la propiedad freeUnitOrigin.
             * 
             * @return
             *     possible object is
             *     {@link QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail.FreeUnitOrigin }
             *     
             */
            public QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail.FreeUnitOrigin getFreeUnitOrigin() {
                return freeUnitOrigin;
            }

            /**
             * Define el valor de la propiedad freeUnitOrigin.
             * 
             * @param value
             *     allowed object is
             *     {@link QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail.FreeUnitOrigin }
             *     
             */
            public void setFreeUnitOrigin(QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail.FreeUnitOrigin value) {
                this.freeUnitOrigin = value;
            }

            /**
             * Obtiene el valor de la propiedad rollOverFlag.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getRollOverFlag() {
                return rollOverFlag;
            }

            /**
             * Define el valor de la propiedad rollOverFlag.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setRollOverFlag(String value) {
                this.rollOverFlag = value;
            }

            /**
             * Obtiene el valor de la propiedad lastRollOveredTime.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getLastRollOveredTime() {
                return lastRollOveredTime;
            }

            /**
             * Define el valor de la propiedad lastRollOveredTime.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setLastRollOveredTime(String value) {
                this.lastRollOveredTime = value;
            }

            /**
             * Obtiene el valor de la propiedad reservationAmount.
             * 
             * @return
             *     possible object is
             *     {@link Long }
             *     
             */
            public Long getReservationAmount() {
                return reservationAmount;
            }

            /**
             * Define el valor de la propiedad reservationAmount.
             * 
             * @param value
             *     allowed object is
             *     {@link Long }
             *     
             */
            public void setReservationAmount(Long value) {
                this.reservationAmount = value;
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
             *         &lt;element name="OriginType" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;choice>
             *           &lt;element name="OfferingKey">
             *             &lt;complexType>
             *               &lt;complexContent>
             *                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
             *                   &lt;sequence>
             *                     &lt;choice>
             *                       &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
             *                       &lt;element name="OfferingCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *                     &lt;/choice>
             *                     &lt;element name="OfferingName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *                     &lt;element name="PurchaseSeq" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *                   &lt;/sequence>
             *                 &lt;/restriction>
             *               &lt;/complexContent>
             *             &lt;/complexType>
             *           &lt;/element>
             *           &lt;element name="PlanID" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;/choice>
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
                "originType",
                "offeringKey",
                "planID"
            })
            public static class FreeUnitOrigin {

                @XmlElement(name = "OriginType", required = true)
                protected String originType;
                @XmlElement(name = "OfferingKey")
                protected QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail.FreeUnitOrigin.OfferingKey offeringKey;
                @XmlElementRef(name = "PlanID", namespace = "http://www.huawei.com/bme/cbsinterface/bbservices", type = JAXBElement.class, required = false)
                protected JAXBElement<Long> planID;

                /**
                 * Obtiene el valor de la propiedad originType.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getOriginType() {
                    return originType;
                }

                /**
                 * Define el valor de la propiedad originType.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setOriginType(String value) {
                    this.originType = value;
                }

                /**
                 * Obtiene el valor de la propiedad offeringKey.
                 * 
                 * @return
                 *     possible object is
                 *     {@link QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail.FreeUnitOrigin.OfferingKey }
                 *     
                 */
                public QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail.FreeUnitOrigin.OfferingKey getOfferingKey() {
                    return offeringKey;
                }

                /**
                 * Define el valor de la propiedad offeringKey.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail.FreeUnitOrigin.OfferingKey }
                 *     
                 */
                public void setOfferingKey(QueryFreeUnitResult.FreeUnitItem.FreeUnitItemDetail.FreeUnitOrigin.OfferingKey value) {
                    this.offeringKey = value;
                }

                /**
                 * Obtiene el valor de la propiedad planID.
                 * 
                 * @return
                 *     possible object is
                 *     {@link JAXBElement }{@code <}{@link Long }{@code >}
                 *     
                 */
                public JAXBElement<Long> getPlanID() {
                    return planID;
                }

                /**
                 * Define el valor de la propiedad planID.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link JAXBElement }{@code <}{@link Long }{@code >}
                 *     
                 */
                public void setPlanID(JAXBElement<Long> value) {
                    this.planID = value;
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
                 *         &lt;choice>
                 *           &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
                 *           &lt;element name="OfferingCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
                 *         &lt;/choice>
                 *         &lt;element name="OfferingName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
                 *         &lt;element name="PurchaseSeq" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
                    "offeringID",
                    "offeringCode",
                    "offeringName",
                    "purchaseSeq"
                })
                public static class OfferingKey {

                    @XmlElementRef(name = "OfferingID", namespace = "http://www.huawei.com/bme/cbsinterface/bbservices", type = JAXBElement.class, required = false)
                    protected JAXBElement<BigInteger> offeringID;
                    @XmlElement(name = "OfferingCode")
                    protected String offeringCode;
                    @XmlElement(name = "OfferingName")
                    protected String offeringName;
                    @XmlElement(name = "PurchaseSeq")
                    protected String purchaseSeq;

                    /**
                     * Obtiene el valor de la propiedad offeringID.
                     * 
                     * @return
                     *     possible object is
                     *     {@link JAXBElement }{@code <}{@link BigInteger }{@code >}
                     *     
                     */
                    public JAXBElement<BigInteger> getOfferingID() {
                        return offeringID;
                    }

                    /**
                     * Define el valor de la propiedad offeringID.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link JAXBElement }{@code <}{@link BigInteger }{@code >}
                     *     
                     */
                    public void setOfferingID(JAXBElement<BigInteger> value) {
                        this.offeringID = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad offeringCode.
                     * 
                     * @return
                     *     possible object is
                     *     {@link String }
                     *     
                     */
                    public String getOfferingCode() {
                        return offeringCode;
                    }

                    /**
                     * Define el valor de la propiedad offeringCode.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link String }
                     *     
                     */
                    public void setOfferingCode(String value) {
                        this.offeringCode = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad offeringName.
                     * 
                     * @return
                     *     possible object is
                     *     {@link String }
                     *     
                     */
                    public String getOfferingName() {
                        return offeringName;
                    }

                    /**
                     * Define el valor de la propiedad offeringName.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link String }
                     *     
                     */
                    public void setOfferingName(String value) {
                        this.offeringName = value;
                    }

                    /**
                     * Obtiene el valor de la propiedad purchaseSeq.
                     * 
                     * @return
                     *     possible object is
                     *     {@link String }
                     *     
                     */
                    public String getPurchaseSeq() {
                        return purchaseSeq;
                    }

                    /**
                     * Define el valor de la propiedad purchaseSeq.
                     * 
                     * @param value
                     *     allowed object is
                     *     {@link String }
                     *     
                     */
                    public void setPurchaseSeq(String value) {
                        this.purchaseSeq = value;
                    }

                }

            }

        }

    }

}
