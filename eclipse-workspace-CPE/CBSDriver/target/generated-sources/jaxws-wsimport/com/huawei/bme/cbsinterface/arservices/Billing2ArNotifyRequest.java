
package com.huawei.bme.cbsinterface.arservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para Billing2ArNotifyRequest complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="Billing2ArNotifyRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="BillCycleId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="BrGrpId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="BillCommandSeq" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="FlowId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="StartDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="EndDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="AcctId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CutTrxDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="DeptId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="OperId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="BeId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="CutInvoiceFileName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Billing2ArNotifyRequest", propOrder = {
    "billCycleId",
    "brGrpId",
    "billCommandSeq",
    "flowId",
    "startDate",
    "endDate",
    "acctId",
    "cutTrxDate",
    "deptId",
    "operId",
    "beId",
    "cutInvoiceFileName"
})
public class Billing2ArNotifyRequest {

    @XmlElement(name = "BillCycleId", required = true)
    protected String billCycleId;
    @XmlElement(name = "BrGrpId", required = true)
    protected String brGrpId;
    @XmlElement(name = "BillCommandSeq", required = true)
    protected String billCommandSeq;
    @XmlElement(name = "FlowId", required = true)
    protected String flowId;
    @XmlElement(name = "StartDate")
    protected String startDate;
    @XmlElement(name = "EndDate")
    protected String endDate;
    @XmlElement(name = "AcctId")
    protected String acctId;
    @XmlElement(name = "CutTrxDate")
    protected String cutTrxDate;
    @XmlElement(name = "DeptId")
    protected String deptId;
    @XmlElement(name = "OperId")
    protected String operId;
    @XmlElement(name = "BeId")
    protected String beId;
    @XmlElement(name = "CutInvoiceFileName")
    protected String cutInvoiceFileName;

    /**
     * Obtiene el valor de la propiedad billCycleId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBillCycleId() {
        return billCycleId;
    }

    /**
     * Define el valor de la propiedad billCycleId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBillCycleId(String value) {
        this.billCycleId = value;
    }

    /**
     * Obtiene el valor de la propiedad brGrpId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBrGrpId() {
        return brGrpId;
    }

    /**
     * Define el valor de la propiedad brGrpId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBrGrpId(String value) {
        this.brGrpId = value;
    }

    /**
     * Obtiene el valor de la propiedad billCommandSeq.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBillCommandSeq() {
        return billCommandSeq;
    }

    /**
     * Define el valor de la propiedad billCommandSeq.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBillCommandSeq(String value) {
        this.billCommandSeq = value;
    }

    /**
     * Obtiene el valor de la propiedad flowId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFlowId() {
        return flowId;
    }

    /**
     * Define el valor de la propiedad flowId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFlowId(String value) {
        this.flowId = value;
    }

    /**
     * Obtiene el valor de la propiedad startDate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStartDate() {
        return startDate;
    }

    /**
     * Define el valor de la propiedad startDate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStartDate(String value) {
        this.startDate = value;
    }

    /**
     * Obtiene el valor de la propiedad endDate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getEndDate() {
        return endDate;
    }

    /**
     * Define el valor de la propiedad endDate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setEndDate(String value) {
        this.endDate = value;
    }

    /**
     * Obtiene el valor de la propiedad acctId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAcctId() {
        return acctId;
    }

    /**
     * Define el valor de la propiedad acctId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAcctId(String value) {
        this.acctId = value;
    }

    /**
     * Obtiene el valor de la propiedad cutTrxDate.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCutTrxDate() {
        return cutTrxDate;
    }

    /**
     * Define el valor de la propiedad cutTrxDate.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCutTrxDate(String value) {
        this.cutTrxDate = value;
    }

    /**
     * Obtiene el valor de la propiedad deptId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDeptId() {
        return deptId;
    }

    /**
     * Define el valor de la propiedad deptId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDeptId(String value) {
        this.deptId = value;
    }

    /**
     * Obtiene el valor de la propiedad operId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOperId() {
        return operId;
    }

    /**
     * Define el valor de la propiedad operId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOperId(String value) {
        this.operId = value;
    }

    /**
     * Obtiene el valor de la propiedad beId.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBeId() {
        return beId;
    }

    /**
     * Define el valor de la propiedad beId.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBeId(String value) {
        this.beId = value;
    }

    /**
     * Obtiene el valor de la propiedad cutInvoiceFileName.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCutInvoiceFileName() {
        return cutInvoiceFileName;
    }

    /**
     * Define el valor de la propiedad cutInvoiceFileName.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCutInvoiceFileName(String value) {
        this.cutInvoiceFileName = value;
    }

}
