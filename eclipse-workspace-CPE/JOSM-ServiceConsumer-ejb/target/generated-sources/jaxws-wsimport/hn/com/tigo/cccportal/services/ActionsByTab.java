
package hn.com.tigo.cccportal.services;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para actionsByTab complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="actionsByTab">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="idTab" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="user" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         &lt;element name="trxid" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "actionsByTab", propOrder = {
    "idTab",
    "user",
    "trxid"
})
public class ActionsByTab {

    protected String idTab;
    protected String user;
    protected String trxid;

    /**
     * Obtiene el valor de la propiedad idTab.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdTab() {
        return idTab;
    }

    /**
     * Define el valor de la propiedad idTab.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdTab(String value) {
        this.idTab = value;
    }

    /**
     * Obtiene el valor de la propiedad user.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getUser() {
        return user;
    }

    /**
     * Define el valor de la propiedad user.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setUser(String value) {
        this.user = value;
    }

    /**
     * Obtiene el valor de la propiedad trxid.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTrxid() {
        return trxid;
    }

    /**
     * Define el valor de la propiedad trxid.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTrxid(String value) {
        this.trxid = value;
    }

}
