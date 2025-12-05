
package com.huawei.bme.cbsinterface.arservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para BalanceShiftRequest complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="BalanceShiftRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="TransferorAcct">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;choice>
 *                   &lt;element name="AccountCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                 &lt;/choice>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="TransfereeAcct">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;choice>
 *                   &lt;element name="AccountCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                 &lt;/choice>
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
@XmlType(name = "BalanceShiftRequest", propOrder = {
    "transferorAcct",
    "transfereeAcct"
})
public class BalanceShiftRequest {

    @XmlElement(name = "TransferorAcct", required = true)
    protected BalanceShiftRequest.TransferorAcct transferorAcct;
    @XmlElement(name = "TransfereeAcct", required = true)
    protected BalanceShiftRequest.TransfereeAcct transfereeAcct;

    /**
     * Obtiene el valor de la propiedad transferorAcct.
     * 
     * @return
     *     possible object is
     *     {@link BalanceShiftRequest.TransferorAcct }
     *     
     */
    public BalanceShiftRequest.TransferorAcct getTransferorAcct() {
        return transferorAcct;
    }

    /**
     * Define el valor de la propiedad transferorAcct.
     * 
     * @param value
     *     allowed object is
     *     {@link BalanceShiftRequest.TransferorAcct }
     *     
     */
    public void setTransferorAcct(BalanceShiftRequest.TransferorAcct value) {
        this.transferorAcct = value;
    }

    /**
     * Obtiene el valor de la propiedad transfereeAcct.
     * 
     * @return
     *     possible object is
     *     {@link BalanceShiftRequest.TransfereeAcct }
     *     
     */
    public BalanceShiftRequest.TransfereeAcct getTransfereeAcct() {
        return transfereeAcct;
    }

    /**
     * Define el valor de la propiedad transfereeAcct.
     * 
     * @param value
     *     allowed object is
     *     {@link BalanceShiftRequest.TransfereeAcct }
     *     
     */
    public void setTransfereeAcct(BalanceShiftRequest.TransfereeAcct value) {
        this.transfereeAcct = value;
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
     *         &lt;element name="AccountCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        "accountCode"
    })
    public static class TransfereeAcct {

        @XmlElement(name = "AccountCode")
        protected String accountCode;

        /**
         * Obtiene el valor de la propiedad accountCode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAccountCode() {
            return accountCode;
        }

        /**
         * Define el valor de la propiedad accountCode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAccountCode(String value) {
            this.accountCode = value;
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
     *       &lt;choice>
     *         &lt;element name="AccountCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
        "accountCode"
    })
    public static class TransferorAcct {

        @XmlElement(name = "AccountCode")
        protected String accountCode;

        /**
         * Obtiene el valor de la propiedad accountCode.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAccountCode() {
            return accountCode;
        }

        /**
         * Define el valor de la propiedad accountCode.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAccountCode(String value) {
            this.accountCode = value;
        }

    }

}
