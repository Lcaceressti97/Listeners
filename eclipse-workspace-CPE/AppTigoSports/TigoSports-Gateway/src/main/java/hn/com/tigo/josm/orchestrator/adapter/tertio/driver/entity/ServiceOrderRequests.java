package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity;

import java.io.Serializable;

/**
 * This class is a entityDTO for object ServiceOrderRequests.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 02:16:17 PM 2019
 */
public class ServiceOrderRequests implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine numberOfRecords. */
	private String numberOfRecords;
	
	/** Attribute that determine request. */
	private Request request;

	/**
	 * Instantiates a new service order requests.
	 */
	public ServiceOrderRequests() {
	}

	/**
	 * Gets the number of records.
	 *
	 * @return the number of records
	 */
	public String getNumberOfRecords() {
		return numberOfRecords;
	}

	/**
	 * Sets the number of records.
	 *
	 * @param numberOfRecords the new number of records
	 */
	public void setNumberOfRecords(String numberOfRecords) {
		this.numberOfRecords = numberOfRecords;
	}

	/**
	 * Gets the request.
	 *
	 * @return the request
	 */
	public Request getRequest() {
		return request;
	}

	/**
	 * Sets the request.
	 *
	 * @param request the new request
	 */
	public void setRequest(Request request) {
		this.request = request;
	}

}
