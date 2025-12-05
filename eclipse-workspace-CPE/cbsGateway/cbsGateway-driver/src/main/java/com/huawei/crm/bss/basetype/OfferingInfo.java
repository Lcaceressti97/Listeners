
package com.huawei.crm.bss.basetype;

import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for OfferingInfo complex type.
 *
 * <p>The following schema fragment specifies the expected content contained within this class.
 *
 * <pre>
 * &lt;complexType name="OfferingInfo">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="OfferingID" type="{http://crm.huawei.com/bss/basetype/}OfferingKey"/>
 *         &lt;element name="EffectiveTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ActiveTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="LastActiveTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ExpireTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TrialStartTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TrialEndTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ExtParamList" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="AdditionInfo" type="{http://crm.huawei.com/bss/basetype/}Param" maxOccurs="unbounded"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "OfferingInfo", propOrder = {

    })
public class OfferingInfo {

    @XmlElement(name = "OfferingID", required = true)
    protected OfferingKey offeringID;
    @XmlElement(name = "EffectiveTime")
    protected String effectiveTime;
    @XmlElement(name = "ActiveTime")
    protected String activeTime;
    @XmlElement(name = "LastActiveTime")
    protected String lastActiveTime;
    @XmlElement(name = "ExpireTime")
    protected String expireTime;
    @XmlElement(name = "TrialStartTime")
    protected String trialStartTime;
    @XmlElement(name = "TrialEndTime")
    protected String trialEndTime;
    @XmlElement(name = "ExtParamList")
    protected OfferingInfo.ExtParamList extParamList;

    /**
     * Gets the value of the offeringID property.
     *
     * @return
     *     possible object is
     *     {@link OfferingKey }
     *
     */
    public OfferingKey getOfferingID() {
        return offeringID;
    }

    /**
     * Sets the value of the offeringID property.
     *
     * @param value
     *     allowed object is
     *     {@link OfferingKey }
     *
     */
    public void setOfferingID(OfferingKey value) {
        this.offeringID = value;
    }

    /**
     * Gets the value of the effectiveTime property.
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
     * Sets the value of the effectiveTime property.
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
     * Gets the value of the activeTime property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getActiveTime() {
        return activeTime;
    }

    /**
     * Sets the value of the activeTime property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setActiveTime(String value) {
        this.activeTime = value;
    }

    /**
     * Gets the value of the lastActiveTime property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getLastActiveTime() {
        return lastActiveTime;
    }

    /**
     * Sets the value of the lastActiveTime property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setLastActiveTime(String value) {
        this.lastActiveTime = value;
    }

    /**
     * Gets the value of the expireTime property.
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
     * Sets the value of the expireTime property.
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
     * Gets the value of the trialStartTime property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getTrialStartTime() {
        return trialStartTime;
    }

    /**
     * Sets the value of the trialStartTime property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setTrialStartTime(String value) {
        this.trialStartTime = value;
    }

    /**
     * Gets the value of the trialEndTime property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getTrialEndTime() {
        return trialEndTime;
    }

    /**
     * Sets the value of the trialEndTime property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setTrialEndTime(String value) {
        this.trialEndTime = value;
    }

    /**
     * Gets the value of the extParamList property.
     *
     * @return
     *     possible object is
     *     {@link OfferingInfo.ExtParamList }
     *
     */
    public OfferingInfo.ExtParamList getExtParamList() {
        return extParamList;
    }

    /**
     * Sets the value of the extParamList property.
     *
     * @param value
     *     allowed object is
     *     {@link OfferingInfo.ExtParamList }
     *
     */
    public void setExtParamList(OfferingInfo.ExtParamList value) {
        this.extParamList = value;
    }


    /**
     * <p>Java class for anonymous complex type.
     *
     * <p>The following schema fragment specifies the expected content contained within this class.
     *
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="AdditionInfo" type="{http://crm.huawei.com/bss/basetype/}Param" maxOccurs="unbounded"/>
     *       &lt;/sequence>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     *
     *
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = { "additionInfo" })
    public static class ExtParamList {

        @XmlElement(name = "AdditionInfo", required = true)
        protected List<Param> additionInfo;

        /**
         * Gets the value of the additionInfo property.
         *
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the additionInfo property.
         *
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getAdditionInfo().add(newItem);
         * </pre>
         *
         *
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link Param }
         *
         *
         */
        public List<Param> getAdditionInfo() {
            if (additionInfo == null) {
                additionInfo = new ArrayList<Param>();
            }
            return this.additionInfo;
        }

    }

}
