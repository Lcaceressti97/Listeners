package hn.com.tigo.ebs.service.uvccommon;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para SuccessListType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="SuccessListType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="SuccessNum" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="SuccessFile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SuccessListType", propOrder = {
    "successNum",
    "successFile"
})
public class SuccessListType {

    @XmlElement(name = "SuccessNum")
    protected Integer successNum;
    @XmlElement(name = "SuccessFile")
    protected String successFile;

    /**
     * Obtiene el valor de la propiedad successNum.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getSuccessNum() {
        return successNum;
    }

    /**
     * Define el valor de la propiedad successNum.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setSuccessNum(Integer value) {
        this.successNum = value;
    }

    /**
     * Obtiene el valor de la propiedad successFile.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSuccessFile() {
        return successFile;
    }

    /**
     * Define el valor de la propiedad successFile.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSuccessFile(String value) {
        this.successFile = value;
    }

}
