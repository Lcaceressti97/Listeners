
package com.tigo.enterprise.amsyslowprocess.lowprocessservice.v1.schema;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.tigo.enterprise.amsyslowprocess.lowprocessservice.v1.schema package. 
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

    private final static QName _BasicAmsyslowProcessResponse_QNAME = new QName("http://tigo.com/enterprise/amsysLowProcess/lowProcessService/v1/schema", "BasicAmsyslowProcessResponse");
    private final static QName _BasicAmsyslowProcessRequest_QNAME = new QName("http://tigo.com/enterprise/amsysLowProcess/lowProcessService/v1/schema", "BasicAmsyslowProcessRequest");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.tigo.enterprise.amsyslowprocess.lowprocessservice.v1.schema
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link BasicAmsyslowProcessRequestType }
     * 
     */
    public BasicAmsyslowProcessRequestType createBasicAmsyslowProcessRequestType() {
        return new BasicAmsyslowProcessRequestType();
    }

    /**
     * Create an instance of {@link BasicAmsyslowProcessResponseType }
     * 
     */
    public BasicAmsyslowProcessResponseType createBasicAmsyslowProcessResponseType() {
        return new BasicAmsyslowProcessResponseType();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BasicAmsyslowProcessResponseType }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://tigo.com/enterprise/amsysLowProcess/lowProcessService/v1/schema", name = "BasicAmsyslowProcessResponse")
    public JAXBElement<BasicAmsyslowProcessResponseType> createBasicAmsyslowProcessResponse(BasicAmsyslowProcessResponseType value) {
        return new JAXBElement<BasicAmsyslowProcessResponseType>(_BasicAmsyslowProcessResponse_QNAME, BasicAmsyslowProcessResponseType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link BasicAmsyslowProcessRequestType }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://tigo.com/enterprise/amsysLowProcess/lowProcessService/v1/schema", name = "BasicAmsyslowProcessRequest")
    public JAXBElement<BasicAmsyslowProcessRequestType> createBasicAmsyslowProcessRequest(BasicAmsyslowProcessRequestType value) {
        return new JAXBElement<BasicAmsyslowProcessRequestType>(_BasicAmsyslowProcessRequest_QNAME, BasicAmsyslowProcessRequestType.class, null, value);
    }

}
