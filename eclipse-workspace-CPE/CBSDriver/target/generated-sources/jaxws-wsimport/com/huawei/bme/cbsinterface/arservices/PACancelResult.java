
package com.huawei.bme.cbsinterface.arservices;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para PACancelResult complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="PACancelResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="PAResultList" type="{http://www.huawei.com/bme/cbsinterface/arservices}PAResult" maxOccurs="unbounded"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PACancelResult", propOrder = {
    "paResultList"
})
public class PACancelResult {

    @XmlElement(name = "PAResultList", required = true)
    protected List<PAResult> paResultList;

    /**
     * Gets the value of the paResultList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the paResultList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getPAResultList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link PAResult }
     * 
     * 
     */
    public List<PAResult> getPAResultList() {
        if (paResultList == null) {
            paResultList = new ArrayList<PAResult>();
        }
        return this.paResultList;
    }

}
