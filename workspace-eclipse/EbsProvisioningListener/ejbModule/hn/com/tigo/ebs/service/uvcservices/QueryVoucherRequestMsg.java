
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
 *         &lt;element name="QueryVoucherRequest" type="{http://www.huawei.com/bme/cbsinterface/uvcservices}QueryVoucherRequest"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "requestHeader", "queryVoucherRequest" })
@XmlRootElement(name = "QueryVoucherRequestMsg")
public class QueryVoucherRequestMsg {

	@XmlElement(name = "RequestHeader", namespace = "", required = true)
	protected RequestHeader requestHeader;
	@XmlElement(name = "QueryVoucherRequest", namespace = "", required = true)
	protected QueryVoucherRequest queryVoucherRequest;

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
	 * Obtiene el valor de la propiedad queryVoucherRequest.
	 * 
	 * @return possible object is {@link QueryVoucherRequest }
	 * 
	 */
	public QueryVoucherRequest getQueryVoucherRequest() {
		return queryVoucherRequest;
	}

	/**
	 * Define el valor de la propiedad queryVoucherRequest.
	 * 
	 * @param value allowed object is {@link QueryVoucherRequest }
	 * 
	 */
	public void setQueryVoucherRequest(QueryVoucherRequest value) {
		this.queryVoucherRequest = value;
	}

}
