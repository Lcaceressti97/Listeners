package hn.com.tigo.josm.tigoapi.xmlns.mfs.getuserdetailsrequest.v1.schema;


import hn.com.tigo.josm.tigoapi.xmlns.parametertype.v2.ParameterType;
import hn.com.tigo.josm.tigoapi.xmlns.requestheader.v3.RequestHeader;

import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;



/**
 * <p>Java class for anonymous complex type at its request it contains the Master Account, pin, subscriber Account and additionalParameters.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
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
 *                   &lt;element name="MasterAccount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="Pin" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="SubscriberAccount" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
 * @author Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 27-abr-2016
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "requestHeader",
    "requestBody"
})
@XmlRootElement(name = "getUserDetailsRequest", namespace = "http://xmlns.tigo.com/MFS/GetUserDetailsRequest/V1/schema" )
public class GetUserDetailsRequest {

    /** The request header. */
    @XmlElement(name = "RequestHeader", namespace = "http://xmlns.tigo.com/RequestHeader/V3", required = true)
    protected RequestHeader requestHeader;
    
    /** The request body. */
    @XmlElement(name="requestBody", required = true, namespace="http://xmlns.tigo.com/MFS/GetUserDetailsRequest/V1/schema")
    protected GetUserDetailsRequest.RequestBody requestBody;

    /**
     * Gets the value of the requestHeader property.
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
     * Sets the value of the requestHeader property.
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
     * Gets the value of the requestBody property.
     * 
     * @return
     *     possible object is
     *     {@link GetUserDetailsRequest.RequestBody }
     *     
     */
    public GetUserDetailsRequest.RequestBody getRequestBody() {
        return requestBody;
    }

    /**
     * Sets the value of the requestBody property.
     * 
     * @param value
     *     allowed object is
     *     {@link GetUserDetailsRequest.RequestBody }
     *     
     */
    public void setRequestBody(GetUserDetailsRequest.RequestBody value) {
        this.requestBody = value;
    }


    /**
     * <p>Java class for anonymous complex type at its request it contains the Master Account, pin, subscriber Account and additionalParameters.
     * 
     * <p>The following schema fragment specifies the expected content contained within this class.
     * 
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="MasterAccount" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="Pin" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="SubscriberAccount" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
     * @author Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
     * @version 1.0.0
     * @since 27-abr-2016
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "masterAccount",
        "pin",
        "subscriberAccount",
        "additionalParameters"
    })
    public static class RequestBody {

        /** The master account. */
        @XmlElement(name = "MasterAccount", namespace="http://xmlns.tigo.com/MFS/GetUserDetailsRequest/V1/schema")
        protected String masterAccount;
        
        /** The pin. */
        @XmlElement(name = "Pin", namespace="http://xmlns.tigo.com/MFS/GetUserDetailsRequest/V1/schema")
        protected String pin;
        
        /** The subscriber account. */
        

        @XmlElement(name = "SubscriberAccount", namespace="http://xmlns.tigo.com/MFS/GetUserDetailsRequest/V1/schema", required = true)
        protected String subscriberAccount;
        
        /** The additional parameters. */
        
        @XmlElement(name = "additionalParameters", namespace="http://xmlns.tigo.com/MFS/GetUserDetailsRequest/V1/schema", required = false)
        protected GetUserDetailsRequest.RequestBody.AdditionalParameters additionalParameters;

        /**
         * Gets the value of the masterAccount property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getMasterAccount() {
            return masterAccount;
        }

        /**
         * Sets the value of the masterAccount property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setMasterAccount(String value) {
            this.masterAccount = value;
        }

        /**
         * Gets the value of the pin property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getPin() {
            return pin;
        }

        /**
         * Sets the value of the pin property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setPin(String value) {
            this.pin = value;
        }

        /**
         * Gets the value of the subscriberAccount property.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSubscriberAccount() {
            return subscriberAccount;
        }

        /**
         * Sets the value of the subscriberAccount property.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSubscriberAccount(String value) {
            this.subscriberAccount = value;
        }

        /**
         * Gets the value of the additionalParameters property.
         * 
         * @return
         *     possible object is
         *     {@link GetUserDetailsRequest.RequestBody.AdditionalParameters }
         *     
         */
        public GetUserDetailsRequest.RequestBody.AdditionalParameters getAdditionalParameters() {
            return additionalParameters;
        }

        /**
         * Sets the value of the additionalParameters property.
         * 
         * @param value
         *     allowed object is
         *     {@link GetUserDetailsRequest.RequestBody.AdditionalParameters }
         *     
         */
        public void setAdditionalParameters(GetUserDetailsRequest.RequestBody.AdditionalParameters value) {
            this.additionalParameters = value;
        }


        /**
         * <p>Java class for anonymous complex type at its request it contains list Parameters.
         * 
         * <p>The following schema fragment specifies the expected content contained within this class.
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
         * @author Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
         * @version 1.0.0
         * @since 27-abr-2016
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "parameterType"
        })
        public static class AdditionalParameters {

            /** The parameter type. */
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
             * @return the parameter type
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
