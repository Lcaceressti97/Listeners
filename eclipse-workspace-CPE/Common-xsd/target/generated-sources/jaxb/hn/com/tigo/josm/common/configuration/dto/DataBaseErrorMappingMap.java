//
// Este archivo ha sido generado por la arquitectura JavaTM para la implantación de la referencia de enlace (JAXB) XML v2.2.7 
// Visite <a href="http://java.sun.com/xml/jaxb">http://java.sun.com/xml/jaxb</a> 
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2022.08.15 a las 07:13:05 PM CST 
//


package hn.com.tigo.josm.common.configuration.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para dataBaseErrorMappingMap complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="dataBaseErrorMappingMap">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="timeout" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="databaseErrorNode" type="{http://tigo.com.hn/persistence/DatabaseErrorMappingMap/v1}databaseErrors" maxOccurs="unbounded" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "dataBaseErrorMappingMap", namespace = "http://tigo.com.hn/persistence/DatabaseErrorMappingMap/v1", propOrder = {
    "timeout",
    "databaseErrorNode"
})
public class DataBaseErrorMappingMap
    implements Serializable
{

    private final static long serialVersionUID = 1L;
    protected int timeout;
    protected List<DatabaseErrors> databaseErrorNode;

    /**
     * Obtiene el valor de la propiedad timeout.
     * 
     */
    public int getTimeout() {
        return timeout;
    }

    /**
     * Define el valor de la propiedad timeout.
     * 
     */
    public void setTimeout(int value) {
        this.timeout = value;
    }

    public boolean isSetTimeout() {
        return true;
    }

    /**
     * Gets the value of the databaseErrorNode property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the databaseErrorNode property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDatabaseErrorNode().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DatabaseErrors }
     * 
     * 
     */
    public List<DatabaseErrors> getDatabaseErrorNode() {
        if (databaseErrorNode == null) {
            databaseErrorNode = new ArrayList<DatabaseErrors>();
        }
        return this.databaseErrorNode;
    }

    public boolean isSetDatabaseErrorNode() {
        return ((this.databaseErrorNode!= null)&&(!this.databaseErrorNode.isEmpty()));
    }

    public void unsetDatabaseErrorNode() {
        this.databaseErrorNode = null;
    }

}
