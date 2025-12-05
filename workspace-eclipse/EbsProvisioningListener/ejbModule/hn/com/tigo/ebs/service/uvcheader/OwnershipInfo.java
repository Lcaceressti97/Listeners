package hn.com.tigo.ebs.service.uvcheader;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para OwnershipInfo complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="OwnershipInfo">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="BEID" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="BRID" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "OwnershipInfo", propOrder = {
    "beid",
    "brid"
})
public class OwnershipInfo {

    @XmlElement(name = "BEID")
    protected int beid;
    @XmlElement(name = "BRID")
    protected Integer brid;

    /**
     * Obtiene el valor de la propiedad beid.
     * 
     */
    public int getBEID() {
        return beid;
    }

    /**
     * Define el valor de la propiedad beid.
     * 
     */
    public void setBEID(int value) {
        this.beid = value;
    }

    /**
     * Obtiene el valor de la propiedad brid.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getBRID() {
        return brid;
    }

    /**
     * Define el valor de la propiedad brid.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setBRID(Integer value) {
        this.brid = value;
    }

}
