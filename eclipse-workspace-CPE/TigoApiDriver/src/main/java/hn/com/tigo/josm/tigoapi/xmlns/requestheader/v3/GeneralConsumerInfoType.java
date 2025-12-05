package hn.com.tigo.josm.tigoapi.xmlns.requestheader.v3;


import java.io.Serializable;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementRef;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for GeneralConsumerInfoType complex type at its request it contains consumerId, transactionID, country and correlationId.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="GeneralConsumerInfoType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="consumerID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="transactionID" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="country" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="correlationID" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 *
 * @author Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 27-abr-2016
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GeneralConsumerInfoType2", propOrder = {
    "consumerID",
    "transactionID",
    "country",
    "correlationID"
})
//@XmlRootElement(name = "GeneralConsumerInfoType2")
public class GeneralConsumerInfoType implements Serializable {

    /** The consumer id. */
    @XmlElementRef(name = "consumerID", namespace = "http://xmlns.tigo.com/RequestHeader/V3", type = JAXBElement.class)
    protected JAXBElement<String> consumerID;
    
    /** The transaction id. */
    @XmlElementRef(name = "transactionID", namespace = "http://xmlns.tigo.com/RequestHeader/V3", type = JAXBElement.class)
    protected JAXBElement<String> transactionID;
    
    /** The country. */
    @XmlElementRef(name = "country", namespace = "http://xmlns.tigo.com/RequestHeader/V3", type = JAXBElement.class)
    protected JAXBElement<String> country;
    
    /** The correlation id. */
    @XmlElement(required = true)
    protected String correlationID;
    

    /**
     * Gets the value of the consumerID property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getConsumerID() {
        if (consumerID == null){
            ObjectFactory factory = new ObjectFactory();
            consumerID = factory.createGeneralConsumerInfoTypeConsumerID("");
        }
        return consumerID;
    }

    /**
     * Sets the value of the consumerID property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setConsumerID(JAXBElement<String> value) {
        this.consumerID = value;
    }

    /**
     * Gets the value of the transactionID property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getTransactionID() {
        if (transactionID == null) {
            ObjectFactory factory = new ObjectFactory();
            transactionID = factory.createGeneralConsumerInfoTypeTransactionID("");
        }
        return transactionID;
    }

    /**
     * Sets the value of the transactionID property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setTransactionID(JAXBElement<String> value) {
        this.transactionID = value;
    }

    /**
     * Gets the value of the country property.
     * 
     * @return
     *     possible object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public JAXBElement<String> getCountry() {
        if (country == null) {
            ObjectFactory factory = new ObjectFactory();
            country = factory.createGeneralConsumerInfoTypeCountry("");
        }
        return country;
    }

    /**
     * Sets the value of the country property.
     * 
     * @param value
     *     allowed object is
     *     {@link JAXBElement }{@code <}{@link String }{@code >}
     *     
     */
    public void setCountry(JAXBElement<String> value) {
        this.country = value;
    }

    /**
     * Gets the value of the correlationID property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCorrelationID() {
        if (correlationID == null)
            correlationID = "";
        return correlationID;
    }

    /**
     * Sets the value of the correlationID property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCorrelationID(String value) {
        this.correlationID = value;
    }

}
