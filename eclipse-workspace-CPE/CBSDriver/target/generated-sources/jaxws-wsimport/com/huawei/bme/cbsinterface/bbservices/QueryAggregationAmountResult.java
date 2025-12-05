
package com.huawei.bme.cbsinterface.bbservices;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.huawei.bme.cbsinterface.bbcommon.SimpleProperty;


/**
 * <p>Clase Java para QueryAggregationAmountResult complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="QueryAggregationAmountResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="AggregationAmountList" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="BillChargeID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="BillCycleID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="CustKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="AcctKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="ObjType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="ObjKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="PrimaryIdentity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                   &lt;element name="Category" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="AggregationInfo">
 *                     &lt;complexType>
 *                       &lt;complexContent>
 *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                           &lt;choice>
 *                             &lt;element name="RecurringCharge">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                                       &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                                       &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="NRecurringCharge">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="SubCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="ChargeTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                                       &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="UsageCharge">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="SubCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                                       &lt;element name="ActualVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                                       &lt;element name="RatingDiscVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                                       &lt;element name="FreeVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                                       &lt;element name="RatingVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
 *                                       &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                                       &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="Adjustment">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="AdjustAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                                       &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="BillMediumCharge">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="SubCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *                                       &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                                       &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                                       &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="MinCommitmentCharge">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                                       &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                                       &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="Discount">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
 *                                       &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                                       &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="Tax">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="TaxCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                                       &lt;element name="TaxAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                                       &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
 *                                       &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                             &lt;element name="CustomizedCharge">
 *                               &lt;complexType>
 *                                 &lt;complexContent>
 *                                   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                                     &lt;sequence>
 *                                       &lt;element name="PropList" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded"/>
 *                                     &lt;/sequence>
 *                                   &lt;/restriction>
 *                                 &lt;/complexContent>
 *                               &lt;/complexType>
 *                             &lt;/element>
 *                           &lt;/choice>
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
@XmlType(name = "QueryAggregationAmountResult", propOrder = {
    "aggregationAmountList"
})
public class QueryAggregationAmountResult {

    @XmlElement(name = "AggregationAmountList")
    protected List<QueryAggregationAmountResult.AggregationAmountList> aggregationAmountList;

    /**
     * Gets the value of the aggregationAmountList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the aggregationAmountList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getAggregationAmountList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryAggregationAmountResult.AggregationAmountList }
     * 
     * 
     */
    public List<QueryAggregationAmountResult.AggregationAmountList> getAggregationAmountList() {
        if (aggregationAmountList == null) {
            aggregationAmountList = new ArrayList<QueryAggregationAmountResult.AggregationAmountList>();
        }
        return this.aggregationAmountList;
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
     *         &lt;element name="BillChargeID" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="BillCycleID" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="CustKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="AcctKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="ObjType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="ObjKey" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="PrimaryIdentity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *         &lt;element name="Category" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="AggregationInfo">
     *           &lt;complexType>
     *             &lt;complexContent>
     *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                 &lt;choice>
     *                   &lt;element name="RecurringCharge">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                             &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                             &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="NRecurringCharge">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="SubCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="ChargeTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                             &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="UsageCharge">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="SubCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                             &lt;element name="ActualVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                             &lt;element name="RatingDiscVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                             &lt;element name="FreeVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                             &lt;element name="RatingVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
     *                             &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                             &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="Adjustment">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="AdjustAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                             &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="BillMediumCharge">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="SubCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
     *                             &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                             &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                             &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="MinCommitmentCharge">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                             &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                             &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="Discount">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
     *                             &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                             &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="Tax">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="TaxCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *                             &lt;element name="TaxAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *                             &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
     *                             &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                   &lt;element name="CustomizedCharge">
     *                     &lt;complexType>
     *                       &lt;complexContent>
     *                         &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
     *                           &lt;sequence>
     *                             &lt;element name="PropList" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded"/>
     *                           &lt;/sequence>
     *                         &lt;/restriction>
     *                       &lt;/complexContent>
     *                     &lt;/complexType>
     *                   &lt;/element>
     *                 &lt;/choice>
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
        "billChargeID",
        "billCycleID",
        "custKey",
        "acctKey",
        "objType",
        "objKey",
        "primaryIdentity",
        "category",
        "aggregationInfo"
    })
    public static class AggregationAmountList {

        @XmlElement(name = "BillChargeID")
        protected long billChargeID;
        @XmlElement(name = "BillCycleID", required = true)
        protected String billCycleID;
        @XmlElement(name = "CustKey", required = true)
        protected String custKey;
        @XmlElement(name = "AcctKey", required = true)
        protected String acctKey;
        @XmlElement(name = "ObjType", required = true)
        protected String objType;
        @XmlElement(name = "ObjKey", required = true)
        protected String objKey;
        @XmlElement(name = "PrimaryIdentity")
        protected String primaryIdentity;
        @XmlElement(name = "Category", required = true)
        protected String category;
        @XmlElement(name = "AggregationInfo", required = true)
        protected QueryAggregationAmountResult.AggregationAmountList.AggregationInfo aggregationInfo;

        /**
         * Obtiene el valor de la propiedad billChargeID.
         * 
         */
        public long getBillChargeID() {
            return billChargeID;
        }

        /**
         * Define el valor de la propiedad billChargeID.
         * 
         */
        public void setBillChargeID(long value) {
            this.billChargeID = value;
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
         * Obtiene el valor de la propiedad custKey.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCustKey() {
            return custKey;
        }

        /**
         * Define el valor de la propiedad custKey.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCustKey(String value) {
            this.custKey = value;
        }

        /**
         * Obtiene el valor de la propiedad acctKey.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getAcctKey() {
            return acctKey;
        }

        /**
         * Define el valor de la propiedad acctKey.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setAcctKey(String value) {
            this.acctKey = value;
        }

        /**
         * Obtiene el valor de la propiedad objType.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getObjType() {
            return objType;
        }

        /**
         * Define el valor de la propiedad objType.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setObjType(String value) {
            this.objType = value;
        }

        /**
         * Obtiene el valor de la propiedad objKey.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getObjKey() {
            return objKey;
        }

        /**
         * Define el valor de la propiedad objKey.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setObjKey(String value) {
            this.objKey = value;
        }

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
         * Obtiene el valor de la propiedad category.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getCategory() {
            return category;
        }

        /**
         * Define el valor de la propiedad category.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setCategory(String value) {
            this.category = value;
        }

        /**
         * Obtiene el valor de la propiedad aggregationInfo.
         * 
         * @return
         *     possible object is
         *     {@link QueryAggregationAmountResult.AggregationAmountList.AggregationInfo }
         *     
         */
        public QueryAggregationAmountResult.AggregationAmountList.AggregationInfo getAggregationInfo() {
            return aggregationInfo;
        }

        /**
         * Define el valor de la propiedad aggregationInfo.
         * 
         * @param value
         *     allowed object is
         *     {@link QueryAggregationAmountResult.AggregationAmountList.AggregationInfo }
         *     
         */
        public void setAggregationInfo(QueryAggregationAmountResult.AggregationAmountList.AggregationInfo value) {
            this.aggregationInfo = value;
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
         *         &lt;element name="RecurringCharge">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *                   &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *                   &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="NRecurringCharge">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="SubCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="ChargeTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *                   &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="UsageCharge">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="SubCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *                   &lt;element name="ActualVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *                   &lt;element name="RatingDiscVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *                   &lt;element name="FreeVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *                   &lt;element name="RatingVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
         *                   &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *                   &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="Adjustment">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="AdjustAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *                   &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="BillMediumCharge">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="SubCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
         *                   &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *                   &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *                   &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="MinCommitmentCharge">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *                   &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *                   &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="Discount">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
         *                   &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *                   &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="Tax">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="TaxCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
         *                   &lt;element name="TaxAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
         *                   &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
         *                   &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
         *             &lt;/complexContent>
         *           &lt;/complexType>
         *         &lt;/element>
         *         &lt;element name="CustomizedCharge">
         *           &lt;complexType>
         *             &lt;complexContent>
         *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
         *                 &lt;sequence>
         *                   &lt;element name="PropList" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded"/>
         *                 &lt;/sequence>
         *               &lt;/restriction>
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
            "recurringCharge",
            "nRecurringCharge",
            "usageCharge",
            "adjustment",
            "billMediumCharge",
            "minCommitmentCharge",
            "discount",
            "tax",
            "customizedCharge"
        })
        public static class AggregationInfo {

            @XmlElement(name = "RecurringCharge")
            protected QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.RecurringCharge recurringCharge;
            @XmlElement(name = "NRecurringCharge")
            protected QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.NRecurringCharge nRecurringCharge;
            @XmlElement(name = "UsageCharge")
            protected QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.UsageCharge usageCharge;
            @XmlElement(name = "Adjustment")
            protected QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.Adjustment adjustment;
            @XmlElement(name = "BillMediumCharge")
            protected QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.BillMediumCharge billMediumCharge;
            @XmlElement(name = "MinCommitmentCharge")
            protected QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.MinCommitmentCharge minCommitmentCharge;
            @XmlElement(name = "Discount")
            protected QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.Discount discount;
            @XmlElement(name = "Tax")
            protected QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.Tax tax;
            @XmlElement(name = "CustomizedCharge")
            protected QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.CustomizedCharge customizedCharge;

            /**
             * Obtiene el valor de la propiedad recurringCharge.
             * 
             * @return
             *     possible object is
             *     {@link QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.RecurringCharge }
             *     
             */
            public QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.RecurringCharge getRecurringCharge() {
                return recurringCharge;
            }

            /**
             * Define el valor de la propiedad recurringCharge.
             * 
             * @param value
             *     allowed object is
             *     {@link QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.RecurringCharge }
             *     
             */
            public void setRecurringCharge(QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.RecurringCharge value) {
                this.recurringCharge = value;
            }

            /**
             * Obtiene el valor de la propiedad nRecurringCharge.
             * 
             * @return
             *     possible object is
             *     {@link QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.NRecurringCharge }
             *     
             */
            public QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.NRecurringCharge getNRecurringCharge() {
                return nRecurringCharge;
            }

            /**
             * Define el valor de la propiedad nRecurringCharge.
             * 
             * @param value
             *     allowed object is
             *     {@link QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.NRecurringCharge }
             *     
             */
            public void setNRecurringCharge(QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.NRecurringCharge value) {
                this.nRecurringCharge = value;
            }

            /**
             * Obtiene el valor de la propiedad usageCharge.
             * 
             * @return
             *     possible object is
             *     {@link QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.UsageCharge }
             *     
             */
            public QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.UsageCharge getUsageCharge() {
                return usageCharge;
            }

            /**
             * Define el valor de la propiedad usageCharge.
             * 
             * @param value
             *     allowed object is
             *     {@link QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.UsageCharge }
             *     
             */
            public void setUsageCharge(QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.UsageCharge value) {
                this.usageCharge = value;
            }

            /**
             * Obtiene el valor de la propiedad adjustment.
             * 
             * @return
             *     possible object is
             *     {@link QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.Adjustment }
             *     
             */
            public QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.Adjustment getAdjustment() {
                return adjustment;
            }

            /**
             * Define el valor de la propiedad adjustment.
             * 
             * @param value
             *     allowed object is
             *     {@link QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.Adjustment }
             *     
             */
            public void setAdjustment(QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.Adjustment value) {
                this.adjustment = value;
            }

            /**
             * Obtiene el valor de la propiedad billMediumCharge.
             * 
             * @return
             *     possible object is
             *     {@link QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.BillMediumCharge }
             *     
             */
            public QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.BillMediumCharge getBillMediumCharge() {
                return billMediumCharge;
            }

            /**
             * Define el valor de la propiedad billMediumCharge.
             * 
             * @param value
             *     allowed object is
             *     {@link QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.BillMediumCharge }
             *     
             */
            public void setBillMediumCharge(QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.BillMediumCharge value) {
                this.billMediumCharge = value;
            }

            /**
             * Obtiene el valor de la propiedad minCommitmentCharge.
             * 
             * @return
             *     possible object is
             *     {@link QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.MinCommitmentCharge }
             *     
             */
            public QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.MinCommitmentCharge getMinCommitmentCharge() {
                return minCommitmentCharge;
            }

            /**
             * Define el valor de la propiedad minCommitmentCharge.
             * 
             * @param value
             *     allowed object is
             *     {@link QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.MinCommitmentCharge }
             *     
             */
            public void setMinCommitmentCharge(QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.MinCommitmentCharge value) {
                this.minCommitmentCharge = value;
            }

            /**
             * Obtiene el valor de la propiedad discount.
             * 
             * @return
             *     possible object is
             *     {@link QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.Discount }
             *     
             */
            public QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.Discount getDiscount() {
                return discount;
            }

            /**
             * Define el valor de la propiedad discount.
             * 
             * @param value
             *     allowed object is
             *     {@link QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.Discount }
             *     
             */
            public void setDiscount(QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.Discount value) {
                this.discount = value;
            }

            /**
             * Obtiene el valor de la propiedad tax.
             * 
             * @return
             *     possible object is
             *     {@link QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.Tax }
             *     
             */
            public QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.Tax getTax() {
                return tax;
            }

            /**
             * Define el valor de la propiedad tax.
             * 
             * @param value
             *     allowed object is
             *     {@link QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.Tax }
             *     
             */
            public void setTax(QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.Tax value) {
                this.tax = value;
            }

            /**
             * Obtiene el valor de la propiedad customizedCharge.
             * 
             * @return
             *     possible object is
             *     {@link QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.CustomizedCharge }
             *     
             */
            public QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.CustomizedCharge getCustomizedCharge() {
                return customizedCharge;
            }

            /**
             * Define el valor de la propiedad customizedCharge.
             * 
             * @param value
             *     allowed object is
             *     {@link QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.CustomizedCharge }
             *     
             */
            public void setCustomizedCharge(QueryAggregationAmountResult.AggregationAmountList.AggregationInfo.CustomizedCharge value) {
                this.customizedCharge = value;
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
             *         &lt;element name="AdjustAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
             *         &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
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
                "adjustAmount",
                "currencyID",
                "additionalProperty"
            })
            public static class Adjustment {

                @XmlElement(name = "AdjustAmount")
                protected long adjustAmount;
                @XmlElement(name = "CurrencyID", required = true)
                protected BigInteger currencyID;
                @XmlElement(name = "AdditionalProperty")
                protected List<SimpleProperty> additionalProperty;

                /**
                 * Obtiene el valor de la propiedad adjustAmount.
                 * 
                 */
                public long getAdjustAmount() {
                    return adjustAmount;
                }

                /**
                 * Define el valor de la propiedad adjustAmount.
                 * 
                 */
                public void setAdjustAmount(long value) {
                    this.adjustAmount = value;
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
                 * {@link SimpleProperty }
                 * 
                 * 
                 */
                public List<SimpleProperty> getAdditionalProperty() {
                    if (additionalProperty == null) {
                        additionalProperty = new ArrayList<SimpleProperty>();
                    }
                    return this.additionalProperty;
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
             *         &lt;element name="SubCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
             *         &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
             *         &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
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
                "subCategory",
                "offeringID",
                "chargeAmount",
                "currencyID",
                "additionalProperty"
            })
            public static class BillMediumCharge {

                @XmlElement(name = "SubCategory")
                protected String subCategory;
                @XmlElement(name = "OfferingID")
                protected BigInteger offeringID;
                @XmlElement(name = "ChargeAmount")
                protected long chargeAmount;
                @XmlElement(name = "CurrencyID", required = true)
                protected BigInteger currencyID;
                @XmlElement(name = "AdditionalProperty")
                protected List<SimpleProperty> additionalProperty;

                /**
                 * Obtiene el valor de la propiedad subCategory.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSubCategory() {
                    return subCategory;
                }

                /**
                 * Define el valor de la propiedad subCategory.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSubCategory(String value) {
                    this.subCategory = value;
                }

                /**
                 * Obtiene el valor de la propiedad offeringID.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigInteger }
                 *     
                 */
                public BigInteger getOfferingID() {
                    return offeringID;
                }

                /**
                 * Define el valor de la propiedad offeringID.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigInteger }
                 *     
                 */
                public void setOfferingID(BigInteger value) {
                    this.offeringID = value;
                }

                /**
                 * Obtiene el valor de la propiedad chargeAmount.
                 * 
                 */
                public long getChargeAmount() {
                    return chargeAmount;
                }

                /**
                 * Define el valor de la propiedad chargeAmount.
                 * 
                 */
                public void setChargeAmount(long value) {
                    this.chargeAmount = value;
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
                 * {@link SimpleProperty }
                 * 
                 * 
                 */
                public List<SimpleProperty> getAdditionalProperty() {
                    if (additionalProperty == null) {
                        additionalProperty = new ArrayList<SimpleProperty>();
                    }
                    return this.additionalProperty;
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
             *         &lt;element name="PropList" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded"/>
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
                "propList"
            })
            public static class CustomizedCharge {

                @XmlElement(name = "PropList", required = true)
                protected List<SimpleProperty> propList;

                /**
                 * Gets the value of the propList property.
                 * 
                 * <p>
                 * This accessor method returns a reference to the live list,
                 * not a snapshot. Therefore any modification you make to the
                 * returned list will be present inside the JAXB object.
                 * This is why there is not a <CODE>set</CODE> method for the propList property.
                 * 
                 * <p>
                 * For example, to add a new item, do as follows:
                 * <pre>
                 *    getPropList().add(newItem);
                 * </pre>
                 * 
                 * 
                 * <p>
                 * Objects of the following type(s) are allowed in the list
                 * {@link SimpleProperty }
                 * 
                 * 
                 */
                public List<SimpleProperty> getPropList() {
                    if (propList == null) {
                        propList = new ArrayList<SimpleProperty>();
                    }
                    return this.propList;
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
             *         &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
             *         &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
             *         &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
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
                "offeringID",
                "chargeAmount",
                "currencyID",
                "additionalProperty"
            })
            public static class Discount {

                @XmlElement(name = "OfferingID")
                protected BigInteger offeringID;
                @XmlElement(name = "ChargeAmount")
                protected long chargeAmount;
                @XmlElement(name = "CurrencyID", required = true)
                protected BigInteger currencyID;
                @XmlElement(name = "AdditionalProperty")
                protected List<SimpleProperty> additionalProperty;

                /**
                 * Obtiene el valor de la propiedad offeringID.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigInteger }
                 *     
                 */
                public BigInteger getOfferingID() {
                    return offeringID;
                }

                /**
                 * Define el valor de la propiedad offeringID.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigInteger }
                 *     
                 */
                public void setOfferingID(BigInteger value) {
                    this.offeringID = value;
                }

                /**
                 * Obtiene el valor de la propiedad chargeAmount.
                 * 
                 */
                public long getChargeAmount() {
                    return chargeAmount;
                }

                /**
                 * Define el valor de la propiedad chargeAmount.
                 * 
                 */
                public void setChargeAmount(long value) {
                    this.chargeAmount = value;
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
                 * {@link SimpleProperty }
                 * 
                 * 
                 */
                public List<SimpleProperty> getAdditionalProperty() {
                    if (additionalProperty == null) {
                        additionalProperty = new ArrayList<SimpleProperty>();
                    }
                    return this.additionalProperty;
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
             *         &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
             *         &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
             *         &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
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
                "offeringID",
                "chargeAmount",
                "currencyID",
                "additionalProperty"
            })
            public static class MinCommitmentCharge {

                @XmlElement(name = "OfferingID")
                protected BigInteger offeringID;
                @XmlElement(name = "ChargeAmount")
                protected long chargeAmount;
                @XmlElement(name = "CurrencyID", required = true)
                protected BigInteger currencyID;
                @XmlElement(name = "AdditionalProperty")
                protected List<SimpleProperty> additionalProperty;

                /**
                 * Obtiene el valor de la propiedad offeringID.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigInteger }
                 *     
                 */
                public BigInteger getOfferingID() {
                    return offeringID;
                }

                /**
                 * Define el valor de la propiedad offeringID.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigInteger }
                 *     
                 */
                public void setOfferingID(BigInteger value) {
                    this.offeringID = value;
                }

                /**
                 * Obtiene el valor de la propiedad chargeAmount.
                 * 
                 */
                public long getChargeAmount() {
                    return chargeAmount;
                }

                /**
                 * Define el valor de la propiedad chargeAmount.
                 * 
                 */
                public void setChargeAmount(long value) {
                    this.chargeAmount = value;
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
                 * {@link SimpleProperty }
                 * 
                 * 
                 */
                public List<SimpleProperty> getAdditionalProperty() {
                    if (additionalProperty == null) {
                        additionalProperty = new ArrayList<SimpleProperty>();
                    }
                    return this.additionalProperty;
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
             *         &lt;element name="SubCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="ChargeTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
             *         &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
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
                "subCategory",
                "chargeCode",
                "chargeTime",
                "chargeAmount",
                "currencyID",
                "additionalProperty"
            })
            public static class NRecurringCharge {

                @XmlElement(name = "SubCategory")
                protected String subCategory;
                @XmlElement(name = "ChargeCode")
                protected String chargeCode;
                @XmlElement(name = "ChargeTime", required = true)
                protected String chargeTime;
                @XmlElement(name = "ChargeAmount")
                protected long chargeAmount;
                @XmlElement(name = "CurrencyID", required = true)
                protected BigInteger currencyID;
                @XmlElement(name = "AdditionalProperty")
                protected List<SimpleProperty> additionalProperty;

                /**
                 * Obtiene el valor de la propiedad subCategory.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSubCategory() {
                    return subCategory;
                }

                /**
                 * Define el valor de la propiedad subCategory.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSubCategory(String value) {
                    this.subCategory = value;
                }

                /**
                 * Obtiene el valor de la propiedad chargeCode.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getChargeCode() {
                    return chargeCode;
                }

                /**
                 * Define el valor de la propiedad chargeCode.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setChargeCode(String value) {
                    this.chargeCode = value;
                }

                /**
                 * Obtiene el valor de la propiedad chargeTime.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getChargeTime() {
                    return chargeTime;
                }

                /**
                 * Define el valor de la propiedad chargeTime.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setChargeTime(String value) {
                    this.chargeTime = value;
                }

                /**
                 * Obtiene el valor de la propiedad chargeAmount.
                 * 
                 */
                public long getChargeAmount() {
                    return chargeAmount;
                }

                /**
                 * Define el valor de la propiedad chargeAmount.
                 * 
                 */
                public void setChargeAmount(long value) {
                    this.chargeAmount = value;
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
                 * {@link SimpleProperty }
                 * 
                 * 
                 */
                public List<SimpleProperty> getAdditionalProperty() {
                    if (additionalProperty == null) {
                        additionalProperty = new ArrayList<SimpleProperty>();
                    }
                    return this.additionalProperty;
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
             *         &lt;element name="OfferingID" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
             *         &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
             *         &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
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
                "offeringID",
                "chargeAmount",
                "currencyID",
                "additionalProperty"
            })
            public static class RecurringCharge {

                @XmlElement(name = "OfferingID")
                protected BigInteger offeringID;
                @XmlElement(name = "ChargeAmount")
                protected long chargeAmount;
                @XmlElement(name = "CurrencyID", required = true)
                protected BigInteger currencyID;
                @XmlElement(name = "AdditionalProperty")
                protected List<SimpleProperty> additionalProperty;

                /**
                 * Obtiene el valor de la propiedad offeringID.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigInteger }
                 *     
                 */
                public BigInteger getOfferingID() {
                    return offeringID;
                }

                /**
                 * Define el valor de la propiedad offeringID.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigInteger }
                 *     
                 */
                public void setOfferingID(BigInteger value) {
                    this.offeringID = value;
                }

                /**
                 * Obtiene el valor de la propiedad chargeAmount.
                 * 
                 */
                public long getChargeAmount() {
                    return chargeAmount;
                }

                /**
                 * Define el valor de la propiedad chargeAmount.
                 * 
                 */
                public void setChargeAmount(long value) {
                    this.chargeAmount = value;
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
                 * {@link SimpleProperty }
                 * 
                 * 
                 */
                public List<SimpleProperty> getAdditionalProperty() {
                    if (additionalProperty == null) {
                        additionalProperty = new ArrayList<SimpleProperty>();
                    }
                    return this.additionalProperty;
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
             *         &lt;element name="TaxCode" type="{http://www.w3.org/2001/XMLSchema}string"/>
             *         &lt;element name="TaxAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
             *         &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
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
                "taxCode",
                "taxAmount",
                "currencyID",
                "additionalProperty"
            })
            public static class Tax {

                @XmlElement(name = "TaxCode", required = true)
                protected String taxCode;
                @XmlElement(name = "TaxAmount")
                protected long taxAmount;
                @XmlElement(name = "CurrencyID", required = true)
                protected BigInteger currencyID;
                @XmlElement(name = "AdditionalProperty")
                protected List<SimpleProperty> additionalProperty;

                /**
                 * Obtiene el valor de la propiedad taxCode.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getTaxCode() {
                    return taxCode;
                }

                /**
                 * Define el valor de la propiedad taxCode.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setTaxCode(String value) {
                    this.taxCode = value;
                }

                /**
                 * Obtiene el valor de la propiedad taxAmount.
                 * 
                 */
                public long getTaxAmount() {
                    return taxAmount;
                }

                /**
                 * Define el valor de la propiedad taxAmount.
                 * 
                 */
                public void setTaxAmount(long value) {
                    this.taxAmount = value;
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
                 * {@link SimpleProperty }
                 * 
                 * 
                 */
                public List<SimpleProperty> getAdditionalProperty() {
                    if (additionalProperty == null) {
                        additionalProperty = new ArrayList<SimpleProperty>();
                    }
                    return this.additionalProperty;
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
             *         &lt;element name="SubCategory" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="ChargeCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
             *         &lt;element name="ChargeAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
             *         &lt;element name="CurrencyID" type="{http://www.w3.org/2001/XMLSchema}integer"/>
             *         &lt;element name="ActualVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
             *         &lt;element name="RatingDiscVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
             *         &lt;element name="FreeVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
             *         &lt;element name="RatingVolume" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/>
             *         &lt;element name="MeasureUnit" type="{http://www.w3.org/2001/XMLSchema}integer" minOccurs="0"/>
             *         &lt;element name="AdditionalProperty" type="{http://www.huawei.com/bme/cbsinterface/bbcommon}SimpleProperty" maxOccurs="unbounded" minOccurs="0"/>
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
                "subCategory",
                "chargeCode",
                "chargeAmount",
                "currencyID",
                "actualVolume",
                "ratingDiscVolume",
                "freeVolume",
                "ratingVolume",
                "measureUnit",
                "additionalProperty"
            })
            public static class UsageCharge {

                @XmlElement(name = "SubCategory")
                protected String subCategory;
                @XmlElement(name = "ChargeCode")
                protected String chargeCode;
                @XmlElement(name = "ChargeAmount")
                protected long chargeAmount;
                @XmlElement(name = "CurrencyID", required = true)
                protected BigInteger currencyID;
                @XmlElement(name = "ActualVolume")
                protected Long actualVolume;
                @XmlElement(name = "RatingDiscVolume")
                protected Long ratingDiscVolume;
                @XmlElement(name = "FreeVolume")
                protected Long freeVolume;
                @XmlElement(name = "RatingVolume")
                protected Long ratingVolume;
                @XmlElement(name = "MeasureUnit")
                protected BigInteger measureUnit;
                @XmlElement(name = "AdditionalProperty")
                protected List<SimpleProperty> additionalProperty;

                /**
                 * Obtiene el valor de la propiedad subCategory.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getSubCategory() {
                    return subCategory;
                }

                /**
                 * Define el valor de la propiedad subCategory.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setSubCategory(String value) {
                    this.subCategory = value;
                }

                /**
                 * Obtiene el valor de la propiedad chargeCode.
                 * 
                 * @return
                 *     possible object is
                 *     {@link String }
                 *     
                 */
                public String getChargeCode() {
                    return chargeCode;
                }

                /**
                 * Define el valor de la propiedad chargeCode.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link String }
                 *     
                 */
                public void setChargeCode(String value) {
                    this.chargeCode = value;
                }

                /**
                 * Obtiene el valor de la propiedad chargeAmount.
                 * 
                 */
                public long getChargeAmount() {
                    return chargeAmount;
                }

                /**
                 * Define el valor de la propiedad chargeAmount.
                 * 
                 */
                public void setChargeAmount(long value) {
                    this.chargeAmount = value;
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

                /**
                 * Obtiene el valor de la propiedad actualVolume.
                 * 
                 * @return
                 *     possible object is
                 *     {@link Long }
                 *     
                 */
                public Long getActualVolume() {
                    return actualVolume;
                }

                /**
                 * Define el valor de la propiedad actualVolume.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link Long }
                 *     
                 */
                public void setActualVolume(Long value) {
                    this.actualVolume = value;
                }

                /**
                 * Obtiene el valor de la propiedad ratingDiscVolume.
                 * 
                 * @return
                 *     possible object is
                 *     {@link Long }
                 *     
                 */
                public Long getRatingDiscVolume() {
                    return ratingDiscVolume;
                }

                /**
                 * Define el valor de la propiedad ratingDiscVolume.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link Long }
                 *     
                 */
                public void setRatingDiscVolume(Long value) {
                    this.ratingDiscVolume = value;
                }

                /**
                 * Obtiene el valor de la propiedad freeVolume.
                 * 
                 * @return
                 *     possible object is
                 *     {@link Long }
                 *     
                 */
                public Long getFreeVolume() {
                    return freeVolume;
                }

                /**
                 * Define el valor de la propiedad freeVolume.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link Long }
                 *     
                 */
                public void setFreeVolume(Long value) {
                    this.freeVolume = value;
                }

                /**
                 * Obtiene el valor de la propiedad ratingVolume.
                 * 
                 * @return
                 *     possible object is
                 *     {@link Long }
                 *     
                 */
                public Long getRatingVolume() {
                    return ratingVolume;
                }

                /**
                 * Define el valor de la propiedad ratingVolume.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link Long }
                 *     
                 */
                public void setRatingVolume(Long value) {
                    this.ratingVolume = value;
                }

                /**
                 * Obtiene el valor de la propiedad measureUnit.
                 * 
                 * @return
                 *     possible object is
                 *     {@link BigInteger }
                 *     
                 */
                public BigInteger getMeasureUnit() {
                    return measureUnit;
                }

                /**
                 * Define el valor de la propiedad measureUnit.
                 * 
                 * @param value
                 *     allowed object is
                 *     {@link BigInteger }
                 *     
                 */
                public void setMeasureUnit(BigInteger value) {
                    this.measureUnit = value;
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
                 * {@link SimpleProperty }
                 * 
                 * 
                 */
                public List<SimpleProperty> getAdditionalProperty() {
                    if (additionalProperty == null) {
                        additionalProperty = new ArrayList<SimpleProperty>();
                    }
                    return this.additionalProperty;
                }

            }

        }

    }

}
