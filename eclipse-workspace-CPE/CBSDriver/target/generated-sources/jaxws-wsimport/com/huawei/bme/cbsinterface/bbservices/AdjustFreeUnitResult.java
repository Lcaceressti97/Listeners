
package com.huawei.bme.cbsinterface.bbservices;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para AdjustFreeUnitResult complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="AdjustFreeUnitResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="FreeUnitItemDetail" maxOccurs="unbounded" minOccurs="0">
 *           &lt;complexType>
 *             &lt;complexContent>
 *               &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *                 &lt;sequence>
 *                   &lt;element name="FreeUnitInstanceID" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="FreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *                   &lt;element name="OldAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *                   &lt;element name="NewAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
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
@XmlType(name = "AdjustFreeUnitResult", propOrder = {
    "freeUnitItemDetail"
})
public class AdjustFreeUnitResult {

    @XmlElement(name = "FreeUnitItemDetail")
    protected List<AdjustFreeUnitResult.FreeUnitItemDetail> freeUnitItemDetail;

    /**
     * Gets the value of the freeUnitItemDetail property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the freeUnitItemDetail property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getFreeUnitItemDetail().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AdjustFreeUnitResult.FreeUnitItemDetail }
     * 
     * 
     */
    public List<AdjustFreeUnitResult.FreeUnitItemDetail> getFreeUnitItemDetail() {
        if (freeUnitItemDetail == null) {
            freeUnitItemDetail = new ArrayList<AdjustFreeUnitResult.FreeUnitItemDetail>();
        }
        return this.freeUnitItemDetail;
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
     *         &lt;element name="FreeUnitInstanceID" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="FreeUnitType" type="{http://www.w3.org/2001/XMLSchema}string"/>
     *         &lt;element name="OldAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
     *         &lt;element name="NewAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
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
        "freeUnitInstanceID",
        "freeUnitType",
        "oldAmount",
        "newAmount"
    })
    public static class FreeUnitItemDetail {

        @XmlElement(name = "FreeUnitInstanceID")
        protected long freeUnitInstanceID;
        @XmlElement(name = "FreeUnitType", required = true)
        protected String freeUnitType;
        @XmlElement(name = "OldAmount")
        protected long oldAmount;
        @XmlElement(name = "NewAmount")
        protected long newAmount;

        /**
         * Obtiene el valor de la propiedad freeUnitInstanceID.
         * 
         */
        public long getFreeUnitInstanceID() {
            return freeUnitInstanceID;
        }

        /**
         * Define el valor de la propiedad freeUnitInstanceID.
         * 
         */
        public void setFreeUnitInstanceID(long value) {
            this.freeUnitInstanceID = value;
        }

        /**
         * Obtiene el valor de la propiedad freeUnitType.
         * 
         * @return
         *     possible object is
         *     {@link String }
         *     
         */
        public String getFreeUnitType() {
            return freeUnitType;
        }

        /**
         * Define el valor de la propiedad freeUnitType.
         * 
         * @param value
         *     allowed object is
         *     {@link String }
         *     
         */
        public void setFreeUnitType(String value) {
            this.freeUnitType = value;
        }

        /**
         * Obtiene el valor de la propiedad oldAmount.
         * 
         */
        public long getOldAmount() {
            return oldAmount;
        }

        /**
         * Define el valor de la propiedad oldAmount.
         * 
         */
        public void setOldAmount(long value) {
            this.oldAmount = value;
        }

        /**
         * Obtiene el valor de la propiedad newAmount.
         * 
         */
        public long getNewAmount() {
            return newAmount;
        }

        /**
         * Define el valor de la propiedad newAmount.
         * 
         */
        public void setNewAmount(long value) {
            this.newAmount = value;
        }

    }

}
