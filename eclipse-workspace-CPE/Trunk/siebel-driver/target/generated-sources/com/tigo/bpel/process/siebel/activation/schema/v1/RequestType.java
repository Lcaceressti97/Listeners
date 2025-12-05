
package com.tigo.bpel.process.siebel.activation.schema.v1;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para request_type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="request_type"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="ClientList" type="{http://tigo.com/bpel/process/siebel/activation/schema/v1}client_list_type"/&gt;
 *         &lt;element name="ParameterList" type="{http://tigo.com/bpel/process/siebel/activation/schema/v1}parameter_list_type"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "request_type", propOrder = {
    "clientList",
    "parameterList"
})
public class RequestType {

    @XmlElement(name = "ClientList", required = true)
    protected ClientListType clientList;
    @XmlElement(name = "ParameterList", required = true)
    protected ParameterListType parameterList;

    /**
     * Obtiene el valor de la propiedad clientList.
     * 
     * @return
     *     possible object is
     *     {@link ClientListType }
     *     
     */
    public ClientListType getClientList() {
        return clientList;
    }

    /**
     * Define el valor de la propiedad clientList.
     * 
     * @param value
     *     allowed object is
     *     {@link ClientListType }
     *     
     */
    public void setClientList(ClientListType value) {
        this.clientList = value;
    }

    /**
     * Obtiene el valor de la propiedad parameterList.
     * 
     * @return
     *     possible object is
     *     {@link ParameterListType }
     *     
     */
    public ParameterListType getParameterList() {
        return parameterList;
    }

    /**
     * Define el valor de la propiedad parameterList.
     * 
     * @param value
     *     allowed object is
     *     {@link ParameterListType }
     *     
     */
    public void setParameterList(ParameterListType value) {
        this.parameterList = value;
    }

}
