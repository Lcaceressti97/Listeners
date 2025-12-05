
package com.huawei.bme.cbsinterface.bcservices;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.huawei.bme.cbsinterface.bccommon.Address;
import com.huawei.bme.cbsinterface.bccommon.CustAccessCode;
import com.huawei.bme.cbsinterface.bccommon.EffectMode;
import com.huawei.bme.cbsinterface.bccommon.StatementInfo;


/**
 * <p>Clase Java para ModifyStatementRequest complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ModifyStatementRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="RegisterCust" type="{http://www.huawei.com/bme/cbsinterface/bccommon}CustAccessCode"/>
 *         &lt;element name="SmtKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="StatementInfo" type="{http://www.huawei.com/bme/cbsinterface/bccommon}StatementInfo" minOccurs="0"/>
 *         &lt;element name="StatementScenario" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="AddStatementScenario" maxOccurs="unbounded" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;choice>
 *                               &lt;element name="AccountKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                               &lt;element name="SubscriberKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;/choice>
 *                             &lt;element name="EffectiveTime" type="{http://www.huawei.com/bme/cbsinterface/bccommon}EffectMode"/>
 *                             &lt;element name="ExpirationTime" type="{http://www.huawei.com/bme/cbsinterface/bccommon}DateTime"/>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="DelStatementScenario" maxOccurs="unbounded" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;choice>
 *                               &lt;element name="AccountKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                               &lt;element name="SubscriberKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;/choice>
 *                             &lt;element name="ExpirationTime" type="{http://www.huawei.com/bme/cbsinterface/bccommon}EffectMode"/>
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
 *         &lt;element name="AddressInfo" type="{http://www.huawei.com/bme/cbsinterface/bccommon}Address" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ModifyStatementRequest", propOrder = {
    "registerCust",
    "smtKey",
    "statementInfo",
    "statementScenario",
    "addressInfo"
})
public class ModifyStatementRequest {

    @XmlElement(name = "RegisterCust", required = true)
    protected CustAccessCode registerCust;
    @XmlElement(name = "SmtKey", required = true)
    protected String smtKey;
    @XmlElement(name = "StatementInfo")
    protected StatementInfo statementInfo;
    @XmlElement(name = "StatementScenario")
    protected ModifyStatementRequest.StatementScenario statementScenario;
    @XmlElement(name = "AddressInfo")
    protected Address addressInfo;

    /**
     * Obtiene el valor de la propiedad registerCust.
     * 
     * @return
     *     possible object is
     *     {@link CustAccessCode }
     *     
     */
    public CustAccessCode getRegisterCust() {
        return registerCust;
    }

    /**
     * Define el valor de la propiedad registerCust.
     * 
     * @param value
     *     allowed object is
     *     {@link CustAccessCode }
     *     
     */
    public void setRegisterCust(CustAccessCode value) {
        this.registerCust = value;
    }

    /**
     * Obtiene el valor de la propiedad smtKey.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSmtKey() {
        return smtKey;
    }

    /**
     * Define el valor de la propiedad smtKey.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSmtKey(String value) {
        this.smtKey = value;
    }

    /**
     * Obtiene el valor de la propiedad statementInfo.
     * 
     * @return
     *     possible object is
     *     {@link StatementInfo }
     *     
     */
    public StatementInfo getStatementInfo() {
        return statementInfo;
    }

    /**
     * Define el valor de la propiedad statementInfo.
     * 
     * @param value
     *     allowed object is
     *     {@link StatementInfo }
     *     
     */
    public void setStatementInfo(StatementInfo value) {
        this.statementInfo = value;
    }

    /**
     * Obtiene el valor de la propiedad statementScenario.
     * 
     * @return
     *     possible object is
     *     {@link ModifyStatementRequest.StatementScenario }
     *     
     */
    public ModifyStatementRequest.StatementScenario getStatementScenario() {
        return statementScenario;
    }

    /**
     * Define el valor de la propiedad statementScenario.
     * 
     * @param value
     *     allowed object is
     *     {@link ModifyStatementRequest.StatementScenario }
     *     
     */
    public void setStatementScenario(ModifyStatementRequest.StatementScenario value) {
        this.statementScenario = value;
    }

    /**
     * Obtiene el valor de la propiedad addressInfo.
     * 
     * @return
     *     possible object is
     *     {@link Address }
     *     
     */
    public Address getAddressInfo() {
        return addressInfo;
    }

    /**
     * Define el valor de la propiedad addressInfo.
     * 
     * @param value
     *     allowed object is
     *     {@link Address }
     *     
     */
    public void setAddressInfo(Address value) {
        this.addressInfo = value;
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
     *         &lt;element name="AddStatementScenario" maxOccurs="unbounded" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;choice>
     *                     &lt;element name="AccountKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                     &lt;element name="SubscriberKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;/choice>
     *                   &lt;element name="EffectiveTime" type="{http://www.huawei.com/bme/cbsinterface/bccommon}EffectMode"/>
     *                   &lt;element name="ExpirationTime" type="{http://www.huawei.com/bme/cbsinterface/bccommon}DateTime"/>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *         &lt;element name="DelStatementScenario" maxOccurs="unbounded" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;choice>
     *                     &lt;element name="AccountKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                     &lt;element name="SubscriberKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;/choice>
     *                   &lt;element name="ExpirationTime" type="{http://www.huawei.com/bme/cbsinterface/bccommon}EffectMode"/>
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
        "addStatementScenario",
        "delStatementScenario"
    })
    public static class StatementScenario {

        @XmlElement(name = "AddStatementScenario")
        protected List<ModifyStatementRequest.StatementScenario.AddStatementScenario> addStatementScenario;
        @XmlElement(name = "DelStatementScenario")
        protected List<ModifyStatementRequest.StatementScenario.DelStatementScenario> delStatementScenario;

        /**
         * Gets the value of the addStatementScenario property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the addStatementScenario property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getAddStatementScenario().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ModifyStatementRequest.StatementScenario.AddStatementScenario }
         * 
         * 
         */
        public List<ModifyStatementRequest.StatementScenario.AddStatementScenario> getAddStatementScenario() {
            if (addStatementScenario == null) {
                addStatementScenario = new ArrayList<ModifyStatementRequest.StatementScenario.AddStatementScenario>();
            }
            return this.addStatementScenario;
        }

        /**
         * Gets the value of the delStatementScenario property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the delStatementScenario property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getDelStatementScenario().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link ModifyStatementRequest.StatementScenario.DelStatementScenario }
         * 
         * 
         */
        public List<ModifyStatementRequest.StatementScenario.DelStatementScenario> getDelStatementScenario() {
            if (delStatementScenario == null) {
                delStatementScenario = new ArrayList<ModifyStatementRequest.StatementScenario.DelStatementScenario>();
            }
            return this.delStatementScenario;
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
         *         &lt;choice>
         *           &lt;element name="AccountKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *           &lt;element name="SubscriberKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;/choice>
         *         &lt;element name="EffectiveTime" type="{http://www.huawei.com/bme/cbsinterface/bccommon}EffectMode"/>
         *         &lt;element name="ExpirationTime" type="{http://www.huawei.com/bme/cbsinterface/bccommon}DateTime"/>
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
            "accountKey",
            "subscriberKey",
            "effectiveTime",
            "expirationTime"
        })
        public static class AddStatementScenario {

            @XmlElement(name = "AccountKey")
            protected String accountKey;
            @XmlElement(name = "SubscriberKey")
            protected String subscriberKey;
            @XmlElement(name = "EffectiveTime", required = true)
            protected EffectMode effectiveTime;
            @XmlElement(name = "ExpirationTime", required = true)
            protected String expirationTime;

            /**
             * Obtiene el valor de la propiedad accountKey.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAccountKey() {
                return accountKey;
            }

            /**
             * Define el valor de la propiedad accountKey.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAccountKey(String value) {
                this.accountKey = value;
            }

            /**
             * Obtiene el valor de la propiedad subscriberKey.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSubscriberKey() {
                return subscriberKey;
            }

            /**
             * Define el valor de la propiedad subscriberKey.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSubscriberKey(String value) {
                this.subscriberKey = value;
            }

            /**
             * Obtiene el valor de la propiedad effectiveTime.
             * 
             * @return
             *     possible object is
             *     {@link EffectMode }
             *     
             */
            public EffectMode getEffectiveTime() {
                return effectiveTime;
            }

            /**
             * Define el valor de la propiedad effectiveTime.
             * 
             * @param value
             *     allowed object is
             *     {@link EffectMode }
             *     
             */
            public void setEffectiveTime(EffectMode value) {
                this.effectiveTime = value;
            }

            /**
             * Obtiene el valor de la propiedad expirationTime.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getExpirationTime() {
                return expirationTime;
            }

            /**
             * Define el valor de la propiedad expirationTime.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setExpirationTime(String value) {
                this.expirationTime = value;
            }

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
         *         &lt;choice>
         *           &lt;element name="AccountKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *           &lt;element name="SubscriberKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;/choice>
         *         &lt;element name="ExpirationTime" type="{http://www.huawei.com/bme/cbsinterface/bccommon}EffectMode"/>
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
            "accountKey",
            "subscriberKey",
            "expirationTime"
        })
        public static class DelStatementScenario {

            @XmlElement(name = "AccountKey")
            protected String accountKey;
            @XmlElement(name = "SubscriberKey")
            protected String subscriberKey;
            @XmlElement(name = "ExpirationTime", required = true)
            protected EffectMode expirationTime;

            /**
             * Obtiene el valor de la propiedad accountKey.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getAccountKey() {
                return accountKey;
            }

            /**
             * Define el valor de la propiedad accountKey.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setAccountKey(String value) {
                this.accountKey = value;
            }

            /**
             * Obtiene el valor de la propiedad subscriberKey.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getSubscriberKey() {
                return subscriberKey;
            }

            /**
             * Define el valor de la propiedad subscriberKey.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setSubscriberKey(String value) {
                this.subscriberKey = value;
            }

            /**
             * Obtiene el valor de la propiedad expirationTime.
             * 
             * @return
             *     possible object is
             *     {@link EffectMode }
             *     
             */
            public EffectMode getExpirationTime() {
                return expirationTime;
            }

            /**
             * Define el valor de la propiedad expirationTime.
             * 
             * @param value
             *     allowed object is
             *     {@link EffectMode }
             *     
             */
            public void setExpirationTime(EffectMode value) {
                this.expirationTime = value;
            }

        }

    }

}
