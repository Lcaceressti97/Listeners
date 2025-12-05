package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity;

import java.io.Serializable;

/**
 * This class is a entityDTO for object Request.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 06:04:32 PM 2019
 */
public class Request implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine OrderType. */
	private String OrderType;
	
	/** Attribute that determine TransactionId. */
	private String TransactionId;
	
	/** Attribute that determine SequenceNumber. */
	private String SequenceNumber;
	
	/** Attribute that determine ApplicationKeyValues. */
	private ApplicationKeyValues ApplicationKeyValues;
	
	/** Attribute that determine ServiceChangeRequest. */
	private ServiceChangeRequest ServiceChangeRequest;
	
	/** Attribute that determine ActionRequest. */
	private ActionRequest ActionRequest;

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
		return OrderType;
	}

	/**
	 * Sets the order type.
	 *
	 * @param orderType the new order type
	 */
	public void setOrderType(String orderType) {
		this.OrderType = orderType;
	}

	/**
	 * Gets the application key values.
	 *
	 * @return the application key values
	 */
	public ApplicationKeyValues getApplicationKeyValues() {
		return ApplicationKeyValues;
	}

	/**
	 * Sets the application key values.
	 *
	 * @param applicationKeyValues the new application key values
	 */
	public void setApplicationKeyValues(ApplicationKeyValues applicationKeyValues) {
		this.ApplicationKeyValues = applicationKeyValues;
	}

	/**
	 * Gets the service change request.
	 *
	 * @return the service change request
	 */
	public ServiceChangeRequest getServiceChangeRequest() {
		return ServiceChangeRequest;
	}

	/**
	 * Sets the service change request.
	 *
	 * @param serviceChangeRequest the new service change request
	 */
	public void setServiceChangeRequest(ServiceChangeRequest serviceChangeRequest) {
		this.ServiceChangeRequest = serviceChangeRequest;
	}

	/**
	 * Gets the transaction id.
	 *
	 * @return the transaction id
	 */
	public String getTransactionId() {
		return TransactionId;
	}

	/**
	 * Sets the transaction id.
	 *
	 * @param transactionId the new transaction id
	 */
	public void setTransactionId(String transactionId) {
		this.TransactionId = transactionId;
	}

	/**
	 * Gets the sequence number.
	 *
	 * @return the sequence number
	 */
	public String getSequenceNumber() {
		return SequenceNumber;
	}

	/**
	 * Sets the sequence number.
	 *
	 * @param sequenceNumber the new sequence number
	 */
	public void setSequenceNumber(String sequenceNumber) {
		this.SequenceNumber = sequenceNumber;
	}

	/**
	 * Gets the action request.
	 *
	 * @return the action request
	 */
	public ActionRequest getActionRequest() {
		return ActionRequest;
	}

	/**
	 * Sets the action request.
	 *
	 * @param actionRequest the new action request
	 */
	public void setActionRequest(ActionRequest actionRequest) {
		this.ActionRequest = actionRequest;
	}

}
