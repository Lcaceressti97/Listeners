package hn.com.tigo.bsim.dto;

import java.util.Date;

public class SimcardOrderControlDTO extends DTO {

	private long id;

	private long idSupplier;

	private String supplierName;

	private Long noOrder;

	private String userName;

	private String customerName;

	private String initialImsi;

	private String initialIccd;

	private Long orderQuantity;

	private String fileName;

	private String orderFile;

	private String orderDetailFile;

	private Date createdDate;

	private String customer;

	private String hlr;

	private String batch;

	private String key;

	private String type;

	private String art;

	private String graphic;

	private String model;

	private String versionSize;

	private String status;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public long getIdSupplier() {
		return idSupplier;
	}

	public void setIdSupplier(long idSupplier) {
		this.idSupplier = idSupplier;
	}

	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	public Long getNoOrder() {
		return noOrder;
	}

	public void setNoOrder(Long noOrder) {
		this.noOrder = noOrder;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getInitialImsi() {
		return initialImsi;
	}

	public void setInitialImsi(String initialImsi) {
		this.initialImsi = initialImsi;
	}

	public String getInitialIccd() {
		return initialIccd;
	}

	public void setInitialIccd(String initialIccd) {
		this.initialIccd = initialIccd;
	}

	public Long getOrderQuantity() {
		return orderQuantity;
	}

	public void setOrderQuantity(Long orderQuantity) {
		this.orderQuantity = orderQuantity;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getOrderFile() {
		return orderFile;
	}

	public void setOrderFile(String orderFile) {
		this.orderFile = orderFile;
	}

	public String getOrderDetailFile() {
		return orderDetailFile;
	}

	public void setOrderDetailFile(String orderDetailFile) {
		this.orderDetailFile = orderDetailFile;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getHlr() {
		return hlr;
	}

	public void setHlr(String hlr) {
		this.hlr = hlr;
	}

	public String getBatch() {
		return batch;
	}

	public void setBatch(String batch) {
		this.batch = batch;
	}

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getArt() {
		return art;
	}

	public void setArt(String art) {
		this.art = art;
	}

	public String getGraphic() {
		return graphic;
	}

	public void setGraphic(String graphic) {
		this.graphic = graphic;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getVersionSize() {
		return versionSize;
	}

	public void setVersionSize(String versionSize) {
		this.versionSize = versionSize;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
