package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity;

import java.io.Serializable;

/**
 * This class is a entityDTO for object ServiceRequest.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 02:17:39 PM 2019
 */
public class ServiceRequest implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine serviceOrderType. */
	private String serviceOrderType;
	
	/** Attribute that determine transactionId. */
	private String transactionId;
	
	/** Attribute that determine applicationKeys. */
	private ApplicationKeys applicationKeys;
	
	/** Attribute that determine priority. */
	private String priority;
	
	/** Attribute that determine sOData. */
	private SOData sOData;

	/**
	 * Instantiates a new service request.
	 */
	public ServiceRequest() {
	}

	/**
	 * Gets the service order type.
	 *
	 * @return the service order type
	 */
	public String getServiceOrderType() {
		return serviceOrderType;
	}

	/**
	 * Sets the service order type.
	 *
	 * @param serviceOrderType the new service order type
	 */
	public void setServiceOrderType(String serviceOrderType) {
		this.serviceOrderType = serviceOrderType;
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
	 * Gets the application keys.
	 *
	 * @return the application keys
	 */
	public ApplicationKeys getApplicationKeys() {
		return applicationKeys;
	}

	/**
	 * Sets the application keys.
	 *
	 * @param ApplicationKeys the new application keys
	 */
	public void setApplicationKeys(ApplicationKeys ApplicationKeys) {
		applicationKeys = ApplicationKeys;
	}

	/**
	 * Gets the priority.
	 *
	 * @return the priority
	 */
	public String getPriority() {
		return priority;
	}

	/**
	 * Sets the priority.
	 *
	 * @param Priority the new priority
	 */
	public void setPriority(String Priority) {
		priority = Priority;
	}

	/**
	 * Gets the s O data.
	 *
	 * @return the s O data
	 */
	public SOData getsOData() {
		return sOData;
	}

	/**
	 * Sets the s O data.
	 *
	 * @param sOData the new s O data
	 */
	public void setsOData(SOData sOData) {
		this.sOData = sOData;
	}

}
