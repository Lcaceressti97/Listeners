
package com.huawei.bme.cbsinterface.bbservices;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import com.huawei.bme.cbsinterface.cbscommon.ResultHeader;


/**
 * <p>Clase Java para anonymous complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="ResultHeader" type="{http://www.huawei.com/bme/cbsinterface/cbscommon}ResultHeader"/>
 *         &lt;element name="QueryUnbilledAmountResult" type="{http://www.huawei.com/bme/cbsinterface/bbservices}QueryUnbilledAmountResult"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "resultHeader",
    "queryUnbilledAmountResult"
})
@XmlRootElement(name = "QueryUnbilledAmountResultMsg")
public class QueryUnbilledAmountResultMsg {

    @XmlElement(name = "ResultHeader", namespace = "", required = true)
    protected ResultHeader resultHeader;
    @XmlElement(name = "QueryUnbilledAmountResult", namespace = "", required = true)
    protected QueryUnbilledAmountResult queryUnbilledAmountResult;

    /**
     * Obtiene el valor de la propiedad resultHeader.
     * 
     * @return
     *     possible object is
     *     {@link ResultHeader }
     *     
     */
    public ResultHeader getResultHeader() {
        return resultHeader;
    }

    /**
     * Define el valor de la propiedad resultHeader.
     * 
     * @param value
     *     allowed object is
     *     {@link ResultHeader }
     *     
     */
    public void setResultHeader(ResultHeader value) {
        this.resultHeader = value;
    }

    /**
     * Obtiene el valor de la propiedad queryUnbilledAmountResult.
     * 
     * @return
     *     possible object is
     *     {@link QueryUnbilledAmountResult }
     *     
     */
    public QueryUnbilledAmountResult getQueryUnbilledAmountResult() {
        return queryUnbilledAmountResult;
    }

    /**
     * Define el valor de la propiedad queryUnbilledAmountResult.
     * 
     * @param value
     *     allowed object is
     *     {@link QueryUnbilledAmountResult }
     *     
     */
    public void setQueryUnbilledAmountResult(QueryUnbilledAmountResult value) {
        this.queryUnbilledAmountResult = value;
    }

}
