package hn.com.tigo.ebs.service.uvcservices;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlType;

import hn.com.tigo.ebs.service.uvccommon.FailListType;
import hn.com.tigo.ebs.service.uvccommon.SuccessListType;

/**
 * <p>
 * Clase Java para ModifyVoucherActbyRangeResult complex type.
 * 
 * <p>
 * El siguiente fragmento de esquema especifica el contenido que se espera que
 * haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ModifyVoucherActbyRangeResult">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Total" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/>
 *         &lt;element name="SuccessList" type="{http://www.huawei.com/bme/cbsinterface/uvccommon}SuccessListType" minOccurs="0"/>
 *         &lt;element name="FailList" type="{http://www.huawei.com/bme/cbsinterface/uvccommon}FailListType" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ModifyVoucherActbyRangeResult", propOrder = { "total", "successList", "failList" })
public class ModifyVoucherActbyRangeResult {

	@XmlElementRef(name = "Total", namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", type = JAXBElement.class, required = false)
	protected JAXBElement<Integer> total;
	@XmlElementRef(name = "SuccessList", namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", type = JAXBElement.class, required = false)
	protected JAXBElement<SuccessListType> successList;
	@XmlElementRef(name = "FailList", namespace = "http://www.huawei.com/bme/cbsinterface/uvcservices", type = JAXBElement.class, required = false)
	protected JAXBElement<FailListType> failList;

	/**
	 * Obtiene el valor de la propiedad total.
	 * 
	 * @return possible object is {@link JAXBElement }{@code <}{@link Integer
	 *         }{@code >}
	 * 
	 */
	public JAXBElement<Integer> getTotal() {
		return total;
	}

	/**
	 * Define el valor de la propiedad total.
	 * 
	 * @param value allowed object is {@link JAXBElement }{@code <}{@link Integer
	 *              }{@code >}
	 * 
	 */
	public void setTotal(JAXBElement<Integer> value) {
		this.total = value;
	}

	/**
	 * Obtiene el valor de la propiedad successList.
	 * 
	 * @return possible object is {@link JAXBElement
	 *         }{@code <}{@link SuccessListType }{@code >}
	 * 
	 */
	public JAXBElement<SuccessListType> getSuccessList() {
		return successList;
	}

	/**
	 * Define el valor de la propiedad successList.
	 * 
	 * @param value allowed object is {@link JAXBElement
	 *              }{@code <}{@link SuccessListType }{@code >}
	 * 
	 */
	public void setSuccessList(JAXBElement<SuccessListType> value) {
		this.successList = value;
	}

	/**
	 * Obtiene el valor de la propiedad failList.
	 * 
	 * @return possible object is {@link JAXBElement }{@code <}{@link FailListType
	 *         }{@code >}
	 * 
	 */
	public JAXBElement<FailListType> getFailList() {
		return failList;
	}

	/**
	 * Define el valor de la propiedad failList.
	 * 
	 * @param value allowed object is {@link JAXBElement
	 *              }{@code <}{@link FailListType }{@code >}
	 * 
	 */
	public void setFailList(JAXBElement<FailListType> value) {
		this.failList = value;
	}

}
