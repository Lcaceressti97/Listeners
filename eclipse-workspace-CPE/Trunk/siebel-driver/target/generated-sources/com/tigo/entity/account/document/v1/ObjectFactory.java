
package com.tigo.entity.account.document.v1;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.tigo.entity.account.document.v1 package. 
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

    private final static QName _IdentityDocument_QNAME = new QName("http://tigo.com/entity/account/document/v1", "IdentityDocument");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.tigo.entity.account.document.v1
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link IdentityDocumentType }
     * 
     */
    public IdentityDocumentType createIdentityDocumentType() {
        return new IdentityDocumentType();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IdentityDocumentType }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://tigo.com/entity/account/document/v1", name = "IdentityDocument")
    public JAXBElement<IdentityDocumentType> createIdentityDocument(IdentityDocumentType value) {
        return new JAXBElement<IdentityDocumentType>(_IdentityDocument_QNAME, IdentityDocumentType.class, null, value);
    }

}
