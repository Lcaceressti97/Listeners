
package com.huawei.oss.webservice.bss.services;

import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

import com.huawei.crm.bss.basetype.OfferingInfo;
import com.huawei.crm.bss.basetype.Param;
import com.huawei.crm.bss.basetype.ResponseHeader;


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
 *         &lt;element name="ResponseHeader" type="{http://crm.huawei.com/bss/basetype/}ResponseHeader"/>
 *         &lt;element name="ActiveInfo" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="SubscriberID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="Msisdn" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="ActiveTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="ExprieTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="TrialStartTime" type="{http://www.w3.org/2001/XMLSchema}anyType" minOccurs="0"/>
 *                   &lt;element name="TrialEndTime" type="{http://www.w3.org/2001/XMLSchema}anyType" minOccurs="0"/>
 *                   &lt;element name="ActOfferInfo" type="{http://crm.huawei.com/bss/basetype/}OfferingInfo" maxOccurs="unbounded" minOccurs="0"/>
 *                   &lt;element name="ExtParamList" type="{http://crm.huawei.com/bss/basetype/}Param" maxOccurs="unbounded" minOccurs="0"/>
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
@XmlType(name = "", propOrder = { "responseHeader", "activeInfo" })
@XmlRootElement(name = "ActiveSubscriberResult")
public class ActiveSubscriberResult {

    @XmlElement(name = "ResponseHeader", required = true)
    protected ResponseHeader responseHeader;
    @XmlElement(name = "ActiveInfo")
    protected ActiveSubscriberResult.ActiveInfo activeInfo;

    /**
     * Gets the value of the responseHeader property.
     *
     * @return
     *     possible object is
     *     {@link ResponseHeader }
     *
     */
    public ResponseHeader getResponseHeader() {
        return responseHeader;
    }

    /**
     * Sets the value of the responseHeader property.
     *
     * @param value
     *     allowed object is
     *     {@link ResponseHeader }
     *
     */
    public void setResponseHeader(ResponseHeader value) {
        this.responseHeader = value;
    }

    /**
     * Gets the value of the activeInfo property.
     *
     * @return
     *     possible object is
     *     {@link ActiveSubscriberResult.ActiveInfo }
     *
     */
    public ActiveSubscriberResult.ActiveInfo getActiveInfo() {
        return activeInfo;
    }

    /**
     * Sets the value of the activeInfo property.
     *
     * @param value
     *     allowed object is
     *     {@link ActiveSubscriberResult.ActiveInfo }
     *
     */
    public void setActiveInfo(ActiveSubscriberResult.ActiveInfo value) {
        this.activeInfo = value;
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
     *         &lt;element name="SubscriberID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="Msisdn" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="ActiveTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="ExprieTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="TrialStartTime" type="{http://www.w3.org/2001/XMLSchema}anyType" minOccurs="0"/>
     *         &lt;element name="TrialEndTime" type="{http://www.w3.org/2001/XMLSchema}anyType" minOccurs="0"/>
     *         &lt;element name="ActOfferInfo" type="{http://crm.huawei.com/bss/basetype/}OfferingInfo" maxOccurs="unbounded" minOccurs="0"/>
     *         &lt;element name="ExtParamList" type="{http://crm.huawei.com/bss/basetype/}Param" maxOccurs="unbounded" minOccurs="0"/>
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
             "subscriberID", "msisdn", "activeTime", "exprieTime", "trialStartTime", "trialEndTime", "actOfferInfo",
             "extParamList"
        })
    public static class ActiveInfo {

        @XmlElement(name = "SubscriberID")
        protected String subscriberID;
        @XmlElement(name = "Msisdn")
        protected String msisdn;
        @XmlElement(name = "ActiveTime")
        protected String activeTime;
        @XmlElement(name = "ExprieTime")
        protected String exprieTime;
        @XmlElement(name = "TrialStartTime")
        protected Object trialStartTime;
        @XmlElement(name = "TrialEndTime")
        protected Object trialEndTime;
        @XmlElement(name = "ActOfferInfo")
        protected List<OfferingInfo> actOfferInfo;
        @XmlElement(name = "ExtParamList")
        protected List<Param> extParamList;

        /**
         * Gets the value of the subscriberID property.
         *
         * @return
         *     possible object is
         *     {@link String }
         *
         */
        public String getSubscriberID() {
            return subscriberID;
        }

        /**
         * Sets the value of the subscriberID property.
         *
         * @param value
         *     allowed object is
         *     {@link String }
         *
         */
        public void setSubscriberID(String value) {
            this.subscriberID = value;
        }

        /**
         * Gets the value of the msisdn property.
         *
         * @return
         *     possible object is
         *     {@link String }
         *
         */
        public String getMsisdn() {
            return msisdn;
        }

        /**
         * Sets the value of the msisdn property.
         *
         * @param value
         *     allowed object is
         *     {@link String }
         *
         */
        public void setMsisdn(String value) {
            this.msisdn = value;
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
         * Gets the value of the exprieTime property.
         *
         * @return
         *     possible object is
         *     {@link String }
         *
         */
        public String getExprieTime() {
            return exprieTime;
        }

        /**
         * Sets the value of the exprieTime property.
         *
         * @param value
         *     allowed object is
         *     {@link String }
         *
         */
        public void setExprieTime(String value) {
            this.exprieTime = value;
        }

        /**
         * Gets the value of the trialStartTime property.
         *
         * @return
         *     possible object is
         *     {@link Object }
         *
         */
        public Object getTrialStartTime() {
            return trialStartTime;
        }

        /**
         * Sets the value of the trialStartTime property.
         *
         * @param value
         *     allowed object is
         *     {@link Object }
         *
         */
        public void setTrialStartTime(Object value) {
            this.trialStartTime = value;
        }

        /**
         * Gets the value of the trialEndTime property.
         *
         * @return
         *     possible object is
         *     {@link Object }
         *
         */
        public Object getTrialEndTime() {
            return trialEndTime;
        }

        /**
         * Sets the value of the trialEndTime property.
         *
         * @param value
         *     allowed object is
         *     {@link Object }
         *
         */
        public void setTrialEndTime(Object value) {
            this.trialEndTime = value;
        }

        /**
         * Gets the value of the actOfferInfo property.
         *
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the actOfferInfo property.
         *
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getActOfferInfo().add(newItem);
         * </pre>
         *
         *
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link OfferingInfo }
         *
         *
         */
        public List<OfferingInfo> getActOfferInfo() {
            if (actOfferInfo == null) {
                actOfferInfo = new ArrayList<OfferingInfo>();
            }
            return this.actOfferInfo;
        }

        /**
         * Gets the value of the extParamList property.
         *
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the extParamList property.
         *
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getExtParamList().add(newItem);
         * </pre>
         *
         *
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link Param }
         *
         *
         */
        public List<Param> getExtParamList() {
            if (extParamList == null) {
                extParamList = new ArrayList<Param>();
            }
            return this.extParamList;
        }

    }

}
