package hn.com.tigo.ebs.service.uvcheader;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para RequestHeader complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="RequestHeader">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Version" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="BusinessCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="MessageSeq" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="OwnershipInfo" type="{http://www.huawei.com/bme/cbsinterface/uvcheader}OwnershipInfo" minOccurs="0"/>
 *         &lt;element name="AccessSecurity" type="{http://www.huawei.com/bme/cbsinterface/uvcheader}SecurityInfo"/>
 *         &lt;element name="OperatorInfo" type="{http://www.huawei.com/bme/cbsinterface/uvcheader}OperatorInfo" minOccurs="0"/>
 *         &lt;element name="MsgLanguageCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="TimeFormat" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="TimeType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="TimeZoneID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "RequestHeader", propOrder = {
    "version",
    "businessCode",
    "messageSeq",
    "ownershipInfo",
    "accessSecurity",
    "operatorInfo",
    "msgLanguageCode",
    "timeFormat"
})
public class RequestHeader {

    @XmlElement(name = "Version", required = true)
    protected String version;
    @XmlElement(name = "BusinessCode")
    protected String businessCode;
    @XmlElement(name = "MessageSeq", required = true)
    protected String messageSeq;
    @XmlElement(name = "OwnershipInfo")
    protected OwnershipInfo ownershipInfo;
    @XmlElement(name = "AccessSecurity", required = true)
    protected SecurityInfo accessSecurity;
    @XmlElement(name = "OperatorInfo")
    protected OperatorInfo operatorInfo;
    @XmlElement(name = "MsgLanguageCode")
    protected String msgLanguageCode;
    @XmlElement(name = "TimeFormat")
    protected RequestHeader.TimeFormat timeFormat;

    /**
     * Obtiene el valor de la propiedad version.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getVersion() {
        return version;
    }

    /**
     * Define el valor de la propiedad version.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setVersion(String value) {
        this.version = value;
    }

    /**
     * Obtiene el valor de la propiedad businessCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBusinessCode() {
        return businessCode;
    }

    /**
     * Define el valor de la propiedad businessCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBusinessCode(String value) {
        this.businessCode = value;
    }

    /**
     * Obtiene el valor de la propiedad messageSeq.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMessageSeq() {
        return messageSeq;
    }

    /**
     * Define el valor de la propiedad messageSeq.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMessageSeq(String value) {
        this.messageSeq = value;
    }

    /**
     * Obtiene el valor de la propiedad ownershipInfo.
     * 
     * @return
     *     possible object is
     *     {@link OwnershipInfo }
     *     
     */
    public OwnershipInfo getOwnershipInfo() {
        return ownershipInfo;
    }

    /**
     * Define el valor de la propiedad ownershipInfo.
     * 
     * @param value
     *     allowed object is
     *     {@link OwnershipInfo }
     *     
     */
    public void setOwnershipInfo(OwnershipInfo value) {
        this.ownershipInfo = value;
    }

    /**
     * Obtiene el valor de la propiedad accessSecurity.
     * 
     * @return
     *     possible object is
     *     {@link SecurityInfo }
     *     
     */
    public SecurityInfo getAccessSecurity() {
        return accessSecurity;
    }

    /**
     * Define el valor de la propiedad accessSecurity.
     * 
     * @param value
     *     allowed object is
     *     {@link SecurityInfo }
     *     
     */
    public void setAccessSecurity(SecurityInfo value) {
        this.accessSecurity = value;
    }

    /**
     * Obtiene el valor de la propiedad operatorInfo.
     * 
     * @return
     *     possible object is
     *     {@link OperatorInfo }
     *     
     */
    public OperatorInfo getOperatorInfo() {
        return operatorInfo;
    }

    /**
     * Define el valor de la propiedad operatorInfo.
     * 
     * @param value
     *     allowed object is
     *     {@link OperatorInfo }
     *     
     */
    public void setOperatorInfo(OperatorInfo value) {
        this.operatorInfo = value;
    }

    /**
     * Obtiene el valor de la propiedad msgLanguageCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMsgLanguageCode() {
        return msgLanguageCode;
    }

    /**
     * Define el valor de la propiedad msgLanguageCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMsgLanguageCode(String value) {
        this.msgLanguageCode = value;
    }

    /**
     * Obtiene el valor de la propiedad timeFormat.
     * 
     * @return
     *     possible object is
     *     {@link RequestHeader.TimeFormat }
     *     
     */
    public RequestHeader.TimeFormat getTimeFormat() {
        return timeFormat;
    }

    /**
     * Define el valor de la propiedad timeFormat.
     * 
     * @param value
     *     allowed object is
     *     {@link RequestHeader.TimeFormat }
     *     
     */
    public void setTimeFormat(RequestHeader.TimeFormat value) {
        this.timeFormat = value;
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
     *         &lt;element name="TimeType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="TimeZoneID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "timeType",
        "timeZoneID"
    })
    public static class TimeFormat {

        @XmlElement(name = "TimeType", required = true)
        protected String timeType;
        @XmlElement(name = "TimeZoneID")
        protected String timeZoneID;

        /**
         * Obtiene el valor de la propiedad timeType.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTimeType() {
            return timeType;
        }

        /**
         * Define el valor de la propiedad timeType.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTimeType(String value) {
            this.timeType = value;
        }

        /**
         * Obtiene el valor de la propiedad timeZoneID.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getTimeZoneID() {
            return timeZoneID;
        }

        /**
         * Define el valor de la propiedad timeZoneID.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setTimeZoneID(String value) {
            this.timeZoneID = value;
        }

    }

}
