package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request;

import java.io.Serializable;

public class SOData implements Serializable {

	private static final long serialVersionUID = 1L;

	private ServiceOrderRequests ServiceOrderRequests;

	public SOData() {
	}

	public ServiceOrderRequests getServiceOrderRequests() {
		return ServiceOrderRequests;
	}

	public void setServiceOrderRequests(ServiceOrderRequests serviceOrderRequests) {
		this.ServiceOrderRequests = serviceOrderRequests;
	}
	
	
}
