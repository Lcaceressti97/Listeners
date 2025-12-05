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
 *         &lt;element name="ModifyVoucherLockbyRangeResult" type="{http://www.huawei.com/bme/cbsinterface/uvcservices}ModifyVoucherLockbyRangeResult"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "resultHeader", "modifyVoucherLockbyRangeResult" })
@XmlRootElement(name = "ModifyVoucherLockbyRangeResultMsg")
public class ModifyVoucherLockbyRangeResultMsg {

	@XmlElement(name = "ResultHeader", namespace = "", required = true)
	protected ResultHeader resultHeader;
	@XmlElement(name = "ModifyVoucherLockbyRangeResult", namespace = "", required = true)
	protected ModifyVoucherLockbyRangeResult modifyVoucherLockbyRangeResult;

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
	 * Obtiene el valor de la propiedad modifyVoucherLockbyRangeResult.
	 * 
	 * @return possible object is {@link ModifyVoucherLockbyRangeResult }
	 * 
	 */
	public ModifyVoucherLockbyRangeResult getModifyVoucherLockbyRangeResult() {
		return modifyVoucherLockbyRangeResult;
	}

	/**
	 * Define el valor de la propiedad modifyVoucherLockbyRangeResult.
	 * 
	 * @param value allowed object is {@link ModifyVoucherLockbyRangeResult }
	 * 
	 */
	public void setModifyVoucherLockbyRangeResult(ModifyVoucherLockbyRangeResult value) {
		this.modifyVoucherLockbyRangeResult = value;
	}

}
