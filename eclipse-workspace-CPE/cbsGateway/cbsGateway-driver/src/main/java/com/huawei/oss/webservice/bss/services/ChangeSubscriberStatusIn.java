
package com.huawei.oss.webservice.bss.services;

import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

import com.huawei.crm.bss.basetype.Param;


/**
 * <p>Java class for ChangeSubscriberStatusIn complex type.
 *
 * <p>The following schema fragment specifies the expected content contained within this class.
 *
 * <pre>
 * &lt;complexType name="ChangeSubscriberStatusIn">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="SubscriberID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Msisdn" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ChangeReason" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="OldState" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="CurrentState" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
@XmlType(name = "ChangeSubscriberStatusIn", propOrder = {
         "subscriberID", "msisdn", "changeReason", "oldState", "currentState", "extParamList"
    })
public class ChangeSubscriberStatusIn {

    @XmlElement(name = "SubscriberID")
    protected String subscriberID;
    @XmlElement(name = "Msisdn")
    protected String msisdn;
    @XmlElement(name = "ChangeReason", required = true)
    protected String changeReason;
    @XmlElement(name = "OldState", required = true)
    protected String oldState;
    @XmlElement(name = "CurrentState", required = true)
    protected String currentState;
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
     * Gets the value of the changeReason property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getChangeReason() {
        return changeReason;
    }

    /**
     * Sets the value of the changeReason property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setChangeReason(String value) {
        this.changeReason = value;
    }

    /**
     * Gets the value of the oldState property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getOldState() {
        return oldState;
    }

    /**
     * Sets the value of the oldState property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setOldState(String value) {
        this.oldState = value;
    }

    /**
     * Gets the value of the currentState property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getCurrentState() {
        return currentState;
    }

    /**
     * Sets the value of the currentState property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setCurrentState(String value) {
        this.currentState = value;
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
