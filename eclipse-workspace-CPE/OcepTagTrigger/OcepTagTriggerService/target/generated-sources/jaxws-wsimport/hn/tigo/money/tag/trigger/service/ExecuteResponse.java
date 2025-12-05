
package hn.tigo.money.tag.trigger.service;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.tigo.tigomoney.tagandtrigger.responsetype.v1.schema.TagAndTriggerResponseType;


/**
 * <p>Clase Java para executeResponse complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="executeResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="return" type="{http://www.tigo.com/TigoMoney/TagAndTrigger/ResponseType/V1/schema}TagAndTriggerResponseType" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "executeResponse", propOrder = {
    "_return"
})
public class ExecuteResponse {

    @XmlElement(name = "return")
    protected TagAndTriggerResponseType _return;

    /**
     * Obtiene el valor de la propiedad return.
     * 
     * @return
     *     possible object is
     *     {@link TagAndTriggerResponseType }
     *     
     */
    public TagAndTriggerResponseType getReturn() {
        return _return;
    }

    /**
     * Define el valor de la propiedad return.
     * 
     * @param value
     *     allowed object is
     *     {@link TagAndTriggerResponseType }
     *     
     */
    public void setReturn(TagAndTriggerResponseType value) {
        this._return = value;
    }

}
