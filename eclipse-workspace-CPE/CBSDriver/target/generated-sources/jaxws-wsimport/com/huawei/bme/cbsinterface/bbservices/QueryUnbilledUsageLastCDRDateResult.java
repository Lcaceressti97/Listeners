
package com.huawei.bme.cbsinterface.bbservices;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para QueryUnbilledUsageLastCDRDateResult complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="QueryUnbilledUsageLastCDRDateResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="UnbilledUsageLastCDRDateInfo" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="UsageCategory" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="StartTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="EndTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
@XmlType(name = "QueryUnbilledUsageLastCDRDateResult", propOrder = {
    "unbilledUsageLastCDRDateInfo"
})
public class QueryUnbilledUsageLastCDRDateResult {

    @XmlElement(name = "UnbilledUsageLastCDRDateInfo")
    protected List<QueryUnbilledUsageLastCDRDateResult.UnbilledUsageLastCDRDateInfo> unbilledUsageLastCDRDateInfo;

    /**
     * Gets the value of the unbilledUsageLastCDRDateInfo property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the unbilledUsageLastCDRDateInfo property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getUnbilledUsageLastCDRDateInfo().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link QueryUnbilledUsageLastCDRDateResult.UnbilledUsageLastCDRDateInfo }
     * 
     * 
     */
    public List<QueryUnbilledUsageLastCDRDateResult.UnbilledUsageLastCDRDateInfo> getUnbilledUsageLastCDRDateInfo() {
        if (unbilledUsageLastCDRDateInfo == null) {
            unbilledUsageLastCDRDateInfo = new ArrayList<QueryUnbilledUsageLastCDRDateResult.UnbilledUsageLastCDRDateInfo>();
        }
        return this.unbilledUsageLastCDRDateInfo;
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
     *         &lt;element name="UsageCategory" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="StartTime" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="EndTime" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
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
        "usageCategory",
        "startTime",
        "endTime"
    })
    public static class UnbilledUsageLastCDRDateInfo {

        @XmlElement(name = "UsageCategory", required = true)
        protected String usageCategory;
        @XmlElement(name = "StartTime", required = true)
        protected String startTime;
        @XmlElement(name = "EndTime")
        protected String endTime;

        /**
         * Obtiene el valor de la propiedad usageCategory.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getUsageCategory() {
            return usageCategory;
        }

        /**
         * Define el valor de la propiedad usageCategory.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setUsageCategory(String value) {
            this.usageCategory = value;
        }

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
