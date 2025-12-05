
package hn.tigo.commons.resources.parameters;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the hn.tigo.commons.resources.parameters package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _ParameterTypeValue_QNAME = new QName("", "value");
    private final static QName _ParameterTypeParameters_QNAME = new QName("", "parameters");
    private final static QName _Parameters_QNAME = new QName("http://tigo.hn/commons/resources/parameters", "parameters");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: hn.tigo.commons.resources.parameters
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ParameterArray }
     * 
     */
    public ParameterArray createParameterArray() {
        return new ParameterArray();
    }

    /**
     * Create an instance of {@link ParameterType }
     * 
     */
    public ParameterType createParameterType() {
        return new ParameterType();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link String }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "", name = "value", scope = ParameterType.class)
    public JAXBElement<String> createParameterTypeValue(String value) {
        return new JAXBElement<String>(_ParameterTypeValue_QNAME, String.class, ParameterType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ParameterArray }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "", name = "parameters", scope = ParameterType.class)
    public JAXBElement<ParameterArray> createParameterTypeParameters(ParameterArray value) {
        return new JAXBElement<ParameterArray>(_ParameterTypeParameters_QNAME, ParameterArray.class, ParameterType.class, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ParameterArray }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://tigo.hn/commons/resources/parameters", name = "parameters")
    public JAXBElement<ParameterArray> createParameters(ParameterArray value) {
        return new JAXBElement<ParameterArray>(_Parameters_QNAME, ParameterArray.class, null, value);
    }

}
