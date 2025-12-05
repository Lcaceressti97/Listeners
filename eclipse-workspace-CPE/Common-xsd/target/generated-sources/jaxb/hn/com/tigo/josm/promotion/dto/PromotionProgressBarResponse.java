//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.7 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2022.08.15 a las 07:13:06 PM CST 
//


package hn.com.tigo.josm.promotion.dto;

import java.io.Serializable;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para PromotionProgressBarResponse complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="PromotionProgressBarResponse">
 *   &lt;complexContent>
 *     &lt;extension base="{http://www.tigo.com.hn/PromotionResponse}PromotionResponse">
 *       &lt;sequence>
 *         &lt;element name="promotionProgressBarList" type="{http://www.example.org/PromotionProgressBarResponse}PromotionProgressBarResponseService" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/extension>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "PromotionProgressBarResponse", namespace = "http://www.example.org/PromotionProgressBarResponse", propOrder = {
    "promotionProgressBarList"
})
public class PromotionProgressBarResponse
    extends PromotionResponse
    implements Serializable
{

    private final static long serialVersionUID = 1L;
    protected PromotionProgressBarResponseService promotionProgressBarList;

    /**
     * Obtiene el valor de la propiedad promotionProgressBarList.
     * 
     * @return
     *     possible object is
     *     {@link PromotionProgressBarResponseService }
     *     
     */
    public PromotionProgressBarResponseService getPromotionProgressBarList() {
        return promotionProgressBarList;
    }

    /**
     * Define el valor de la propiedad promotionProgressBarList.
     * 
     * @param value
     *     allowed object is
     *     {@link PromotionProgressBarResponseService }
     *     
     */
    public void setPromotionProgressBarList(PromotionProgressBarResponseService value) {
        this.promotionProgressBarList = value;
    }

    public boolean isSetPromotionProgressBarList() {
        return (this.promotionProgressBarList!= null);
    }

}
