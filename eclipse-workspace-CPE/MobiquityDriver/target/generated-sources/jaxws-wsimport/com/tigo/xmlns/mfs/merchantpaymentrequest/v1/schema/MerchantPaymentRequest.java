
package com.tigo.xmlns.mfs.merchantpaymentrequest.v1.schema;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import com.tigo.xmlns.parametertype.v2.ParameterType;
import com.tigo.xmlns.requestheader.v3.RequestHeader;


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
 *         &lt;element ref="{http://xmlns.tigo.com/RequestHeader/V3}RequestHeader"/>
 *         &lt;element name="requestBody">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="merchantMsisdn" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="merchantPin" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="subscriberMsisdn" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="amount" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *                   &lt;element name="businessId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="terminalId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="businessReference" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="language" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="additionalParameters" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element ref="{http://xmlns.tigo.com/ParameterType/V2}ParameterType" maxOccurs="unbounded" minOccurs="0"/>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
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
    "requestHeader",
    "requestBody"
})
@XmlRootElement(name = "merchantPaymentRequest")
public class MerchantPaymentRequest {

    @XmlElement(name = "RequestHeader", namespace = "http://xmlns.tigo.com/RequestHeader/V3", required = true)
    protected RequestHeader requestHeader;
    @XmlElement(required = true)
    protected MerchantPaymentRequest.RequestBody requestBody;

    /**
     * Obtiene el valor de la propiedad requestHeader.
     * 
     * @return
     *     possible object is
     *     {@link RequestHeader }
     *     
     */
    public RequestHeader getRequestHeader() {
        return requestHeader;
    }

    /**
     * Define el valor de la propiedad requestHeader.
     * 
     * @param value
     *     allowed object is
     *     {@link RequestHeader }
     *     
     */
    public void setRequestHeader(RequestHeader value) {
        this.requestHeader = value;
    }

    /**
     * Obtiene el valor de la propiedad requestBody.
     * 
     * @return
     *     possible object is
     *     {@link MerchantPaymentRequest.RequestBody }
     *     
     */
    public MerchantPaymentRequest.RequestBody getRequestBody() {
        return requestBody;
    }

    /**
     * Define el valor de la propiedad requestBody.
     * 
     * @param value
     *     allowed object is
     *     {@link MerchantPaymentRequest.RequestBody }
     *     
     */
    public void setRequestBody(MerchantPaymentRequest.RequestBody value) {
        this.requestBody = value;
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
     *         &lt;element name="merchantMsisdn" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="merchantPin" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="subscriberMsisdn" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="amount" type="{http://www.w3.org/2001/XMLSchema}double"/>
     *         &lt;element name="businessId" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="terminalId" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="businessReference" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="language" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="additionalParameters" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element ref="{http://xmlns.tigo.com/ParameterType/V2}ParameterType" maxOccurs="unbounded" minOccurs="0"/>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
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
        "merchantMsisdn",
        "merchantPin",
        "subscriberMsisdn",
        "amount",
        "businessId",
        "terminalId",
        "businessReference",
        "language",
        "additionalParameters"
    })
    public static class RequestBody {

        @XmlElement(required = true)
        protected String merchantMsisdn;
        @XmlElement(required = true)
        protected String merchantPin;
        @XmlElement(required = true)
        protected String subscriberMsisdn;
        protected double amount;
        @XmlElement(required = true)
        protected String businessId;
        @XmlElement(required = true)
        protected String terminalId;
        @XmlElement(required = true)
        protected String businessReference;
        protected String language;
        protected MerchantPaymentRequest.RequestBody.AdditionalParameters additionalParameters;

        /**
         * Obtiene el valor de la propiedad merchantMsisdn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMerchantMsisdn() {
            return merchantMsisdn;
        }

        /**
         * Define el valor de la propiedad merchantMsisdn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMerchantMsisdn(String value) {
            this.merchantMsisdn = value;
        }

        /**
         * Obtiene el valor de la propiedad merchantPin.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMerchantPin() {
            return merchantPin;
        }

        /**
         * Define el valor de la propiedad merchantPin.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMerchantPin(String value) {
            this.merchantPin = value;
        }

        /**
         * Obtiene el valor de la propiedad subscriberMsisdn.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSubscriberMsisdn() {
            return subscriberMsisdn;
        }

        /**
         * Define el valor de la propiedad subscriberMsisdn.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSubscriberMsisdn(String value) {
            this.subscriberMsisdn = value;
        }

        /**
         * Obtiene el valor de la propiedad amount.
         * 
         */
        public double getAmount() {
            return amount;
        }

        /**
         * Define el valor de la propiedad amount.
         * 
         */
        public void setAmount(double value) {
            this.amount = value;
        }

        /**
         * Obtiene el valor de la propiedad businessId.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBusinessId() {
            return businessId;
        }

        /**
         * Define el valor de la propiedad businessId.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBusinessId(String value) {
            this.businessId = value;
        }

        /**
         * Obtiene el valor de la propiedad terminalId.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTerminalId() {
            return terminalId;
        }

        /**
         * Define el valor de la propiedad terminalId.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTerminalId(String value) {
            this.terminalId = value;
        }

        /**
         * Obtiene el valor de la propiedad businessReference.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBusinessReference() {
            return businessReference;
        }

        /**
         * Define el valor de la propiedad businessReference.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBusinessReference(String value) {
            this.businessReference = value;
        }

        /**
         * Obtiene el valor de la propiedad language.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLanguage() {
            return language;
        }

        /**
         * Define el valor de la propiedad language.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLanguage(String value) {
            this.language = value;
        }

        /**
         * Obtiene el valor de la propiedad additionalParameters.
         * 
         * @return
         *     possible object is
         *     {@link MerchantPaymentRequest.RequestBody.AdditionalParameters }
         *     
         */
        public MerchantPaymentRequest.RequestBody.AdditionalParameters getAdditionalParameters() {
            return additionalParameters;
        }

        /**
         * Define el valor de la propiedad additionalParameters.
         * 
         * @param value
         *     allowed object is
         *     {@link MerchantPaymentRequest.RequestBody.AdditionalParameters }
         *     
         */
        public void setAdditionalParameters(MerchantPaymentRequest.RequestBody.AdditionalParameters value) {
            this.additionalParameters = value;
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
         *         &lt;element ref="{http://xmlns.tigo.com/ParameterType/V2}ParameterType" maxOccurs="unbounded" minOccurs="0"/>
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
            "parameterType"
        })
        public static class AdditionalParameters {

            @XmlElement(name = "ParameterType", namespace = "http://xmlns.tigo.com/ParameterType/V2")
            protected List<ParameterType> parameterType;

            /**
             * Gets the value of the parameterType property.
             * 
             * <p>
             * This accessor method returns a reference to the live list,
             * not a snapshot. Therefore any modification you make to the
             * returned list will be present inside the JAXB object.
             * This is why there is not a <CODE>set</CODE> method for the parameterType property.
             * 
             * <p>
             * For example, to add a new item, do as follows:
             * <pre>
             *    getParameterType().add(newItem);
             * </pre>
             * 
             * 
             * <p>
             * Objects of the following type(s) are allowed in the list
             * {@link ParameterType }
             * 
             * 
             */
            public List<ParameterType> getParameterType() {
                if (parameterType == null) {
                    parameterType = new ArrayList<ParameterType>();
                }
                return this.parameterType;
            }

        }

    }

}
