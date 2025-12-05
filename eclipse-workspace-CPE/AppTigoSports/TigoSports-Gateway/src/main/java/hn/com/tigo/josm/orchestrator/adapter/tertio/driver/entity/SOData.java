package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity;

import java.io.Serializable;

/**
 * This class is a entityDTO for object SOData.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 02:19:05 PM 2019
 */
public class SOData implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine serviceOrderRequests. */
	private ServiceOrderRequests serviceOrderRequests;

	/**
	 * Instantiates a new SO data.
	 */
	public SOData() {
	}

	/**
	 * Gets the service order requests.
	 *
	 * @return the service order requests
	 */
	public ServiceOrderRequests getServiceOrderRequests() {
		return serviceOrderRequests;
	}

	/**
	 * Sets the service order requests.
	 *
	 * @param serviceOrderRequests the new service order requests
	 */
	public void setServiceOrderRequests(ServiceOrderRequests serviceOrderRequests) {
		this.serviceOrderRequests = serviceOrderRequests;
	}

}
