package hn.com.tigo.printInvoice.dto;

public class InvoiceProcessPrintListDTO extends DTO {
	private String id;
	private long type_;
	private long status;
	private long idProcess;
	private String billType;
	private String createdBy;
	private long reprocess;
	private long report;
	private String cycle;
	private String accountCategory;
	private String routeId;
	private String groupName;
	private String client;
	private Long countFiles;
	private String error;
	public long getType_() {
		return type_;
	}
	public void setType_(long type_) {
		this.type_ = type_;
	}
	public long getStatus() {
		return status;
	}
	public void setStatus(long status) {
		this.status = status;
	}
	public long getIdProcess() {
		return idProcess;
	}
	public void setIdProcess(long idProcess) {
		this.idProcess = idProcess;
	}
	public String getBillType() {
		return billType;
	}
	public void setBillType(String billType) {
		this.billType = billType;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public long getReprocess() {
		return reprocess;
	}
	public void setReprocess(long reprocess) {
		this.reprocess = reprocess;
	}
	public long getReport() {
		return report;
	}
	public void setReport(long report) {
		this.report = report;
	}
	public String getCycle() {
		return cycle;
	}
	public void setCycle(String cycle) {
		this.cycle = cycle;
	}
	public final String getAccountCategory() {
		return accountCategory;
	}
	public final void setAccountCategory(String accountCategory) {
		this.accountCategory = accountCategory;
	}
	public String getRouteId() {
		return routeId;
	}
	public void setRouteId(String routeId) {
		this.routeId = routeId;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getGroupName() {
		return groupName;
	}
	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}
	public String getClient() {
		return client;
	}
	public void setClient(String client) {
		this.client = client;
	}
	public Long getCountFiles() {
		return countFiles;
	}
	public void setCountFiles(Long countFiles) {
		this.countFiles = countFiles;
	}
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}
}
