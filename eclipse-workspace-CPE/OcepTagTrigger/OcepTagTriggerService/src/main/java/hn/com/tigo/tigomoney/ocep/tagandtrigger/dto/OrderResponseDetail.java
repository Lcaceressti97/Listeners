
package hn.com.tigo.tigomoney.ocep.tagandtrigger.dto;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for OrderResponseDetail complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="OrderResponseDetail">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="productId" type="{http://www.w3.org/2001/XMLSchema}string" form="qualified"/>
 *         &lt;element name="responseCode" type="{http://www.w3.org/2001/XMLSchema}int" form="qualified"/>
 *         &lt;element name="responseDescription" type="{http://www.w3.org/2001/XMLSchema}string" form="qualified"/>
 *         &lt;element name="parameters" type="{http://tigo.com/enterprise/resources/order/parameters/simple/v1/schema}parameter_array" minOccurs="0" form="qualified"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "OrderResponseDetail", namespace = "http://tigo.com/josm/gateway/services/order/OrderResponseDetail/V1", propOrder = {
    "productId",
    "responseCode",
    "responseDescription",
    "parameters"
})
public class OrderResponseDetail {

    @XmlElement(namespace = "http://tigo.com/josm/gateway/services/order/OrderResponseDetail/V1", required = true)
    protected String productId;
    @XmlElement(namespace = "http://tigo.com/josm/gateway/services/order/OrderResponseDetail/V1")
    protected int responseCode;
    @XmlElement(namespace = "http://tigo.com/josm/gateway/services/order/OrderResponseDetail/V1", required = true)
    protected String responseDescription;
    @XmlElement(namespace = "http://tigo.com/josm/gateway/services/order/OrderResponseDetail/V1")
    protected ParameterArray parameters;

    /**
     * Gets the value of the productId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getProductId() {
        return productId;
    }

    /**
     * Sets the value of the productId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setProductId(String value) {
        this.productId = value;
    }

    /**
     * Gets the value of the responseCode property.
     * 
     */
    public int getResponseCode() {
        return responseCode;
    }

    /**
     * Sets the value of the responseCode property.
     * 
     */
    public void setResponseCode(int value) {
        this.responseCode = value;
    }

    /**
     * Gets the value of the responseDescription property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getResponseDescription() {
        return responseDescription;
    }

    /**
     * Sets the value of the responseDescription property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setResponseDescription(String value) {
        this.responseDescription = value;
    }

    /**
     * Gets the value of the parameters property.
     * 
     * @return
     *     possible object is
     *     {@link ParameterArray }
     *     
     */
    public ParameterArray getParameters() {
        return parameters;
    }

    /**
     * Sets the value of the parameters property.
     * 
     * @param value
     *     allowed object is
     *     {@link ParameterArray }
     *     
     */
    public void setParameters(ParameterArray value) {
        this.parameters = value;
    }

}
