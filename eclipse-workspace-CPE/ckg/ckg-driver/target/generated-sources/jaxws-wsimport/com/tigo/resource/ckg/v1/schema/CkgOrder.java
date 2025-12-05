
package com.tigo.resource.ckg.v1.schema;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.tigo.enterprise.resources.parameters.simple.v1.schema.ParameterArray;


/**
 * <p>Clase Java para ckgOrder complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ckgOrder">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="entity_types" type="{http://www.tigo.com/resource/ckg/v1/schema}entity_types" minOccurs="0"/>
 *         &lt;element name="entity_details" type="{http://www.tigo.com/resource/ckg/v1/schema}entity_details" minOccurs="0"/>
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
@XmlType(name = "ckgOrder", propOrder = {
    "entityTypes",
    "entityDetails",
    "parameters"
})
public class CkgOrder {

    @XmlElement(name = "entity_types")
    protected EntityTypes entityTypes;
    @XmlElement(name = "entity_details")
    protected EntityDetails entityDetails;
    @XmlElement(namespace = "http://tigo.com/enterprise/resources/parameters/simple/v1/schema")
    protected ParameterArray parameters;

    /**
     * Obtiene el valor de la propiedad entityTypes.
     * 
     * @return
     *     possible object is
     *     {@link EntityTypes }
     *     
     */
    public EntityTypes getEntityTypes() {
        return entityTypes;
    }

    /**
     * Define el valor de la propiedad entityTypes.
     * 
     * @param value
     *     allowed object is
     *     {@link EntityTypes }
     *     
     */
    public void setEntityTypes(EntityTypes value) {
        this.entityTypes = value;
    }

    /**
     * Obtiene el valor de la propiedad entityDetails.
     * 
     * @return
     *     possible object is
     *     {@link EntityDetails }
     *     
     */
    public EntityDetails getEntityDetails() {
        return entityDetails;
    }

    /**
     * Define el valor de la propiedad entityDetails.
     * 
     * @param value
     *     allowed object is
     *     {@link EntityDetails }
     *     
     */
    public void setEntityDetails(EntityDetails value) {
        this.entityDetails = value;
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
