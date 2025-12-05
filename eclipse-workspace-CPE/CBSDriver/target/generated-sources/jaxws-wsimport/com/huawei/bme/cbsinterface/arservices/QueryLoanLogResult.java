
package com.huawei.bme.cbsinterface.arservices;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para QueryLoanLogResult complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="QueryLoanLogResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="LoanLogSummary" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="TotalDebtAMT" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="BlacklistStatus" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="BlacelistDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="AdditionalProperty" maxOccurs="unbounded" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="Code" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="Value" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="LoanLogDetail" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="LoanID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="InitLoanAMT" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="initLoanDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="InitLoanPoundage" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                   &lt;element name="RepaymentAMT" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="LoanStatus" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="PaidAMT" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="RemainingAMT" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="GraceDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="AdditionalProperty" maxOccurs="unbounded" minOccurs="0">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;sequence>
 *                             &lt;element name="Code" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="Value" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                           &lt;/sequence>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "QueryLoanLogResult", propOrder = {
    "loanLogSummary",
    "loanLogDetail"
})
public class QueryLoanLogResult {

    @XmlElement(name = "LoanLogSummary")
    protected QueryLoanLogResult.LoanLogSummary loanLogSummary;
    @XmlElement(name = "LoanLogDetail")
    protected List<QueryLoanLogResult.LoanLogDetail> loanLogDetail;

    /**
     * Obtiene el valor de la propiedad loanLogSummary.
     * 
     * @return
     *     possible object is
     *     {@link QueryLoanLogResult.LoanLogSummary }
     *     
     */
    public QueryLoanLogResult.LoanLogSummary getLoanLogSummary() {
        return loanLogSummary;
    }

    /**
     * Define el valor de la propiedad loanLogSummary.
     * 
     * @param value
     *     allowed object is
     *     {@link QueryLoanLogResult.LoanLogSummary }
     *     
     */
    public void setLoanLogSummary(QueryLoanLogResult.LoanLogSummary value) {
        this.loanLogSummary = value;
    }

