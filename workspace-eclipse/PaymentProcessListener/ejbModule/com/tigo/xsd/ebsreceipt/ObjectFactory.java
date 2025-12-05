package com.tigo.xsd.ebsreceipt;

import javax.xml.bind.annotation.XmlRegistry;

/**
 * This object contains factory methods for each Java content interface and Java
 * element interface generated in the com.tigo.xsd.ebsreceipt package.
 * <p>
 * An ObjectFactory allows you to programatically construct new instances of the
 * Java representation for XML content. The Java representation of XML content
 * can consist of schema derived interfaces and classes representing the binding
 * of schema type definitions, element declarations and model groups. Factory
 * methods for each of these are provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

	/**
	 * Create a new ObjectFactory that can be used to create new instances of schema
	 * derived classes for package: com.tigo.xsd.ebsreceipt
	 * 
	 */
	public ObjectFactory() {
	}

	/**
	 * Create an instance of {@link CreateReceiptRequest }
	 * 
	 */
	public CreateReceiptRequest createCreateReceiptRequest() {
		return new CreateReceiptRequest();
	}

	/**
	 * Create an instance of {@link User }
	 * 
	 */
	public User createUser() {
		return new User();
	}

	/**
	 * Create an instance of {@link Receipt }
	 * 
	 */
	public Receipt createReceipt() {
		return new Receipt();
	}

	/**
	 * Create an instance of {@link Distribution }
	 * 
	 */
	public Distribution createDistribution() {
		return new Distribution();
	}

	/**
	 * Create an instance of {@link Apply }
	 * 
	 */
	public Apply createApply() {
		return new Apply();
	}

	/**
	 * Create an instance of {@link CreateReceiptResponse }
	 * 
	 */
	public CreateReceiptResponse createCreateReceiptResponse() {
		return new CreateReceiptResponse();
	}

	/**
	 * Create an instance of {@link CreateReceiptResponse2 }
	 * 
	 */
	public CreateReceiptResponse2 createCreateReceiptResponse2() {
		return new CreateReceiptResponse2();
	}

	/**
	 * Create an instance of {@link CreateReceiptFaild }
	 * 
	 */
	public CreateReceiptFaild createCreateReceiptFaild() {
		return new CreateReceiptFaild();
	}

	/**
	 * Create an instance of {@link InformationResponse }
	 * 
	 */
	public InformationResponse createInformationResponse() {
		return new InformationResponse();
	}

	/**
	 * Create an instance of {@link RefundAttributes }
	 * 
	 */
	public RefundAttributes createRefundAttributes() {
		return new RefundAttributes();
	}

}
