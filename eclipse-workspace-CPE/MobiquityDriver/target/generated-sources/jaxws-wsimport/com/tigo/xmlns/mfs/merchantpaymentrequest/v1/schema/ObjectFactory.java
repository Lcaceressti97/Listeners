
package com.tigo.xmlns.mfs.merchantpaymentrequest.v1.schema;

import javax.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.tigo.xmlns.mfs.merchantpaymentrequest.v1.schema package. 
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


    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.tigo.xmlns.mfs.merchantpaymentrequest.v1.schema
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link MerchantPaymentRequest }
     * 
     */
    public MerchantPaymentRequest createMerchantPaymentRequest() {
        return new MerchantPaymentRequest();
    }

    /**
     * Create an instance of {@link MerchantPaymentRequest.RequestBody }
     * 
     */
    public MerchantPaymentRequest.RequestBody createMerchantPaymentRequestRequestBody() {
        return new MerchantPaymentRequest.RequestBody();
    }

    /**
     * Create an instance of {@link MerchantPaymentRequest.RequestBody.AdditionalParameters }
     * 
     */
    public MerchantPaymentRequest.RequestBody.AdditionalParameters createMerchantPaymentRequestRequestBodyAdditionalParameters() {
        return new MerchantPaymentRequest.RequestBody.AdditionalParameters();
    }

}
