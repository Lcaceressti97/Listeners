package hn.com.tigo.printInvoice.dto;

public class NotifyPrintInvoiceDTO extends DTO{
	private String uuid;
	private int idProcess;
	private int status;
	private int type;
	private String emails;
	private String error;
	public String getUuid() {
		return uuid;
	}
	public void setUuid(String uuid) {
		this.uuid = uuid;
	}
	public int getIdProcess() {
		return idProcess;
	}
	public void setIdProcess(int idProcess) {
		this.idProcess = idProcess;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public String getEmails() {
		return emails;
	}
	public void setEmails(String emails) {
		this.emails = emails;
	}
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}
	public int getType() {
		return type;
	}
	public void setType(int type) {
		this.type = type;
	}
}
