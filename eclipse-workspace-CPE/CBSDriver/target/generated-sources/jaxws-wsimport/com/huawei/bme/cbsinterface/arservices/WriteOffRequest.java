
package com.huawei.bme.cbsinterface.arservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para WriteOffRequest complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="WriteOffRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="CustId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="AcctId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="SubId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *         &lt;element name="PriIdentify" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "WriteOffRequest", propOrder = {
    "custId",
    "acctId",
    "subId",
    "priIdentify"
})
public class WriteOffRequest {

    @XmlElement(name = "CustId")
    protected long custId;
    @XmlElement(name = "AcctId")
    protected long acctId;
    @XmlElement(name = "SubId")
    protected Long subId;
    @XmlElement(name = "PriIdentify")
    protected String priIdentify;

    /**
     * Obtiene el valor de la propiedad custId.
     * 
     */
    public long getCustId() {
        return custId;
    }

    /**
     * Define el valor de la propiedad custId.
     * 
     */
    public void setCustId(long value) {
        this.custId = value;
    }

    /**
     * Obtiene el valor de la propiedad acctId.
     * 
     */
    public long getAcctId() {
        return acctId;
    }

    /**
     * Define el valor de la propiedad acctId.
     * 
     */
    public void setAcctId(long value) {
        this.acctId = value;
    }

    /**
     * Obtiene el valor de la propiedad subId.
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getSubId() {
        return subId;
    }

    /**
     * Define el valor de la propiedad subId.
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setSubId(Long value) {
        this.subId = value;
    }

    /**
     * Obtiene el valor de la propiedad priIdentify.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPriIdentify() {
        return priIdentify;
    }

    /**
     * Define el valor de la propiedad priIdentify.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPriIdentify(String value) {
        this.priIdentify = value;
    }

}
