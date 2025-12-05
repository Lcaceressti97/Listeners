
package hn.com.tigo.ebs.service.uvccommon;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para RechargeResouceType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="RechargeResouceType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="ResId" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="ResLeft" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RechargeResouceType", propOrder = {
    "resId",
    "resLeft"
})
public class RechargeResouceType {

    @XmlElement(name = "ResId")
    protected Integer resId;
    @XmlElement(name = "ResLeft")
    protected Integer resLeft;

    /**
     * Obtiene el valor de la propiedad resId.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getResId() {
        return resId;
    }

    /**
     * Define el valor de la propiedad resId.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setResId(Integer value) {
        this.resId = value;
    }

    /**
     * Obtiene el valor de la propiedad resLeft.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getResLeft() {
        return resLeft;
    }

    /**
     * Define el valor de la propiedad resLeft.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setResLeft(Integer value) {
        this.resLeft = value;
    }

}
