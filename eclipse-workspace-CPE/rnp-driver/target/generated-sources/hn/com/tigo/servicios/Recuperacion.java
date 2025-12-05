
package hn.com.tigo.servicios;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para recuperacion complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="recuperacion"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="idapp" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="identidad" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "recuperacion", propOrder = {
    "idapp",
    "identidad"
})
public class Recuperacion {

    protected String idapp;
    protected String identidad;

    /**
     * Obtiene el valor de la propiedad idapp.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdapp() {
        return idapp;
    }

    /**
     * Define el valor de la propiedad idapp.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdapp(String value) {
        this.idapp = value;
    }

    /**
     * Obtiene el valor de la propiedad identidad.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdentidad() {
        return identidad;
    }

    /**
     * Define el valor de la propiedad identidad.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdentidad(String value) {
        this.identidad = value;
    }

}
