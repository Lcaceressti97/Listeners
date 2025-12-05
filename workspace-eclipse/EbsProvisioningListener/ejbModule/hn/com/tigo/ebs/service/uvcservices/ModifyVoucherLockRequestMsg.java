package hn.com.tigo.ebs.service.uvcservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

import hn.com.tigo.ebs.service.uvcheader.RequestHeader;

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
 *         &lt;element name="RequestHeader" type="{http://www.huawei.com/bme/cbsinterface/uvcheader}RequestHeader"/>
 *         &lt;element name="ModifyVoucherLockRequest" type="{http://www.huawei.com/bme/cbsinterface/uvcservices}ModifyVoucherLockRequest"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "requestHeader", "modifyVoucherLockRequest" })
@XmlRootElement(name = "ModifyVoucherLockRequestMsg")
public class ModifyVoucherLockRequestMsg {

	@XmlElement(name = "RequestHeader", namespace = "", required = true)
	protected RequestHeader requestHeader;
	@XmlElement(name = "ModifyVoucherLockRequest", namespace = "", required = true)
	protected ModifyVoucherLockRequest modifyVoucherLockRequest;

	/**
	 * Obtiene el valor de la propiedad requestHeader.
	 * 
	 * @return possible object is {@link RequestHeader }
	 * 
	 */
	public RequestHeader getRequestHeader() {
		return requestHeader;
	}

	/**
	 * Define el valor de la propiedad requestHeader.
	 * 
	 * @param value allowed object is {@link RequestHeader }
	 * 
	 */
	public void setRequestHeader(RequestHeader value) {
		this.requestHeader = value;
	}

	/**
	 * Obtiene el valor de la propiedad modifyVoucherLockRequest.
	 * 
	 * @return possible object is {@link ModifyVoucherLockRequest }
	 * 
	 */
	public ModifyVoucherLockRequest getModifyVoucherLockRequest() {
		return modifyVoucherLockRequest;
	}

	/**
	 * Define el valor de la propiedad modifyVoucherLockRequest.
	 * 
	 * @param value allowed object is {@link ModifyVoucherLockRequest }
	 * 
	 */
	public void setModifyVoucherLockRequest(ModifyVoucherLockRequest value) {
		this.modifyVoucherLockRequest = value;
	}

}
