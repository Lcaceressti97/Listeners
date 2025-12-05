
package com.huawei.oss.webservice.bss.services;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

import com.huawei.crm.bss.basetype.RequestHeader;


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
 *         &lt;element name="RequestHeader" type="{http://crm.huawei.com/bss/basetype/}RequestHeader"/>
 *         &lt;element name="CreditLimitSubscriberNotify" type="{http://oss.huawei.com/webservice/bss/services}CreditLimitSubscriberNotify"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "requestHeader", "creditLimitSubscriberNotify" })
@XmlRootElement(name = "CreditLimitSubscriberNotifyRequest")
public class CreditLimitSubscriberNotifyRequest {

    @XmlElement(name = "RequestHeader", required = true)
    protected RequestHeader requestHeader;
    @XmlElement(name = "CreditLimitSubscriberNotify", required = true)
    protected CreditLimitSubscriberNotify creditLimitSubscriberNotify;

    /**
     * Gets the value of the requestHeader property.
     *
     * @return
     *     possible object is
     *     {@link RequestHeader }
     *
     */
    public RequestHeader getRequestHeader() {
        return requestHeader;
    }

    /**
     * Sets the value of the requestHeader property.
     *
     * @param value
     *     allowed object is
     *     {@link RequestHeader }
     *
     */
    public void setRequestHeader(RequestHeader value) {
        this.requestHeader = value;
    }

    /**
     * Gets the value of the creditLimitSubscriberNotify property.
     *
     * @return
     *     possible object is
     *     {@link CreditLimitSubscriberNotify }
     *
     */
    public CreditLimitSubscriberNotify getCreditLimitSubscriberNotify() {
        return creditLimitSubscriberNotify;
    }

    /**
     * Sets the value of the creditLimitSubscriberNotify property.
     *
     * @param value
     *     allowed object is
     *     {@link CreditLimitSubscriberNotify }
     *
     */
    public void setCreditLimitSubscriberNotify(CreditLimitSubscriberNotify value) {
        this.creditLimitSubscriberNotify = value;
    }

}
