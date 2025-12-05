
package com.huawei.cbs.ar.wsservice.arcommon;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para FeeDetailValue complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="FeeDetailValue">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="ChargeSeq" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *         &lt;element name="SalesAmount" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="UnitPrice" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="ChargeAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="DiscountAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="WaiveAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="ResTypeID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ResModeID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Tax" type="{http://cbs.huawei.com/ar/wsservice/arcommon}Tax" maxOccurs="unbounded" minOccurs="0"/>
 *         &lt;element name="ChargeType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DepositType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PaymentDetail" type="{http://cbs.huawei.com/ar/wsservice/arcommon}PaymentDetailValue" maxOccurs="unbounded"/>
 *         &lt;element name="Remark" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AdditionalProperty" type="{http://cbs.huawei.com/ar/wsservice/arcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "FeeDetailValue", propOrder = {
    "chargeSeq",
    "chargeCode",
    "offeringID",
    "currencyID",
    "salesAmount",
    "unitPrice",
    "chargeAmt",
    "discountAmt",
    "waiveAmt",
    "resTypeID",
    "resModeID",
    "tax",
    "chargeType",
    "depositType",
    "paymentDetail",
    "remark",
    "additionalProperty"
})
public class FeeDetailValue {

    @XmlElement(name = "ChargeSeq", required = true)
    protected String chargeSeq;
    @XmlElement(name = "ChargeCode", required = true)
    protected String chargeCode;
    @XmlElement(name = "OfferingID")
    protected BigInteger offeringID;
    @XmlElement(name = "CurrencyID", required = true)
    protected BigInteger currencyID;
    @XmlElement(name = "SalesAmount")
    protected BigInteger salesAmount;
    @XmlElement(name = "UnitPrice")
    protected Long unitPrice;
    @XmlElement(name = "ChargeAmt")
    protected long chargeAmt;
    @XmlElement(name = "DiscountAmt")
    protected long discountAmt;
    @XmlElement(name = "WaiveAmt")
    protected long waiveAmt;
    @XmlElement(name = "ResTypeID")
    protected String resTypeID;
    @XmlElement(name = "ResModeID")
    protected String resModeID;
    @XmlElement(name = "Tax")
    protected List<Tax> tax;
    @XmlElement(name = "ChargeType")
    protected String chargeType;
    @XmlElement(name = "DepositType")
    protected String depositType;
    @XmlElement(name = "PaymentDetail", required = true)
    protected List<PaymentDetailValue> paymentDetail;
    @XmlElement(name = "Remark")
    protected String remark;
    @XmlElement(name = "AdditionalProperty")
    protected List<SimpleProperty> additionalProperty;

    /**
     * Obtiene el valor de la propiedad chargeSeq.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getChargeSeq() {
        return chargeSeq;
    }

    /**
     * Define el valor de la propiedad chargeSeq.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setChargeSeq(String value) {
        this.chargeSeq = value;
    }

    /**
     * Obtiene el valor de la propiedad chargeCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getChargeCode() {
        return chargeCode;
    }

    /**
     * Define el valor de la propiedad chargeCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setChargeCode(String value) {
        this.chargeCode = value;
    }

    /**
     * Obtiene el valor de la propiedad offeringID.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getOfferingID() {
        return offeringID;
    }

    /**
     * Define el valor de la propiedad offeringID.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setOfferingID(BigInteger value) {
        this.offeringID = value;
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
     * Obtiene el valor de la propiedad salesAmount.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getSalesAmount() {
        return salesAmount;
    }

    /**
     * Define el valor de la propiedad salesAmount.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setSalesAmount(BigInteger value) {
        this.salesAmount = value;
    }

    /**
     * Obtiene el valor de la propiedad unitPrice.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getUnitPrice() {
        return unitPrice;
    }

    /**
     * Define el valor de la propiedad unitPrice.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setUnitPrice(Long value) {
        this.unitPrice = value;
    }

    /**
     * Obtiene el valor de la propiedad chargeAmt.
     * 
     */
    public long getChargeAmt() {
        return chargeAmt;
    }

    /**
     * Define el valor de la propiedad chargeAmt.
     * 
     */
    public void setChargeAmt(long value) {
        this.chargeAmt = value;
    }

    /**
     * Obtiene el valor de la propiedad discountAmt.
     * 
     */
    public long getDiscountAmt() {
        return discountAmt;
    }

    /**
     * Define el valor de la propiedad discountAmt.
     * 
     */
    public void setDiscountAmt(long value) {
        this.discountAmt = value;
    }

    /**
     * Obtiene el valor de la propiedad waiveAmt.
     * 
     */
    public long getWaiveAmt() {
        return waiveAmt;
    }

    /**
     * Define el valor de la propiedad waiveAmt.
     * 
     */
    public void setWaiveAmt(long value) {
        this.waiveAmt = value;
    }

    /**
     * Obtiene el valor de la propiedad resTypeID.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getResTypeID() {
        return resTypeID;
    }

    /**
     * Define el valor de la propiedad resTypeID.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setResTypeID(String value) {
        this.resTypeID = value;
    }

    /**
     * Obtiene el valor de la propiedad resModeID.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getResModeID() {
        return resModeID;
    }

    /**
     * Define el valor de la propiedad resModeID.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setResModeID(String value) {
        this.resModeID = value;
    }

    /**
     * Gets the value of the tax property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the tax property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTax().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link Tax }
     * 
     * 
     */
    public List<Tax> getTax() {
        if (tax == null) {
            tax = new ArrayList<Tax>();
        }
        return this.tax;
    }

    /**
     * Obtiene el valor de la propiedad chargeType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getChargeType() {
        return chargeType;
    }

    /**
     * Define el valor de la propiedad chargeType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setChargeType(String value) {
        this.chargeType = value;
    }

    /**
     * Obtiene el valor de la propiedad depositType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDepositType() {
        return depositType;
    }

    /**
     * Define el valor de la propiedad depositType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDepositType(String value) {
        this.depositType = value;
    }

    /**
     * Gets the value of the paymentDetail property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the paymentDetail property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPaymentDetail().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PaymentDetailValue }
     * 
     * 
     */
    public List<PaymentDetailValue> getPaymentDetail() {
        if (paymentDetail == null) {
            paymentDetail = new ArrayList<PaymentDetailValue>();
        }
        return this.paymentDetail;
    }

    /**
     * Obtiene el valor de la propiedad remark.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRemark() {
        return remark;
    }

    /**
     * Define el valor de la propiedad remark.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRemark(String value) {
        this.remark = value;
    }

    /**
     * Gets the value of the additionalProperty property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the additionalProperty property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAdditionalProperty().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SimpleProperty }
     * 
     * 
     */
    public List<SimpleProperty> getAdditionalProperty() {
        if (additionalProperty == null) {
            additionalProperty = new ArrayList<SimpleProperty>();
        }
        return this.additionalProperty;
    }

}
