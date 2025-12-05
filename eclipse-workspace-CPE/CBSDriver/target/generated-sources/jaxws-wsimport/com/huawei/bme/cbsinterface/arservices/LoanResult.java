
package com.huawei.bme.cbsinterface.arservices;

import java.math.BigInteger;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para LoanResult complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="LoanResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="LoanAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="LoanBalanceAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="RepayAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="ETUGracePeriod" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *         &lt;element name="GracePeriod" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *         &lt;element name="LoanInterestAmt" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "LoanResult", propOrder = {
    "loanAmount",
    "loanBalanceAmount",
    "repayAmount",
    "etuGracePeriod",
    "gracePeriod",
    "loanInterestAmt"
})
public class LoanResult {

    @XmlElement(name = "LoanAmount")
    protected long loanAmount;
    @XmlElement(name = "LoanBalanceAmount")
    protected long loanBalanceAmount;
    @XmlElement(name = "RepayAmount")
    protected long repayAmount;
    @XmlElement(name = "ETUGracePeriod", required = true)
    protected BigInteger etuGracePeriod;
    @XmlElement(name = "GracePeriod", required = true)
    protected BigInteger gracePeriod;
    @XmlElementRef(name = "LoanInterestAmt", namespace = "http://www.huawei.com/bme/cbsinterface/arservices", type = JAXBElement.class, required = false)
    protected JAXBElement<Long> loanInterestAmt;

    /**
     * Obtiene el valor de la propiedad loanAmount.
     * 
     */
    public long getLoanAmount() {
        return loanAmount;
    }

    /**
     * Define el valor de la propiedad loanAmount.
     * 
     */
    public void setLoanAmount(long value) {
        this.loanAmount = value;
    }

    /**
     * Obtiene el valor de la propiedad loanBalanceAmount.
     * 
     */
    public long getLoanBalanceAmount() {
        return loanBalanceAmount;
    }

    /**
     * Define el valor de la propiedad loanBalanceAmount.
     * 
     */
    public void setLoanBalanceAmount(long value) {
        this.loanBalanceAmount = value;
    }

    /**
     * Obtiene el valor de la propiedad repayAmount.
     * 
     */
    public long getRepayAmount() {
        return repayAmount;
    }

    /**
     * Define el valor de la propiedad repayAmount.
     * 
     */
    public void setRepayAmount(long value) {
        this.repayAmount = value;
    }

    /**
     * Obtiene el valor de la propiedad etuGracePeriod.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getETUGracePeriod() {
        return etuGracePeriod;
    }

    /**
     * Define el valor de la propiedad etuGracePeriod.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setETUGracePeriod(BigInteger value) {
        this.etuGracePeriod = value;
    }

    /**
     * Obtiene el valor de la propiedad gracePeriod.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getGracePeriod() {
        return gracePeriod;
    }

    /**
     * Define el valor de la propiedad gracePeriod.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setGracePeriod(BigInteger value) {
        this.gracePeriod = value;
    }

    /**
     * Obtiene el valor de la propiedad loanInterestAmt.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link Long }{@code >}
     *     
     */
    public JAXBElement<Long> getLoanInterestAmt() {
        return loanInterestAmt;
    }

    /**
     * Define el valor de la propiedad loanInterestAmt.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link Long }{@code >}
     *     
     */
    public void setLoanInterestAmt(JAXBElement<Long> value) {
        this.loanInterestAmt = value;
    }

}
