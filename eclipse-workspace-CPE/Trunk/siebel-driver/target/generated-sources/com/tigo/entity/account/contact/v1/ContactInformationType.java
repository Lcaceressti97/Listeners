
package com.tigo.entity.account.contact.v1;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.tigo.entity.account.document.v1.IdentityDocumentType;


/**
 * <p>Clase Java para contact_information_type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="contact_information_type"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="FirtsName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="LastName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="Country" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element ref="{http://tigo.com/entity/account/document/v1}IdentityDocument"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "contact_information_type", propOrder = {
    "firtsName",
    "lastName",
    "country",
    "identityDocument"
})
public class ContactInformationType {

    @XmlElement(name = "FirtsName")
    protected String firtsName;
    @XmlElement(name = "LastName")
    protected String lastName;
    @XmlElement(name = "Country")
    protected String country;
    @XmlElement(name = "IdentityDocument", namespace = "http://tigo.com/entity/account/document/v1", required = true)
    protected IdentityDocumentType identityDocument;

    /**
     * Obtiene el valor de la propiedad firtsName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFirtsName() {
        return firtsName;
    }

    /**
     * Define el valor de la propiedad firtsName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFirtsName(String value) {
        this.firtsName = value;
    }

    /**
     * Obtiene el valor de la propiedad lastName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Define el valor de la propiedad lastName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLastName(String value) {
        this.lastName = value;
    }

    /**
     * Obtiene el valor de la propiedad country.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCountry() {
        return country;
    }

    /**
     * Define el valor de la propiedad country.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCountry(String value) {
        this.country = value;
    }

    /**
     * Obtiene el valor de la propiedad identityDocument.
     * 
     * @return
     *     possible object is
     *     {@link IdentityDocumentType }
     *     
     */
    public IdentityDocumentType getIdentityDocument() {
        return identityDocument;
    }

    /**
     * Define el valor de la propiedad identityDocument.
     * 
     * @param value
     *     allowed object is
     *     {@link IdentityDocumentType }
     *     
     */
    public void setIdentityDocument(IdentityDocumentType value) {
        this.identityDocument = value;
    }

}
