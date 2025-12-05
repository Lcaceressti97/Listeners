package hn.com.tigo.josm.orchestrator.driver.home.model;

public class UninstallOrderRequest {

	private BasicRequest basicRequest;

	private Additionals additionals;

	public void setBasicRequest(BasicRequest basicRequest) {
		this.basicRequest = basicRequest;
	}

	public BasicRequest getBasicRequest() {
		return this.basicRequest;
	}

	public void setAdditionals(Additionals additionals) {
		this.additionals = additionals;
	}

	public Additionals getAdditionals() {
		return this.additionals;
	}

}
