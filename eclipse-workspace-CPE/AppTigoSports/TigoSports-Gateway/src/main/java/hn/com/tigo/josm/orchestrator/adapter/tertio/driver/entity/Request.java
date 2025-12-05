package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity;

import java.io.Serializable;

/**
 * This class is a entityDTO for object Request.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 02:11:07 PM 2019
 */
public class Request implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine orderType. */
	private String orderType;
	
	/** Attribute that determine transactionId. */
	private String transactionId;
	
	/** Attribute that determine sequenceNumber. */
	private String sequenceNumber;
	
	/** Attribute that determine applicationKeyValues. */
	private ApplicationKeyValues applicationKeyValues;
	
	/** Attribute that determine serviceChangeRequest. */
	private ServiceChangeRequest serviceChangeRequest;
	
	/** Attribute that determine actionRequest. */
	private ActionRequest actionRequest;

	/**
	 * Instantiates a new request.
	 */
	public Request() {
	}

	/**
	 * Gets the order type.
	 *
	 * @return the order type
	 */
	public String getOrderType() {
		return orderType;
	}

	/**
	 * Sets the order type.
	 *
	 * @param orderType the new order type
	 */
	public void setOrderType(String orderType) {
		this.orderType = orderType;
	}

	/**
	 * Gets the application key values.
	 *
	 * @return the application key values
	 */
	public ApplicationKeyValues getApplicationKeyValues() {
		return applicationKeyValues;
	}

	/**
	 * Sets the application key values.
	 *
	 * @param applicationKeyValues the new application key values
	 */
	public void setApplicationKeyValues(ApplicationKeyValues applicationKeyValues) {
		this.applicationKeyValues = applicationKeyValues;
	}

	/**
	 * Gets the service change request.
	 *
	 * @return the service change request
	 */
	public ServiceChangeRequest getServiceChangeRequest() {
		return serviceChangeRequest;
	}

	/**
	 * Sets the service change request.
	 *
	 * @param serviceChangeRequest the new service change request
	 */
	public void setServiceChangeRequest(ServiceChangeRequest serviceChangeRequest) {
		this.serviceChangeRequest = serviceChangeRequest;
	}

	/**
	 * Gets the transaction id.
	 *
	 * @return the transaction id
	 */
	public String getTransactionId() {
		return transactionId;
	}

	/**
	 * Sets the transaction id.
	 *
	 * @param transactionId the new transaction id
	 */
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	/**
	 * Gets the sequence number.
	 *
	 * @return the sequence number
	 */
	public String getSequenceNumber() {
		return sequenceNumber;
	}

	/**
	 * Sets the sequence number.
	 *
	 * @param sequenceNumber the new sequence number
	 */
	public void setSequenceNumber(String sequenceNumber) {
		this.sequenceNumber = sequenceNumber;
	}

	/**
	 * Gets the action request.
	 *
	 * @return the action request
	 */
	public ActionRequest getActionRequest() {
		return actionRequest;
	}

	/**
	 * Sets the action request.
	 *
	 * @param actionRequest the new action request
	 */
	public void setActionRequest(ActionRequest actionRequest) {
		this.actionRequest = actionRequest;
	}

}
