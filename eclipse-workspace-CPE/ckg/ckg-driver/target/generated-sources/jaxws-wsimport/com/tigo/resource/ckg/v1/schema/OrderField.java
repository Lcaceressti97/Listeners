
package com.tigo.resource.ckg.v1.schema;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para order_field complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="order_field">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="order_field" type="{http://www.tigo.com/resource/ckg/v1/schema}order_field_type" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "order_field", propOrder = {
    "orderField"
})
public class OrderField {

    @XmlElement(name = "order_field")
    protected List<OrderFieldType> orderField;

    /**
     * Gets the value of the orderField property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the orderField property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getOrderField().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link OrderFieldType }
     * 
     * 
     */
    public List<OrderFieldType> getOrderField() {
        if (orderField == null) {
            orderField = new ArrayList<OrderFieldType>();
        }
        return this.orderField;
    }

}
