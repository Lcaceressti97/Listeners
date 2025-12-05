//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.7 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2022.08.15 a las 07:13:06 PM CST 
//


package hn.com.tigo.josm.component.dto;

import java.io.Serializable;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para channelDetail complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="channelDetail">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="idchannel" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="descriptionChannel" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "channelDetail", namespace = "http://tigo.com.hn/component/channelPageResponse/V1", propOrder = {
    "idchannel",
    "descriptionChannel"
})
public class ChannelDetail
    implements Serializable
{

    private final static long serialVersionUID = 1L;
    protected long idchannel;
    @XmlElement(required = true)
    protected String descriptionChannel;

    /**
     * Obtiene el valor de la propiedad idchannel.
     * 
     */
    public long getIdchannel() {
        return idchannel;
    }

    /**
     * Define el valor de la propiedad idchannel.
     * 
     */
    public void setIdchannel(long value) {
        this.idchannel = value;
    }

    public boolean isSetIdchannel() {
        return true;
    }

    /**
     * Obtiene el valor de la propiedad descriptionChannel.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescriptionChannel() {
        return descriptionChannel;
    }

    /**
     * Define el valor de la propiedad descriptionChannel.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescriptionChannel(String value) {
        this.descriptionChannel = value;
    }

    public boolean isSetDescriptionChannel() {
        return (this.descriptionChannel!= null);
    }

}
