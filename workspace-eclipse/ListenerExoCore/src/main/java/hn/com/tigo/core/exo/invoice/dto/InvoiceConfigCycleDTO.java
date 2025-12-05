package hn.com.tigo.core.exo.invoice.dto;


/**
 * Invoice Config Cycle Model.
 *
 * @author Laurent G. Cáceres <mailto:laurent.caceres@baas.hn />
 * @version 1.0.0
 * @see
 * @since 12-09-2022
 */
public class InvoiceConfigCycleDTO extends DTO{
	
	/** Attribute that determine id. */
	private long id;
	/** Attribute that determine cycle. */
	private String cycle;

	/** Attribute that determine status. */
	private long status;

	/** Attribute that determine description. */
	private String description;
	
	/** Attribute that determine description. */
	private int active_status_account;
	
	/** Attribute that determine description. */
	private int active_status_account_unifed;
	
	/** Attribute the sand Longinus. */
	private String notify_event_management;
	
	/**
	 * Instantiates a new Config Cycle Model model.
	 */
	public InvoiceConfigCycleDTO() {
	}

	/**
	 * @return the id
	 */
	public long getId() {
		return id;
	}

	/**
	 * @param id the id to set
	 */
	public void setId(long id) {
		this.id = id;
	}

	/**
	 * @return the cycle
	 */
	public String getCycle() {
		return cycle;
	}

	/**
	 * @param cycle the cycle to set
	 */
	public void setCycle(String cycle) {
		this.cycle = cycle;
	}

	/**
	 * @return the status
	 */
	public long getStatus() {
		return status;
	}

	/**
	 * @param description the description to set
	 */
	public void setStatus(long status) {
		this.status = status;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param description the description to set
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	public int getActive_status_account() {
		return active_status_account;
	}

	public void setActive_status_account(int active_status_account) {
		this.active_status_account = active_status_account;
	}

	public int getActive_status_account_unifed() {
		return active_status_account_unifed;
	}

	public void setActive_status_account_unifed(int active_status_account_unifed) {
		this.active_status_account_unifed = active_status_account_unifed;
	}

	public String getNotify_event_management() {
		return notify_event_management;
	}

	public void setNotify_event_management(String notify_event_management) {
		this.notify_event_management = notify_event_management;
	}
	
}
