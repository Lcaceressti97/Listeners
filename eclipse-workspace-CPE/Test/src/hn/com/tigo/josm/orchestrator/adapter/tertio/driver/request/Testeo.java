package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request;

import java.io.Serializable;

public class Testeo implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private ServiceRequestResponse ServiceRequestResponse;

	public Testeo() {
	}

	public ServiceRequestResponse getServiceRequestResponse() {
		return ServiceRequestResponse;
	}

	public void setServiceRequestResponse(ServiceRequestResponse serviceRequestResponse) {
		ServiceRequestResponse = serviceRequestResponse;
	}
}
