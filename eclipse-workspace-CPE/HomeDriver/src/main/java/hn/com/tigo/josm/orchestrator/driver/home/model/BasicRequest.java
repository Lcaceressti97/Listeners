package hn.com.tigo.josm.orchestrator.driver.home.model;

public class BasicRequest {

	private String externalApplicationID;

	private String externalTransactionID;

	private String utiReference;

	public void setExternalApplicationID(String externalApplicationID) {
		this.externalApplicationID = externalApplicationID;
	}

	public String getExternalApplicationID() {
		return this.externalApplicationID;
	}

	public void setExternalTransactionID(String externalTransactionID) {
		this.externalTransactionID = externalTransactionID;
	}

	public String getExternalTransactionID() {
		return this.externalTransactionID;
	}

	public void setUtiReference(String utiReference) {
		this.utiReference = utiReference;
	}

	public String getUtiReference() {
		return this.utiReference;
	}

}
