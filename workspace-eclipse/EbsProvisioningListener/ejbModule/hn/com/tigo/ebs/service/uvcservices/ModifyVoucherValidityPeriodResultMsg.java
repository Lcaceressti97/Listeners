package hn.com.tigo.ebs.service.uvcservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

import hn.com.tigo.ebs.service.uvcheader.ResultHeader;

/**
 * <p>
 * Clase Java para anonymous complex type.
 * 
 * <p>
 * El siguiente fragmento de esquema especifica el contenido que se espera que
 * haya en esta clase.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="ResultHeader" type="{http://www.huawei.com/bme/cbsinterface/uvcheader}ResultHeader"/>
 *         &lt;element name="ModifyVoucherValidityPeriodResult" type="{http://www.huawei.com/bme/cbsinterface/uvcservices}ModifyVoucherValidityPeriodResult"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "resultHeader", "modifyVoucherValidityPeriodResult" })
@XmlRootElement(name = "ModifyVoucherValidityPeriodResultMsg")
public class ModifyVoucherValidityPeriodResultMsg {

	@XmlElement(name = "ResultHeader", namespace = "", required = true)
	protected ResultHeader resultHeader;
	@XmlElement(name = "ModifyVoucherValidityPeriodResult", namespace = "", required = true)
	protected ModifyVoucherValidityPeriodResult modifyVoucherValidityPeriodResult;

	/**
	 * Obtiene el valor de la propiedad resultHeader.
	 * 
	 * @return possible object is {@link ResultHeader }
	 * 
	 */
	public ResultHeader getResultHeader() {
		return resultHeader;
	}

	/**
	 * Define el valor de la propiedad resultHeader.
	 * 
	 * @param value allowed object is {@link ResultHeader }
	 * 
	 */
	public void setResultHeader(ResultHeader value) {
		this.resultHeader = value;
	}

	/**
	 * Obtiene el valor de la propiedad modifyVoucherValidityPeriodResult.
	 * 
	 * @return possible object is {@link ModifyVoucherValidityPeriodResult }
	 * 
	 */
	public ModifyVoucherValidityPeriodResult getModifyVoucherValidityPeriodResult() {
		return modifyVoucherValidityPeriodResult;
	}

	/**
	 * Define el valor de la propiedad modifyVoucherValidityPeriodResult.
	 * 
	 * @param value allowed object is {@link ModifyVoucherValidityPeriodResult }
	 * 
	 */
	public void setModifyVoucherValidityPeriodResult(ModifyVoucherValidityPeriodResult value) {
		this.modifyVoucherValidityPeriodResult = value;
	}

}
