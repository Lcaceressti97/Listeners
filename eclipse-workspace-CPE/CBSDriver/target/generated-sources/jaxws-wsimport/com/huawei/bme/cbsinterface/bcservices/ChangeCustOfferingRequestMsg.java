
package com.huawei.bme.cbsinterface.bcservices;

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
 *         &lt;element name="ChangeCustOfferingRequest" type="{http://www.huawei.com/bme/cbsinterface/bcservices}ChangeCustOfferingRequest"/>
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
    "changeCustOfferingRequest"
})
@XmlRootElement(name = "ChangeCustOfferingRequestMsg")
public class ChangeCustOfferingRequestMsg {

    @XmlElement(name = "RequestHeader", namespace = "", required = true)
    protected RequestHeader requestHeader;
    @XmlElement(name = "ChangeCustOfferingRequest", namespace = "", required = true)
    protected ChangeCustOfferingRequest changeCustOfferingRequest;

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
     * Obtiene el valor de la propiedad changeCustOfferingRequest.
     * 
     * @return
     *     possible object is
     *     {@link ChangeCustOfferingRequest }
     *     
     */
    public ChangeCustOfferingRequest getChangeCustOfferingRequest() {
        return changeCustOfferingRequest;
    }

    /**
     * Define el valor de la propiedad changeCustOfferingRequest.
     * 
     * @param value
     *     allowed object is
     *     {@link ChangeCustOfferingRequest }
     *     
     */
    public void setChangeCustOfferingRequest(ChangeCustOfferingRequest value) {
        this.changeCustOfferingRequest = value;
    }

}
