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
 *         &lt;element name="ModifyVoucherLockResult" type="{http://www.huawei.com/bme/cbsinterface/uvcservices}ModifyVoucherLockResult"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "resultHeader", "modifyVoucherLockResult" })
@XmlRootElement(name = "ModifyVoucherLockResultMsg")
public class ModifyVoucherLockResultMsg {

	@XmlElement(name = "ResultHeader", namespace = "", required = true)
	protected ResultHeader resultHeader;
	@XmlElement(name = "ModifyVoucherLockResult", namespace = "", required = true)
	protected ModifyVoucherLockResult modifyVoucherLockResult;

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
	 * Obtiene el valor de la propiedad modifyVoucherLockResult.
	 * 
	 * @return possible object is {@link ModifyVoucherLockResult }
	 * 
	 */
	public ModifyVoucherLockResult getModifyVoucherLockResult() {
		return modifyVoucherLockResult;
	}

	/**
	 * Define el valor de la propiedad modifyVoucherLockResult.
	 * 
	 * @param value allowed object is {@link ModifyVoucherLockResult }
	 * 
	 */
	public void setModifyVoucherLockResult(ModifyVoucherLockResult value) {
		this.modifyVoucherLockResult = value;
	}

}
