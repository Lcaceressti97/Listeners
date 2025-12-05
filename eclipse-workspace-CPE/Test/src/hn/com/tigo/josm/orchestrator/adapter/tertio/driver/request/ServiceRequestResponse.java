package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request;

import java.io.Serializable;


public class ServiceRequestResponse implements Serializable {

	private static final long serialVersionUID = 1L;

	private ServiceRequest ServiceRequest;

	public ServiceRequestResponse() {
	}

	public ServiceRequest getServiceRequest() {
		return ServiceRequest;
	}

	public void setServiceRequest(ServiceRequest serviceRequest) {
		this.ServiceRequest = serviceRequest;
	}
	
}
