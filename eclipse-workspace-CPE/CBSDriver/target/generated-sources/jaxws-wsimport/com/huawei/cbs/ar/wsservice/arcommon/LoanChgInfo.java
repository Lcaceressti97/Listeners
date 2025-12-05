
package com.huawei.cbs.ar.wsservice.arcommon;

import java.math.BigInteger;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para LoanChgInfo complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="LoanChgInfo">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="OldLoanAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="NewLoanAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="LoanPaymentAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="LoanInterestAmt" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "LoanChgInfo", propOrder = {
    "oldLoanAmt",
    "newLoanAmt",
    "loanPaymentAmt",
    "loanInterestAmt",
    "currencyID"
})
public class LoanChgInfo {

    @XmlElement(name = "OldLoanAmt")
    protected long oldLoanAmt;
    @XmlElement(name = "NewLoanAmt")
    protected long newLoanAmt;
    @XmlElement(name = "LoanPaymentAmt")
    protected long loanPaymentAmt;
    @XmlElement(name = "LoanInterestAmt")
    protected long loanInterestAmt;
    @XmlElement(name = "CurrencyID", required = true)
    protected BigInteger currencyID;

    /**
     * Obtiene el valor de la propiedad oldLoanAmt.
     * 
     */
    public long getOldLoanAmt() {
        return oldLoanAmt;
    }

    /**
     * Define el valor de la propiedad oldLoanAmt.
     * 
     */
    public void setOldLoanAmt(long value) {
        this.oldLoanAmt = value;
    }

    /**
     * Obtiene el valor de la propiedad newLoanAmt.
     * 
     */
    public long getNewLoanAmt() {
        return newLoanAmt;
    }

    /**
     * Define el valor de la propiedad newLoanAmt.
     * 
     */
    public void setNewLoanAmt(long value) {
        this.newLoanAmt = value;
    }

    /**
     * Obtiene el valor de la propiedad loanPaymentAmt.
     * 
     */
    public long getLoanPaymentAmt() {
        return loanPaymentAmt;
    }

    /**
     * Define el valor de la propiedad loanPaymentAmt.
     * 
     */
    public void setLoanPaymentAmt(long value) {
        this.loanPaymentAmt = value;
    }

    /**
     * Obtiene el valor de la propiedad loanInterestAmt.
     * 
     */
    public long getLoanInterestAmt() {
        return loanInterestAmt;
    }

    /**
     * Define el valor de la propiedad loanInterestAmt.
     * 
     */
    public void setLoanInterestAmt(long value) {
        this.loanInterestAmt = value;
    }

    /**
     * Obtiene el valor de la propiedad currencyID.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCurrencyID() {
        return currencyID;
    }

    /**
     * Define el valor de la propiedad currencyID.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     */
    public void setCurrencyID(BigInteger value) {
        this.currencyID = value;
    }

}
