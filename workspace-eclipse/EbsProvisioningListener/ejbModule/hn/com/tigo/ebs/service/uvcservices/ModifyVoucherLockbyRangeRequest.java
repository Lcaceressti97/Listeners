package hn.com.tigo.ebs.service.uvcservices;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ModifyVoucherLockbyRangeRequest complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ModifyVoucherLockbyRangeRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="StartSerialNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="StopSerialNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="OperationType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="OperationReason" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "ModifyVoucherLockbyRangeRequest", propOrder = {
    "startSerialNo",
    "stopSerialNo",
    "operationType",
    "operationReason",
    "cardBEID"
})
public class ModifyVoucherLockbyRangeRequest {

    @XmlElement(name = "StartSerialNo", required = true, nillable = true)
    protected String startSerialNo;
    @XmlElement(name = "StopSerialNo", required = true, nillable = true)
    protected String stopSerialNo;
    @XmlElement(name = "OperationType", required = true, nillable = true)
    protected String operationType;
    @XmlElementRef(name = "OperationReason", namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", type = JAXBElement.class, required = false)
    protected JAXBElement<String> operationReason;
    @XmlElement(name = "CardBEID")
    protected Integer cardBEID;

    /**
     * Obtiene el valor de la propiedad startSerialNo.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStartSerialNo() {
        return startSerialNo;
    }

    /**
     * Define el valor de la propiedad startSerialNo.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStartSerialNo(String value) {
        this.startSerialNo = value;
    }

    /**
     * Obtiene el valor de la propiedad stopSerialNo.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStopSerialNo() {
        return stopSerialNo;
    }

    /**
     * Define el valor de la propiedad stopSerialNo.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStopSerialNo(String value) {
        this.stopSerialNo = value;
    }

    /**
     * Obtiene el valor de la propiedad operationType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOperationType() {
        return operationType;
    }

    /**
     * Define el valor de la propiedad operationType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOperationType(String value) {
        this.operationType = value;
    }

    /**
     * Obtiene el valor de la propiedad operationReason.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getOperationReason() {
        return operationReason;
    }

    /**
     * Define el valor de la propiedad operationReason.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setOperationReason(JAXBElement<String> value) {
        this.operationReason = value;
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
