package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity;

import java.io.Serializable;

/**
 * This class is a entityDTO for object ServiceOrderRequests.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 06:03:28 PM 2019
 */
public class ServiceOrderRequests implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine NumberOfRecords. */
	private String NumberOfRecords;
	
	/** Attribute that determine Request. */
	private Request Request;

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
		return NumberOfRecords;
	}

	/**
	 * Sets the number of records.
	 *
	 * @param numberOfRecords the new number of records
	 */
	public void setNumberOfRecords(String numberOfRecords) {
		this.NumberOfRecords = numberOfRecords;
	}

	/**
	 * Gets the request.
	 *
	 * @return the request
	 */
	public Request getRequest() {
		return Request;
	}

	/**
	 * Sets the request.
	 *
	 * @param request the new request
	 */
	public void setRequest(Request request) {
		this.Request = request;
	}

}
