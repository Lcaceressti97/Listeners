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
 *         &lt;element name="QueryVoucherResult" type="{http://www.huawei.com/bme/cbsinterface/uvcservices}QueryVoucherResult"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "resultHeader", "queryVoucherResult" })
@XmlRootElement(name = "QueryVoucherResultMsg")
public class QueryVoucherResultMsg {

	@XmlElement(name = "ResultHeader", namespace = "", required = true)
	protected ResultHeader resultHeader;
	@XmlElement(name = "QueryVoucherResult", namespace = "", required = true)
	protected QueryVoucherResult queryVoucherResult;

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
	 * Obtiene el valor de la propiedad queryVoucherResult.
	 * 
	 * @return possible object is {@link QueryVoucherResult }
	 * 
	 */
	public QueryVoucherResult getQueryVoucherResult() {
		return queryVoucherResult;
	}

	/**
	 * Define el valor de la propiedad queryVoucherResult.
	 * 
	 * @param value allowed object is {@link QueryVoucherResult }
	 * 
	 */
	public void setQueryVoucherResult(QueryVoucherResult value) {
		this.queryVoucherResult = value;
	}

}
