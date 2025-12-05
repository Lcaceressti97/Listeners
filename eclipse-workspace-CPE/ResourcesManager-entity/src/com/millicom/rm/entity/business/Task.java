/*

 * Classname: Task.java
 * @version 3/04/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.entity.business;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.PostLoad;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import org.apache.commons.lang.StringUtils;

import com.millicom.rm.api.entity.EntityBase;
import com.millicom.rm.api.enums.EnumWorkOrderRegistrationType;
import com.millicom.rm.entity.annotation.Bundle;
import com.millicom.rm.entity.enums.EnumPriority;

/**
 * The Class Task.
 */
@Entity
@Table(name = "RM_TASK")
public class Task extends EntityBase implements Serializable {

    /**
     * The Constant serialVersionUID.
     */
    private static final long serialVersionUID = 1L;

    /**
     * The id.
     */
    @Id
    @SequenceGenerator(name = "TASK_ID", sequenceName = "SEQ_TASK", allocationSize = 1, initialValue = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TASK_ID")
    private Long id;

    /**
     * The key.
     */
    @Column(name = "KEY", nullable = true)
    private Long key;

    /**
     * The appointment finish.
     */
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "APPOINTMENT_FINISH")
    private Date appointmentFinish;

    /**
     * The appointment start.
     */
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "APPOINTMENT_START")
    private Date appointmentStart;

    /**
     * The binary data.
     */
    @Column(name = "BINARY_DATA", length = 256)
    private String binaryData;

    /**
     * The calendar.
     */
    @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
    @JoinColumn(name = "CALENDAR_ID", nullable = false)
    private Calendar calendar;

    /**
     * The call id.
     */
    @Column(name = "CALL_ID", nullable = false, length = 64)
    @Bundle(label = "bundle.task.callId", columnOrder = "1")
    private String callId;

    /**
     * The cancellation date.
     */
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CANCELLATION_DATE")
    private Date cancellationDate;

    /**
     * The cancellation reason.
     */
    @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
    @JoinColumn(name = "CANCELLATION_REASON")
    private ClosingReason cancellationReason;

    /**
     * The city.
     */
    @Column(name = "CITY", length = 64)
    private String city;

    /**
     * The city sub division.
     */
    @Column(name = "CITY_SUB_DIVISION", length = 64)
    private String citySubDivision;

    /**
     * The comment.
     */
    @Column(name = "COMMENT_TASK", length = 256)
    private String comment;

    /**
     * The confirmation date.
     */
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CONFIRMATION_DATE")
    private Date confirmationDate;

    /**
     * The contact date.
     */
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CONTACT_DATE")
    private Date contactDate;

    /**
     * The contact name.
     */
    @Column(name = "CONTACT_NAME", length = 128)
    private String contactName;

    /**
     * The contact phone number.
     */
    @Column(name = "CONTACT_PHONE_NUMBER", length = 64)
    private String contactPhoneNumber;

    /**
     * The contract type.
     */
    @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
    @JoinColumn(name = "CONTRACT_TYPE")
    @Bundle(label="bundle.task.contractType",field="name",columnOrder="22")
    private ContractType contractType;

    /**
     * The country.
     */
    @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
    @JoinColumn(name = "COUNTRY_ID", nullable = false)
    private Country country;

    /**
     * The critical.
     */
    @Column(name = "CRITICAL")
    private Boolean critical;

    /**
     * The customer.
     */
    @Column(name = "CUSTOMER", length = 255)
    @Bundle(label = "bundle.task.customer", columnOrder = "7")
    private String customer;

    /**
     * The customer email.
     */
    @Column(name = "CUSTOMER_EMAIL", length = 64)
    private String customerEmail;

    /**
     * The customer reference.
     */
    @Column(name = "CUSTOMER_REFERENCE", length = 64)
    private String customerReference;

    /**
     * The description.
     */
    @Column(name = "DESCRIPTION", length = 800)
    private String description;

    /**
     * The dispatch date.
     */
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DISPATCH_DATE")
    private Date dispatchDate;

    /**
     * The display date.
     */
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DISPLAY_DATE")
    private Date displayDate;

    /**
     * The display status.
     */
    @Column(name = "DISPLAY_STATUS", length = 50)
    private String displayStatus;

    /**
     * The district.
     */
    @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
    @JoinColumn(name = "DISTRICT", nullable = false)
    @Bundle(label = "bundle.task.district", field = "name", columnOrder = "6")
    private District district;

    /**
     * The due date.
     */
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DUE_DATE")
    private Date dueDate;

    /**
     * The duration.
     */
    
    @Column(name = "DURATION", nullable = false)
    @Bundle(label="bundle.task.effortTime",field="name",columnOrder="17")
    private Integer duration;

    /**
     * The early start.
     */
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "EARLY_START")
    private Date earlyStart;

    /**
     * The engineer type.
     */
    @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
    @JoinColumn(name = "ENGINEER_TYPE")
    private EngineerType engineerType;

    /**
     * The external ref id.
     */
    @Column(name = "EXTERNAL_REF_ID", length = 128)
    private String externalRefId;

    /**
     * The gis data source.
     */
    @Column(name = "GIS_DATA_SOURCE")
    private Double gisDataSource;

    /**
     * The in jeopardy.
     */
    @Column(name = "IN_JEOPARDY")
    private Boolean inJeopardy;

    /**
     * The incomplete reason.
     */
    @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
    @JoinColumn(name = "INCOMPLETE_REASON")
    private ClosingReason incompleteReason;

    /**
     * The is appointment.
     */
    @Column(name = "IS_APPOINTMENT")
    private Boolean isAppointment;

    /**
     * The is bundled.
     */
    @Column(name = "IS_BUNDLED")
    private Boolean isBundled;

    /**
     * The is crew task.
     */
    @Column(name = "IS_CREW_TASK")
    private Boolean isCrewTask;

    /**
     * The is manually bundled.
     */
    @Column(name = "IS_MANUALLY_BUNDLED")
    private Boolean isManuallyBundled;

    /**
     * The is mega task.
     */
    @Column(name = "IS_MEGA_TASK")
    private Boolean isMegaTask;

    /**
     * The is scheduled.
     */
    @Column(name = "IS_SCHEDULED")
    private Boolean isScheduled;

    /**
     * The jeopardy state.
     */
    @Column(name = "JEOPARDY_STATE")
    private Long jeopardyState;

    /**
     * The late start.
     */
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "LATE_START")
    private Date lateStart;

    /**
     * The latitude.
     */
    @Column(name = "LATITUDE")
    private Double latitude;

    /**
     * The longitude.
     */
    @Column(name = "LONGITUDE")
    private Double longitude;

    /**
     * The mc billing account info.
     */
    @Column(name = "MC_BILLING_ACCOUNT_INFO", length = 200)
    private String mcBillingAccountInfo;

    /**
     * The mc comment.
     */
    @Column(name = "MC_COMMENT", length = 400)
    private String mcComment;

    /**
     * The mc connection data.
     */
    @Column(name = "MC_CONNECTION_DATA", length = 256)
    private String mcConnectionData;

    /**
     * The mc contact email.
     */
    @Column(name = "MC_CONTACT_EMAIL", length = 100)
    private String mcContactEmail;

    /**
     * The mc customer code.
     */
    @Column(name = "MC_CUSTOMER_CODE", length = 30)
    @Bundle(label = "bundle.task.mcCustomerCode", columnOrder = "8")
    private String mcCustomerCode;

    /**
     * The mc customer phone number.
     */
    @Column(name = "MC_CUSTOMER_PHONE_NUMBER", length = 64)
    private String mcCustomerPhoneNumber;

    /**
     * The mc saldo pending.
     */
    @Column(name = "MC_SALDO_PENDING", length = 15)
    private String mcSaldoPending;

    /**
     * The mc work package description.
     */
    @Column(name = "MC_WORK_PACKAGE_DESCRIPTION", length = 800)
    private String mcWorkPackageDescription;

    /**
     * The mega task pure duration.
     */
    @Column(name = "MEGA_TASK_PURE_DURATION")
    private Integer megaTaskPureDuration;

    /**
     * The number.
     */
    @Column(name = "NUMBER_TASK", nullable = false)
    private Integer number;

    /**
     * The number required engineers.
     */
    @Column(name = "NUMBER_REQUIRED_ENGINEERS", nullable = false)
    private Integer numberRequiredEngineers;

    /**
     * The on site date.
     */
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ON_SITE_DATE")
    private Date onSiteDate;

    /**
     * The open date.
     */
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "OPEN_DATE")
    @Bundle(label = "bundle.task.openDate", columnOrder = "10")
    private Date openDate;

    /**
     * The pinned.
     */
    @Column(name = "PINNED")
    private Boolean pinned;

    /**
     * The post code.
     */
    @Column(name = "POST_CODE", length = 64)
    private String postCode;

    /**
     * The priority.
     */
    @Column(name = "PRIORITY")
    private Integer priority;

    /**
     * The region.
     */
    @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
    @JoinColumn(name = "REGION", nullable = false)
    private Region region;

    /**
     * The rejected date.
     */
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "REJECTED_DATE")
    private Date rejectedDate;

    /**
     * The rejection reason.
     */
    @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
    @JoinColumn(name = "REJECTION_REASON")
    private ClosingReason rejectionReason;

    /**
     * The required crew size.
     */
    @Column(name = "REQUIRED_CREW_SIZE")
    private Integer requiredCrewSize;

    /**
     * The revision.
     */
    @Column(name = "REVISION")
    private Integer revision;

    /**
     * The schedule date.
     */
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "SCHEDULE_DATE")
    private Date scheduleDate;

    /**
     * The signature.
     */
    @Column(name = "SIGNATURE", length = 128)
    private String signature;

    /**
     * The state.
     */
    @Column(name = "STATE", length = 50)
    private String state;

    /**
     * The state subdivision.
     */
    @Column(name = "STATE_SUBDIVISION", length = 50)
    private String stateSubdivision;

    /**
     * The street.
     */
    @Column(name = "STREET", length = 200, nullable = false)
    private String street;

    /**
     * The task status.
     */
    @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
    @JoinColumn(name = "TASK_STATUS", nullable = false)
    @Bundle(label = "bundle.task.taskStatus", field = "name", columnOrder = "3")
    private TaskStatus taskStatus;

    /**
     * The task status context.
     */
    @Column(name = "TASK_STATUS_CONTEXT")
    private Integer taskStatusContext;

    /**
     * The task type.
     */
    @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
    @JoinColumn(name = "TASK_TYPE", nullable = false)
    @Bundle(label = "bundle.task.taskType", field = "name", columnOrder = "4")
    private TaskType taskType;

    /**
     * The task type category.
     */
    @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH)
    @JoinColumn(name = "TASK_TYPE_CATEGORY", nullable = false)
    @Bundle(label = "bundle.task.taskTypeCategory", field = "name", columnOrder = "5")
    private TaskTypeCategory taskTypeCategory;

    /**
     * The custom seal.
     */
    @Column(name = "MC_CUSTOMS_SEAL", length = 255)
    @Bundle(label = "bundle.task.customSeal", field = "name", columnOrder = "12")
    private String customSeal;

    /**
     * The coil code1.
     */
    @Column(name = "CODE_BOBINA1", length = 255)
    @Bundle(label = "bundle.task.coilCode1", field = "name", columnOrder = "13")
    private String coilCode1;

    /**
     * The coil code2.
     */
    @Column(name = "CODE_BOBINA2", length = 255)
    @Bundle(label = "bundle.task.coilCode2", field = "name", columnOrder = "14")
    private String coilCode2;

    /**
     * The resgitration type.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "REGISTRATION_TYPE")
    private EnumWorkOrderRegistrationType resgitrationType;

    @Column(name = "MC_SERVICES_SIGNATURE", length = 256)
    private String mcServicesSignature;
    
    /**
     * The engineer assigment.
     */
    @Transient
    private String engineerAssigment;

    /**
     * The priority label.
     */
    @Transient
    private String priorityLabel;

    /**
     * The priority message.
     */
    @Transient
    @Bundle(label = "bundle.task.priorityLabel", field = "name", columnOrder = "2")
    private String priorityMessage;

    /**
     * The latitude label.
     */
    @Transient
    private Integer latitudeLabel;

    /**
     * The longitude label.
     */
    @Transient
    private Integer longitudeLabel;

    /**
     * The assignment start.
     */
    @Transient
    private Date assignmentStart;

    /**
     * The solution reason.
     */
    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.REFRESH, targetEntity = ClosingReason.class)
    @JoinColumn(name = "SOLUTION_REASON", nullable = false)
    private ClosingReason solutionReason;

    /**
     * The last assignment engineer id.
     */
    @Column(name = "LAST_ASSIGNMENT_ENGINEER_ID")
    private Long lastAssignmentEngineerId;

    /**
     * The display assignment engineer.
     */
    @Bundle(label = "bundle.task.engineerAssigment", field = "name", columnOrder = "9")
    @Column(name = "DISPLAY_ASSIGNMENT_ENGINEER")
    private String displayAssignmentEngineer;

    /**
     * The display assignment start.
     */
    @Bundle(label = "bundle.task.assignmentStart", field = "name", columnOrder = "11")
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DISPLAY_ASSIGNMENT_START")
    private Date displayAssignmentStart;

    /**
     * The display assignment finish.
     */
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DISPLAY_ASSIGNMENT_FINISH")
    private Date displayAssignmentFinish;

    /**
     * The last status update.
     */
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "LAST_STATUS_UPDATE")
    private Date lastStatusUpdate;

    /*
     * The plate field
     */
    @Column(name = "MC_PLACA")
    @Bundle(label="bundle.task.mcPlaca",field="name",columnOrder="18" )
    private String mcPlaca;

    /*
     * The Field comment engineer
     */
    @Column(name = "FIELD_COMMENT_ENG")
    @Lob
    @Bundle(label="bundle.task.fieldCommentEng",field="name",columnOrder="20")
    private String fieldCommentEng;

    /*
     * The customer identity number
     */
    @Column(name = "MC_CUSTOMER_IDENTITY_NUMBER")
    @Bundle(label="bundle.task.mcCustomerIdentityNumber",field="name",columnOrder="21")
    private Long mcCustomerIdentityNumber;

    /*
     * The sign contract.
     */
    @Column(name = "SIGN_CONTRACT")
    @Bundle(label = "bundle.task.signContract", field = "name", columnOrder = "15")
    private Boolean signContract;

    /*
     * The customer site info.
     */
    @Column(name = "MC_INFO_CUSTOMER_SITE")
    private String mcInfoCustomerSite;

    /*
     * The building Site.
     */
    @Column(name = "MC_BUILDING_TYPE")
    @Bundle(label = "bundle.task.buildingType", field = "name", columnOrder = "19")
    private String mcBuildingType;
    /*
     * The MC BOCA field
     */
    @Column(name = "MC_BOCA",length = 64)
    @Bundle(label = "bundle.task.mcBoca", field = "name", columnOrder = "16")
    private String mcBoca;

    /**
     * Instantiates a new task.
     */
    public Task() {
    }

    /**
     * Sets the valuesl post.
     */
    @PostLoad
    public void setValueslPost() {

	if (displayAssignmentStart != null) {
	    assignmentStart = displayAssignmentStart;
	}

	if (StringUtils.isNotEmpty(displayAssignmentEngineer)) {
	    engineerAssigment = displayAssignmentEngineer;
	}

	if (priority != null) {

	    setPriorityMessage(EnumPriority.getLabelByValue(priority));

	    if (priority.intValue() == EnumPriority.HIGHEST.getValue()) {
		setPriorityLabel(EnumPriority.HIGHEST.getLabel());

	    }
	    if (priority.intValue() == EnumPriority.HIGH.getValue()) {
		setPriorityLabel(EnumPriority.HIGH.getLabel());
	    }
	    if (priority.intValue() == EnumPriority.MEDIUM.getValue()) {
		setPriorityLabel(EnumPriority.MEDIUM.getLabel());
	    }
	    if (priority.intValue() == EnumPriority.LOW.getValue()) {
		setPriorityLabel(EnumPriority.LOW.getLabel());
	    }
	}

	if (latitude != null) {
	    latitudeLabel = latitude.intValue();
	}

	if (longitude != null) {
	    longitudeLabel = longitude.intValue();
	}

    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.api.entity.EntityBase#getId()
     */
    @Override
    public Long getId() {
	return id;
    }

    /**
     * Sets the attribute that determine id.
     *
     * @param id
     *            the new attribute that determine id
     */
    public void setId(Long id) {
	this.id = id;
    }

    /**
     * Gets the key from Click.
     *
     * @return the key from Click
     */
    public Long getKey() {
	return key;
    }

    /**
     * Sets the key from Click.
     *
     * @param key
     *            the new key from Click
     */
    public void setKey(Long key) {
	this.key = key;
    }

    /**
     * Gets the attribute that determine appointmentFinish.
     *
     * @return the attribute that determine appointmentFinish
     */
    public Date getAppointmentFinish() {
	return appointmentFinish;
    }

    /**
     * Sets the attribute that determine appointmentFinish.
     *
     * @param appointmentFinish
     *            the new attribute that determine appointmentFinish
     */
    public void setAppointmentFinish(Date appointmentFinish) {
	this.appointmentFinish = appointmentFinish;
    }

    /**
     * Gets the attribute that determine appointmentStart.
     *
     * @return the attribute that determine appointmentStart
     */
    public Date getAppointmentStart() {
	return appointmentStart;
    }

    /**
     * Sets the attribute that determine appointmentStart.
     *
     * @param appointmentStart
     *            the new attribute that determine appointmentStart
     */
    public void setAppointmentStart(Date appointmentStart) {
	this.appointmentStart = appointmentStart;
    }

    /**
     * Gets the attribute that determine binaryData.
     *
     * @return the attribute that determine binaryData
     */
    public String getBinaryData() {
	return binaryData;
    }

    /**
     * Sets the attribute that determine binaryData.
     *
     * @param binaryData
     *            the new attribute that determine binaryData
     */
    public void setBinaryData(String binaryData) {
	this.binaryData = binaryData;
    }

    /**
     * Gets the attribute that determine calendar.
     *
     * @return the attribute that determine calendar
     */
    public Calendar getCalendar() {
	return calendar;
    }

    /**
     * Sets the attribute that determine calendar.
     *
     * @param calendar
     *            the new attribute that determine calendar
     */
    public void setCalendar(Calendar calendar) {
	this.calendar = calendar;
    }

    /**
     * Gets the attribute that determine callId.
     *
     * @return the attribute that determine callId
     */
    public String getCallId() {
	return callId;
    }

    /**
     * Sets the attribute that determine callId.
     *
     * @param callId
     *            the new attribute that determine callId
     */
    public void setCallId(String callId) {
	this.callId = callId;
    }

    /**
     * Gets the attribute that determine cancellationDate.
     *
     * @return the attribute that determine cancellationDate
     */
    public Date getCancellationDate() {
	return cancellationDate;
    }

    /**
     * Sets the attribute that determine cancellationDate.
     *
     * @param cancellationDate
     *            the new attribute that determine cancellationDate
     */
    public void setCancellationDate(Date cancellationDate) {
	this.cancellationDate = cancellationDate;
    }

    /**
     * Gets the attribute that determine cancellationReason.
     *
     * @return the attribute that determine cancellationReason
     */
    public ClosingReason getCancellationReason() {
	return cancellationReason;
    }

    /**
     * Sets the attribute that determine cancellationReason.
     *
     * @param cancellationReason
     *            the new attribute that determine cancellationReason
     */
    public void setCancellationReason(ClosingReason cancellationReason) {
	this.cancellationReason = cancellationReason;
    }

    /**
     * Gets the attribute that determine city.
     *
     * @return the attribute that determine city
     */
    public String getCity() {
	return city;
    }

    /**
     * Sets the attribute that determine city.
     *
     * @param city
     *            the new attribute that determine city
     */
    public void setCity(String city) {
	this.city = city;
    }

    /**
     * Gets the attribute that determine citySubDivision.
     *
     * @return the attribute that determine citySubDivision
     */
    public String getCitySubDivision() {
	return citySubDivision;
    }

    /**
     * Sets the attribute that determine citySubDivision.
     *
     * @param citySubDivision
     *            the new attribute that determine citySubDivision
     */
    public void setCitySubDivision(String citySubDivision) {
	this.citySubDivision = citySubDivision;
    }

    /**
     * Gets the attribute that determine comment.
     *
     * @return the attribute that determine comment
     */
    public String getComment() {
	return comment;
    }

    /**
     * Sets the attribute that determine comment.
     *
     * @param comment
     *            the new attribute that determine comment
     */
    public void setComment(String comment) {
	this.comment = comment;
    }

    /**
     * Gets the attribute that determine confirmationDate.
     *
     * @return the attribute that determine confirmationDate
     */
    public Date getConfirmationDate() {
	return confirmationDate;
    }

    /**
     * Sets the attribute that determine confirmationDate.
     *
     * @param confirmationDate
     *            the new attribute that determine confirmationDate
     */
    public void setConfirmationDate(Date confirmationDate) {
	this.confirmationDate = confirmationDate;
    }

    /**
     * Gets the attribute that determine contactDate.
     *
     * @return the attribute that determine contactDate
     */
    public Date getContactDate() {
	return contactDate;
    }

    /**
     * Sets the attribute that determine contactDate.
     *
     * @param contactDate
     *            the new attribute that determine contactDate
     */
    public void setContactDate(Date contactDate) {
	this.contactDate = contactDate;
    }

    /**
     * Gets the attribute that determine contactName.
     *
     * @return the attribute that determine contactName
     */
    public String getContactName() {
	return contactName;
    }

    /**
     * Sets the attribute that determine contactName.
     *
     * @param contactName
     *            the new attribute that determine contactName
     */
    public void setContactName(String contactName) {
	this.contactName = contactName;
    }

    /**
     * Gets the attribute that determine contactPhoneNumber.
     *
     * @return the attribute that determine contactPhoneNumber
     */
    public String getContactPhoneNumber() {
	return contactPhoneNumber;
    }

    /**
     * Sets the attribute that determine contactPhoneNumber.
     *
     * @param contactPhoneNumber
     *            the new attribute that determine contactPhoneNumber
     */
    public void setContactPhoneNumber(String contactPhoneNumber) {
	this.contactPhoneNumber = contactPhoneNumber;
    }

    /**
     * Gets the attribute that determine contractType.
     *
     * @return the attribute that determine contractType
     */
    public ContractType getContractType() {
	return contractType;
    }

    /**
     * Sets the attribute that determine contractType.
     *
     * @param contractType
     *            the new attribute that determine contractType
     */
    public void setContractType(ContractType contractType) {
	this.contractType = contractType;
    }

    /**
     * Gets the attribute that determine country.
     *
     * @return the attribute that determine country
     */
    public Country getCountry() {
	return country;
    }

    /**
     * Sets the attribute that determine country.
     *
     * @param country
     *            the new attribute that determine country
     */
    public void setCountry(Country country) {
	this.country = country;
    }

    /**
     * Gets the attribute that determine critical.
     *
     * @return the attribute that determine critical
     */
    public Boolean getCritical() {
	return critical;
    }

    /**
     * Sets the attribute that determine critical.
     *
     * @param critical
     *            the new attribute that determine critical
     */
    public void setCritical(Boolean critical) {
	this.critical = critical;
    }

    /**
     * Gets the attribute that determine customer.
     *
     * @return the attribute that determine customer
     */
    public String getCustomer() {
	return customer;
    }

    /**
     * Sets the attribute that determine customer.
     *
     * @param customer
     *            the new attribute that determine customer
     */
    public void setCustomer(String customer) {
	this.customer = customer;
    }

    /**
     * Gets the attribute that determine customerEmail.
     *
     * @return the attribute that determine customerEmail
     */
    public String getCustomerEmail() {
	return customerEmail;
    }

    /**
     * Sets the attribute that determine customerEmail.
     *
     * @param customerEmail
     *            the new attribute that determine customerEmail
     */
    public void setCustomerEmail(String customerEmail) {
	this.customerEmail = customerEmail;
    }

    /**
     * Gets the attribute that determine customerReference.
     *
     * @return the attribute that determine customerReference
     */
    public String getCustomerReference() {
	return customerReference;
    }

    /**
     * Sets the attribute that determine customerReference.
     *
     * @param customerReference
     *            the new attribute that determine customerReference
     */
    public void setCustomerReference(String customerReference) {
	this.customerReference = customerReference;
    }

    /**
     * Gets the attribute that determine description.
     *
     * @return the attribute that determine description
     */
    public String getDescription() {
	return description;
    }

    /**
     * Sets the attribute that determine description.
     *
     * @param description
     *            the new attribute that determine description
     */
    public void setDescription(String description) {
	this.description = description;
    }

    /**
     * Gets the attribute that determine dispatchDate.
     *
     * @return the attribute that determine dispatchDate
     */
    public Date getDispatchDate() {
	return dispatchDate;
    }

    /**
     * Sets the attribute that determine dispatchDate.
     *
     * @param dispatchDate
     *            the new attribute that determine dispatchDate
     */
    public void setDispatchDate(Date dispatchDate) {
	this.dispatchDate = dispatchDate;
    }

    /**
     * Gets the attribute that determine displayDate.
     *
     * @return the attribute that determine displayDate
     */
    public Date getDisplayDate() {
	return displayDate;
    }

    /**
     * Sets the attribute that determine displayDate.
     *
     * @param displayDate
     *            the new attribute that determine displayDate
     */
    public void setDisplayDate(Date displayDate) {
	this.displayDate = displayDate;
    }

    /**
     * Gets the attribute that determine displayStatus.
     *
     * @return the attribute that determine displayStatus
     */
    public String getDisplayStatus() {
	return displayStatus;
    }

    /**
     * Sets the attribute that determine displayStatus.
     *
     * @param displayStatus
     *            the new attribute that determine displayStatus
     */
    public void setDisplayStatus(String displayStatus) {
	this.displayStatus = displayStatus;
    }

    /**
     * Gets the attribute that determine district.
     *
     * @return the attribute that determine district
     */
    public District getDistrict() {
	return district;
    }

    /**
     * Sets the attribute that determine district.
     *
     * @param district
     *            the new attribute that determine district
     */
    public void setDistrict(District district) {
	this.district = district;
    }

    /**
     * Gets the attribute that determine dueDate.
     *
     * @return the attribute that determine dueDate
     */
    public Date getDueDate() {
	return dueDate;
    }

    /**
     * Sets the attribute that determine dueDate.
     *
     * @param dueDate
     *            the new attribute that determine dueDate
     */
    public void setDueDate(Date dueDate) {
	this.dueDate = dueDate;
    }

    /**
     * Gets the attribute that determine duration.
     *
     * @return the attribute that determine duration
     */
    public Integer getDuration() {
	return duration;
    }

    /**
     * Sets the attribute that determine duration.
     *
     * @param duration
     *            the new attribute that determine duration
     */
    public void setDuration(Integer duration) {
	this.duration = duration;
    }

    /**
     * Gets the attribute that determine earlyStart.
     *
     * @return the attribute that determine earlyStart
     */
    public Date getEarlyStart() {
	return earlyStart;
    }

    /**
     * Sets the attribute that determine earlyStart.
     *
     * @param earlyStart
     *            the new attribute that determine earlyStart
     */
    public void setEarlyStart(Date earlyStart) {
	this.earlyStart = earlyStart;
    }

    /**
     * Gets the attribute that determine engineerType.
     *
     * @return the attribute that determine engineerType
     */
    public EngineerType getEngineerType() {
	return engineerType;
    }

    /**
     * Sets the attribute that determine engineerType.
     *
     * @param engineerType
     *            the new attribute that determine engineerType
     */
    public void setEngineerType(EngineerType engineerType) {
	this.engineerType = engineerType;
    }

    /**
     * Gets the attribute that determine externalRefId.
     *
     * @return the attribute that determine externalRefId
     */
    public String getExternalRefId() {
	return externalRefId;
    }

    /**
     * Sets the attribute that determine externalRefId.
     *
     * @param externalRefId
     *            the new attribute that determine externalRefId
     */
    public void setExternalRefId(String externalRefId) {
	this.externalRefId = externalRefId;
    }

    /**
     * Gets the attribute that determine gisDataSource.
     *
     * @return the attribute that determine gisDataSource
     */
    public Double getGisDataSource() {
	return gisDataSource;
    }

    /**
     * Sets the attribute that determine gisDataSource.
     *
     * @param gisDataSource
     *            the new attribute that determine gisDataSource
     */
    public void setGisDataSource(Double gisDataSource) {
	this.gisDataSource = gisDataSource;
    }

    /**
     * Gets the attribute that determine inJeopardy.
     *
     * @return the attribute that determine inJeopardy
     */
    public Boolean getInJeopardy() {
	return inJeopardy;
    }

    /**
     * Sets the attribute that determine inJeopardy.
     *
     * @param inJeopardy
     *            the new attribute that determine inJeopardy
     */
    public void setInJeopardy(Boolean inJeopardy) {
	this.inJeopardy = inJeopardy;
    }

    /**
     * Gets the attribute that determine incompleteReason.
     *
     * @return the attribute that determine incompleteReason
     */
    public ClosingReason getIncompleteReason() {
	return incompleteReason;
    }

    /**
     * Sets the attribute that determine incompleteReason.
     *
     * @param incompleteReason
     *            the new attribute that determine incompleteReason
     */
    public void setIncompleteReason(ClosingReason incompleteReason) {
	this.incompleteReason = incompleteReason;
    }

    /**
     * Gets the attribute that determine isAppointment.
     *
     * @return the attribute that determine isAppointment
     */
    public Boolean getIsAppointment() {
	return isAppointment;
    }

    /**
     * Sets the attribute that determine isAppointment.
     *
     * @param isAppointment
     *            the new attribute that determine isAppointment
     */
    public void setIsAppointment(Boolean isAppointment) {
	this.isAppointment = isAppointment;
    }

    /**
     * Gets the attribute that determine isBundled.
     *
     * @return the attribute that determine isBundled
     */
    public Boolean getIsBundled() {
	return isBundled;
    }

    /**
     * Sets the attribute that determine isBundled.
     *
     * @param isBundled
     *            the new attribute that determine isBundled
     */
    public void setIsBundled(Boolean isBundled) {
	this.isBundled = isBundled;
    }

    /**
     * Gets the attribute that determine isCrewTask.
     *
     * @return the attribute that determine isCrewTask
     */
    public Boolean getIsCrewTask() {
	return isCrewTask;
    }

    /**
     * Sets the attribute that determine isCrewTask.
     *
     * @param isCrewTask
     *            the new attribute that determine isCrewTask
     */
    public void setIsCrewTask(Boolean isCrewTask) {
	this.isCrewTask = isCrewTask;
    }

    /**
     * Gets the attribute that determine isManuallyBundled.
     *
     * @return the attribute that determine isManuallyBundled
     */
    public Boolean getIsManuallyBundled() {
	return isManuallyBundled;
    }

    /**
     * Sets the attribute that determine isManuallyBundled.
     *
     * @param isManuallyBundled
     *            the new attribute that determine isManuallyBundled
     */
    public void setIsManuallyBundled(Boolean isManuallyBundled) {
	this.isManuallyBundled = isManuallyBundled;
    }

    /**
     * Gets the attribute that determine isMegaTask.
     *
     * @return the attribute that determine isMegaTask
     */
    public Boolean getIsMegaTask() {
	return isMegaTask;
    }

    /**
     * Sets the attribute that determine isMegaTask.
     *
     * @param isMegaTask
     *            the new attribute that determine isMegaTask
     */
    public void setIsMegaTask(Boolean isMegaTask) {
	this.isMegaTask = isMegaTask;
    }

    /**
     * Gets the attribute that determine isScheduled.
     *
     * @return the attribute that determine isScheduled
     */
    public Boolean getIsScheduled() {
	return isScheduled;
    }

    /**
     * Sets the attribute that determine isScheduled.
     *
     * @param isScheduled
     *            the new attribute that determine isScheduled
     */
    public void setIsScheduled(Boolean isScheduled) {
	this.isScheduled = isScheduled;
    }

    /**
     * Gets the attribute that determine jeopardyState.
     *
     * @return the attribute that determine jeopardyState
     */
    public Long getJeopardyState() {
	return jeopardyState;
    }

    /**
     * Sets the attribute that determine jeopardyState.
     *
     * @param jeopardyState
     *            the new attribute that determine jeopardyState
     */
    public void setJeopardyState(Long jeopardyState) {
	this.jeopardyState = jeopardyState;
    }

    /**
     * Gets the attribute that determine lateStart.
     *
     * @return the attribute that determine lateStart
     */
    public Date getLateStart() {
	return lateStart;
    }

    /**
     * Sets the attribute that determine lateStart.
     *
     * @param lateStart
     *            the new attribute that determine lateStart
     */
    public void setLateStart(Date lateStart) {
	this.lateStart = lateStart;
    }

    /**
     * Gets the attribute that determine latitude.
     *
     * @return the attribute that determine latitude
     */
    public Double getLatitude() {
	return latitude;
    }

    /**
     * Sets the attribute that determine latitude.
     *
     * @param latitude
     *            the new attribute that determine latitude
     */
    public void setLatitude(Double latitude) {
	this.latitude = latitude;
    }

    /**
     * Gets the attribute that determine longitude.
     *
     * @return the attribute that determine longitude
     */
    public Double getLongitude() {
	return longitude;
    }

    /**
     * Sets the attribute that determine longitude.
     *
     * @param longitude
     *            the new attribute that determine longitude
     */
    public void setLongitude(Double longitude) {
	this.longitude = longitude;
    }

    /**
     * Gets the attribute that determine mcBillingAccountInfo.
     *
     * @return the attribute that determine mcBillingAccountInfo
     */
    public String getMcBillingAccountInfo() {
	return mcBillingAccountInfo;
    }

    /**
     * Sets the attribute that determine mcBillingAccountInfo.
     *
     * @param mcBillingAccountInfo
     *            the new attribute that determine mcBillingAccountInfo
     */
    public void setMcBillingAccountInfo(String mcBillingAccountInfo) {
	this.mcBillingAccountInfo = mcBillingAccountInfo;
    }

    /**
     * Gets the attribute that determine mcComment.
     *
     * @return the attribute that determine mcComment
     */
    public String getMcComment() {
	return mcComment;
    }

    /**
     * Sets the attribute that determine mcComment.
     *
     * @param mcComment
     *            the new attribute that determine mcComment
     */
    public void setMcComment(String mcComment) {
	this.mcComment = mcComment;
    }

    /**
     * Gets the attribute that determine mcConnectionData.
     *
     * @return the attribute that determine mcConnectionData
     */
    public String getMcConnectionData() {
	return mcConnectionData;
    }

    /**
     * Sets the attribute that determine mcConnectionData.
     *
     * @param mcConnectionData
     *            the new attribute that determine mcConnectionData
     */
    public void setMcConnectionData(String mcConnectionData) {
	this.mcConnectionData = mcConnectionData;
    }

    /**
     * Gets the attribute that determine mcContactEmail.
     *
     * @return the attribute that determine mcContactEmail
     */
    public String getMcContactEmail() {
	return mcContactEmail;
    }

    /**
     * Sets the attribute that determine mcContactEmail.
     *
     * @param mcContactEmail
     *            the new attribute that determine mcContactEmail
     */
    public void setMcContactEmail(String mcContactEmail) {
	this.mcContactEmail = mcContactEmail;
    }

    /**
     * Gets the attribute that determine mcCustomerCode.
     *
     * @return the attribute that determine mcCustomerCode
     */
    public String getMcCustomerCode() {
	return mcCustomerCode;
    }

    /**
     * Sets the attribute that determine mcCustomerCode.
     *
     * @param mcCustomerCode
     *            the new attribute that determine mcCustomerCode
     */
    public void setMcCustomerCode(String mcCustomerCode) {
	this.mcCustomerCode = mcCustomerCode;
    }

    /**
     * Gets the attribute that determine mcCustomerPhoneNumber.
     *
     * @return the attribute that determine mcCustomerPhoneNumber
     */
    public String getMcCustomerPhoneNumber() {
	return mcCustomerPhoneNumber;
    }

    /**
     * Sets the attribute that determine mcCustomerPhoneNumber.
     *
     * @param mcCustomerPhoneNumber
     *            the new attribute that determine mcCustomerPhoneNumber
     */
    public void setMcCustomerPhoneNumber(String mcCustomerPhoneNumber) {
	this.mcCustomerPhoneNumber = mcCustomerPhoneNumber;
    }

    /**
     * Gets the attribute that determine mcSaldoPending.
     *
     * @return the attribute that determine mcSaldoPending
     */
    public String getMcSaldoPending() {
	return mcSaldoPending;
    }

    /**
     * Sets the attribute that determine mcSaldoPending.
     *
     * @param mcSaldoPending
     *            the new attribute that determine mcSaldoPending
     */
    public void setMcSaldoPending(String mcSaldoPending) {
	this.mcSaldoPending = mcSaldoPending;
    }

    /**
     * Gets the attribute that determine mcWorkPackageDescription.
     *
     * @return the attribute that determine mcWorkPackageDescription
     */
    public String getMcWorkPackageDescription() {
	return mcWorkPackageDescription;
    }

    /**
     * Sets the attribute that determine mcWorkPackageDescription.
     *
     * @param mcWorkPackageDescription
     *            the new attribute that determine mcWorkPackageDescription
     */
    public void setMcWorkPackageDescription(String mcWorkPackageDescription) {
	this.mcWorkPackageDescription = mcWorkPackageDescription;
    }

    /**
     * Gets the attribute that determine megaTaskPureDuration.
     *
     * @return the attribute that determine megaTaskPureDuration
     */
    public Integer getMegaTaskPureDuration() {
	return megaTaskPureDuration;
    }

    /**
     * Sets the attribute that determine megaTaskPureDuration.
     *
     * @param megaTaskPureDuration
     *            the new attribute that determine megaTaskPureDuration
     */
    public void setMegaTaskPureDuration(Integer megaTaskPureDuration) {
	this.megaTaskPureDuration = megaTaskPureDuration;
    }

    /**
     * Gets the attribute that determine number.
     *
     * @return the attribute that determine number
     */
    public Integer getNumber() {
	return number;
    }

    /**
     * Sets the attribute that determine number.
     *
     * @param number
     *            the new attribute that determine number
     */
    public void setNumber(Integer number) {
	this.number = number;
    }

    /**
     * Gets the attribute that determine numberRequiredEngineers.
     *
     * @return the attribute that determine numberRequiredEngineers
     */
    public Integer getNumberRequiredEngineers() {
	return numberRequiredEngineers;
    }

    /**
     * Sets the attribute that determine numberRequiredEngineers.
     *
     * @param numberRequiredEngineers
     *            the new attribute that determine numberRequiredEngineers
     */
    public void setNumberRequiredEngineers(Integer numberRequiredEngineers) {
	this.numberRequiredEngineers = numberRequiredEngineers;
    }

    /**
     * Gets the attribute that determine onSiteDate.
     *
     * @return the attribute that determine onSiteDate
     */
    public Date getOnSiteDate() {
	return onSiteDate;
    }

    /**
     * Sets the attribute that determine onSiteDate.
     *
     * @param onSiteDate
     *            the new attribute that determine onSiteDate
     */
    public void setOnSiteDate(Date onSiteDate) {
	this.onSiteDate = onSiteDate;
    }

    /**
     * Gets the attribute that determine openDate.
     *
     * @return the attribute that determine openDate
     */
    public Date getOpenDate() {
	return openDate;
    }

    /**
     * Sets the attribute that determine openDate.
     *
     * @param openDate
     *            the new attribute that determine openDate
     */
    public void setOpenDate(Date openDate) {
	this.openDate = openDate;
    }

    /**
     * Gets the attribute that determine pinned.
     *
     * @return the attribute that determine pinned
     */
    public Boolean getPinned() {
	return pinned;
    }

    /**
     * Sets the attribute that determine pinned.
     *
     * @param pinned
     *            the new attribute that determine pinned
     */
    public void setPinned(Boolean pinned) {
	this.pinned = pinned;
    }

    /**
     * Gets the attribute that determine postCode.
     *
     * @return the attribute that determine postCode
     */
    public String getPostCode() {
	return postCode;
    }

    /**
     * Sets the attribute that determine postCode.
     *
     * @param postCode
     *            the new attribute that determine postCode
     */
    public void setPostCode(String postCode) {
	this.postCode = postCode;
    }

    /**
     * Gets the attribute that determine priority.
     *
     * @return the attribute that determine priority
     */
    public Integer getPriority() {
	return priority;
    }

    /**
     * Sets the attribute that determine priority.
     *
     * @param priority
     *            the new attribute that determine priority
     */
    public void setPriority(Integer priority) {
	this.priority = priority;
    }

    /**
     * Gets the attribute that determine region.
     *
     * @return the attribute that determine region
     */
    public Region getRegion() {
	return region;
    }

    /**
     * Sets the attribute that determine region.
     *
     * @param region
     *            the new attribute that determine region
     */
    public void setRegion(Region region) {
	this.region = region;
    }

    /**
     * Gets the attribute that determine rejectedDate.
     *
     * @return the attribute that determine rejectedDate
     */
    public Date getRejectedDate() {
	return rejectedDate;
    }

    /**
     * Sets the attribute that determine rejectedDate.
     *
     * @param rejectedDate
     *            the new attribute that determine rejectedDate
     */
    public void setRejectedDate(Date rejectedDate) {
	this.rejectedDate = rejectedDate;
    }

    /**
     * Gets the attribute that determine rejectionReason.
     *
     * @return the attribute that determine rejectionReason
     */
    public ClosingReason getRejectionReason() {
	return rejectionReason;
    }

    /**
     * Sets the attribute that determine rejectionReason.
     *
     * @param rejectionReason
     *            the new attribute that determine rejectionReason
     */
    public void setRejectionReason(ClosingReason rejectionReason) {
	this.rejectionReason = rejectionReason;
    }

    /**
     * Gets the attribute that determine requiredCrewSize.
     *
     * @return the attribute that determine requiredCrewSize
     */
    public Integer getRequiredCrewSize() {
	return requiredCrewSize;
    }

    /**
     * Sets the attribute that determine requiredCrewSize.
     *
     * @param requiredCrewSize
     *            the new attribute that determine requiredCrewSize
     */
    public void setRequiredCrewSize(Integer requiredCrewSize) {
	this.requiredCrewSize = requiredCrewSize;
    }

    /**
     * Gets the attribute that determine revision.
     *
     * @return the attribute that determine revision
     */
    public Integer getRevision() {
	return revision;
    }

    /**
     * Sets the attribute that determine revision.
     *
     * @param revision
     *            the new attribute that determine revision
     */
    public void setRevision(Integer revision) {
	this.revision = revision;
    }

    /**
     * Gets the attribute that determine scheduleDate.
     *
     * @return the attribute that determine scheduleDate
     */
    public Date getScheduleDate() {
	return scheduleDate;
    }

    /**
     * Sets the attribute that determine scheduleDate.
     *
     * @param scheduleDate
     *            the new attribute that determine scheduleDate
     */
    public void setScheduleDate(Date scheduleDate) {
	this.scheduleDate = scheduleDate;
    }

    /**
     * Gets the attribute that determine signature.
     *
     * @return the attribute that determine signature
     */
    public String getSignature() {
	return signature;
    }

    /**
     * Sets the attribute that determine signature.
     *
     * @param signature
     *            the new attribute that determine signature
     */
    public void setSignature(String signature) {
	this.signature = signature;
    }

    /**
     * Gets the attribute that determine state.
     *
     * @return the attribute that determine state
     */
    public String getState() {
	return state;
    }

    /**
     * Sets the attribute that determine state.
     *
     * @param state
     *            the new attribute that determine state
     */
    public void setState(String state) {
	this.state = state;
    }

    /**
     * Gets the attribute that determine stateSubdivision.
     *
     * @return the attribute that determine stateSubdivision
     */
    public String getStateSubdivision() {
	return stateSubdivision;
    }

    /**
     * Sets the attribute that determine stateSubdivision.
     *
     * @param stateSubdivision
     *            the new attribute that determine stateSubdivision
     */
    public void setStateSubdivision(String stateSubdivision) {
	this.stateSubdivision = stateSubdivision;
    }

    /**
     * Gets the attribute that determine street.
     *
     * @return the attribute that determine street
     */
    public String getStreet() {
	return street;
    }

    /**
     * Sets the attribute that determine street.
     *
     * @param street
     *            the new attribute that determine street
     */
    public void setStreet(String street) {
	this.street = street;
    }

    /**
     * Gets the attribute that determine taskStatus.
     *
     * @return the attribute that determine taskStatus
     */
    public TaskStatus getTaskStatus() {
	return taskStatus;
    }

    /**
     * Sets the attribute that determine taskStatus.
     *
     * @param taskStatus
     *            the new attribute that determine taskStatus
     */
    public void setTaskStatus(TaskStatus taskStatus) {
	this.taskStatus = taskStatus;
    }

    /**
     * Gets the attribute that determine taskStatusContext.
     *
     * @return the attribute that determine taskStatusContext
     */
    public Integer getTaskStatusContext() {
	return taskStatusContext;
    }

    /**
     * Sets the attribute that determine taskStatusContext.
     *
     * @param taskStatusContext
     *            the new attribute that determine taskStatusContext
     */
    public void setTaskStatusContext(Integer taskStatusContext) {
	this.taskStatusContext = taskStatusContext;
    }

    /**
     * Gets the attribute that determine taskType.
     *
     * @return the attribute that determine taskType
     */
    public TaskType getTaskType() {
	return taskType;
    }

    /**
     * Sets the attribute that determine taskType.
     *
     * @param taskType
     *            the new attribute that determine taskType
     */
    public void setTaskType(TaskType taskType) {
	this.taskType = taskType;
    }

    /**
     * Gets the attribute that determine taskTypeCategory.
     *
     * @return the attribute that determine taskTypeCategory
     */
    public TaskTypeCategory getTaskTypeCategory() {
	return taskTypeCategory;
    }

    /**
     * Sets the attribute that determine taskTypeCategory.
     *
     * @param taskTypeCategory
     *            the new attribute that determine taskTypeCategory
     */
    public void setTaskTypeCategory(TaskTypeCategory taskTypeCategory) {
	this.taskTypeCategory = taskTypeCategory;
    }

    /**
     * Gets the attribute that determine engineerAssigment.
     *
     * @return the attribute that determine engineerAssigment
     */
    public String getEngineerAssigment() {
	return engineerAssigment;
    }

    /**
     * Sets the attribute that determine engineerAssigment.
     *
     * @param engineerAssigment
     *            the new attribute that determine engineerAssigment
     */
    public void setEngineerAssigment(String engineerAssigment) {
	this.engineerAssigment = engineerAssigment;
    }

    /**
     * Gets the attribute that determine priorityLabel.
     *
     * @return the attribute that determine priorityLabel
     */
    public String getPriorityLabel() {
	return priorityLabel;
    }

    /**
     * Sets the attribute that determine priorityLabel.
     *
     * @param priorityLabel
     *            the new attribute that determine priorityLabel
     */
    public void setPriorityLabel(String priorityLabel) {
	this.priorityLabel = priorityLabel;
    }

    /**
     * Gets the attribute that determine latitudeLabel.
     *
     * @return the attribute that determine latitudeLabel
     */
    public Integer getLatitudeLabel() {
	return latitudeLabel;
    }

    /**
     * Sets the attribute that determine latitudeLabel.
     *
     * @param latitudeLabel
     *            the new attribute that determine latitudeLabel
     */
    public void setLatitudeLabel(Integer latitudeLabel) {
	this.latitudeLabel = latitudeLabel;
    }

    /**
     * Gets the attribute that determine longitudeLabel.
     *
     * @return the attribute that determine longitudeLabel
     */
    public Integer getLongitudeLabel() {
	return longitudeLabel;
    }

    /**
     * Sets the attribute that determine longitudeLabel.
     *
     * @param longitudeLabel
     *            the new attribute that determine longitudeLabel
     */
    public void setLongitudeLabel(Integer longitudeLabel) {
	this.longitudeLabel = longitudeLabel;
    }

    /**
     * Gets the attribute that determine assignmentStart.
     *
     * @return the attribute that determine assignmentStart
     */
    public Date getAssignmentStart() {
	return assignmentStart;
    }

    /**
     * Sets the attribute that determine assignmentStart.
     *
     * @param assignmentStart
     *            the new attribute that determine assignmentStart
     */
    public void setAssignmentStart(Date assignmentStart) {
	this.assignmentStart = assignmentStart;
    }

    /**
     * Gets the attribute that determine solutionReason.
     *
     * @return the attribute that determine solutionReason
     */
    public ClosingReason getSolutionReason() {
	return solutionReason;
    }

    /**
     * Sets the attribute that determine solutionReason.
     *
     * @param solutionReason
     *            the new attribute that determine solutionReason
     */
    public void setSolutionReason(ClosingReason solutionReason) {
	this.solutionReason = solutionReason;
    }

    /**
     * Gets the attribute that determine customSeal.
     *
     * @return the attribute that determine customSeal
     */
    public String getCustomSeal() {
	return customSeal;
    }

    /**
     * Sets the attribute that determine customSeal.
     *
     * @param customSeal
     *            the new attribute that determine customSeal
     */
    public void setCustomSeal(String customSeal) {
	this.customSeal = customSeal;
    }

    /**
     * Gets the attribute that determine coilCode1.
     *
     * @return the attribute that determine coilCode1
     */
    public String getCoilCode1() {
	return coilCode1;
    }

    /**
     * Sets the attribute that determine coilCode1.
     *
     * @param coilCode1
     *            the new attribute that determine coilCode1
     */
    public void setCoilCode1(String coilCode1) {
	this.coilCode1 = coilCode1;
    }

    /**
     * Gets the attribute that determine coilCode2.
     *
     * @return the attribute that determine coilCode2
     */
    public String getCoilCode2() {
	return coilCode2;
    }

    /**
     * Sets the attribute that determine coilCode2.
     *
     * @param coilCode2
     *            the new attribute that determine coilCode2
     */
    public void setCoilCode2(String coilCode2) {
	this.coilCode2 = coilCode2;
    }

    /**
     * Gets the attribute that determine resgitrationType.
     *
     * @return the attribute that determine resgitrationType
     */
    public EnumWorkOrderRegistrationType getResgitrationType() {
	return resgitrationType;
    }

    /**
     * Sets the attribute that determine resgitrationType.
     *
     * @param resgitrationType
     *            the new attribute that determine resgitrationType
     */
    public void setResgitrationType(EnumWorkOrderRegistrationType resgitrationType) {
	this.resgitrationType = resgitrationType;
    }

    /**
     * Gets the last assignment engineer id.
     *
     * @return the last assignment engineer id
     */
    public Long getLastAssignmentEngineerId() {
	return lastAssignmentEngineerId;
    }

    /**
     * Sets the last assignment engineer id.
     *
     * @param lastAssignmentEngineerId
     *            the new last assignment engineer id
     */
    public void setLastAssignmentEngineerId(Long lastAssignmentEngineerId) {
	this.lastAssignmentEngineerId = lastAssignmentEngineerId;
    }

    /**
     * Gets the display assignment engineer.
     *
     * @return the display assignment engineer
     */
    public String getDisplayAssignmentEngineer() {
	return displayAssignmentEngineer;
    }

    /**
     * Sets the display assignment engineer.
     *
     * @param displayAssignmentEngineer
     *            the new display assignment engineer
     */
    public void setDisplayAssignmentEngineer(String displayAssignmentEngineer) {
	this.displayAssignmentEngineer = displayAssignmentEngineer;
    }

    /**
     * Gets the display assignment finish.
     *
     * @return the display assignment finish
     */
    public Date getDisplayAssignmentFinish() {
	return displayAssignmentFinish;
    }

    /**
     * Sets the display assignment finish.
     *
     * @param displayAssignmentFinish
     *            the new display assignment finish
     */
    public void setDisplayAssignmentFinish(Date displayAssignmentFinish) {
	this.displayAssignmentFinish = displayAssignmentFinish;
    }

    /**
     * Gets the display assignment start.
     *
     * @return the display assignment start
     */
    public Date getDisplayAssignmentStart() {
	return displayAssignmentStart;
    }

    /**
     * Sets the display assignment start.
     *
     * @param displayAssignmentStart
     *            the new display assignment start
     */
    public void setDisplayAssignmentStart(Date displayAssignmentStart) {
	this.displayAssignmentStart = displayAssignmentStart;
    }

    /**
     * Gets the display assignment finish.
     *
     * @return the display assignment finish
     */
    public Date getLastStatusUpdate() {
	return lastStatusUpdate;
    }

    /**
     * Sets the display assignment finish.
     *
     * @param lastStatusUpdate
     *            the new display assignment finish
     */
    public void setLastStatusUpdate(Date lastStatusUpdate) {
	this.lastStatusUpdate = lastStatusUpdate;
    }

    /**
     * Gets the priority message.
     *
     * @return the priority message
     */
    public String getPriorityMessage() {
	return priorityMessage;
    }

    /**
     * Sets the priority message.
     *
     * @param priorityMessage
     *            the new priority message
     */
    public void setPriorityMessage(String priorityMessage) {
	this.priorityMessage = priorityMessage;
    }

    /**
     * @return the mcPlaca
     */
    public String getMcPlaca() {
	return mcPlaca;
    }

    /**
     * @param mcPlaca
     *            the mcPlaca to set
     */
    public void setMcPlaca(String mcPlaca) {
	this.mcPlaca = mcPlaca;
    }

    /**
     * @return the fieldCommentEng
     */
    public String getFieldCommentEng() {
	return fieldCommentEng;
    }

    /**
     * @param fieldCommentEng
     *            the fieldCommentEng to set
     */
    public void setFieldCommentEng(String fieldCommentEng) {
	this.fieldCommentEng = fieldCommentEng;
    }

    /**
     * @return the mcCustomerIdentityNumber
     */
    public Long getMcCustomerIdentityNumber() {
	return mcCustomerIdentityNumber;
    }

    /**
     * @param mcCustomerIdentityNumber
     *            the mcCustomerIdentityNumber to set
     */
    public void setMcCustomerIdentityNumber(Long mcCustomerIdentityNumber) {
	this.mcCustomerIdentityNumber = mcCustomerIdentityNumber;
    }

    /**
     * @return the signContract
     */
    public Boolean getSignContract() {
	return signContract;
    }

    /**
     * @param signContract
     *            the signContract to set
     */
    public void setSignContract(Boolean signContract) {
	this.signContract = signContract;
    }

    /**
     * @return the mcInfoCustomerSite
     */
    public String getMcInfoCustomerSite() {
	return mcInfoCustomerSite;
    }

    /**
     * @param mcInfoCustomerSite
     *            the mcInfoCustomerSite to set
     */
    public void setMcInfoCustomerSite(String mcInfoCustomerSite) {
	this.mcInfoCustomerSite = mcInfoCustomerSite;
    }

    /**
     * @return the mcBuildingType
     */
    public String getMcBuildingType() {
	return mcBuildingType;
    }

    /**
     * @param mcBuildingType
     *            the mcBuildingType to set
     */
    public void setMcBuildingType(String mcBuildingType) {
	this.mcBuildingType = mcBuildingType;
    }

    /**
     * @return the mcServicesSignature
     */
    public String getMcServicesSignature() {
	return mcServicesSignature;
    }

    /**
     * @param mcServicesSignature
     *            the mcServicesSignature to set
     */
    public void setMcServicesSignature(String mcServicesSignature) {
	this.mcServicesSignature = mcServicesSignature;
    }

    /**
	 * @return the mcBoca
	 */
	public String getMcBoca() {
		return mcBoca;
	}

	/**
	 * @param mcBoca the mcBoca to set
	 */
	public void setMcBoca(String mcBoca) {
		this.mcBoca = mcBoca;
	}

	/*
     * (non-Javadoc)
     * 
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString() {
	return "Task [id=" + id + ", key=" + key + ", appointmentFinish=" + appointmentFinish + ", appointmentStart="
		+ appointmentStart + ", binaryData=" + binaryData + ", calendar=" + calendar + ", callId=" + callId
		+ ", cancellationDate=" + cancellationDate + ", cancellationReason=" + cancellationReason + ", city="
		+ city + ", citySubDivision=" + citySubDivision + ", comment=" + comment + ", confirmationDate="
		+ confirmationDate + ", contactDate=" + contactDate + ", contactName=" + contactName
		+ ", contactPhoneNumber=" + contactPhoneNumber + ", contractType=" + contractType + ", country="
		+ country + ", critical=" + critical + ", customer=" + customer + ", customerEmail=" + customerEmail
		+ ", customerReference=" + customerReference + ", description=" + description + ", dispatchDate="
		+ dispatchDate + ", displayDate=" + displayDate + ", displayStatus=" + displayStatus + ", district="
		+ district + ", dueDate=" + dueDate + ", duration=" + duration + ", earlyStart=" + earlyStart
		+ ", engineerType=" + engineerType + ", externalRefId=" + externalRefId + ", gisDataSource="
		+ gisDataSource + ", inJeopardy=" + inJeopardy + ", incompleteReason=" + incompleteReason
		+ ", isAppointment=" + isAppointment + ", isBundled=" + isBundled + ", isCrewTask=" + isCrewTask
		+ ", isManuallyBundled=" + isManuallyBundled + ", isMegaTask=" + isMegaTask + ", isScheduled="
		+ isScheduled + ", jeopardyState=" + jeopardyState + ", lateStart=" + lateStart + ", latitude="
		+ latitude + ", longitude=" + longitude + ", mcBillingAccountInfo=" + mcBillingAccountInfo
		+ ", mcComment=" + mcComment + ", mcConnectionData=" + mcConnectionData + ", mcContactEmail="
		+ mcContactEmail + ", mcCustomerCode=" + mcCustomerCode + ", mcCustomerPhoneNumber="
		+ mcCustomerPhoneNumber + ", mcSaldoPending=" + mcSaldoPending + ", mcWorkPackageDescription="
		+ mcWorkPackageDescription + ", megaTaskPureDuration=" + megaTaskPureDuration + ", number=" + number
		+ ", numberRequiredEngineers=" + numberRequiredEngineers + ", onSiteDate=" + onSiteDate + ", openDate="
		+ openDate + ", pinned=" + pinned + ", postCode=" + postCode + ", priority=" + priority + ", region="
		+ region + ", rejectedDate=" + rejectedDate + ", rejectionReason=" + rejectionReason
		+ ", requiredCrewSize=" + requiredCrewSize + ", revision=" + revision + ", scheduleDate=" + scheduleDate
		+ ", signature=" + signature + ", state=" + state + ", stateSubdivision=" + stateSubdivision
		+ ", street=" + street + ", taskStatus=" + taskStatus + ", taskStatusContext=" + taskStatusContext
		+ ", taskType=" + taskType + ", taskTypeCategory=" + taskTypeCategory + ", customSeal=" + customSeal
		+ ", coilCode1=" + coilCode1 + ", coilCode2=" + coilCode2 + ", resgitrationType=" + resgitrationType
		+ ", engineerAssigment=" + engineerAssigment + ", priorityLabel=" + priorityLabel + ", latitudeLabel="
		+ latitudeLabel + ", longitudeLabel=" + longitudeLabel + ", assignmentStart=" + assignmentStart
		+ ", solutionReason=" + solutionReason + "]";
    }
}