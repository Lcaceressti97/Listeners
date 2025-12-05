package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request;

import java.io.Serializable;

public class ServiceChangeRequest implements Serializable {

	private static final long serialVersionUID = 1L;

	private String AlternateSubscriberKey;
	private String NewAlternateSubscriberKey;
	private String Operation;
	private String SubscriberKey;
    private String Refresh;
    private String NewSubscriberKey;
	private RequiredServices RequiredServices;
	private ModifiedServices ModifiedServices;

	private ServiceChangeRequest() {

	}

	public String getAlternateSubscriberKey() {
		return AlternateSubscriberKey;
	}

	public void setAlternateSubscriberKey(String alternateSubscriberKey) {
		AlternateSubscriberKey = alternateSubscriberKey;
	}

	public String getOperation() {
		return Operation;
	}

	public void setOperation(String operation) {
		this.Operation = operation;
	}

	public String getSubscriberKey() {
		return SubscriberKey;
	}

	public void setSubscriberKey(String subscriberKey) {
		SubscriberKey = subscriberKey;
	}

	public RequiredServices getRequiredServices() {
		return RequiredServices;
	}

	public void setRequiredServices(RequiredServices RequiredServices) {
		this.RequiredServices = RequiredServices;
	}

	public String getRefresh() {
		return Refresh;
	}

	public void setRefresh(String refresh) {
		Refresh = refresh;
	}

	public ModifiedServices getModifiedServices() {
		return ModifiedServices;
	}

	public void setModifiedServices(ModifiedServices modifiedServices) {
		this.ModifiedServices = modifiedServices;
	}

	public String getNewAlternateSubscriberKey() {
		return NewAlternateSubscriberKey;
	}

	public void setNewAlternateSubscriberKey(String newAlternateSubscriberKey) {
		NewAlternateSubscriberKey = newAlternateSubscriberKey;
	}
	
	public String getNewSubscriberKey() {
		return NewSubscriberKey;
	}

	/**
	 * Sets the new subscriber key.
	 *
	 * @param newSubscriberKey the new new subscriber key
	 */
	public void setNewSubscriberKey(String newSubscriberKey) {
		NewSubscriberKey = newSubscriberKey;
	}

}
