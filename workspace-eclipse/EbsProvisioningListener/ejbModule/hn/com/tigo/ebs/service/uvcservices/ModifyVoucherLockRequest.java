package hn.com.tigo.ebs.service.uvcservices;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ModifyVoucherLockRequest complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ModifyVoucherLockRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="SerialNoList" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
@XmlType(name = "ModifyVoucherLockRequest", propOrder = {
    "serialNoList",
    "operationType",
    "operationReason",
    "cardBEID"
})
public class ModifyVoucherLockRequest {

    @XmlElement(name = "SerialNoList", required = true, nillable = true)
    protected String serialNoList;
    @XmlElement(name = "OperationType", required = true, nillable = true)
    protected String operationType;
    @XmlElementRef(name = "OperationReason", namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", type = JAXBElement.class, required = false)
    protected JAXBElement<String> operationReason;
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
