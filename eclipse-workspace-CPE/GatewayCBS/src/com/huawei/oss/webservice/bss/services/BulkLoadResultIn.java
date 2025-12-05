
package com.huawei.oss.webservice.bss.services;

import java.math.BigInteger;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for BulkLoadResultIn complex type.
 *
 * <p>The following schema fragment specifies the expected content contained within this class.
 *
 * <pre>
 * &lt;complexType name="BulkLoadResultIn">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="ResultCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="SuccessFileName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="FailFileName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TotalSuccessfulAmt" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *         &lt;element name="TotalFailedAmt" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "BulkLoadResultIn", propOrder = {
         "resultCode", "successFileName", "failFileName", "totalSuccessfulAmt", "totalFailedAmt" })
public class BulkLoadResultIn {

    @XmlElement(name = "ResultCode", required = true)
    protected String resultCode;
    @XmlElement(name = "SuccessFileName")
    protected String successFileName;
    @XmlElement(name = "FailFileName")
    protected String failFileName;
    @XmlElement(name = "TotalSuccessfulAmt")
    protected BigInteger totalSuccessfulAmt;
    @XmlElement(name = "TotalFailedAmt")
    protected BigInteger totalFailedAmt;

    /**
     * Gets the value of the resultCode property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getResultCode() {
        return resultCode;
    }

    /**
     * Sets the value of the resultCode property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setResultCode(String value) {
        this.resultCode = value;
    }

    /**
     * Gets the value of the successFileName property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getSuccessFileName() {
        return successFileName;
    }

    /**
     * Sets the value of the successFileName property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setSuccessFileName(String value) {
        this.successFileName = value;
    }

    /**
     * Gets the value of the failFileName property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getFailFileName() {
        return failFileName;
    }

    /**
     * Sets the value of the failFileName property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setFailFileName(String value) {
        this.failFileName = value;
    }

    /**
     * Gets the value of the totalSuccessfulAmt property.
     *
     * @return
     *     possible object is
     *     {@link BigInteger }
     *
     */
    public BigInteger getTotalSuccessfulAmt() {
        return totalSuccessfulAmt;
    }

    /**
     * Sets the value of the totalSuccessfulAmt property.
     *
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *
     */
    public void setTotalSuccessfulAmt(BigInteger value) {
        this.totalSuccessfulAmt = value;
    }

    /**
     * Gets the value of the totalFailedAmt property.
     *
     * @return
     *     possible object is
     *     {@link BigInteger }
     *
     */
    public BigInteger getTotalFailedAmt() {
        return totalFailedAmt;
    }

    /**
     * Sets the value of the totalFailedAmt property.
     *
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *
     */
    public void setTotalFailedAmt(BigInteger value) {
        this.totalFailedAmt = value;
    }

}
