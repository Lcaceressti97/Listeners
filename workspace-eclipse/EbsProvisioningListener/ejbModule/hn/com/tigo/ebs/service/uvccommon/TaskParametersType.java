
package hn.com.tigo.ebs.service.uvccommon;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para TaskParametersType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="TaskParametersType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="BatchID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StartSerialNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StopSerialNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="RandomListFile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="NewStopDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CardBEID" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "TaskParametersType", propOrder = {
    "batchID",
    "startSerialNo",
    "stopSerialNo",
    "randomListFile",
    "newStopDate",
    "cardBEID"
})
public class TaskParametersType {

    @XmlElement(name = "BatchID")
    protected String batchID;
    @XmlElement(name = "StartSerialNo")
    protected String startSerialNo;
    @XmlElement(name = "StopSerialNo")
    protected String stopSerialNo;
    @XmlElement(name = "RandomListFile")
    protected String randomListFile;
    @XmlElement(name = "NewStopDate")
    protected String newStopDate;
    @XmlElement(name = "CardBEID")
    protected Integer cardBEID;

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
     * Obtiene el valor de la propiedad randomListFile.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRandomListFile() {
        return randomListFile;
    }

    /**
     * Define el valor de la propiedad randomListFile.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRandomListFile(String value) {
        this.randomListFile = value;
    }

    /**
     * Obtiene el valor de la propiedad newStopDate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNewStopDate() {
        return newStopDate;
    }

    /**
     * Define el valor de la propiedad newStopDate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNewStopDate(String value) {
        this.newStopDate = value;
    }

    /**
     * Obtiene el valor de la propiedad cardBEID.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getCardBEID() {
        return cardBEID;
    }

    /**
     * Define el valor de la propiedad cardBEID.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setCardBEID(Integer value) {
        this.cardBEID = value;
    }

}
