
package com.huawei.bme.cbsinterface.bbservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para HotBillingQryRequest complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="HotBillingQryRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="HotbillingSerialNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "HotBillingQryRequest", propOrder = {
    "hotbillingSerialNo"
})
public class HotBillingQryRequest {

    @XmlElement(name = "HotbillingSerialNo", required = true)
    protected String hotbillingSerialNo;

    /**
     * Obtiene el valor de la propiedad hotbillingSerialNo.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHotbillingSerialNo() {
        return hotbillingSerialNo;
    }

    /**
     * Define el valor de la propiedad hotbillingSerialNo.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHotbillingSerialNo(String value) {
        this.hotbillingSerialNo = value;
    }

}
