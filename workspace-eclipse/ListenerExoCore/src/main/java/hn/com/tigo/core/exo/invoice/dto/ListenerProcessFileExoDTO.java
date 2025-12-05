package hn.com.tigo.core.exo.invoice.dto;

import java.util.Date;

/**
 * ListenerProcessFileExoDTO.
 *
 * @author Leonardo Vijil <mailto:lvijil@hngsystems.com />
 * @version 1.0.0
 * @see
 * @since 02-23-2021 10:16:06 AM 2021
 */
public class ListenerProcessFileExoDTO extends DTO {

	/** Attribute that determine id. */
	private long id;
	
	/** Attribute that determine dateInit. */
	private Date dateInit;
	
	/** Attribute that determine dateEnd. */
	private Date dateEnd;

	/** Attribute that determine path. */
	private String path;

	/** Attribute that determine status. */
	private long status;

	/** Attribute that determine createdDate. */
	private Date createdDate;
	
	/** Attribute that determine processDate. */
	private Date processDate;
	
	private String cycle;
	
	private String company;
	
	private long recurrent;
	
	private String notifyJson;
	
	private long countFiles;
	
	private long automaticProcess;

	/**
	 * Instantiates a new Listener Process File model.
	 */
	public ListenerProcessFileExoDTO() {
	}

	/**
	 * @return the id
	 */
	public final long getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public final void setId(long id) {
		this.id = id;
	}

	/**
	 * @return the dateInit
	 */
	public final Date getDateInit() {
		return dateInit;
	}

	/**
	 * @param dateInit the dateInit to set
	 */
	public final void setDateInit(Date dateInit) {
		this.dateInit = dateInit;
	}

	/**
	 * @return the dateEnd
	 */
	public final Date getDateEnd() {
		return dateEnd;
	}

	/**
	 * @param dateEnd the dateEnd to set
	 */
	public final void setDateEnd(Date dateEnd) {
		this.dateEnd = dateEnd;
	}


	/**
	 * @return the path
	 */
	public final String getPath() {
		return path;
	}

	/**
	 * @param path the path to set
	 */
	public final void setPath(String path) {
		this.path = path;
	}

	/**
	 * @return the status
	 */
	public final long getStatus() {
		return status;
	}

	/**
	 * @param status the status to set
	 */
	public final void setStatus(long status) {
		this.status = status;
	}

	/**
	 * @return the createdDate
	 */
	public final Date getCreatedDate() {
		return createdDate;
	}

	/**
	 * @param createdDate the createdDate to set
	 */
	public final void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	/**
	 * @return the processDate
	 */
	public final Date getProcessDate() {
		return processDate;
	}

	/**
	 * @param processDate the processDate to set
	 */
	public final void setProcessDate(Date processDate) {
		this.processDate = processDate;
	}

	/**
	 * @return the cycle
	 */
	public final String getCycle() {
		return cycle;
	}

	/**
	 * @param cycle the cycle to set
	 */
	public final void setCycle(String cycle) {
		this.cycle = cycle;
	}

	/**
	 * @return the company
	 */
	public final String getCompany() {
		return company;
	}

	/**
	 * @param company the company to set
	 */
	public final void setCompany(String company) {
		this.company = company;
	}

	/**
	 * @return the recurrent
	 */
	public final long getRecurrent() {
		return recurrent;
	}

	/**
	 * @param recurrent the recurrent to set
	 */
	public final void setRecurrent(long recurrent) {
		this.recurrent = recurrent;
	}

	/**
	 * @return the notifyJson
	 */
	public final String getNotifyJson() {
		return notifyJson;
	}

	/**
	 * @param notifyJson the notifyJson to set
	 */
	public final void setNotifyJson(String notifyJson) {
		this.notifyJson = notifyJson;
	}

	/**
	 * @return the countFiles
	 */
	public final long getCountFiles() {
		return countFiles;
	}

	/**
	 * @param countFiles the countFiles to set
	 */
	public final void setCountFiles(long countFiles) {
		this.countFiles = countFiles;
	}

	/**
	 * @return the automaticProcess
	 */
	public final long getAutomaticProcess() {
		return automaticProcess;
	}

	/**
	 * @param automaticProcess the automaticProcess to set
	 */
	public final void setAutomaticProcess(long automaticProcess) {
		this.automaticProcess = automaticProcess;
	}
	
	

}
