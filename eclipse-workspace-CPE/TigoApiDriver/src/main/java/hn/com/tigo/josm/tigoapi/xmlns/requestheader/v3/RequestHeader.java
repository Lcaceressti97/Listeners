package hn.com.tigo.josm.tigoapi.xmlns.requestheader.v3;


import java.io.Serializable;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;



/**
 * <p>Java class for anonymous complex type  at its request it contains the general consumer information.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType>
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="GeneralConsumerInformation" type="{http://xmlns.tigo.com/RequestHeader/V3}GeneralConsumerInfoType"/>
 *       &lt;/all>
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
@XmlType(name = "RequestHeader", propOrder = {

})
@XmlRootElement(name = "RequestHeader")
public class RequestHeader implements Serializable {

    /** The general consumer information. */
    @XmlElement(name = "GeneralConsumerInformation", required = true)
    protected GeneralConsumerInfoType generalConsumerInformation;

    /**
     * Gets the value of the generalConsumerInformation property.
     * 
     * @return
     *     possible object is
     *     {@link GeneralConsumerInfoType }
     *     
     */
    public GeneralConsumerInfoType getGeneralConsumerInformation() {
        if (generalConsumerInformation == null)
            generalConsumerInformation = new GeneralConsumerInfoType();
        return generalConsumerInformation;
    }

    /**
     * Sets the value of the generalConsumerInformation property.
     * 
     * @param value
     *     allowed object is
     *     {@link GeneralConsumerInfoType }
     *     
     */
    public void setGeneralConsumerInformation(GeneralConsumerInfoType value) {
        this.generalConsumerInformation = value;
    }

}