    /**
     * Gets the value of the loanLogDetail property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the loanLogDetail property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getLoanLogDetail().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryLoanLogResult.LoanLogDetail }
     * 
     * 
     */
    public List<QueryLoanLogResult.LoanLogDetail> getLoanLogDetail() {
        if (loanLogDetail == null) {
            loanLogDetail = new ArrayList<QueryLoanLogResult.LoanLogDetail>();
        }
        return this.loanLogDetail;
    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="LoanID" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="InitLoanAMT" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="initLoanDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="InitLoanPoundage" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *         &lt;element name="RepaymentAMT" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="LoanStatus" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="PaidAMT" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="RemainingAMT" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="GraceDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="AdditionalProperty" maxOccurs="unbounded" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="Code" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="Value" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *       &lt;/sequence>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "loanID",
        "initLoanAMT",
        "initLoanDate",
        "initLoanPoundage",
        "repaymentAMT",
        "loanStatus",
        "paidAMT",
        "remainingAMT",
        "graceDate",
        "additionalProperty"
    })
    public static class LoanLogDetail {

        @XmlElement(name = "LoanID", required = true)
        protected String loanID;
        @XmlElement(name = "InitLoanAMT")
        protected long initLoanAMT;
        @XmlElement(required = true)
        protected String initLoanDate;
        @XmlElement(name = "InitLoanPoundage")
        protected Long initLoanPoundage;
        @XmlElement(name = "RepaymentAMT")
        protected long repaymentAMT;
        @XmlElement(name = "LoanStatus", required = true)
        protected String loanStatus;
        @XmlElement(name = "PaidAMT")
        protected long paidAMT;
        @XmlElement(name = "RemainingAMT")
        protected long remainingAMT;
        @XmlElement(name = "GraceDate")
        protected String graceDate;
        @XmlElement(name = "AdditionalProperty")
        protected List<QueryLoanLogResult.LoanLogDetail.AdditionalProperty> additionalProperty;

        /**
         * Obtiene el valor de la propiedad loanID.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLoanID() {
            return loanID;
        }

        /**
         * Define el valor de la propiedad loanID.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLoanID(String value) {
            this.loanID = value;
        }

        /**
         * Obtiene el valor de la propiedad initLoanAMT.
         * 
         */
        public long getInitLoanAMT() {
            return initLoanAMT;
        }

        /**
         * Define el valor de la propiedad initLoanAMT.
         * 
         */
        public void setInitLoanAMT(long value) {
            this.initLoanAMT = value;
        }

        /**
         * Obtiene el valor de la propiedad initLoanDate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getInitLoanDate() {
            return initLoanDate;
        }

        /**
         * Define el valor de la propiedad initLoanDate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setInitLoanDate(String value) {
            this.initLoanDate = value;
        }

        /**
         * Obtiene el valor de la propiedad initLoanPoundage.
         * 
         * @return
         *     possible object is
         *     {@link Long }
         *     
         */
        public Long getInitLoanPoundage() {
            return initLoanPoundage;
        }

        /**
         * Define el valor de la propiedad initLoanPoundage.
         * 
         * @param value
         *     allowed object is
         *     {@link Long }
         *     
         */
        public void setInitLoanPoundage(Long value) {
            this.initLoanPoundage = value;
        }

        /**
         * Obtiene el valor de la propiedad repaymentAMT.
         * 
         */
        public long getRepaymentAMT() {
            return repaymentAMT;
        }

        /**
         * Define el valor de la propiedad repaymentAMT.
         * 
         */
        public void setRepaymentAMT(long value) {
            this.repaymentAMT = value;
        }

        /**
         * Obtiene el valor de la propiedad loanStatus.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getLoanStatus() {
            return loanStatus;
        }

        /**
         * Define el valor de la propiedad loanStatus.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setLoanStatus(String value) {
            this.loanStatus = value;
        }

        /**
         * Obtiene el valor de la propiedad paidAMT.
         * 
         */
        public long getPaidAMT() {
            return paidAMT;
        }

        /**
         * Define el valor de la propiedad paidAMT.
         * 
         */
        public void setPaidAMT(long value) {
            this.paidAMT = value;
        }

        /**
         * Obtiene el valor de la propiedad remainingAMT.
         * 
         */
        public long getRemainingAMT() {
            return remainingAMT;
        }

        /**
         * Define el valor de la propiedad remainingAMT.
         * 
         */
        public void setRemainingAMT(long value) {
            this.remainingAMT = value;
        }

        /**
         * Obtiene el valor de la propiedad graceDate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getGraceDate() {
            return graceDate;
        }

        /**
         * Define el valor de la propiedad graceDate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setGraceDate(String value) {
            this.graceDate = value;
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
         * {@link QueryLoanLogResult.LoanLogDetail.AdditionalProperty }
         * 
         * 
         */
        public List<QueryLoanLogResult.LoanLogDetail.AdditionalProperty> getAdditionalProperty() {
            if (additionalProperty == null) {
                additionalProperty = new ArrayList<QueryLoanLogResult.LoanLogDetail.AdditionalProperty>();
            }
            return this.additionalProperty;
        }


        /**
         * <p>Clase Java para anonymous complex type.
         * 
         * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
         * 
         * <pre>
         * &lt;complexType>
         *   &lt;complexContent>
         *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *       &lt;sequence>
         *         &lt;element name="Code" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="Value" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *       &lt;/sequence>
         *     &lt;/restriction>
         *   &lt;/complexContent>
         * &lt;/complexType>
         * </pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "code",
            "value"
        })
        public static class AdditionalProperty {

            @XmlElement(name = "Code", required = true)
            protected String code;
            @XmlElement(name = "Value", required = true)
            protected String value;

            /**
             * Obtiene el valor de la propiedad code.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCode() {
                return code;
            }

            /**
             * Define el valor de la propiedad code.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCode(String value) {
                this.code = value;
            }

            /**
             * Obtiene el valor de la propiedad value.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getValue() {
                return value;
            }

            /**
             * Define el valor de la propiedad value.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setValue(String value) {
                this.value = value;
            }

        }

    }


    /**
     * <p>Clase Java para anonymous complex type.
     * 
     * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
     * 
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="TotalDebtAMT" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="BlacklistStatus" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="BlacelistDate" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="AdditionalProperty" maxOccurs="unbounded" minOccurs="0">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;sequence>
     *                   &lt;element name="Code" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="Value" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                 &lt;/sequence>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *       &lt;/sequence>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "totalDebtAMT",
        "blacklistStatus",
        "blacelistDate",
        "additionalProperty"
    })
    public static class LoanLogSummary {

        @XmlElement(name = "TotalDebtAMT")
        protected long totalDebtAMT;
        @XmlElement(name = "BlacklistStatus", required = true)
        protected String blacklistStatus;
        @XmlElement(name = "BlacelistDate", required = true)
        protected String blacelistDate;
        @XmlElement(name = "AdditionalProperty")
        protected List<QueryLoanLogResult.LoanLogSummary.AdditionalProperty> additionalProperty;

        /**
         * Obtiene el valor de la propiedad totalDebtAMT.
         * 
         */
        public long getTotalDebtAMT() {
            return totalDebtAMT;
        }

        /**
         * Define el valor de la propiedad totalDebtAMT.
         * 
         */
        public void setTotalDebtAMT(long value) {
            this.totalDebtAMT = value;
        }

        /**
         * Obtiene el valor de la propiedad blacklistStatus.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBlacklistStatus() {
            return blacklistStatus;
        }

        /**
         * Define el valor de la propiedad blacklistStatus.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBlacklistStatus(String value) {
            this.blacklistStatus = value;
        }

        /**
         * Obtiene el valor de la propiedad blacelistDate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBlacelistDate() {
            return blacelistDate;
        }

        /**
         * Define el valor de la propiedad blacelistDate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBlacelistDate(String value) {
            this.blacelistDate = value;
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
         * {@link QueryLoanLogResult.LoanLogSummary.AdditionalProperty }
         * 
         * 
         */
        public List<QueryLoanLogResult.LoanLogSummary.AdditionalProperty> getAdditionalProperty() {
            if (additionalProperty == null) {
                additionalProperty = new ArrayList<QueryLoanLogResult.LoanLogSummary.AdditionalProperty>();
            }
            return this.additionalProperty;
        }


        /**
         * <p>Clase Java para anonymous complex type.
         * 
         * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
         * 
         * <pre>
         * &lt;complexType>
         *   &lt;complexContent>
         *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *       &lt;sequence>
         *         &lt;element name="Code" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="Value" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *       &lt;/sequence>
         *     &lt;/restriction>
         *   &lt;/complexContent>
         * &lt;/complexType>
         * </pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "code",
            "value"
        })
        public static class AdditionalProperty {

            @XmlElement(name = "Code", required = true)
            protected String code;
            @XmlElement(name = "Value", required = true)
            protected String value;

            /**
             * Obtiene el valor de la propiedad code.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCode() {
                return code;
            }

            /**
             * Define el valor de la propiedad code.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCode(String value) {
                this.code = value;
            }

            /**
             * Obtiene el valor de la propiedad value.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getValue() {
                return value;
            }

            /**
             * Define el valor de la propiedad value.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setValue(String value) {
                this.value = value;
            }

        }

    }

}
