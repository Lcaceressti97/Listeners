
package com.tigo.enterprise.amsyslowprocess.lowprocessservice.v1.schema;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.tigo.commons.generalresponse.v1.schema.GeneralResponseType;
import com.tigo.commons.resources.additional.v1.schema.AdditionalsType;


/**
 * <p>Clase Java para BasicAmsyslowProcessResponseType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="BasicAmsyslowProcessResponseType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="generalResponse" type="{http://tigo.com/commons/generalResponse/v1/schema}GeneralResponse_type"/>
 *         &lt;element ref="{http://tigo.com/commons/resources/additional/v1/schema}additionals" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "BasicAmsyslowProcessResponseType", propOrder = {
    "generalResponse",
    "additionals"
})
public class BasicAmsyslowProcessResponseType {

    @XmlElement(namespace = "", required = true)
    protected GeneralResponseType generalResponse;
    @XmlElement(namespace = "http://tigo.com/commons/resources/additional/v1/schema", nillable = true)
    protected AdditionalsType additionals;

    /**
     * Obtiene el valor de la propiedad generalResponse.
     * 
     * @return
     *     possible object is
     *     {@link GeneralResponseType }
     *     
     */
    public GeneralResponseType getGeneralResponse() {
        return generalResponse;
    }

    /**
     * Define el valor de la propiedad generalResponse.
     * 
     * @param value
     *     allowed object is
     *     {@link GeneralResponseType }
     *     
     */
    public void setGeneralResponse(GeneralResponseType value) {
        this.generalResponse = value;
    }

    /**
     * Obtiene el valor de la propiedad additionals.
     * 
     * @return
     *     possible object is
     *     {@link AdditionalsType }
     *     
     */
    public AdditionalsType getAdditionals() {
        return additionals;
    }

    /**
     * Define el valor de la propiedad additionals.
     * 
     * @param value
     *     allowed object is
     *     {@link AdditionalsType }
     *     
     */
    public void setAdditionals(AdditionalsType value) {
        this.additionals = value;
    }

}
