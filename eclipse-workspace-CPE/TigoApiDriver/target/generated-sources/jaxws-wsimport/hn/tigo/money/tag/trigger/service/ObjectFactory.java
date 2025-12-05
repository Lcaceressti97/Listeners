
package hn.tigo.money.tag.trigger.service;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the hn.tigo.money.tag.trigger.service package. 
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

    private final static QName _Execute_QNAME = new QName("http://service.trigger.tag.money.tigo.hn/", "execute");
    private final static QName _ExecuteResponse_QNAME = new QName("http://service.trigger.tag.money.tigo.hn/", "executeResponse");
    private final static QName _TagAndTriggerException_QNAME = new QName("http://service.trigger.tag.money.tigo.hn/", "TagAndTriggerException");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: hn.tigo.money.tag.trigger.service
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link Execute }
     * 
     */
    public Execute createExecute() {
        return new Execute();
    }

    /**
     * Create an instance of {@link ExecuteResponse }
     * 
     */
    public ExecuteResponse createExecuteResponse() {
        return new ExecuteResponse();
    }

    /**
     * Create an instance of {@link TagAndTriggerException }
     * 
     */
    public TagAndTriggerException createTagAndTriggerException() {
        return new TagAndTriggerException();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Execute }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://service.trigger.tag.money.tigo.hn/", name = "execute")
    public JAXBElement<Execute> createExecute(Execute value) {
        return new JAXBElement<Execute>(_Execute_QNAME, Execute.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ExecuteResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://service.trigger.tag.money.tigo.hn/", name = "executeResponse")
    public JAXBElement<ExecuteResponse> createExecuteResponse(ExecuteResponse value) {
        return new JAXBElement<ExecuteResponse>(_ExecuteResponse_QNAME, ExecuteResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link TagAndTriggerException }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://service.trigger.tag.money.tigo.hn/", name = "TagAndTriggerException")
    public JAXBElement<TagAndTriggerException> createTagAndTriggerException(TagAndTriggerException value) {
        return new JAXBElement<TagAndTriggerException>(_TagAndTriggerException_QNAME, TagAndTriggerException.class, null, value);
    }

}
