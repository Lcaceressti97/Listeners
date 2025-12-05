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
 *         &lt;element name="ModifyVoucherActbyRangeRequest" type="{http://www.huawei.com/bme/cbsinterface/uvcservices}ModifyVoucherActbyRangeRequest"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "requestHeader", "modifyVoucherActbyRangeRequest" })
@XmlRootElement(name = "ModifyVoucherActbyRangeRequestMsg")
public class ModifyVoucherActbyRangeRequestMsg {

	@XmlElement(name = "RequestHeader", namespace = "", required = true)
	protected RequestHeader requestHeader;
	@XmlElement(name = "ModifyVoucherActbyRangeRequest", namespace = "", required = true)
	protected ModifyVoucherActbyRangeRequest modifyVoucherActbyRangeRequest;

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
	 * Obtiene el valor de la propiedad modifyVoucherActbyRangeRequest.
	 * 
	 * @return possible object is {@link ModifyVoucherActbyRangeRequest }
	 * 
	 */
	public ModifyVoucherActbyRangeRequest getModifyVoucherActbyRangeRequest() {
		return modifyVoucherActbyRangeRequest;
	}

	/**
	 * Define el valor de la propiedad modifyVoucherActbyRangeRequest.
	 * 
	 * @param value allowed object is {@link ModifyVoucherActbyRangeRequest }
	 * 
	 */
	public void setModifyVoucherActbyRangeRequest(ModifyVoucherActbyRangeRequest value) {
		this.modifyVoucherActbyRangeRequest = value;
	}

}
