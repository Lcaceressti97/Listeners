
package com.huawei.oss.webservice.bss.services;

import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

import com.huawei.crm.bss.basetype.OfferingInfo;
import com.huawei.crm.bss.basetype.Param;


/**
 * <p>Java class for ChangeOfferingStatusIn complex type.
 *
 * <p>The following schema fragment specifies the expected content contained within this class.
 *
 * <pre>
 * &lt;complexType name="ChangeOfferingStatusIn">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="ObjectID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ObjectType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Msisdn" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ChangeType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="ChangeReason" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="OfferInfo" type="{http://crm.huawei.com/bss/basetype/}OfferingInfo" maxOccurs="unbounded"/>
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
@XmlType(name = "ChangeOfferingStatusIn", propOrder = {
         "objectID", "objectType", "msisdn", "changeType", "changeReason", "offerInfo", "extParamList"
    })
public class ChangeOfferingStatusIn {

    @XmlElement(name = "ObjectID")
    protected String objectID;
    @XmlElement(name = "ObjectType")
    protected String objectType;
    @XmlElement(name = "Msisdn")
    protected String msisdn;
    @XmlElement(name = "ChangeType", required = true)
    protected String changeType;
    @XmlElement(name = "ChangeReason", required = true)
    protected String changeReason;
    @XmlElement(name = "OfferInfo", required = true)
    protected List<OfferingInfo> offerInfo;
    @XmlElement(name = "ExtParamList")
    protected List<Param> extParamList;

    /**
     * Gets the value of the objectID property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getObjectID() {
        return objectID;
    }

    /**
     * Sets the value of the objectID property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setObjectID(String value) {
        this.objectID = value;
    }

    /**
     * Gets the value of the objectType property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getObjectType() {
        return objectType;
    }

    /**
     * Sets the value of the objectType property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setObjectType(String value) {
        this.objectType = value;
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
     * Gets the value of the changeType property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getChangeType() {
        return changeType;
    }

    /**
     * Sets the value of the changeType property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setChangeType(String value) {
        this.changeType = value;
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
     * Gets the value of the offerInfo property.
     *
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the offerInfo property.
     *
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getOfferInfo().add(newItem);
     * </pre>
     *
     *
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link OfferingInfo }
     *
     *
     */
    public List<OfferingInfo> getOfferInfo() {
        if (offerInfo == null) {
            offerInfo = new ArrayList<OfferingInfo>();
        }
        return this.offerInfo;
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
