
package com.tigo.bpel.process.siebel.recovery.schema.v1;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.tigo.business.activation.recovery.v1.RecoveryType;


/**
 * <p>Clase Java para request_type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="request_type"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="ActivationUTI" type="{http://www.w3.org/2001/XMLSchema}string"/&gt;
 *         &lt;element ref="{http://tigo.com/business/activation/recovery/v1}ActivationRecovery"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "request_type", propOrder = {
    "activationUTI",
    "activationRecovery"
})
public class RequestType {

    @XmlElement(name = "ActivationUTI", namespace = "", required = true)
    protected String activationUTI;
    @XmlElement(name = "ActivationRecovery", namespace = "http://tigo.com/business/activation/recovery/v1", required = true)
    protected RecoveryType activationRecovery;

    /**
     * Obtiene el valor de la propiedad activationUTI.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getActivationUTI() {
        return activationUTI;
    }

    /**
     * Define el valor de la propiedad activationUTI.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setActivationUTI(String value) {
        this.activationUTI = value;
    }

    /**
     * Obtiene el valor de la propiedad activationRecovery.
     * 
     * @return
     *     possible object is
     *     {@link RecoveryType }
     *     
     */
    public RecoveryType getActivationRecovery() {
        return activationRecovery;
    }

    /**
     * Define el valor de la propiedad activationRecovery.
     * 
     * @param value
     *     allowed object is
     *     {@link RecoveryType }
     *     
     */
    public void setActivationRecovery(RecoveryType value) {
        this.activationRecovery = value;
    }

}
