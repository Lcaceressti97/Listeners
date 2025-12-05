
package com.tigo.resource.ckg.v1.schema;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterArray;


/**
 * <p>Clase Java para setCKGReq_Type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="setCKGReq_Type">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="order_fields" type="{http://www.tigo.com/resource/ckg/v1/schema}order_field" minOccurs="0"/>
 *         &lt;element ref="{http://tigo.com/enterprise/resources/parameters/simple/v1/schema}parameters" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "setCKGReq_Type", propOrder = {
    "orderFields",
    "parameters"
})
public class SetCKGReqType {

    @XmlElement(name = "order_fields")
    protected OrderField orderFields;
    @XmlElement(namespace = "http://tigo.com/enterprise/resources/parameters/simple/v1/schema")
    protected ParameterArray parameters;

    /**
     * Obtiene el valor de la propiedad orderFields.
     * 
     * @return
     *     possible object is
     *     {@link OrderField }
     *     
     */
    public OrderField getOrderFields() {
        return orderFields;
    }

    /**
     * Define el valor de la propiedad orderFields.
     * 
     * @param value
     *     allowed object is
     *     {@link OrderField }
     *     
     */
    public void setOrderFields(OrderField value) {
        this.orderFields = value;
    }

    /**
     * Obtiene el valor de la propiedad parameters.
     * 
     * @return
     *     possible object is
     *     {@link ParameterArray }
     *     
     */
    public ParameterArray getParameters() {
        return parameters;
    }

    /**
     * Define el valor de la propiedad parameters.
     * 
     * @param value
     *     allowed object is
     *     {@link ParameterArray }
     *     
     */
    public void setParameters(ParameterArray value) {
        this.parameters = value;
    }

}
