
package com.huawei.bme.cbsinterface.arservices;

import java.math.BigInteger;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.huawei.cbs.ar.wsservice.arcommon.SimpleProperty;


/**
 * <p>Clase Java para CashRegisterOperateRequest complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="CashRegisterOperateRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="OperID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="DirectorOperID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="OperType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="Amount" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="AdditionalProperty" type="{http://cbs.huawei.com/ar/wsservice/arcommon}SimpleProperty" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CashRegisterOperateRequest", propOrder = {
    "operID",
    "directorOperID",
    "operType",
    "currencyID",
    "amount",
    "additionalProperty"
})
public class CashRegisterOperateRequest {

    @XmlElement(name = "OperID")
    protected long operID;
    @XmlElement(name = "DirectorOperID")
    protected long directorOperID;
    @XmlElement(name = "OperType", required = true)
    protected String operType;
    @XmlElement(name = "CurrencyID")
    protected BigInteger currencyID;
    @XmlElement(name = "Amount")
    protected Long amount;
    @XmlElement(name = "AdditionalProperty")
    protected SimpleProperty additionalProperty;

    /**
     * Obtiene el valor de la propiedad operID.
     * 
     */
    public long getOperID() {
        return operID;
    }

    /**
     * Define el valor de la propiedad operID.
     * 
     */
    public void setOperID(long value) {
        this.operID = value;
    }

    /**
     * Obtiene el valor de la propiedad directorOperID.
     * 
     */
    public long getDirectorOperID() {
        return directorOperID;
    }

    /**
     * Define el valor de la propiedad directorOperID.
     * 
     */
    public void setDirectorOperID(long value) {
        this.directorOperID = value;
    }

    /**
     * Obtiene el valor de la propiedad operType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOperType() {
        return operType;
    }

    /**
     * Define el valor de la propiedad operType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOperType(String value) {
        this.operType = value;
    }

    /**
     * Obtiene el valor de la propiedad currencyID.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCurrencyID() {
        return currencyID;
    }

    /**
     * Define el valor de la propiedad currencyID.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCurrencyID(BigInteger value) {
        this.currencyID = value;
    }

    /**
     * Obtiene el valor de la propiedad amount.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getAmount() {
        return amount;
    }

    /**
     * Define el valor de la propiedad amount.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setAmount(Long value) {
        this.amount = value;
    }

    /**
     * Obtiene el valor de la propiedad additionalProperty.
     * 
     * @return
     *     possible object is
     *     {@link SimpleProperty }
     *     
     */
    public SimpleProperty getAdditionalProperty() {
        return additionalProperty;
    }

    /**
     * Define el valor de la propiedad additionalProperty.
     * 
     * @param value
     *     allowed object is
     *     {@link SimpleProperty }
     *     
     */
    public void setAdditionalProperty(SimpleProperty value) {
        this.additionalProperty = value;
    }

}
