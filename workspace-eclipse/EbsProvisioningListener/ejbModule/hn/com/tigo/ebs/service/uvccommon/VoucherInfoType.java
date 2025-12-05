package hn.com.tigo.ebs.service.uvccommon;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para VoucherInfoType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="VoucherInfoType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="BatchID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="SerialNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FaceValue" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="Currency" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="Decimal" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="CardStartDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CardStopDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="HotCardFlag" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="CurDistributor" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TradeTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RechargeNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CardCosID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CardCosName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CallingNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CreateDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ChannelType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "VoucherInfoType", propOrder = {
    "batchID",
    "serialNo",
    "faceValue",
    "currency",
    "decimal",
    "cardStartDate",
    "cardStopDate",
    "hotCardFlag",
    "curDistributor",
    "tradeTime",
    "rechargeNumber",
    "cardCosID",
    "cardCosName",
    "callingNumber",
    "createDate",
    "channelType"
})
public class VoucherInfoType {

    @XmlElement(name = "BatchID")
    protected String batchID;
    @XmlElement(name = "SerialNo")
    protected String serialNo;
    @XmlElement(name = "FaceValue")
    protected Integer faceValue;
    @XmlElement(name = "Currency")
    protected Integer currency;
    @XmlElement(name = "Decimal")
    protected Integer decimal;
    @XmlElement(name = "CardStartDate")
    protected String cardStartDate;
    @XmlElement(name = "CardStopDate")
    protected String cardStopDate;
    @XmlElement(name = "HotCardFlag")
    protected Integer hotCardFlag;
    @XmlElement(name = "CurDistributor")
    protected String curDistributor;
    @XmlElement(name = "TradeTime")
    protected String tradeTime;
    @XmlElement(name = "RechargeNumber")
    protected String rechargeNumber;
    @XmlElement(name = "CardCosID")
    protected String cardCosID;
    @XmlElement(name = "CardCosName")
    protected String cardCosName;
    @XmlElement(name = "CallingNumber")
    protected String callingNumber;
    @XmlElement(name = "CreateDate")
    protected String createDate;
    @XmlElement(name = "ChannelType")
    protected String channelType;

    /**
     * Obtiene el valor de la propiedad batchID.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBatchID() {
        return batchID;
    }

    /**
     * Define el valor de la propiedad batchID.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBatchID(String value) {
        this.batchID = value;
    }

    /**
     * Obtiene el valor de la propiedad serialNo.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSerialNo() {
        return serialNo;
    }

    /**
     * Define el valor de la propiedad serialNo.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSerialNo(String value) {
        this.serialNo = value;
    }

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
     * Obtiene el valor de la propiedad currency.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getCurrency() {
        return currency;
    }

    /**
     * Define el valor de la propiedad currency.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setCurrency(Integer value) {
        this.currency = value;
    }

    /**
     * Obtiene el valor de la propiedad decimal.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getDecimal() {
        return decimal;
    }

    /**
     * Define el valor de la propiedad decimal.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setDecimal(Integer value) {
        this.decimal = value;
    }

    /**
     * Obtiene el valor de la propiedad cardStartDate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCardStartDate() {
        return cardStartDate;
    }

    /**
     * Define el valor de la propiedad cardStartDate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCardStartDate(String value) {
        this.cardStartDate = value;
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
     * Obtiene el valor de la propiedad hotCardFlag.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getHotCardFlag() {
        return hotCardFlag;
    }

    /**
     * Define el valor de la propiedad hotCardFlag.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setHotCardFlag(Integer value) {
        this.hotCardFlag = value;
    }

    /**
     * Obtiene el valor de la propiedad curDistributor.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCurDistributor() {
        return curDistributor;
    }

    /**
     * Define el valor de la propiedad curDistributor.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCurDistributor(String value) {
        this.curDistributor = value;
    }

    /**
     * Obtiene el valor de la propiedad tradeTime.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTradeTime() {
        return tradeTime;
    }

    /**
     * Define el valor de la propiedad tradeTime.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTradeTime(String value) {
        this.tradeTime = value;
    }

    /**
     * Obtiene el valor de la propiedad rechargeNumber.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRechargeNumber() {
        return rechargeNumber;
    }

    /**
     * Define el valor de la propiedad rechargeNumber.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRechargeNumber(String value) {
        this.rechargeNumber = value;
    }

    /**
     * Obtiene el valor de la propiedad cardCosID.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCardCosID() {
        return cardCosID;
    }

    /**
     * Define el valor de la propiedad cardCosID.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCardCosID(String value) {
        this.cardCosID = value;
    }

    /**
     * Obtiene el valor de la propiedad cardCosName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCardCosName() {
        return cardCosName;
    }

    /**
     * Define el valor de la propiedad cardCosName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCardCosName(String value) {
        this.cardCosName = value;
    }

    /**
     * Obtiene el valor de la propiedad callingNumber.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCallingNumber() {
        return callingNumber;
    }

    /**
     * Define el valor de la propiedad callingNumber.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCallingNumber(String value) {
        this.callingNumber = value;
    }

    /**
     * Obtiene el valor de la propiedad createDate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCreateDate() {
        return createDate;
    }

    /**
     * Define el valor de la propiedad createDate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCreateDate(String value) {
        this.createDate = value;
    }

    /**
     * Obtiene el valor de la propiedad channelType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getChannelType() {
        return channelType;
    }

    /**
     * Define el valor de la propiedad channelType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setChannelType(String value) {
        this.channelType = value;
    }

}
