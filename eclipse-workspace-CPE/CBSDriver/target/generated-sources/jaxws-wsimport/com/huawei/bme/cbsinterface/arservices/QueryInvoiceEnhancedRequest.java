
package com.huawei.bme.cbsinterface.arservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para QueryInvoiceEnhancedRequest complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="QueryInvoiceEnhancedRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="QueryObj">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;choice>
 *                   &lt;element name="CustAccessCode">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;choice>
 *                             &lt;element name="PrimaryIdentity" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="CustomerKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;element name="CustomerCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                           &lt;/choice>
 *                         &lt;/restriction>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                   &lt;element name="AcctAccessCode">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;extension base="{http://cbs.huawei.com/ar/wsservice/arcommon}AcctAccessCode">
 *                           &lt;sequence>
 *                             &lt;element name="PayType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                           &lt;/sequence>
 *                         &lt;/extension>
 *                       &lt;/complexContent>
 *                     &lt;/complexType>
 *                   &lt;/element>
 *                 &lt;/choice>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="InvoiceHeaderFilter" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;choice>
 *                     &lt;element name="InvoiceNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                     &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                     &lt;element name="BillCycleID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                     &lt;element name="TimePeriod">
 *                       &lt;complexType>
 *                         &lt;complexContent>
 *                           &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                             &lt;sequence>
 *                               &lt;element name="StartTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                               &lt;element name="EndTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                             &lt;/sequence>
 *                           &lt;/restriction>
 *                         &lt;/complexContent>
 *                       &lt;/complexType>
 *                     &lt;/element>
 *                   &lt;/choice>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *         &lt;element name="RetrieveDetail" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TotalRowNum" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="BeginRowNum" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="FetchRowNum" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "QueryInvoiceEnhancedRequest", propOrder = {
    "queryObj",
    "invoiceHeaderFilter",
    "retrieveDetail",
    "totalRowNum",
    "beginRowNum",
    "fetchRowNum"
})
public class QueryInvoiceEnhancedRequest {

    @XmlElement(name = "QueryObj", required = true)
    protected QueryInvoiceEnhancedRequest.QueryObj queryObj;
    @XmlElement(name = "InvoiceHeaderFilter")
    protected QueryInvoiceEnhancedRequest.InvoiceHeaderFilter invoiceHeaderFilter;
    @XmlElement(name = "RetrieveDetail")
    protected String retrieveDetail;
    @XmlElement(name = "TotalRowNum", required = true)
    protected String totalRowNum;
    @XmlElement(name = "BeginRowNum", required = true)
    protected String beginRowNum;
    @XmlElement(name = "FetchRowNum", required = true)
    protected String fetchRowNum;

    /**
     * Obtiene el valor de la propiedad queryObj.
     * 
     * @return
     *     possible object is
     *     {@link QueryInvoiceEnhancedRequest.QueryObj }
     *     
     */
    public QueryInvoiceEnhancedRequest.QueryObj getQueryObj() {
        return queryObj;
    }

    /**
     * Define el valor de la propiedad queryObj.
     * 
     * @param value
     *     allowed object is
     *     {@link QueryInvoiceEnhancedRequest.QueryObj }
     *     
     */
    public void setQueryObj(QueryInvoiceEnhancedRequest.QueryObj value) {
        this.queryObj = value;
    }

    /**
     * Obtiene el valor de la propiedad invoiceHeaderFilter.
     * 
     * @return
     *     possible object is
     *     {@link QueryInvoiceEnhancedRequest.InvoiceHeaderFilter }
     *     
     */
    public QueryInvoiceEnhancedRequest.InvoiceHeaderFilter getInvoiceHeaderFilter() {
        return invoiceHeaderFilter;
    }

    /**
     * Define el valor de la propiedad invoiceHeaderFilter.
     * 
     * @param value
     *     allowed object is
     *     {@link QueryInvoiceEnhancedRequest.InvoiceHeaderFilter }
     *     
     */
    public void setInvoiceHeaderFilter(QueryInvoiceEnhancedRequest.InvoiceHeaderFilter value) {
        this.invoiceHeaderFilter = value;
    }

