package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity;

import java.io.Serializable;

/**
 * This class is a entityDTO for object ServiceChangeRequest.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 02:14:28 PM 2019
 */
public class ServiceChangeRequest implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine alternateSubscriberKey. */
	private String alternateSubscriberKey;
	
	/** Attribute that determine operation. */
	private String operation;
	
	/** Attribute that determine subscriberKey. */
	private String subscriberKey;
	
	/** Attribute that determine refresh. */
	private String refresh;
	
	/** Attribute that determine requiredServices. */
	private RequiredServices requiredServices;
	
	/** Attribute that determine modifiedServices. */
	private ModifiedServices modifiedServices;

	/**
	 * Instantiates a new service change request.
	 */
	private ServiceChangeRequest() {

	}

	/**
	 * Gets the alternate subscriber key.
	 *
	 * @return the alternate subscriber key
	 */
	public String getAlternateSubscriberKey() {
		return alternateSubscriberKey;
	}

	/**
	 * Sets the alternate subscriber key.
	 *
	 * @param AlternateSubscriberKey the new alternate subscriber key
	 */
	public void setAlternateSubscriberKey(String AlternateSubscriberKey) {
		alternateSubscriberKey = AlternateSubscriberKey;
	}

	/**
	 * Gets the operation.
	 *
	 * @return the operation
	 */
	public String getOperation() {
		return operation;
	}

	/**
	 * Sets the operation.
	 *
	 * @param operation the new operation
	 */
	public void setOperation(String operation) {
		this.operation = operation;
	}

	/**
	 * Gets the subscriber key.
	 *
	 * @return the subscriber key
	 */
	public String getSubscriberKey() {
		return subscriberKey;
	}

	/**
	 * Sets the subscriber key.
	 *
	 * @param SubscriberKey the new subscriber key
	 */
	public void setSubscriberKey(String SubscriberKey) {
		subscriberKey = SubscriberKey;
	}

	/**
	 * Gets the required services.
	 *
	 * @return the required services
	 */
	public RequiredServices getRequiredServices() {
		return requiredServices;
	}

	/**
	 * Sets the required services.
	 *
	 * @param RequiredServices the new required services
	 */
	public void setRequiredServices(RequiredServices RequiredServices) {
		this.requiredServices = RequiredServices;
	}

	/**
	 * Gets the refresh.
	 *
	 * @return the refresh
	 */
	public String getRefresh() {
		return refresh;
	}

	/**
	 * Sets the refresh.
	 *
	 * @param Refresh the new refresh
	 */
	public void setRefresh(String Refresh) {
		refresh = Refresh;
	}

	/**
	 * Gets the modified services.
	 *
	 * @return the modified services
	 */
	public ModifiedServices getModifiedServices() {
		return modifiedServices;
	}

	/**
	 * Sets the modified services.
	 *
	 * @param modifiedServices the new modified services
	 */
	public void setModifiedServices(ModifiedServices modifiedServices) {
		this.modifiedServices = modifiedServices;
	}

}
