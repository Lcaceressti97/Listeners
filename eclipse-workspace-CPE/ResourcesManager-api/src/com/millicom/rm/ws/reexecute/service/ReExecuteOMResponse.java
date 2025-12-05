
package com.millicom.rm.ws.reexecute.service;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para reExecuteOMResponse complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="reExecuteOMResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="code" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="errorMessage" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="outgoingMessageList" type="{http://service.reExecute.ws.rm.millicom.com/}wOutgoingMessagesDTO" maxOccurs="unbounded" minOccurs="0"/>
 *         &lt;element name="reponseMessage" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "reExecuteOMResponse", propOrder = {
    "code",
    "errorMessage",
    "outgoingMessageList",
    "reponseMessage"
})
public class ReExecuteOMResponse {

    protected String code;
    protected String errorMessage;
    @XmlElement(nillable = true)
    protected List<WOutgoingMessagesDTO> outgoingMessageList;
    protected String reponseMessage;

    /**
     * Obtiene el valor de la propiedad code.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCode() {
        return code;
    }

    /**
     * Define el valor de la propiedad code.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCode(String value) {
        this.code = value;
    }

    /**
     * Obtiene el valor de la propiedad errorMessage.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getErrorMessage() {
        return errorMessage;
    }

    /**
     * Define el valor de la propiedad errorMessage.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setErrorMessage(String value) {
        this.errorMessage = value;
    }

    /**
     * Gets the value of the outgoingMessageList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the outgoingMessageList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getOutgoingMessageList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link WOutgoingMessagesDTO }
     * 
     * 
     */
    public List<WOutgoingMessagesDTO> getOutgoingMessageList() {
        if (outgoingMessageList == null) {
            outgoingMessageList = new ArrayList<WOutgoingMessagesDTO>();
        }
        return this.outgoingMessageList;
    }

    /**
     * Obtiene el valor de la propiedad reponseMessage.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReponseMessage() {
        return reponseMessage;
    }

    /**
     * Define el valor de la propiedad reponseMessage.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReponseMessage(String value) {
        this.reponseMessage = value;
    }

}
