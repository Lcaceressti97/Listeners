package hn.com.tigo.ebs.service.uvccommon;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para VoucherMakingType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="VoucherMakingType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="FaceValue" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="CardmakingFile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Cardmanufacturer" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "VoucherMakingType", propOrder = {
    "faceValue",
    "cardmakingFile",
    "cardmanufacturer"
})
public class VoucherMakingType {

    @XmlElement(name = "FaceValue")
    protected Integer faceValue;
    @XmlElement(name = "CardmakingFile")
    protected String cardmakingFile;
    @XmlElement(name = "Cardmanufacturer")
    protected String cardmanufacturer;

    /**
     * Obtiene el valor de la propiedad faceValue.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getFaceValue() {
        return faceValue;
    }

    /**
     * Define el valor de la propiedad faceValue.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setFaceValue(Integer value) {
        this.faceValue = value;
    }

    /**
     * Obtiene el valor de la propiedad cardmakingFile.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCardmakingFile() {
        return cardmakingFile;
    }

    /**
     * Define el valor de la propiedad cardmakingFile.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCardmakingFile(String value) {
        this.cardmakingFile = value;
    }

    /**
     * Obtiene el valor de la propiedad cardmanufacturer.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCardmanufacturer() {
        return cardmanufacturer;
    }

    /**
     * Define el valor de la propiedad cardmanufacturer.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCardmanufacturer(String value) {
        this.cardmanufacturer = value;
    }

}
