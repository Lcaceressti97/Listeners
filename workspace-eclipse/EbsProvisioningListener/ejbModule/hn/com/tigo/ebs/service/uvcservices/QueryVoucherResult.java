package hn.com.tigo.ebs.service.uvcservices;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

import hn.com.tigo.ebs.service.uvccommon.RechargeResouceType;
import hn.com.tigo.ebs.service.uvccommon.SimpleVoucherOperationType;
import hn.com.tigo.ebs.service.uvccommon.VoucherInfoType;


/**
 * <p>Clase Java para QueryVoucherResult complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="QueryVoucherResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="VoucherInfo" type="{http://www.huawei.com/bme/cbsinterface/uvccommon}VoucherInfoType" minOccurs="0"/>
 *         &lt;element name="RechargeResource" type="{http://www.huawei.com/bme/cbsinterface/uvccommon}RechargeResouceType" maxOccurs="unbounded" minOccurs="0"/>
 *         &lt;element name="SimpleVoucherOperation" type="{http://www.huawei.com/bme/cbsinterface/uvccommon}SimpleVoucherOperationType" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "QueryVoucherResult", propOrder = {
    "voucherInfo",
    "rechargeResource",
    "simpleVoucherOperation"
})
public class QueryVoucherResult {

    @XmlElement(name = "VoucherInfo")
    protected VoucherInfoType voucherInfo;
    @XmlElement(name = "RechargeResource")
    protected List<RechargeResouceType> rechargeResource;
    @XmlElement(name = "SimpleVoucherOperation")
    protected List<SimpleVoucherOperationType> simpleVoucherOperation;

    /**
     * Obtiene el valor de la propiedad voucherInfo.
     * 
     * @return
     *     possible object is
     *     {@link VoucherInfoType }
     *     
     */
    public VoucherInfoType getVoucherInfo() {
        return voucherInfo;
    }

    /**
     * Define el valor de la propiedad voucherInfo.
     * 
     * @param value
     *     allowed object is
     *     {@link VoucherInfoType }
     *     
     */
    public void setVoucherInfo(VoucherInfoType value) {
        this.voucherInfo = value;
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

    /**
     * Gets the value of the simpleVoucherOperation property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the simpleVoucherOperation property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getSimpleVoucherOperation().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SimpleVoucherOperationType }
     * 
     * 
     */
    public List<SimpleVoucherOperationType> getSimpleVoucherOperation() {
        if (simpleVoucherOperation == null) {
            simpleVoucherOperation = new ArrayList<SimpleVoucherOperationType>();
        }
        return this.simpleVoucherOperation;
    }

}
