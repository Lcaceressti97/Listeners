
package com.huawei.crm.bss.basetype;

import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ResponseHeader complex type.
 *
 * <p>The following schema fragment specifies the expected content contained within this class.
 *
 * <pre>
 * &lt;complexType name="ResponseHeader">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="RequestHeader" type="{http://crm.huawei.com/bss/basetype/}RequestHeader"/>
 *         &lt;element name="RetCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="RetMsg" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="ExtParamList" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="ParameterInfo" type="{http://crm.huawei.com/bss/basetype/}Param" maxOccurs="unbounded"/>
 *                 &lt;/sequence>
 *               &lt;/restriction>
 *             &lt;/complexContent>
 *           &lt;/complexType>
 *         &lt;/element>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 *
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ResponseHeader", propOrder = {

    })
public class ResponseHeader {

    @XmlElement(name = "RequestHeader", required = true)
    protected RequestHeader requestHeader;
    @XmlElement(name = "RetCode", required = true)
    protected String retCode;
    @XmlElement(name = "RetMsg")
    protected String retMsg;
    @XmlElement(name = "ExtParamList")
    protected ResponseHeader.ExtParamList extParamList;

    /**
     * Gets the value of the requestHeader property.
     *
     * @return
     *     possible object is
     *     {@link RequestHeader }
     *
     */
    public RequestHeader getRequestHeader() {
        return requestHeader;
    }

    /**
     * Sets the value of the requestHeader property.
     *
     * @param value
     *     allowed object is
     *     {@link RequestHeader }
     *
     */
    public void setRequestHeader(RequestHeader value) {
        this.requestHeader = value;
    }

    /**
     * Gets the value of the retCode property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getRetCode() {
        return retCode;
    }

    /**
     * Sets the value of the retCode property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setRetCode(String value) {
        this.retCode = value;
    }

    /**
     * Gets the value of the retMsg property.
     *
     * @return
     *     possible object is
     *     {@link String }
     *
     */
    public String getRetMsg() {
        return retMsg;
    }

    /**
     * Sets the value of the retMsg property.
     *
     * @param value
     *     allowed object is
     *     {@link String }
     *
     */
    public void setRetMsg(String value) {
        this.retMsg = value;
    }

    /**
     * Gets the value of the extParamList property.
     *
     * @return
     *     possible object is
     *     {@link ResponseHeader.ExtParamList }
     *
     */
    public ResponseHeader.ExtParamList getExtParamList() {
        return extParamList;
    }

    /**
     * Sets the value of the extParamList property.
     *
     * @param value
     *     allowed object is
     *     {@link ResponseHeader.ExtParamList }
     *
     */
    public void setExtParamList(ResponseHeader.ExtParamList value) {
        this.extParamList = value;
    }


    /**
     * <p>Java class for anonymous complex type.
     *
     * <p>The following schema fragment specifies the expected content contained within this class.
     *
     * <pre>
     * &lt;complexType>
     *   &lt;complexContent>
     *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *       &lt;sequence>
     *         &lt;element name="ParameterInfo" type="{http://crm.huawei.com/bss/basetype/}Param" maxOccurs="unbounded"/>
     *       &lt;/sequence>
     *     &lt;/restriction>
     *   &lt;/complexContent>
     * &lt;/complexType>
     * </pre>
     *
     *
     */
    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = { "parameterInfo" })
    public static class ExtParamList {

        @XmlElement(name = "ParameterInfo", required = true)
        protected List<Param> parameterInfo;

        /**
         * Gets the value of the parameterInfo property.
         *
         * <p>
         * This accessor method returns a reference to the live list,
         * not a snapshot. Therefore any modification you make to the
         * returned list will be present inside the JAXB object.
         * This is why there is not a <CODE>set</CODE> method for the parameterInfo property.
         *
         * <p>
         * For example, to add a new item, do as follows:
         * <pre>
         *    getParameterInfo().add(newItem);
         * </pre>
         *
         *
         * <p>
         * Objects of the following type(s) are allowed in the list
         * {@link Param }
         *
         *
         */
        public List<Param> getParameterInfo() {
            if (parameterInfo == null) {
                parameterInfo = new ArrayList<Param>();
            }
            return this.parameterInfo;
        }

    }

}