    /**
     * Obtiene el valor de la propiedad retrieveDetail.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRetrieveDetail() {
        return retrieveDetail;
    }

    /**
     * Define el valor de la propiedad retrieveDetail.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRetrieveDetail(String value) {
        this.retrieveDetail = value;
    }

    /**
     * Obtiene el valor de la propiedad totalRowNum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTotalRowNum() {
        return totalRowNum;
    }

    /**
     * Define el valor de la propiedad totalRowNum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTotalRowNum(String value) {
        this.totalRowNum = value;
    }

    /**
     * Obtiene el valor de la propiedad beginRowNum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBeginRowNum() {
        return beginRowNum;
    }

    /**
     * Define el valor de la propiedad beginRowNum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBeginRowNum(String value) {
        this.beginRowNum = value;
    }

    /**
     * Obtiene el valor de la propiedad fetchRowNum.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFetchRowNum() {
        return fetchRowNum;
    }

    /**
     * Define el valor de la propiedad fetchRowNum.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFetchRowNum(String value) {
        this.fetchRowNum = value;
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
     *         &lt;choice>
     *           &lt;element name="InvoiceNo" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *           &lt;element name="Status" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *           &lt;element name="BillCycleID" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *           &lt;element name="TimePeriod">
     *             &lt;complexType>
     *               &lt;complexContent>
     *                 &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                   &lt;sequence>
     *                     &lt;element name="StartTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                     &lt;element name="EndTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;/sequence>
     *                 &lt;/restriction>
     *               &lt;/complexContent>
     *             &lt;/complexType>
     *           &lt;/element>
     *         &lt;/choice>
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
        "invoiceNo",
        "status",
        "billCycleID",
        "timePeriod"
    })
    public static class InvoiceHeaderFilter {

        @XmlElement(name = "InvoiceNo")
        protected String invoiceNo;
        @XmlElement(name = "Status")
        protected String status;
        @XmlElement(name = "BillCycleID")
        protected String billCycleID;
        @XmlElement(name = "TimePeriod")
        protected QueryInvoiceEnhancedRequest.InvoiceHeaderFilter.TimePeriod timePeriod;

        /**
         * Obtiene el valor de la propiedad invoiceNo.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getInvoiceNo() {
            return invoiceNo;
        }

        /**
         * Define el valor de la propiedad invoiceNo.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setInvoiceNo(String value) {
            this.invoiceNo = value;
        }

        /**
         * Obtiene el valor de la propiedad status.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getStatus() {
            return status;
        }

        /**
         * Define el valor de la propiedad status.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setStatus(String value) {
            this.status = value;
        }

        /**
         * Obtiene el valor de la propiedad billCycleID.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getBillCycleID() {
            return billCycleID;
        }

        /**
         * Define el valor de la propiedad billCycleID.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setBillCycleID(String value) {
            this.billCycleID = value;
        }

        /**
         * Obtiene el valor de la propiedad timePeriod.
         * 
         * @return
         *     possible object is
         *     {@link QueryInvoiceEnhancedRequest.InvoiceHeaderFilter.TimePeriod }
         *     
         */
        public QueryInvoiceEnhancedRequest.InvoiceHeaderFilter.TimePeriod getTimePeriod() {
            return timePeriod;
        }

