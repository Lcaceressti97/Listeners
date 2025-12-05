
package hn.com.tigo.ebs.service.uvccommon;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para BatchListType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="BatchListType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="BatchID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StartSerialNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StopSerialNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="VCID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "BatchListType", propOrder = {
    "batchID",
    "startSerialNo",
    "stopSerialNo",
    "vcid"
})
public class BatchListType {

    @XmlElement(name = "BatchID")
    protected String batchID;
    @XmlElement(name = "StartSerialNo")
    protected String startSerialNo;
    @XmlElement(name = "StopSerialNo")
    protected String stopSerialNo;
    @XmlElement(name = "VCID")
    protected String vcid;

    /**
     * Obtiene el valor de la propiedad batchID.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBatchID() {
        return batchID;
    }

    /**
     * Define el valor de la propiedad batchID.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBatchID(String value) {
        this.batchID = value;
    }

    /**
     * Obtiene el valor de la propiedad startSerialNo.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStartSerialNo() {
        return startSerialNo;
    }

    /**
     * Define el valor de la propiedad startSerialNo.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStartSerialNo(String value) {
        this.startSerialNo = value;
    }

    /**
     * Obtiene el valor de la propiedad stopSerialNo.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStopSerialNo() {
        return stopSerialNo;
    }

    /**
     * Define el valor de la propiedad stopSerialNo.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStopSerialNo(String value) {
        this.stopSerialNo = value;
    }

    /**
     * Obtiene el valor de la propiedad vcid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getVCID() {
        return vcid;
    }

    /**
     * Define el valor de la propiedad vcid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setVCID(String value) {
        this.vcid = value;
    }

}
