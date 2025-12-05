
package hn.com.tigo.tigomoney.ocep.tagandtrigger.dto;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for SimpleOrderRequest complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="SimpleOrderRequest">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="channelId" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="subscriberId" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="productId" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *         &lt;element name="quantity" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="externalTransacionId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="comment" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="additionalParameters" type="{http://tigo.com/josm/gateway/services/order/AdditionalParameterDTO/V1}AdditionalParameters" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SimpleOrderRequest", propOrder = {
    "channelId",
    "subscriberId",
    "productId",
    "quantity",
    "externalTransacionId",
    "comment",
    "additionalParameters"
})
public class SimpleOrderRequest {

    protected String channelId;
    @XmlElement(required = true)
    protected String subscriberId;
    protected String productId;
    protected String quantity;
    protected String externalTransacionId;
    protected String comment;
    protected AdditionalParameters additionalParameters;

   
    /**
     * Gets the value of the subscriberId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSubscriberId() {
        return subscriberId;
    }

    /**
     * Sets the value of the subscriberId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSubscriberId(final String value) {
        this.subscriberId = value;
    }

  

    /**
	 * @return the productId
	 */
	public final String getProductId() {
		return productId;
	}

	/**
	 * @param productId the productId to set
	 */
	public final void setProductId(final String productId) {
		this.productId = productId;
	}

	/**
	 * @param channelId the channelId to set
	 */
	public final void setChannelId(final String channelId) {
		this.channelId = channelId;
	}

	/**
	 * @return the quantity
	 */
	public final String getQuantity() {
		return quantity;
	}

	/**
	 * @param quantity the quantity to set
	 */
	public final void setQuantity(final String quantity) {
		this.quantity = quantity;
	}

	/**
     * Gets the value of the externalTransacionId property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getExternalTransacionId() {
        return externalTransacionId;
    }

    /**
     * Sets the value of the externalTransacionId property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setExternalTransacionId(final String value) {
        this.externalTransacionId = value;
    }

    /**
     * Gets the value of the comment property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getComment() {
        return comment;
    }

    /**
     * Sets the value of the comment property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setComment(final String value) {
        this.comment = value;
    }

    /**
     * Gets the value of the additionalParameters property.
     * 
     * @return
     *     possible object is
     *     {@link AdditionalParameters }
     *     
     */
    public AdditionalParameters getAdditionalParameters() {
        return additionalParameters;
    }

    /**
     * Sets the value of the additionalParameters property.
     * 
     * @param value
     *     allowed object is
     *     {@link AdditionalParameters }
     *     
     */
    public void setAdditionalParameters(final AdditionalParameters value) {
        this.additionalParameters = value;
    }

	/**
	 * @return the channelId
	 */
	public final String getChannelId() {
		return channelId;
	}
    
    

}
