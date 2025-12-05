package hn.com.tigo.ebs.service.uvcservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ModifyVoucherValidityPeriodRequest complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ModifyVoucherValidityPeriodRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="SerialNoList" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="NewStopDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="CardBEID" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ModifyVoucherValidityPeriodRequest", propOrder = {
    "serialNoList",
    "newStopDate",
    "cardBEID"
})
public class ModifyVoucherValidityPeriodRequest {

    @XmlElement(name = "SerialNoList", required = true, nillable = true)
    protected String serialNoList;
    @XmlElement(name = "NewStopDate", required = true, nillable = true)
    protected String newStopDate;
    @XmlElement(name = "CardBEID")
    protected Integer cardBEID;

    /**
     * Obtiene el valor de la propiedad serialNoList.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSerialNoList() {
        return serialNoList;
    }

    /**
     * Define el valor de la propiedad serialNoList.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSerialNoList(String value) {
        this.serialNoList = value;
    }

    /**
     * Obtiene el valor de la propiedad newStopDate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNewStopDate() {
        return newStopDate;
    }

    /**
     * Define el valor de la propiedad newStopDate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNewStopDate(String value) {
        this.newStopDate = value;
    }

    /**
     * Obtiene el valor de la propiedad cardBEID.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getCardBEID() {
        return cardBEID;
    }

    /**
     * Define el valor de la propiedad cardBEID.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setCardBEID(Integer value) {
        this.cardBEID = value;
    }

}
