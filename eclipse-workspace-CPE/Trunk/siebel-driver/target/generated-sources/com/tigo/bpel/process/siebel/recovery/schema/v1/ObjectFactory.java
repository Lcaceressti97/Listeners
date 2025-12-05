
package com.tigo.bpel.process.siebel.recovery.schema.v1;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.tigo.bpel.process.siebel.recovery.schema.v1 package. 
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

    private final static QName _RecoveryRequest_QNAME = new QName("http://tigo.com/bpel/process/siebel/recovery/schema/v1", "RecoveryRequest");
    private final static QName _RecoveryResponse_QNAME = new QName("http://tigo.com/bpel/process/siebel/recovery/schema/v1", "RecoveryResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.tigo.bpel.process.siebel.recovery.schema.v1
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link RequestType }
     * 
     */
    public RequestType createRequestType() {
        return new RequestType();
    }

    /**
     * Create an instance of {@link ResponseType }
     * 
     */
    public ResponseType createResponseType() {
        return new ResponseType();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link RequestType }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://tigo.com/bpel/process/siebel/recovery/schema/v1", name = "RecoveryRequest")
    public JAXBElement<RequestType> createRecoveryRequest(RequestType value) {
        return new JAXBElement<RequestType>(_RecoveryRequest_QNAME, RequestType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ResponseType }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://tigo.com/bpel/process/siebel/recovery/schema/v1", name = "RecoveryResponse")
    public JAXBElement<ResponseType> createRecoveryResponse(ResponseType value) {
        return new JAXBElement<ResponseType>(_RecoveryResponse_QNAME, ResponseType.class, null, value);
    }

}
