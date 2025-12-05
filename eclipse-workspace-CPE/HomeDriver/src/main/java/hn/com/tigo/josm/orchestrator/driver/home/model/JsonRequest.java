package hn.com.tigo.josm.orchestrator.driver.home.model;

public class JsonRequest {

	private CreateOrderRequest CreateOrderRequest;
	
	private CloseOrderRequest CloseOrderRequest;
	
	private CancelOrderRequest CancelOrderRequest;
	
	private UninstallOrderRequest UninstallOrderRequest;

	public void setCreateOrderRequest(CreateOrderRequest CreateOrderRequest) {
		this.CreateOrderRequest = CreateOrderRequest;
	}

	public CreateOrderRequest getCreateOrderRequest() {
		return this.CreateOrderRequest;
	}

	public CloseOrderRequest getCloseOrderRequest() {
		return CloseOrderRequest;
	}

	public void setCloseOrderRequest(CloseOrderRequest closeOrderRequest) {
		CloseOrderRequest = closeOrderRequest;
	}

	public CancelOrderRequest getCancelOrderRequest() {
		return CancelOrderRequest;
	}

	public void setCancelOrderRequest(CancelOrderRequest cancelOrderRequest) {
		CancelOrderRequest = cancelOrderRequest;
	}

	public UninstallOrderRequest getUninstallOrderRequest() {
		return UninstallOrderRequest;
	}

	public void setUninstallOrderRequest(UninstallOrderRequest uninstallOrderRequest) {
		UninstallOrderRequest = uninstallOrderRequest;
	}
	
	
}
