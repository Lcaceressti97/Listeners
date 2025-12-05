package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request;

import java.io.Serializable;

public class ServiceOrderRequests implements Serializable{

	private static final long serialVersionUID = 1L;

	private String NumberOfRecords;
	private Request Request;
	public ServiceOrderRequests() {
	}
	public String getNumberOfRecords() {
		return NumberOfRecords;
	}
	public void setNumberOfRecords(String numberOfRecords) {
		this.NumberOfRecords = numberOfRecords;
	}
	public Request getRequest() {
		return Request;
	}
	public void setRequest(Request request) {
		this.Request = request;
	}
	
	
}
