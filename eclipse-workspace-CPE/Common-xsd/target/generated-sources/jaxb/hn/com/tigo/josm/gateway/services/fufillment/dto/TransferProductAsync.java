//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.7 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2022.08.15 a las 07:13:04 PM CST 
//


package hn.com.tigo.josm.gateway.services.fufillment.dto;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para transferProductAsync complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="transferProductAsync">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="channelId" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="ePINAgentIdDestination" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="productId" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="ePINAgentIdOrigin" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="externalTransacionId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="comment" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="additionalParameters" type="{http://ws.business.api.fulfillmentengine.millicom.com/}additionalParameterDTO" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "transferProductAsync", propOrder = {
    "channelId",
    "epinAgentIdDestination",
    "productId",
    "epinAgentIdOrigin",
    "externalTransacionId",
    "comment",
    "additionalParameters"
})
public class TransferProductAsync {

    protected Integer channelId;
    @XmlElement(name = "ePINAgentIdDestination")
    protected Integer epinAgentIdDestination;
    protected Integer productId;
    @XmlElement(name = "ePINAgentIdOrigin")
    protected Integer epinAgentIdOrigin;
    protected String externalTransacionId;
    protected String comment;
    @XmlElement(nillable = true)
    protected List<AdditionalParameterDTO> additionalParameters;

    /**
     * Obtiene el valor de la propiedad channelId.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getChannelId() {
        return channelId;
    }

    /**
     * Define el valor de la propiedad channelId.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setChannelId(Integer value) {
        this.channelId = value;
    }

    /**
     * Obtiene el valor de la propiedad epinAgentIdDestination.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getEPINAgentIdDestination() {
        return epinAgentIdDestination;
    }

    /**
     * Define el valor de la propiedad epinAgentIdDestination.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setEPINAgentIdDestination(Integer value) {
        this.epinAgentIdDestination = value;
    }

    /**
     * Obtiene el valor de la propiedad productId.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getProductId() {
        return productId;
    }

    /**
     * Define el valor de la propiedad productId.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setProductId(Integer value) {
        this.productId = value;
    }

    /**
     * Obtiene el valor de la propiedad epinAgentIdOrigin.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getEPINAgentIdOrigin() {
        return epinAgentIdOrigin;
    }

    /**
     * Define el valor de la propiedad epinAgentIdOrigin.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setEPINAgentIdOrigin(Integer value) {
        this.epinAgentIdOrigin = value;
    }

    /**
     * Obtiene el valor de la propiedad externalTransacionId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExternalTransacionId() {
        return externalTransacionId;
    }

    /**
     * Define el valor de la propiedad externalTransacionId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExternalTransacionId(String value) {
        this.externalTransacionId = value;
    }

    /**
     * Obtiene el valor de la propiedad comment.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getComment() {
        return comment;
    }

    /**
     * Define el valor de la propiedad comment.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setComment(String value) {
        this.comment = value;
    }

    /**
     * Gets the value of the additionalParameters property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the additionalParameters property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAdditionalParameters().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AdditionalParameterDTO }
     * 
     * 
     */
    public List<AdditionalParameterDTO> getAdditionalParameters() {
        if (additionalParameters == null) {
            additionalParameters = new ArrayList<AdditionalParameterDTO>();
        }
        return this.additionalParameters;
    }

}
