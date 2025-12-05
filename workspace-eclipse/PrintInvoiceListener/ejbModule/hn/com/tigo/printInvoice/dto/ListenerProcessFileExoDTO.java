package hn.com.tigo.printInvoice.dto;

import java.util.Date;

/**
 * ListenerProcessFileExoModel.
 *
 * @author Laurent G. Caceres
 * @version 1.0.0
 * @see
 * @since 07-24-202
 */
public class ListenerProcessFileExoDTO extends DTO {

	private long id;

	private Date dateInit;

	private Date dateEnd;

	private String path;

	private long status;

	private Date createdDate;

	private Date processDate;

	private String cycle;

	private long recurrent;

	private String company;

	private long countFile;

	private long automaticProcess;

	private String createdBy;

	/**
	 * Instantiates a new Listener Process File Exo model.
	 */
	public ListenerProcessFileExoDTO() {
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public Date getDateInit() {
		return dateInit;
	}

	public void setDateInit(Date dateInit) {
		this.dateInit = dateInit;
	}

	public Date getDateEnd() {
		return dateEnd;
	}

	public void setDateEnd(Date dateEnd) {
		this.dateEnd = dateEnd;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	public long getStatus() {
		return status;
	}

	public void setStatus(long status) {
		this.status = status;
	}

	public Date getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	public Date getProcessDate() {
		return processDate;
	}

	public void setProcessDate(Date processDate) {
		this.processDate = processDate;
	}

	public String getCycle() {
		return cycle;
	}

	public void setCycle(String cycle) {
		this.cycle = cycle;
	}

	public long getRecurrent() {
		return recurrent;
	}

	public void setRecurrent(long recurrent) {
		this.recurrent = recurrent;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public long getCountFile() {
		return countFile;
	}

	public void setCountFile(long countFile) {
		this.countFile = countFile;
	}

	public long getAutomaticProcess() {
		return automaticProcess;
	}

	public void setAutomaticProcess(long automaticProcess) {
		this.automaticProcess = automaticProcess;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

}
