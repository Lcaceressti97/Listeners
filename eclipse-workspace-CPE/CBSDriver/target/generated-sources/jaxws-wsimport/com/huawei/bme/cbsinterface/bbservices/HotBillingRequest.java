
package com.huawei.bme.cbsinterface.bbservices;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.huawei.bme.cbsinterface.bbcommon.AcctAccessCode;
import com.huawei.bme.cbsinterface.bbcommon.SimpleProperty;


/**
 * <p>Clase Java para HotBillingRequest complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="HotBillingRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="HotbillingSerialNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AcctAccessCode" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}AcctAccessCode"/>
 *         &lt;element name="DemandType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "HotBillingRequest", propOrder = {
    "hotbillingSerialNo",
    "acctAccessCode",
    "demandType",
    "additionalProperty"
})
public class HotBillingRequest {

    @XmlElement(name = "HotbillingSerialNo")
    protected String hotbillingSerialNo;
    @XmlElement(name = "AcctAccessCode", required = true)
    protected AcctAccessCode acctAccessCode;
    @XmlElement(name = "DemandType")
    protected String demandType;
    @XmlElement(name = "AdditionalProperty")
    protected List<SimpleProperty> additionalProperty;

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

    /**
     * Obtiene el valor de la propiedad acctAccessCode.
     * 
     * @return
     *     possible object is
     *     {@link AcctAccessCode }
     *     
     */
    public AcctAccessCode getAcctAccessCode() {
        return acctAccessCode;
    }

    /**
     * Define el valor de la propiedad acctAccessCode.
     * 
     * @param value
     *     allowed object is
     *     {@link AcctAccessCode }
     *     
     */
    public void setAcctAccessCode(AcctAccessCode value) {
        this.acctAccessCode = value;
    }

    /**
     * Obtiene el valor de la propiedad demandType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDemandType() {
        return demandType;
    }

    /**
     * Define el valor de la propiedad demandType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDemandType(String value) {
        this.demandType = value;
    }

    /**
     * Gets the value of the additionalProperty property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the additionalProperty property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAdditionalProperty().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SimpleProperty }
     * 
     * 
     */
    public List<SimpleProperty> getAdditionalProperty() {
        if (additionalProperty == null) {
            additionalProperty = new ArrayList<SimpleProperty>();
        }
        return this.additionalProperty;
    }

}
