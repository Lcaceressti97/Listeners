
package hn.tigo.money.tag.trigger.service;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;
import com.tigo.tigomoney.tagandtrigger.requesttype.v1.schema.TagAndTriggerRequestType;


/**
 * <p>Clase Java para execute complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="execute">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="arg0" type="{http://www.tigo.com/TigoMoney/TagAndTrigger/RequestType/V1/schema}TagAndTriggerRequestType" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "execute", propOrder = {
    "arg0"
})
public class Execute {

    protected TagAndTriggerRequestType arg0;

    /**
     * Obtiene el valor de la propiedad arg0.
     * 
     * @return
     *     possible object is
     *     {@link TagAndTriggerRequestType }
     *     
     */
    public TagAndTriggerRequestType getArg0() {
        return arg0;
    }

    /**
     * Define el valor de la propiedad arg0.
     * 
     * @param value
     *     allowed object is
     *     {@link TagAndTriggerRequestType }
     *     
     */
    public void setArg0(TagAndTriggerRequestType value) {
        this.arg0 = value;
    }

}
