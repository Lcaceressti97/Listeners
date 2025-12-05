package hn.com.tigo.decommissioning.dto;

import java.util.Date;

/**
 * This class is responsible for mapping the MooringBilling obtained from the
 * database.
 *
 * @author Laurent G. Caceres
 * @version 1.0.0
 * @since 20/02/2024
 */
public class MooringDTO extends DTO {

	private Long id;

	private Long idMooringBilling;

	private String customerAccount;

	private String serviceAccount;

	private String billingAccount;

	private String subscriberId;

	private String userName;

	private Date dateOfEntry;

	private String checkInTime;

	private String unmooringUser;

	private Date unmooringDate;

	private Long mooringStatus;

	private Date create;

	/**
	 * Instantiates a new parameters model.
	 */
	public MooringDTO() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getIdMooringBilling() {
		return idMooringBilling;
	}

	public void setIdMooringBilling(Long idMooringBilling) {
		this.idMooringBilling = idMooringBilling;
	}

	public String getCustomerAccount() {
		return customerAccount;
	}

	public void setCustomerAccount(String customerAccount) {
		this.customerAccount = customerAccount;
	}

	public String getServiceAccount() {
		return serviceAccount;
	}

	public void setServiceAccount(String serviceAccount) {
		this.serviceAccount = serviceAccount;
	}

	public String getBillingAccount() {
		return billingAccount;
	}

	public void setBillingAccount(String billingAccount) {
		this.billingAccount = billingAccount;
	}

	public String getSubscriberId() {
		return subscriberId;
	}

	public void setSubscriberId(String subscriberId) {
		this.subscriberId = subscriberId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public Date getDateOfEntry() {
		return dateOfEntry;
	}

	public void setDateOfEntry(Date dateOfEntry) {
		this.dateOfEntry = dateOfEntry;
	}

	public String getCheckInTime() {
		return checkInTime;
	}

	public void setCheckInTime(String checkInTime) {
		this.checkInTime = checkInTime;
	}

	public String getUnmooringUser() {
		return unmooringUser;
	}

	public void setUnmooringUser(String unmooringUser) {
		this.unmooringUser = unmooringUser;
	}

	public Date getUnmooringDate() {
		return unmooringDate;
	}

	public void setUnmooringDate(Date unmooringDate) {
		this.unmooringDate = unmooringDate;
	}

	public Long getMooringStatus() {
		return mooringStatus;
	}

	public void setMooringStatus(Long mooringStatus) {
		this.mooringStatus = mooringStatus;
	}

	public Date getCreate() {
		return create;
	}

	public void setCreate(Date create) {
		this.create = create;
	}

}
