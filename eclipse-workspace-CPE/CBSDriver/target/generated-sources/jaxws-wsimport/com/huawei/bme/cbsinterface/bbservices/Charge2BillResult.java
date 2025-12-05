
package com.huawei.bme.cbsinterface.bbservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para Charge2BillResult complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="Charge2BillResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Charge2BillSerialNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Charge2BillResult", propOrder = {
    "charge2BillSerialNo"
})
public class Charge2BillResult {

    @XmlElement(name = "Charge2BillSerialNo", required = true)
    protected String charge2BillSerialNo;

    /**
     * Obtiene el valor de la propiedad charge2BillSerialNo.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCharge2BillSerialNo() {
        return charge2BillSerialNo;
    }

    /**
     * Define el valor de la propiedad charge2BillSerialNo.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCharge2BillSerialNo(String value) {
        this.charge2BillSerialNo = value;
    }

}
