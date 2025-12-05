
package com.huawei.bme.cbsinterface.arservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para PAResult complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="PAResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="PADetailID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="AgreedPaidDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="AgreedPaidAmt" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PAResult", propOrder = {
    "paDetailID",
    "agreedPaidDate",
    "agreedPaidAmt"
})
public class PAResult {

    @XmlElement(name = "PADetailID", required = true)
    protected String paDetailID;
    @XmlElement(name = "AgreedPaidDate", required = true)
    protected String agreedPaidDate;
    @XmlElement(name = "AgreedPaidAmt", required = true)
    protected String agreedPaidAmt;

    /**
     * Obtiene el valor de la propiedad paDetailID.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPADetailID() {
        return paDetailID;
    }

    /**
     * Define el valor de la propiedad paDetailID.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPADetailID(String value) {
        this.paDetailID = value;
    }

    /**
     * Obtiene el valor de la propiedad agreedPaidDate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAgreedPaidDate() {
        return agreedPaidDate;
    }

    /**
     * Define el valor de la propiedad agreedPaidDate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAgreedPaidDate(String value) {
        this.agreedPaidDate = value;
    }

    /**
     * Obtiene el valor de la propiedad agreedPaidAmt.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAgreedPaidAmt() {
        return agreedPaidAmt;
    }

    /**
     * Define el valor de la propiedad agreedPaidAmt.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAgreedPaidAmt(String value) {
        this.agreedPaidAmt = value;
    }

}
