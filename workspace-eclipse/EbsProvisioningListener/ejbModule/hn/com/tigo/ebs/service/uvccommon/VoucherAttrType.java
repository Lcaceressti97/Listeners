package hn.com.tigo.ebs.service.uvccommon;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para VoucherAttrType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="VoucherAttrType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="SeqLength" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="FaceValue" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="CurrencyType" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="CardType" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="CardStopDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="Prolongdays" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="Cardmanufacturer" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
@XmlType(name = "VoucherAttrType", propOrder = {
    "seqLength",
    "faceValue",
    "currencyType",
    "cardType",
    "cardStopDate",
    "prolongdays",
    "cardmanufacturer",
    "cardBEID"
})
public class VoucherAttrType {

    @XmlElement(name = "SeqLength")
    protected int seqLength;
    @XmlElement(name = "FaceValue")
    protected int faceValue;
    @XmlElement(name = "CurrencyType")
    protected int currencyType;
    @XmlElement(name = "CardType")
    protected int cardType;
    @XmlElement(name = "CardStopDate", required = true)
    protected String cardStopDate;
    @XmlElement(name = "Prolongdays")
    protected int prolongdays;
    @XmlElement(name = "Cardmanufacturer")
    protected int cardmanufacturer;
    @XmlElement(name = "CardBEID")
    protected Integer cardBEID;

    /**
     * Obtiene el valor de la propiedad seqLength.
     * 
     */
    public int getSeqLength() {
        return seqLength;
    }

    /**
     * Define el valor de la propiedad seqLength.
     * 
     */
    public void setSeqLength(int value) {
        this.seqLength = value;
    }

    /**
     * Obtiene el valor de la propiedad faceValue.
     * 
     */
    public int getFaceValue() {
        return faceValue;
    }

    /**
     * Define el valor de la propiedad faceValue.
     * 
     */
    public void setFaceValue(int value) {
        this.faceValue = value;
    }

    /**
     * Obtiene el valor de la propiedad currencyType.
     * 
     */
    public int getCurrencyType() {
        return currencyType;
    }

    /**
     * Define el valor de la propiedad currencyType.
     * 
     */
    public void setCurrencyType(int value) {
        this.currencyType = value;
    }

    /**
     * Obtiene el valor de la propiedad cardType.
     * 
     */
    public int getCardType() {
        return cardType;
    }

    /**
     * Define el valor de la propiedad cardType.
     * 
     */
    public void setCardType(int value) {
        this.cardType = value;
    }

    /**
     * Obtiene el valor de la propiedad cardStopDate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCardStopDate() {
        return cardStopDate;
    }

    /**
     * Define el valor de la propiedad cardStopDate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCardStopDate(String value) {
        this.cardStopDate = value;
    }

    /**
     * Obtiene el valor de la propiedad prolongdays.
     * 
     */
    public int getProlongdays() {
        return prolongdays;
    }

    /**
     * Define el valor de la propiedad prolongdays.
     * 
     */
    public void setProlongdays(int value) {
        this.prolongdays = value;
    }

    /**
     * Obtiene el valor de la propiedad cardmanufacturer.
     * 
     */
    public int getCardmanufacturer() {
        return cardmanufacturer;
    }

    /**
     * Define el valor de la propiedad cardmanufacturer.
     * 
     */
    public void setCardmanufacturer(int value) {
        this.cardmanufacturer = value;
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
