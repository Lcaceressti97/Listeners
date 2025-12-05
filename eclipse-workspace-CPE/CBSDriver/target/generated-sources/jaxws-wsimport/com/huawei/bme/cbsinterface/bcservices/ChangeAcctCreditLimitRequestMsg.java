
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
 *         &lt;element name="ChangeAcctCreditLimitRequest" type="{http://www.huawei.com/bme/cbsinterface/bcservices}ChangeAcctCreditLimitRequest"/>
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
    "changeAcctCreditLimitRequest"
})
@XmlRootElement(name = "ChangeAcctCreditLimitRequestMsg")
public class ChangeAcctCreditLimitRequestMsg {

    @XmlElement(name = "RequestHeader", namespace = "", required = true)
    protected RequestHeader requestHeader;
    @XmlElement(name = "ChangeAcctCreditLimitRequest", namespace = "", required = true)
    protected ChangeAcctCreditLimitRequest changeAcctCreditLimitRequest;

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
     * Obtiene el valor de la propiedad changeAcctCreditLimitRequest.
     * 
     * @return
     *     possible object is
     *     {@link ChangeAcctCreditLimitRequest }
     *     
     */
    public ChangeAcctCreditLimitRequest getChangeAcctCreditLimitRequest() {
        return changeAcctCreditLimitRequest;
    }

    /**
     * Define el valor de la propiedad changeAcctCreditLimitRequest.
     * 
     * @param value
     *     allowed object is
     *     {@link ChangeAcctCreditLimitRequest }
     *     
     */
    public void setChangeAcctCreditLimitRequest(ChangeAcctCreditLimitRequest value) {
        this.changeAcctCreditLimitRequest = value;
    }

}