        /**
         * Define el valor de la propiedad timePeriod.
         * 
         * @param value
         *     allowed object is
         *     {@link QueryInvoiceEnhancedRequest.InvoiceHeaderFilter.TimePeriod }
         *     
         */
        public void setTimePeriod(QueryInvoiceEnhancedRequest.InvoiceHeaderFilter.TimePeriod value) {
            this.timePeriod = value;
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
         *         &lt;element name="StartTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="EndTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
            "startTime",
            "endTime"
        })
        public static class TimePeriod {

            @XmlElement(name = "StartTime", required = true)
            protected String startTime;
            @XmlElement(name = "EndTime", required = true)
            protected String endTime;

            /**
             * Obtiene el valor de la propiedad startTime.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getStartTime() {
                return startTime;
            }

            /**
             * Define el valor de la propiedad startTime.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setStartTime(String value) {
                this.startTime = value;
            }

            /**
             * Obtiene el valor de la propiedad endTime.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getEndTime() {
                return endTime;
            }

            /**
             * Define el valor de la propiedad endTime.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setEndTime(String value) {
                this.endTime = value;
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
     *       &lt;choice>
     *         &lt;element name="CustAccessCode">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;choice>
     *                   &lt;element name="PrimaryIdentity" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="CustomerKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                   &lt;element name="CustomerCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                 &lt;/choice>
     *               &lt;/restriction>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *         &lt;element name="AcctAccessCode">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;extension base="{http://cbs.huawei.com/ar/wsservice/arcommon}AcctAccessCode">
     *                 &lt;sequence>
     *                   &lt;element name="PayType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                 &lt;/sequence>
     *               &lt;/extension>
     *             &lt;/complexContent>
     *           &lt;/complexType>
     *         &lt;/element>
     *       &lt;/choice>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     * 
     * 
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {
        "custAccessCode",
        "acctAccessCode"
    })
    public static class QueryObj {

        @XmlElement(name = "CustAccessCode")
        protected QueryInvoiceEnhancedRequest.QueryObj.CustAccessCode custAccessCode;
        @XmlElement(name = "AcctAccessCode")
        protected QueryInvoiceEnhancedRequest.QueryObj.AcctAccessCode acctAccessCode;

        /**
         * Obtiene el valor de la propiedad custAccessCode.
         * 
         * @return
         *     possible object is
         *     {@link QueryInvoiceEnhancedRequest.QueryObj.CustAccessCode }
         *     
         */
        public QueryInvoiceEnhancedRequest.QueryObj.CustAccessCode getCustAccessCode() {
            return custAccessCode;
        }

        /**
         * Define el valor de la propiedad custAccessCode.
         * 
         * @param value
         *     allowed object is
         *     {@link QueryInvoiceEnhancedRequest.QueryObj.CustAccessCode }
         *     
         */
        public void setCustAccessCode(QueryInvoiceEnhancedRequest.QueryObj.CustAccessCode value) {
            this.custAccessCode = value;
        }

        /**
         * Obtiene el valor de la propiedad acctAccessCode.
         * 
         * @return
         *     possible object is
         *     {@link QueryInvoiceEnhancedRequest.QueryObj.AcctAccessCode }
         *     
         */
        public QueryInvoiceEnhancedRequest.QueryObj.AcctAccessCode getAcctAccessCode() {
            return acctAccessCode;
        }

        /**
         * Define el valor de la propiedad acctAccessCode.
         * 
         * @param value
         *     allowed object is
         *     {@link QueryInvoiceEnhancedRequest.QueryObj.AcctAccessCode }
         *     
         */
        public void setAcctAccessCode(QueryInvoiceEnhancedRequest.QueryObj.AcctAccessCode value) {
            this.acctAccessCode = value;
        }


        /**
         * <p>Clase Java para anonymous complex type.
         * 
         * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
         * 
         * <pre>
         * &lt;complexType>
         *   &lt;complexContent>
         *     &lt;extension base="{http://cbs.huawei.com/ar/wsservice/arcommon}AcctAccessCode">
         *       &lt;sequence>
         *         &lt;element name="PayType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *       &lt;/sequence>
         *     &lt;/extension>
         *   &lt;/complexContent>
         * &lt;/complexType>
         * </pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "payType"
        })
        public static class AcctAccessCode
            extends com.huawei.cbs.ar.wsservice.arcommon.AcctAccessCode
        {

            @XmlElement(name = "PayType")
            protected String payType;

            /**
             * Obtiene el valor de la propiedad payType.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPayType() {
                return payType;
            }

            /**
             * Define el valor de la propiedad payType.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPayType(String value) {
                this.payType = value;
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
         *       &lt;choice>
         *         &lt;element name="PrimaryIdentity" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="CustomerKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *         &lt;element name="CustomerCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *       &lt;/choice>
         *     &lt;/restriction>
         *   &lt;/complexContent>
         * &lt;/complexType>
         * </pre>
         * 
         * 
         */
        @XmlAccessorType(XmlAccessType.FIELD)
        @XmlType(name = "", propOrder = {
            "primaryIdentity",
            "customerKey",
            "customerCode"
        })
        public static class CustAccessCode {

            @XmlElement(name = "PrimaryIdentity")
            protected String primaryIdentity;
            @XmlElement(name = "CustomerKey")
            protected String customerKey;
            @XmlElement(name = "CustomerCode")
            protected String customerCode;

            /**
             * Obtiene el valor de la propiedad primaryIdentity.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getPrimaryIdentity() {
                return primaryIdentity;
            }

            /**
             * Define el valor de la propiedad primaryIdentity.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setPrimaryIdentity(String value) {
                this.primaryIdentity = value;
            }

            /**
             * Obtiene el valor de la propiedad customerKey.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCustomerKey() {
                return customerKey;
            }

            /**
             * Define el valor de la propiedad customerKey.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCustomerKey(String value) {
                this.customerKey = value;
            }

            /**
             * Obtiene el valor de la propiedad customerCode.
             * 
             * @return
             *     possible object is
             *     {@link String }
             *     
             */
            public String getCustomerCode() {
                return customerCode;
            }

            /**
             * Define el valor de la propiedad customerCode.
             * 
             * @param value
             *     allowed object is
             *     {@link String }
             *     
             */
            public void setCustomerCode(String value) {
                this.customerCode = value;
            }

        }

    }

}
