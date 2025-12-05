
package com.huawei.bme.cbsinterface.bccommon;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para SubIdentity complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="SubIdentity">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="SubIdentityType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="SubIdentity" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="PrimaryFlag" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SubIdentity", propOrder = {
    "subIdentityType",
    "subIdentity",
    "primaryFlag"
})
public class SubIdentity {

    @XmlElement(name = "SubIdentityType", required = true)
    protected String subIdentityType;
    @XmlElement(name = "SubIdentity", required = true)
    protected String subIdentity;
    @XmlElement(name = "PrimaryFlag", required = true)
    protected String primaryFlag;

    /**
     * Obtiene el valor de la propiedad subIdentityType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSubIdentityType() {
        return subIdentityType;
    }

    /**
     * Define el valor de la propiedad subIdentityType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSubIdentityType(String value) {
        this.subIdentityType = value;
    }

    /**
     * Obtiene el valor de la propiedad subIdentity.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSubIdentity() {
        return subIdentity;
    }

    /**
     * Define el valor de la propiedad subIdentity.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSubIdentity(String value) {
        this.subIdentity = value;
    }

    /**
     * Obtiene el valor de la propiedad primaryFlag.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrimaryFlag() {
        return primaryFlag;
    }

    /**
     * Define el valor de la propiedad primaryFlag.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrimaryFlag(String value) {
        this.primaryFlag = value;
    }

}
