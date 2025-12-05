
package hn.com.tigo.servicios;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the hn.com.tigo.servicios package. 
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

    private final static QName _Recuperacion_QNAME = new QName("http://servicios.tigo.com.hn/", "recuperacion");
    private final static QName _RecuperacionResponse_QNAME = new QName("http://servicios.tigo.com.hn/", "recuperacionResponse");
    private final static QName _IdAppException_QNAME = new QName("http://servicios.tigo.com.hn/", "IdAppException");
    private final static QName _WsContextNullException_QNAME = new QName("http://servicios.tigo.com.hn/", "WsContextNullException");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: hn.com.tigo.servicios
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link Recuperacion }
     * 
     */
    public Recuperacion createRecuperacion() {
        return new Recuperacion();
    }

    /**
     * Create an instance of {@link RecuperacionResponse }
     * 
     */
    public RecuperacionResponse createRecuperacionResponse() {
        return new RecuperacionResponse();
    }

    /**
     * Create an instance of {@link IdAppException }
     * 
     */
    public IdAppException createIdAppException() {
        return new IdAppException();
    }

    /**
     * Create an instance of {@link WsContextNullException }
     * 
     */
    public WsContextNullException createWsContextNullException() {
        return new WsContextNullException();
    }

    /**
     * Create an instance of {@link Rnpdto }
     * 
     */
    public Rnpdto createRnpdto() {
        return new Rnpdto();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Recuperacion }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://servicios.tigo.com.hn/", name = "recuperacion")
    public JAXBElement<Recuperacion> createRecuperacion(Recuperacion value) {
        return new JAXBElement<Recuperacion>(_Recuperacion_QNAME, Recuperacion.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RecuperacionResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://servicios.tigo.com.hn/", name = "recuperacionResponse")
    public JAXBElement<RecuperacionResponse> createRecuperacionResponse(RecuperacionResponse value) {
        return new JAXBElement<RecuperacionResponse>(_RecuperacionResponse_QNAME, RecuperacionResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IdAppException }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://servicios.tigo.com.hn/", name = "IdAppException")
    public JAXBElement<IdAppException> createIdAppException(IdAppException value) {
        return new JAXBElement<IdAppException>(_IdAppException_QNAME, IdAppException.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link WsContextNullException }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://servicios.tigo.com.hn/", name = "WsContextNullException")
    public JAXBElement<WsContextNullException> createWsContextNullException(WsContextNullException value) {
        return new JAXBElement<WsContextNullException>(_WsContextNullException_QNAME, WsContextNullException.class, null, value);
    }

}
