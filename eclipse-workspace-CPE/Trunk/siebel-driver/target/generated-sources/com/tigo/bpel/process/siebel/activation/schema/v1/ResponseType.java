
package com.tigo.bpel.process.siebel.activation.schema.v1;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.tigo.common.result.v1.ResultType;


/**
 * <p>Clase Java para response_type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="response_type"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element ref="{http://tigo.com/common/result/v1}ResultData"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "response_type", propOrder = {
    "resultData"
})
public class ResponseType {

    @XmlElement(name = "ResultData", namespace = "http://tigo.com/common/result/v1", required = true)
    protected ResultType resultData;

    /**
     * Obtiene el valor de la propiedad resultData.
     * 
     * @return
     *     possible object is
     *     {@link ResultType }
     *     
     */
    public ResultType getResultData() {
        return resultData;
    }

    /**
     * Define el valor de la propiedad resultData.
     * 
     * @param value
     *     allowed object is
     *     {@link ResultType }
     *     
     */
    public void setResultData(ResultType value) {
        this.resultData = value;
    }

}
