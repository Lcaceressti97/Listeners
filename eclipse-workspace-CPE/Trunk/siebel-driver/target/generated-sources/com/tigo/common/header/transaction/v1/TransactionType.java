
package com.tigo.common.header.transaction.v1;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para transaction_type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="transaction_type"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="UTI" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ClientApplicationId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ClientTransactionId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="EndPointURL" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="EndPointId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "transaction_type", propOrder = {
    "uti",
    "clientApplicationId",
    "clientTransactionId",
    "endPointURL",
    "endPointId"
})
public class TransactionType {

    @XmlElement(name = "UTI")
    protected String uti;
    @XmlElement(name = "ClientApplicationId")
    protected String clientApplicationId;
    @XmlElement(name = "ClientTransactionId")
    protected String clientTransactionId;
    @XmlElement(name = "EndPointURL")
    protected String endPointURL;
    @XmlElement(name = "EndPointId")
    protected String endPointId;

    /**
     * Obtiene el valor de la propiedad uti.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUTI() {
        return uti;
    }

    /**
     * Define el valor de la propiedad uti.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUTI(String value) {
        this.uti = value;
    }

    /**
     * Obtiene el valor de la propiedad clientApplicationId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClientApplicationId() {
        return clientApplicationId;
    }

    /**
     * Define el valor de la propiedad clientApplicationId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClientApplicationId(String value) {
        this.clientApplicationId = value;
    }

    /**
     * Obtiene el valor de la propiedad clientTransactionId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getClientTransactionId() {
        return clientTransactionId;
    }

    /**
     * Define el valor de la propiedad clientTransactionId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setClientTransactionId(String value) {
        this.clientTransactionId = value;
    }

    /**
     * Obtiene el valor de la propiedad endPointURL.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEndPointURL() {
        return endPointURL;
    }

    /**
     * Define el valor de la propiedad endPointURL.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEndPointURL(String value) {
        this.endPointURL = value;
    }

    /**
     * Obtiene el valor de la propiedad endPointId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEndPointId() {
        return endPointId;
    }

    /**
     * Define el valor de la propiedad endPointId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEndPointId(String value) {
        this.endPointId = value;
    }

}
