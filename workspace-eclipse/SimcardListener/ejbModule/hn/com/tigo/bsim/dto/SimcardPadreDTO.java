package hn.com.tigo.bsim.dto;


public class SimcardPadreDTO extends DTO {

	private long id;

	private String fileName;

	private String orderDate;

	private String customerName;

	private String quantity;

	private String type;

	private String artWork;

	private String profile;

	private String batch;

	private String transportKey;

	private String simReference;

	private String graphRef;

	private String imsi;

	private String serNB;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(String orderDate) {
		this.orderDate = orderDate;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getQuantity() {
		return quantity;
	}

	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getArtWork() {
		return artWork;
	}

	public void setArtWork(String artWork) {
		this.artWork = artWork;
	}

	public String getProfile() {
		return profile;
	}

	public void setProfile(String profile) {
		this.profile = profile;
	}

	public String getBatch() {
		return batch;
	}

	public void setBatch(String batch) {
		this.batch = batch;
	}

	public String getTransportKey() {
		return transportKey;
	}

	public void setTransportKey(String transportKey) {
		this.transportKey = transportKey;
	}

	public String getSimReference() {
		return simReference;
	}

	public void setSimReference(String simReference) {
		this.simReference = simReference;
	}

	public String getGraphRef() {
		return graphRef;
	}

	public void setGraphRef(String graphRef) {
		this.graphRef = graphRef;
	}

	public String getImsi() {
		return imsi;
	}

	public void setImsi(String imsi) {
		this.imsi = imsi;
	}

	public String getSerNB() {
		return serNB;
	}

	public void setSerNB(String serNB) {
		this.serNB = serNB;
	}

}
