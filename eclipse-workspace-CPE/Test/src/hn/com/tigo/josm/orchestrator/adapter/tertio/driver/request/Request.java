package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request;

import java.io.Serializable;

public class Request implements Serializable{

	private static final long serialVersionUID = 1L;

	private String OrderType;
	private String TransactionId; 
	private String SequenceNumber;
	private ApplicationKeyValues ApplicationKeyValues;
	private ServiceChangeRequest ServiceChangeRequest;
	private ActionRequest ActionRequest;
	public Request() {
	}
	public String getOrderType() {
		return OrderType;
	}
	public void setOrderType(String orderType) {
		this.OrderType = orderType;
	}
	public ApplicationKeyValues getApplicationKeyValues() {
		return ApplicationKeyValues;
	}
	public void setApplicationKeyValues(ApplicationKeyValues applicationKeyValues) {
		this.ApplicationKeyValues = applicationKeyValues;
	}
	public ServiceChangeRequest getServiceChangeRequest() {
		return ServiceChangeRequest;
	}
	public void setServiceChangeRequest(ServiceChangeRequest serviceChangeRequest) {
		this.ServiceChangeRequest = serviceChangeRequest;
	}
	public String getTransactionId() {
		return TransactionId;
	}
	public void setTransactionId(String transactionId) {
		this.TransactionId = transactionId;
	}
	public String getSequenceNumber() {
		return SequenceNumber;
	}
	public void setSequenceNumber(String sequenceNumber) {
		this.SequenceNumber = sequenceNumber;
	}
	public ActionRequest getActionRequest() {
		return ActionRequest;
	}
	public void setActionRequest(ActionRequest actionRequest) {
		this.ActionRequest = actionRequest;
	}
	
	
}
