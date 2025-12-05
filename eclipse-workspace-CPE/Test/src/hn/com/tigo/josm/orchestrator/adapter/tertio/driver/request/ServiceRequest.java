package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request;

import java.io.Serializable;

public class ServiceRequest implements Serializable{

	private static final long serialVersionUID = 1L;

	private String ServiceOrderType;
	private String TransactionId;
	private ApplicationKeys ApplicationKeys;
	private String Priority;
	private String SuspendSeq;
	
	private String Recovery;
	
	private String RegionName;
	
	private String ReceivedTimestamp;
	private SOData SOData;
	public ServiceRequest() {
	}
	public String getServiceOrderType() {
		return ServiceOrderType;
	}
	public void setServiceOrderType(String serviceOrderType) {
		this.ServiceOrderType = serviceOrderType;
	}
	public String getTransactionId() {
		return TransactionId;
	}
	public void setTransactionId(String transactionId) {
		this.TransactionId = transactionId;
	}
	public ApplicationKeys getApplicationKeys() {
		return ApplicationKeys;
	}
	public void setApplicationKeys(ApplicationKeys applicationKeys) {
		ApplicationKeys = applicationKeys;
	}
	public String getPriority() {
		return Priority;
	}
	public void setPriority(String priority) {
		Priority = priority;
	}
	public SOData getsOData() {
		return SOData;
	}
	public void setsOData(SOData sOData) {
		this.SOData = sOData;
	}
	public String getSuspendSeq() {
		return SuspendSeq;
	}
	public void setSuspendSeq(String suspendSeq) {
		SuspendSeq = suspendSeq;
	}
	public String getRecovery() {
		return Recovery;
	}
	public void setRecovery(String recovery) {
		Recovery = recovery;
	}
	public String getRegionName() {
		return RegionName;
	}
	public void setRegionName(String regionName) {
		RegionName = regionName;
	}
	public String getReceivedTimestamp() {
		return ReceivedTimestamp;
	}
	public void setReceivedTimestamp(String receivedTimestamp) {
		ReceivedTimestamp = receivedTimestamp;
	}
	
}
