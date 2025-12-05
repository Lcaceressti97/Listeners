
package com.tigo.josm.gateway.services.order.simpleorderrequest.v1;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for deactivateProduct complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="deactivateProduct">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="simpleOrderRequest" type="{http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1}SimpleOrderRequest" minOccurs="0" form="qualified"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "deactivateProduct", propOrder = {
    "simpleOrderRequest"
})
public class DeactivateProduct {

    @XmlElement(namespace = "http://tigo.com/josm/gateway/services/order/SimpleOrderRequest/V1")
    protected SimpleOrderRequest simpleOrderRequest;

    /**
     * Gets the value of the simpleOrderRequest property.
     * 
     * @return
     *     possible object is
     *     {@link SimpleOrderRequest }
     *     
     */
    public SimpleOrderRequest getSimpleOrderRequest() {
        return simpleOrderRequest;
    }

    /**
     * Sets the value of the simpleOrderRequest property.
     * 
     * @param value
     *     allowed object is
     *     {@link SimpleOrderRequest }
     *     
     */
    public void setSimpleOrderRequest(SimpleOrderRequest value) {
        this.simpleOrderRequest = value;
    }

}
