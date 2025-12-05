
package com.huawei.bme.cbsinterface.bbservices;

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
 *         &lt;element name="AdjustFreeUnitRequest" type="{http://www.huawei.com/bme/cbsinterface/bbservices}AdjustFreeUnitRequest"/>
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
    "adjustFreeUnitRequest"
})
@XmlRootElement(name = "AdjustFreeUnitRequestMsg")
public class AdjustFreeUnitRequestMsg {

    @XmlElement(name = "RequestHeader", namespace = "", required = true)
    protected RequestHeader requestHeader;
    @XmlElement(name = "AdjustFreeUnitRequest", namespace = "", required = true)
    protected AdjustFreeUnitRequest adjustFreeUnitRequest;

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
     * Obtiene el valor de la propiedad adjustFreeUnitRequest.
     * 
     * @return
     *     possible object is
     *     {@link AdjustFreeUnitRequest }
     *     
     */
    public AdjustFreeUnitRequest getAdjustFreeUnitRequest() {
        return adjustFreeUnitRequest;
    }

    /**
     * Define el valor de la propiedad adjustFreeUnitRequest.
     * 
     * @param value
     *     allowed object is
     *     {@link AdjustFreeUnitRequest }
     *     
     */
    public void setAdjustFreeUnitRequest(AdjustFreeUnitRequest value) {
        this.adjustFreeUnitRequest = value;
    }

}
