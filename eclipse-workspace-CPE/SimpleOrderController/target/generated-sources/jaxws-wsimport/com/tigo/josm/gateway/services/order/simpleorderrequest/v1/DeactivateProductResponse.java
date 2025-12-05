
package com.tigo.josm.gateway.services.order.simpleorderrequest.v1;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;
import com.tigo.josm.gateway.services.order.orderresponse.v1.OrderResponse;


/**
 * <p>Java class for deactivateProductResponse complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="deactivateProductResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="simpleOrderResponse" type="{http://tigo.com/josm/gateway/services/order/OrderResponse/V1}OrderResponse" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "deactivateProductResponse", propOrder = {
    "simpleOrderResponse"
})
public class DeactivateProductResponse {

    protected OrderResponse simpleOrderResponse;

    /**
     * Gets the value of the simpleOrderResponse property.
     * 
     * @return
     *     possible object is
     *     {@link OrderResponse }
     *     
     */
    public OrderResponse getSimpleOrderResponse() {
        return simpleOrderResponse;
    }

    /**
     * Sets the value of the simpleOrderResponse property.
     * 
     * @param value
     *     allowed object is
     *     {@link OrderResponse }
     *     
     */
    public void setSimpleOrderResponse(OrderResponse value) {
        this.simpleOrderResponse = value;
    }

}
