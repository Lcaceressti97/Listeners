package hn.com.tigo.ebs.service.uvcservices;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para QueryRechargeLogRequest complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="QueryRechargeLogRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="SerialNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RechargeNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StartDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="EndDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "QueryRechargeLogRequest", propOrder = {
    "serialNo",
    "rechargeNumber",
    "startDate",
    "endDate",
    "cardBEID"
})
public class QueryRechargeLogRequest {

    @XmlElementRef(name = "SerialNo", namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", type = JAXBElement.class, required = false)
    protected JAXBElement<String> serialNo;
    @XmlElementRef(name = "RechargeNumber", namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", type = JAXBElement.class, required = false)
    protected JAXBElement<String> rechargeNumber;
    @XmlElementRef(name = "StartDate", namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", type = JAXBElement.class, required = false)
    protected JAXBElement<String> startDate;
    @XmlElementRef(name = "EndDate", namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", type = JAXBElement.class, required = false)
    protected JAXBElement<String> endDate;
    @XmlElementRef(name = "CardBEID", namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", type = JAXBElement.class, required = false)
    protected JAXBElement<Integer> cardBEID;

    /**
     * Obtiene el valor de la propiedad serialNo.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getSerialNo() {
        return serialNo;
    }

    /**
     * Define el valor de la propiedad serialNo.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setSerialNo(JAXBElement<String> value) {
        this.serialNo = value;
    }

    /**
     * Obtiene el valor de la propiedad rechargeNumber.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getRechargeNumber() {
        return rechargeNumber;
    }

    /**
     * Define el valor de la propiedad rechargeNumber.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setRechargeNumber(JAXBElement<String> value) {
        this.rechargeNumber = value;
    }

    /**
     * Obtiene el valor de la propiedad startDate.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getStartDate() {
        return startDate;
    }

    /**
     * Define el valor de la propiedad startDate.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setStartDate(JAXBElement<String> value) {
        this.startDate = value;
    }

    /**
     * Obtiene el valor de la propiedad endDate.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getEndDate() {
        return endDate;
    }

    /**
     * Define el valor de la propiedad endDate.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setEndDate(JAXBElement<String> value) {
        this.endDate = value;
    }

    /**
     * Obtiene el valor de la propiedad cardBEID.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public JAXBElement<Integer> getCardBEID() {
        return cardBEID;
    }

    /**
     * Define el valor de la propiedad cardBEID.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Integer }{@code >}
     *     
     */
    public void setCardBEID(JAXBElement<Integer> value) {
        this.cardBEID = value;
    }

}
