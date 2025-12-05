
package com.tigo.resource.ckg.v1.schema;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.tigo.resource.ckg.v1.schema package. 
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

    private final static QName _SetCKGRequest_QNAME = new QName("http://www.tigo.com/resource/ckg/v1/schema", "setCKGRequest");
    private final static QName _SetCKGResponse_QNAME = new QName("http://www.tigo.com/resource/ckg/v1/schema", "setCKGResponse");
    private final static QName _GetCKGRequest_QNAME = new QName("http://www.tigo.com/resource/ckg/v1/schema", "getCKGRequest");
    private final static QName _GetSeqCKGResponse_QNAME = new QName("http://www.tigo.com/resource/ckg/v1/schema", "getSeqCKGResponse");
    private final static QName _GetCKGResponse_QNAME = new QName("http://www.tigo.com/resource/ckg/v1/schema", "getCKGResponse");
    private final static QName _GetSeqCKGRequest_QNAME = new QName("http://www.tigo.com/resource/ckg/v1/schema", "getSeqCKGRequest");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.tigo.resource.ckg.v1.schema
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link SetCKGReqType }
     * 
     */
    public SetCKGReqType createSetCKGReqType() {
        return new SetCKGReqType();
    }

    /**
     * Create an instance of {@link GetCKGReqType }
     * 
     */
    public GetCKGReqType createGetCKGReqType() {
        return new GetCKGReqType();
    }

    /**
     * Create an instance of {@link SetCKGResType }
     * 
     */
    public SetCKGResType createSetCKGResType() {
        return new SetCKGResType();
    }

    /**
     * Create an instance of {@link GetSeqCKGResType }
     * 
     */
    public GetSeqCKGResType createGetSeqCKGResType() {
        return new GetSeqCKGResType();
    }

    /**
     * Create an instance of {@link GetCKGResType }
     * 
     */
    public GetCKGResType createGetCKGResType() {
        return new GetCKGResType();
    }

    /**
     * Create an instance of {@link GetSeqCKGReqType }
     * 
     */
    public GetSeqCKGReqType createGetSeqCKGReqType() {
        return new GetSeqCKGReqType();
    }

    /**
     * Create an instance of {@link EntityTypes }
     * 
     */
    public EntityTypes createEntityTypes() {
        return new EntityTypes();
    }

    /**
     * Create an instance of {@link EntityDetail }
     * 
     */
    public EntityDetail createEntityDetail() {
        return new EntityDetail();
    }

    /**
     * Create an instance of {@link OrderField }
     * 
     */
    public OrderField createOrderField() {
        return new OrderField();
    }

    /**
     * Create an instance of {@link OrderFieldType }
     * 
     */
    public OrderFieldType createOrderFieldType() {
        return new OrderFieldType();
    }

    /**
     * Create an instance of {@link CkgOrder }
     * 
     */
    public CkgOrder createCkgOrder() {
        return new CkgOrder();
    }

    /**
     * Create an instance of {@link EntityType }
     * 
     */
    public EntityType createEntityType() {
        return new EntityType();
    }

    /**
     * Create an instance of {@link EntityDetails }
     * 
     */
    public EntityDetails createEntityDetails() {
        return new EntityDetails();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link SetCKGReqType }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://www.tigo.com/resource/ckg/v1/schema", name = "setCKGRequest")
    public JAXBElement<SetCKGReqType> createSetCKGRequest(SetCKGReqType value) {
        return new JAXBElement<SetCKGReqType>(_SetCKGRequest_QNAME, SetCKGReqType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link SetCKGResType }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://www.tigo.com/resource/ckg/v1/schema", name = "setCKGResponse")
    public JAXBElement<SetCKGResType> createSetCKGResponse(SetCKGResType value) {
        return new JAXBElement<SetCKGResType>(_SetCKGResponse_QNAME, SetCKGResType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetCKGReqType }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://www.tigo.com/resource/ckg/v1/schema", name = "getCKGRequest")
    public JAXBElement<GetCKGReqType> createGetCKGRequest(GetCKGReqType value) {
        return new JAXBElement<GetCKGReqType>(_GetCKGRequest_QNAME, GetCKGReqType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetSeqCKGResType }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://www.tigo.com/resource/ckg/v1/schema", name = "getSeqCKGResponse")
    public JAXBElement<GetSeqCKGResType> createGetSeqCKGResponse(GetSeqCKGResType value) {
        return new JAXBElement<GetSeqCKGResType>(_GetSeqCKGResponse_QNAME, GetSeqCKGResType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetCKGResType }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://www.tigo.com/resource/ckg/v1/schema", name = "getCKGResponse")
    public JAXBElement<GetCKGResType> createGetCKGResponse(GetCKGResType value) {
        return new JAXBElement<GetCKGResType>(_GetCKGResponse_QNAME, GetCKGResType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetSeqCKGReqType }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://www.tigo.com/resource/ckg/v1/schema", name = "getSeqCKGRequest")
    public JAXBElement<GetSeqCKGReqType> createGetSeqCKGRequest(GetSeqCKGReqType value) {
        return new JAXBElement<GetSeqCKGReqType>(_GetSeqCKGRequest_QNAME, GetSeqCKGReqType.class, null, value);
    }

}
