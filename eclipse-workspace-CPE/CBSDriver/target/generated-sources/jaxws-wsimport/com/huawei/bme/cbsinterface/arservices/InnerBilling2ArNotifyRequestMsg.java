
package com.huawei.bme.cbsinterface.arservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import com.huawei.bme.cbsinterface.cbscommon.RequestHeader;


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
 *         &lt;element name="RequestHeader" type="{http://www.huawei.com/bme/cbsinterface/cbscommon}RequestHeader"/>
 *         &lt;element name="InnerBilling2ArNotifyRequest" type="{http://www.huawei.com/bme/cbsinterface/arservices}InnerBilling2ArNotifyRequest"/>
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
    "requestHeader",
    "innerBilling2ArNotifyRequest"
})
@XmlRootElement(name = "InnerBilling2ArNotifyRequestMsg")
public class InnerBilling2ArNotifyRequestMsg {

    @XmlElement(name = "RequestHeader", namespace = "", required = true)
    protected RequestHeader requestHeader;
    @XmlElement(name = "InnerBilling2ArNotifyRequest", namespace = "", required = true)
    protected InnerBilling2ArNotifyRequest innerBilling2ArNotifyRequest;

    /**
     * Obtiene el valor de la propiedad requestHeader.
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
     * Define el valor de la propiedad requestHeader.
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
     * Obtiene el valor de la propiedad innerBilling2ArNotifyRequest.
     * 
     * @return
     *     possible object is
     *     {@link InnerBilling2ArNotifyRequest }
     *     
     */
    public InnerBilling2ArNotifyRequest getInnerBilling2ArNotifyRequest() {
        return innerBilling2ArNotifyRequest;
    }

    /**
     * Define el valor de la propiedad innerBilling2ArNotifyRequest.
     * 
     * @param value
     *     allowed object is
     *     {@link InnerBilling2ArNotifyRequest }
     *     
     */
    public void setInnerBilling2ArNotifyRequest(InnerBilling2ArNotifyRequest value) {
        this.innerBilling2ArNotifyRequest = value;
    }

}
