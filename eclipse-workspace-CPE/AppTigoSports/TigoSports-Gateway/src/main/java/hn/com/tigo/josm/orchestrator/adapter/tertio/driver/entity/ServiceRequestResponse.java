package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity;

import java.io.Serializable;

/**
 * This class is a entityDTO for object ServiceRequestResponse.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 02:18:05 PM 2019
 */
public class ServiceRequestResponse implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine serviceRequest. */
	private ServiceRequest serviceRequest;

	/**
	 * Instantiates a new service request response.
	 */
	public ServiceRequestResponse() {
	}

	/**
	 * Gets the service request.
	 *
	 * @return the service request
	 */
	public ServiceRequest getServiceRequest() {
		return serviceRequest;
	}

	/**
	 * Sets the service request.
	 *
	 * @param serviceRequest the new service request
	 */
	public void setServiceRequest(ServiceRequest serviceRequest) {
		this.serviceRequest = serviceRequest;
	}

}
