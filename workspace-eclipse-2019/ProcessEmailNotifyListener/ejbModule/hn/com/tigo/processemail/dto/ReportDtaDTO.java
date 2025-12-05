package hn.com.tigo.processemail.dto;

public class ReportDtaDTO extends DTO{

	private String identify;
	private String primaryIdentity;
	private String name;
	private String billmedium;
	private String notifyPrint;
	private String errorPrint;
	private String fileNameDta;
	public String getIdentify() {
		return identify;
	}
	public void setIdentify(String identify) {
		this.identify = identify;
	}
	public String getPrimaryIdentity() {
		return primaryIdentity;
	}
	public void setPrimaryIdentity(String primaryIdentity) {
		this.primaryIdentity = primaryIdentity;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getBillmedium() {
		return billmedium;
	}
	public void setBillmedium(String billmedium) {
		this.billmedium = billmedium;
	}
	public String getNotifyPrint() {
		return notifyPrint;
	}
	public void setNotifyPrint(String notifyPrint) {
		this.notifyPrint = notifyPrint;
	}
	public String getErrorPrint() {
		return errorPrint;
	}
	public void setErrorPrint(String errorPrint) {
		this.errorPrint = errorPrint;
	}
	public String getFileNameDta() {
		return fileNameDta;
	}
	public void setFileNameDta(String fileNameDta) {
		this.fileNameDta = fileNameDta;
	}
	
	
}
