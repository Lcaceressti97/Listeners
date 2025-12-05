
package com.tigo.business.product.schema.v1;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.tigo.business.product.schema.v1 package. 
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

    private final static QName _ProductList_QNAME = new QName("http://tigo.com/business/product/schema/v1", "ProductList");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.tigo.business.product.schema.v1
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ProductListType }
     * 
     */
    public ProductListType createProductListType() {
        return new ProductListType();
    }

    /**
     * Create an instance of {@link ProductType }
     * 
     */
    public ProductType createProductType() {
        return new ProductType();
    }

    /**
     * Create an instance of {@link AttributeListType }
     * 
     */
    public AttributeListType createAttributeListType() {
        return new AttributeListType();
    }

    /**
     * Create an instance of {@link AttributeType }
     * 
     */
    public AttributeType createAttributeType() {
        return new AttributeType();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ProductListType }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://tigo.com/business/product/schema/v1", name = "ProductList")
    public JAXBElement<ProductListType> createProductList(ProductListType value) {
        return new JAXBElement<ProductListType>(_ProductList_QNAME, ProductListType.class, null, value);
    }

}
