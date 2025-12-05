
package hn.com.tigo.ebs.service.uvccommon;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para FailListType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="FailListType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="FailNum" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="FailFile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "FailListType", propOrder = {
    "failNum",
    "failFile"
})
public class FailListType {

    @XmlElement(name = "FailNum")
    protected Integer failNum;
    @XmlElement(name = "FailFile")
    protected String failFile;

    /**
     * Obtiene el valor de la propiedad failNum.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getFailNum() {
        return failNum;
    }

    /**
     * Define el valor de la propiedad failNum.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setFailNum(Integer value) {
        this.failNum = value;
    }

    /**
     * Obtiene el valor de la propiedad failFile.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFailFile() {
        return failFile;
    }

    /**
     * Define el valor de la propiedad failFile.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFailFile(String value) {
        this.failFile = value;
    }

}
