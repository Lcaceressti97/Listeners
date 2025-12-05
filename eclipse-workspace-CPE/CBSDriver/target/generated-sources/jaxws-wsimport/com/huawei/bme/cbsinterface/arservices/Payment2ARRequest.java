
package com.huawei.bme.cbsinterface.arservices;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.huawei.cbs.ar.wsservice.arcommon.FeeDetailValue;
import com.huawei.cbs.ar.wsservice.arcommon.SubAccessCode;


/**
 * <p>Clase Java para Payment2ARRequest complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="Payment2ARRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Payment2ARSerialNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="PaymentObj">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;choice>
 *                   &lt;element name="SubAccessCode" type="{http://cbs.huawei.com/ar/wsservice/arcommon}SubAccessCode"/>
 *                   &lt;element name="AcctAccessCode">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;extension base="{http://cbs.huawei.com/ar/wsservice/arcommon}AcctAccessCode">
 *                           &lt;sequence>
 *                             &lt;element name="PayType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           &lt;/sequence>
 *                         &lt;/extension>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                 &lt;/choice>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="PaymentInfo" type="{http://cbs.huawei.com/ar/wsservice/arcommon}FeeDetailValue" maxOccurs="unbounded"/>
 *         &lt;element name="SalesTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="InvoiceTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="PaymentTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="ChannelID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Payment2ARRequest", propOrder = {
    "payment2ARSerialNo",
    "paymentObj",
    "paymentInfo",
    "salesTime",
    "invoiceTime",
    "paymentTime",
    "channelID"
})
public class Payment2ARRequest {

    @XmlElement(name = "Payment2ARSerialNo")
    protected String payment2ARSerialNo;
    @XmlElement(name = "PaymentObj", required = true)
    protected Payment2ARRequest.PaymentObj paymentObj;
    @XmlElement(name = "PaymentInfo", required = true)
    protected List<FeeDetailValue> paymentInfo;
    @XmlElement(name = "SalesTime", required = true)
    protected String salesTime;
    @XmlElement(name = "InvoiceTime", required = true)
    protected String invoiceTime;
    @XmlElement(name = "PaymentTime", required = true)
    protected String paymentTime;
    @XmlElement(name = "ChannelID")
    protected String channelID;

    /**
     * Obtiene el valor de la propiedad payment2ARSerialNo.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPayment2ARSerialNo() {
        return payment2ARSerialNo;
    }

    /**
     * Define el valor de la propiedad payment2ARSerialNo.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPayment2ARSerialNo(String value) {
        this.payment2ARSerialNo = value;
    }

    /**
     * Obtiene el valor de la propiedad paymentObj.
     * 
     * @return
     *     possible object is
     *     {@link Payment2ARRequest.PaymentObj }
     *     
     */
    public Payment2ARRequest.PaymentObj getPaymentObj() {
        return paymentObj;
    }

    /**
     * Define el valor de la propiedad paymentObj.
     * 
     * @param value
     *     allowed object is
     *     {@link Payment2ARRequest.PaymentObj }
     *     
     */
    public void setPaymentObj(Payment2ARRequest.PaymentObj value) {
        this.paymentObj = value;
    }

    /**
     * Gets the value of the paymentInfo property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the paymentInfo property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPaymentInfo().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link FeeDetailValue }
     * 
     * 
     */
    public List<FeeDetailValue> getPaymentInfo() {
        if (paymentInfo == null) {
            paymentInfo = new ArrayList<FeeDetailValue>();
        }
        return this.paymentInfo;
    }

    /**
     * Obtiene el valor de la propiedad salesTime.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSalesTime() {
        return salesTime;
    }

    /**
     * Define el valor de la propiedad salesTime.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSalesTime(String value) {
        this.salesTime = value;
    }

    /**
     * Obtiene el valor de la propiedad invoiceTime.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInvoiceTime() {
        return invoiceTime;
    }

    /**
     * Define el valor de la propiedad invoiceTime.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInvoiceTime(String value) {
        this.invoiceTime = value;
    }

    /**
     * Obtiene el valor de la propiedad paymentTime.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaymentTime() {
        return paymentTime;
    }

    /**
     * Define el valor de la propiedad paymentTime.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaymentTime(String value) {
        this.paymentTime = value;
    }

    /**
     * Obtiene el valor de la propiedad channelID.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getChannelID() {
        return channelID;
    }

    /**
     * Define el valor de la propiedad channelID.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setChannelID(String value) {
        this.channelID = value;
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
     *       &lt;choice>
     *         &lt;element name="SubAccessCode" type="{http://cbs.huawei.com/ar/wsservice/arcommon}SubAccessCode"/>
     *         &lt;element name="AcctAccessCode">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;extension base="{http://cbs.huawei.com/ar/wsservice/arcommon}AcctAccessCode">
     *                 &lt;sequence>
     *                   &lt;element name="PayType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 &lt;/sequence>
     *               &lt;/extension>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *       &lt;/choice>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "subAccessCode",
        "acctAccessCode"
    })
    public static class PaymentObj {

        @XmlElement(name = "SubAccessCode")
        protected SubAccessCode subAccessCode;
        @XmlElement(name = "AcctAccessCode")
        protected Payment2ARRequest.PaymentObj.AcctAccessCode acctAccessCode;

        /**
         * Obtiene el valor de la propiedad subAccessCode.
         * 
         * @return
         *     possible object is
         *     {@link SubAccessCode }
         *     
         */
        public SubAccessCode getSubAccessCode() {
            return subAccessCode;
        }

        /**
         * Define el valor de la propiedad subAccessCode.
         * 
         * @param value
         *     allowed object is
         *     {@link SubAccessCode }
         *     
         */
        public void setSubAccessCode(SubAccessCode value) {
            this.subAccessCode = value;
        }

        /**
         * Obtiene el valor de la propiedad acctAccessCode.
         * 
         * @return
         *     possible object is
         *     {@link Payment2ARRequest.PaymentObj.AcctAccessCode }
         *     
         */
        public Payment2ARRequest.PaymentObj.AcctAccessCode getAcctAccessCode() {
            return acctAccessCode;
        }

        /**
         * Define el valor de la propiedad acctAccessCode.
         * 
         * @param value
         *     allowed object is
         *     {@link Payment2ARRequest.PaymentObj.AcctAccessCode }
         *     
         */
        public void setAcctAccessCode(Payment2ARRequest.PaymentObj.AcctAccessCode value) {
            this.acctAccessCode = value;
        }


        /**
         * <p>Clase Java para anonymous complex type.
         * 
         * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
         * 
         * <pre>
         * &lt;complexType>
         *   &lt;complexContent>
         *     &lt;extension base="{http://cbs.huawei.com/ar/wsservice/arcommon}AcctAccessCode">
         *       &lt;sequence>
         *         &lt;element name="PayType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *       &lt;/sequence>
         *     &lt;/extension>
         *   &lt;/complexContent>
         * &lt;/complexType>
         * </pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "payType"
        })
        public static class AcctAccessCode
            extends com.huawei.cbs.ar.wsservice.arcommon.AcctAccessCode
        {

            @XmlElement(name = "PayType")
            protected String payType;

            /**
             * Obtiene el valor de la propiedad payType.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPayType() {
                return payType;
            }

            /**
             * Define el valor de la propiedad payType.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPayType(String value) {
                this.payType = value;
            }

        }

    }

}
