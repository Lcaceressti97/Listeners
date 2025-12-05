
package com.huawei.bme.cbsinterface.arservices;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.huawei.cbs.ar.wsservice.arcommon.SimpleProperty;


/**
 * <p>Clase Java para CheckCashRegisterRequest complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="CheckCashRegisterRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="OperID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="TransactionList" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="PaymentMethodID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="TransactionAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="AdditionalProperty" type="{http://cbs.huawei.com/ar/wsservice/arcommon}SimpleProperty" minOccurs="0"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "CheckCashRegisterRequest", propOrder = {
    "operID",
    "transactionList",
    "currencyID",
    "additionalProperty"
})
public class CheckCashRegisterRequest {

    @XmlElement(name = "OperID")
    protected long operID;
    @XmlElement(name = "TransactionList")
    protected List<CheckCashRegisterRequest.TransactionList> transactionList;
    @XmlElement(name = "CurrencyID")
    protected String currencyID;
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
     * Gets the value of the transactionList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the transactionList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTransactionList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link CheckCashRegisterRequest.TransactionList }
     * 
     * 
     */
    public List<CheckCashRegisterRequest.TransactionList> getTransactionList() {
        if (transactionList == null) {
            transactionList = new ArrayList<CheckCashRegisterRequest.TransactionList>();
        }
        return this.transactionList;
    }

    /**
     * Obtiene el valor de la propiedad currencyID.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCurrencyID() {
        return currencyID;
    }

    /**
     * Define el valor de la propiedad currencyID.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCurrencyID(String value) {
        this.currencyID = value;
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


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="PaymentMethodID" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="TransactionAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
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
    @XmlType(name = "", propOrder = {
        "paymentMethodID",
        "transactionAmount",
        "additionalProperty"
    })
    public static class TransactionList {

        @XmlElement(name = "PaymentMethodID")
        protected long paymentMethodID;
        @XmlElement(name = "TransactionAmount")
        protected long transactionAmount;
        @XmlElement(name = "AdditionalProperty")
        protected SimpleProperty additionalProperty;

        /**
         * Obtiene el valor de la propiedad paymentMethodID.
         * 
         */
        public long getPaymentMethodID() {
            return paymentMethodID;
        }

        /**
         * Define el valor de la propiedad paymentMethodID.
         * 
         */
        public void setPaymentMethodID(long value) {
            this.paymentMethodID = value;
        }

        /**
         * Obtiene el valor de la propiedad transactionAmount.
         * 
         */
        public long getTransactionAmount() {
            return transactionAmount;
        }

        /**
         * Define el valor de la propiedad transactionAmount.
         * 
         */
        public void setTransactionAmount(long value) {
            this.transactionAmount = value;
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

}
