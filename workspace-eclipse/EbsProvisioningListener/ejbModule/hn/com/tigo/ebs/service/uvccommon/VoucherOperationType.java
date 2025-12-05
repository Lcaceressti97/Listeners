package hn.com.tigo.ebs.service.uvccommon;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para VoucherOperationType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="VoucherOperationType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="StartSerialNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="StopSerialNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="Operator" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="OperationTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CardTotal" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="OperationType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TaskID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="SuccessTotal" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="BatchID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="OperationReason" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "VoucherOperationType", propOrder = {
    "startSerialNo",
    "stopSerialNo",
    "operator",
    "operationTime",
    "cardTotal",
    "operationType",
    "taskID",
    "successTotal",
    "batchID",
    "operationReason"
})
public class VoucherOperationType {

    @XmlElement(name = "StartSerialNo")
    protected String startSerialNo;
    @XmlElement(name = "StopSerialNo")
    protected String stopSerialNo;
    @XmlElement(name = "Operator")
    protected String operator;
    @XmlElement(name = "OperationTime")
    protected String operationTime;
    @XmlElement(name = "CardTotal")
    protected Integer cardTotal;
    @XmlElement(name = "OperationType")
    protected String operationType;
    @XmlElement(name = "TaskID")
    protected String taskID;
    @XmlElement(name = "SuccessTotal")
    protected Integer successTotal;
    @XmlElement(name = "BatchID")
    protected String batchID;
    @XmlElement(name = "OperationReason")
    protected String operationReason;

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
     * Obtiene el valor de la propiedad operator.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOperator() {
        return operator;
    }

    /**
     * Define el valor de la propiedad operator.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOperator(String value) {
        this.operator = value;
    }

    /**
     * Obtiene el valor de la propiedad operationTime.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOperationTime() {
        return operationTime;
    }

    /**
     * Define el valor de la propiedad operationTime.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOperationTime(String value) {
        this.operationTime = value;
    }

    /**
     * Obtiene el valor de la propiedad cardTotal.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getCardTotal() {
        return cardTotal;
    }

    /**
     * Define el valor de la propiedad cardTotal.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setCardTotal(Integer value) {
        this.cardTotal = value;
    }

    /**
     * Obtiene el valor de la propiedad operationType.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOperationType() {
        return operationType;
    }

    /**
     * Define el valor de la propiedad operationType.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOperationType(String value) {
        this.operationType = value;
    }

    /**
     * Obtiene el valor de la propiedad taskID.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTaskID() {
        return taskID;
    }

    /**
     * Define el valor de la propiedad taskID.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTaskID(String value) {
        this.taskID = value;
    }

    /**
     * Obtiene el valor de la propiedad successTotal.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getSuccessTotal() {
        return successTotal;
    }

    /**
     * Define el valor de la propiedad successTotal.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setSuccessTotal(Integer value) {
        this.successTotal = value;
    }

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
     * Obtiene el valor de la propiedad operationReason.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOperationReason() {
        return operationReason;
    }

    /**
     * Define el valor de la propiedad operationReason.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOperationReason(String value) {
        this.operationReason = value;
    }

}
