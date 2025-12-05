package hn.com.tigo.ebs.service.uvcservices;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

import hn.com.tigo.ebs.service.uvccommon.RechargeResouceType;


/**
 * <p>Clase Java para QueryRechargeLogResult complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="QueryRechargeLogResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Record_ItemGroup" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="BatchID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="SerialNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="FaceValue" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *                   &lt;element name="ErrorType" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *                   &lt;element name="CurrencyType" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *                   &lt;element name="CardStartDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="CardStopDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="CurDistributor" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="RechargeNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="CallingNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="TradeTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="CardCosID" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *                   &lt;element name="AccessMethod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="ResNum" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *                   &lt;element name="RechargeResource" type="{http://www.huawei.com/bme/cbsinterface/uvccommon}RechargeResouceType" maxOccurs="unbounded" minOccurs="0"/>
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
@XmlType(name = "QueryRechargeLogResult", propOrder = {
    "recordItemGroup"
})
public class QueryRechargeLogResult {

    @XmlElement(name = "Record_ItemGroup")
    protected List<QueryRechargeLogResult.RecordItemGroup> recordItemGroup;

    /**
     * Gets the value of the recordItemGroup property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the recordItemGroup property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getRecordItemGroup().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryRechargeLogResult.RecordItemGroup }
     * 
     * 
     */
    public List<QueryRechargeLogResult.RecordItemGroup> getRecordItemGroup() {
        if (recordItemGroup == null) {
            recordItemGroup = new ArrayList<QueryRechargeLogResult.RecordItemGroup>();
        }
        return this.recordItemGroup;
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
     *         &lt;element name="BatchID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="SerialNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="FaceValue" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
     *         &lt;element name="ErrorType" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
     *         &lt;element name="CurrencyType" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
     *         &lt;element name="CardStartDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="CardStopDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="CurDistributor" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="RechargeNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="CallingNumber" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="TradeTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="CardCosID" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
     *         &lt;element name="AccessMethod" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="ResNum" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
     *         &lt;element name="RechargeResource" type="{http://www.huawei.com/bme/cbsinterface/uvccommon}RechargeResouceType" maxOccurs="unbounded" minOccurs="0"/>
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
        "batchID",
        "serialNo",
        "faceValue",
        "errorType",
        "currencyType",
        "cardStartDate",
        "cardStopDate",
        "curDistributor",
        "rechargeNumber",
        "callingNumber",
        "tradeTime",
        "cardCosID",
        "accessMethod",
        "resNum",
        "rechargeResource"
    })
    public static class RecordItemGroup {

        @XmlElement(name = "BatchID")
        protected String batchID;
        @XmlElement(name = "SerialNo")
        protected String serialNo;
        @XmlElement(name = "FaceValue")
        protected Integer faceValue;
        @XmlElement(name = "ErrorType")
        protected Integer errorType;
        @XmlElement(name = "CurrencyType")
        protected Integer currencyType;
        @XmlElement(name = "CardStartDate")
        protected String cardStartDate;
        @XmlElement(name = "CardStopDate")
        protected String cardStopDate;
        @XmlElement(name = "CurDistributor")
        protected String curDistributor;
        @XmlElement(name = "RechargeNumber")
        protected String rechargeNumber;
        @XmlElement(name = "CallingNumber")
        protected String callingNumber;
        @XmlElement(name = "TradeTime")
        protected String tradeTime;
        @XmlElement(name = "CardCosID")
        protected Integer cardCosID;
        @XmlElement(name = "AccessMethod")
        protected String accessMethod;
        @XmlElement(name = "ResNum")
        protected Integer resNum;
        @XmlElement(name = "RechargeResource")
        protected List<RechargeResouceType> rechargeResource;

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
         * Obtiene el valor de la propiedad serialNo.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getSerialNo() {
            return serialNo;
        }

        /**
         * Define el valor de la propiedad serialNo.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setSerialNo(String value) {
            this.serialNo = value;
        }

        /**
         * Obtiene el valor de la propiedad faceValue.
         * 
         * @return
         *     possible object is
         *     {@link Integer }
         *     
         */
        public Integer getFaceValue() {
            return faceValue;
        }

        /**
         * Define el valor de la propiedad faceValue.
         * 
         * @param value
         *     allowed object is
         *     {@link Integer }
         *     
         */
        public void setFaceValue(Integer value) {
            this.faceValue = value;
        }

        /**
         * Obtiene el valor de la propiedad errorType.
         * 
         * @return
         *     possible object is
         *     {@link Integer }
         *     
         */
        public Integer getErrorType() {
            return errorType;
        }

        /**
         * Define el valor de la propiedad errorType.
         * 
         * @param value
         *     allowed object is
         *     {@link Integer }
         *     
         */
        public void setErrorType(Integer value) {
            this.errorType = value;
        }

        /**
         * Obtiene el valor de la propiedad currencyType.
         * 
         * @return
         *     possible object is
         *     {@link Integer }
         *     
         */
        public Integer getCurrencyType() {
            return currencyType;
        }

        /**
         * Define el valor de la propiedad currencyType.
         * 
         * @param value
         *     allowed object is
         *     {@link Integer }
         *     
         */
        public void setCurrencyType(Integer value) {
            this.currencyType = value;
        }

        /**
         * Obtiene el valor de la propiedad cardStartDate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCardStartDate() {
            return cardStartDate;
        }

        /**
         * Define el valor de la propiedad cardStartDate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCardStartDate(String value) {
            this.cardStartDate = value;
        }

        /**
         * Obtiene el valor de la propiedad cardStopDate.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCardStopDate() {
            return cardStopDate;
        }

        /**
         * Define el valor de la propiedad cardStopDate.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCardStopDate(String value) {
            this.cardStopDate = value;
        }

        /**
         * Obtiene el valor de la propiedad curDistributor.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCurDistributor() {
            return curDistributor;
        }

        /**
         * Define el valor de la propiedad curDistributor.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCurDistributor(String value) {
            this.curDistributor = value;
        }

        /**
         * Obtiene el valor de la propiedad rechargeNumber.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getRechargeNumber() {
            return rechargeNumber;
        }

        /**
         * Define el valor de la propiedad rechargeNumber.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setRechargeNumber(String value) {
            this.rechargeNumber = value;
        }

        /**
         * Obtiene el valor de la propiedad callingNumber.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCallingNumber() {
            return callingNumber;
        }

        /**
         * Define el valor de la propiedad callingNumber.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCallingNumber(String value) {
            this.callingNumber = value;
        }

        /**
         * Obtiene el valor de la propiedad tradeTime.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTradeTime() {
            return tradeTime;
        }

        /**
         * Define el valor de la propiedad tradeTime.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTradeTime(String value) {
            this.tradeTime = value;
        }

        /**
         * Obtiene el valor de la propiedad cardCosID.
         * 
         * @return
         *     possible object is
         *     {@link Integer }
         *     
         */
        public Integer getCardCosID() {
            return cardCosID;
        }

        /**
         * Define el valor de la propiedad cardCosID.
         * 
         * @param value
         *     allowed object is
         *     {@link Integer }
         *     
         */
        public void setCardCosID(Integer value) {
            this.cardCosID = value;
        }

        /**
         * Obtiene el valor de la propiedad accessMethod.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAccessMethod() {
            return accessMethod;
        }

        /**
         * Define el valor de la propiedad accessMethod.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAccessMethod(String value) {
            this.accessMethod = value;
        }

        /**
         * Obtiene el valor de la propiedad resNum.
         * 
         * @return
         *     possible object is
         *     {@link Integer }
         *     
         */
        public Integer getResNum() {
            return resNum;
        }

        /**
         * Define el valor de la propiedad resNum.
         * 
         * @param value
         *     allowed object is
         *     {@link Integer }
         *     
         */
        public void setResNum(Integer value) {
            this.resNum = value;
        }

        /**
         * Gets the value of the rechargeResource property.
         * 
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the rechargeResource property.
         * 
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getRechargeResource().add(newItem);
         * </pre>
         * 
         * 
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link RechargeResouceType }
         * 
         * 
         */
        public List<RechargeResouceType> getRechargeResource() {
            if (rechargeResource == null) {
                rechargeResource = new ArrayList<RechargeResouceType>();
            }
            return this.rechargeResource;
        }

    }

}
