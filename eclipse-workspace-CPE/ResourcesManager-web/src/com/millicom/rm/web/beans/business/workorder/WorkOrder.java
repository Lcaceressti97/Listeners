/*
 * Classname: WorkOrder.java
 * @version 2/05/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.business.workorder;

import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import javax.faces.event.AjaxBehaviorEvent;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.apache.commons.lang.time.DateFormatUtils;
import org.apache.commons.lang.time.DateUtils;
import org.primefaces.context.RequestContext;

import com.millicom.rm.api.dto.ResponseAvailabilityAppointmentDTO;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.SynchronizationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.DateUtil;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.entity.business.Area;
import com.millicom.rm.entity.business.ContractType;
import com.millicom.rm.entity.business.District;
import com.millicom.rm.entity.business.Node;
import com.millicom.rm.entity.business.Region;
import com.millicom.rm.entity.business.Task;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.entity.business.TaskTypeCategory;
import com.millicom.rm.entity.dto.GetAppointmentsDTO;
import com.millicom.rm.entity.dto.ProcessTaskExDTO;
import com.millicom.rm.entity.enums.EnumSequence;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.web.util.FacesMessages;
import com.millicom.rm.web.util.FacesUtil;
import com.millicom.rm.web.util.SessionVariable;

/**
 * The Class WorkOrder.
 */
@ManagedBean(name = "workOrder")
@ViewScoped
public class WorkOrder implements Serializable {

    private static final String SCHEDULE_FAILED_RESPONSE_CODE = "ScheduleFailed";

    private static final String SUCCESS_RESPONSE_CODE = "Success";

    private static final int TIME_FACTOR = 60;

    /**
     * The Constant ZERO_STRING.
     */
    private static final String ZERO_STRING = "0";

    /**
     * The Constant DEFAULT_LENGTH.
     */
    private static final long DEFAULT_LENGTH = 64l;

    /**
     * The Constant LABEL_SEPARATOR.
     */
    private static final String LABEL_SEPARATOR = " --- ";

    /**
     * The Constant LABEL_DATE_FORMAT.
     */
    private static final String LABEL_DATE_FORMAT = "dd/MM/yyyy HH:mm':00'";

    /**
     * The Constant serialVersionUID.
     */
    private static final long serialVersionUID = 1L;

    /**
     * The order number.
     */
    private String orderNumber;

    /**
     * The external ref id.
     */
    private String externalRefId;

    /**
     * The description.
     */
    private String description;

    /**
     * The crm comment.
     */
    private String crmComment;

    /**
     * The comment.
     */
    private String comment;

    /**
     * The client name.
     */
    private String clientName;

    /**
     * The client code.
     */
    private String clientCode;

    /**
     * The client phone.
     */
    private String clientPhone;

    /**
     * The contact name.
     */
    private String contactName;

    /**
     * The contact phone.
     */
    private String contactPhone;

    /**
     * The contact email.
     */
    private String contactEmail;

    /**
     * The client address.
     */
    private String clientAddress;

    /**
     * The new order.
     */
    private Boolean newOrder;

    /**
     * The status.
     */
    private Boolean status;

    /**
     * The district list.
     */
    private List<District> districtList;

    /**
     * The work type list.
     */
    private List<TaskTypeCategory> workTypeList;

    /**
     * The task type list.
     */
    private List<TaskType> taskTypeList;

    /**
     * The region list.
     */
    private List<Region> regionList;

    /**
     * The node list.
     */
    private List<Node> nodeList;

    /**
     * The slots list.
     */
    private List<ResponseAvailabilityAppointmentDTO> slotsList;

    /**
     * The select slots.
     */
    private String[] selectSlots;

    /**
     * The region.
     */
    private Region region;

    /**
     * The today.
     */
    private Date today;

    /**
     * The early start date.
     */
    private Date earlyStartDate;

    /**
     * The date time init schedule.
     */
    private Date dateTimeInitSchedule;

    /**
     * The date time end schedule.
     */
    private Date dateTimeEndSchedule;

    /**
     * The date init search.
     */
    private Date dateInitSearch;

    /**
     * The date end search.
     */
    private Date dateEndSearch;

    /**
     * The task.
     */
    private Task task;

    /**
     * The task type category.
     */
    private TaskTypeCategory taskTypeCategory;

    /**
     * The district.
     */
    private District district;

    /**
     * The node.
     */
    private Node node;

    /**
     * The slot.
     */
    private String slot;

    /**
     * The task type.
     */
    private TaskType taskType;

    /**
     * The area.
     */
    private Area area;

    /**
     * The slots selects.
     */
    private Map<ResponseAvailabilityAppointmentDTO, String> slotsSelects;

    /**
     * The slots convert.
     */
    private List<String> slotsConvert;

    /**
     * The dto.
     */
    private ProcessTaskExDTO dto;

    /**
     * The response dto.
     */
    private String responseDto;

    /**
     * The Constant LOGGER.
     */
    private static final RMLogger LOGGER = RMLoggerFactory.getLogger(WorkOrder.class);

    private Task tskTemp;

    private static final String TIME_ZONE_STRING;

    private Long longitude;

    private Long latitude;

    private String buildingType;

    private ContractType contractType;

    static {
	TIME_ZONE_STRING = HandlerLookupEjb.getSystemParameterManager()
		.getSystemParameterStringValue(EnumSystemParameterName.TIME_ZONE, TimeZone.getDefault().getID());
    }

    /**
     * Inits the.
     *
     * @throws BaseException
     *             the base exception
     */

    @PostConstruct
    public void init() throws BaseException {
	task = new Task();

	tskTemp = (Task) FacesUtil.getSessionVariable(SessionVariable.TASK_TO_EDIT);

	if (getTskTemp() != null) {
	    regionList = new ArrayList<Region>();
	    districtList = new ArrayList<District>();
	    workTypeList = new ArrayList<TaskTypeCategory>();
	    taskTypeList = new ArrayList<TaskType>();
	    nodeList = new ArrayList<Node>();
	    setOrderNumber(tskTemp.getCallId());
	    setExternalRefId(tskTemp.getExternalRefId());
	    setTaskTypeCategory(tskTemp.getTaskTypeCategory());
	    setTaskType(tskTemp.getTaskType());
	    setComment(tskTemp.getMcComment());
	    setCrmComment(tskTemp.getComment());
	    setDescription(tskTemp.getDescription());
	    setClientName(tskTemp.getCustomer());
	    setClientCode(tskTemp.getMcCustomerCode());
	    setClientPhone(tskTemp.getMcCustomerPhoneNumber());
	    setContactName(tskTemp.getContactName());
	    setContactPhone(tskTemp.getContactPhoneNumber());
	    setContactEmail(tskTemp.getMcContactEmail());
	    setRegion(tskTemp.getRegion());
	    setDistrict(tskTemp.getDistrict());
	    setNode(HandlerLookupEjb.getNodeManager().getNodeByName(tskTemp.getMcConnectionData()));
	    setClientAddress(tskTemp.getMcBillingAccountInfo());
	    setBuildingType(tskTemp.getMcBuildingType());

	    setToday(DateUtil.convertToGMT(tskTemp.getOpenDate(), TIME_ZONE_STRING));
	    setEarlyStartDate(DateUtil.convertToGMT(tskTemp.getEarlyStart(), TIME_ZONE_STRING));
	    setDateTimeInitSchedule(DateUtil.convertToGMT(tskTemp.getAppointmentStart(), TIME_ZONE_STRING));
	    setDateTimeEndSchedule(DateUtil.convertToGMT(tskTemp.getAppointmentFinish(), TIME_ZONE_STRING));

	    setDateInitSearch(getEarlyStartDate());
	    int dateMargen = Integer.parseInt(HandlerLookupEjb.getSystemParameterManager()
		    .getSystemParameterStringValue(EnumSystemParameterName.MARGEN_SEARCH_DATE));
	    setDateEndSearch(DateUtils.addDays(getDateInitSearch(), dateMargen));
	    regionList.add(getRegion());
	    taskTypeList.add(getTaskType());
	    workTypeList.add(getTaskTypeCategory());
	    districtList.add(getDistrict());
	    nodeList.add(getNode());
	    setNewOrder(Boolean.FALSE);

	    // phase5
	    task.setMcBuildingType(tskTemp.getMcBuildingType());
	    task.setContractType(tskTemp.getContractType());
	    task.setSignContract(tskTemp.getSignContract());
	    longitude = tskTemp.getLongitude().longValue();
	    latitude = tskTemp.getLatitude().longValue();
	    FacesUtil.removeVariableSession(SessionVariable.TASK_TO_EDIT);

	} else {
	    setNewOrder(Boolean.TRUE);
	    tskTemp = new Task();
	    area = new Area();
	    area = HandlerLookupEjb.getAreaManager().getAreaById(Long.parseLong(HandlerLookupEjb
		    .getSystemParameterManager().getSystemParameterStringValue(EnumSystemParameterName.CODE_AREA)));
	    regionList = new ArrayList<Region>();
	    regionList = HandlerLookupEjb.getRegionManager().getActiveCompleteList();
	    districtList = new ArrayList<District>();
	    workTypeList = new ArrayList<TaskTypeCategory>();
	    workTypeList = HandlerLookupEjb.getTaskTypeCategoryManager().getOrderedActiveCompleteList("name");
	    taskTypeList = new ArrayList<TaskType>();
	    slotsList = new ArrayList<ResponseAvailabilityAppointmentDTO>();
	    today = new Date();
	    status = false;
	    orderNumber = generateOrderNumber();
	    dto = new ProcessTaskExDTO();
	}

    }

    /**
     * On category change.
     *
     * @param event
     *            the event
     */
    public void onCategoryChange(AjaxBehaviorEvent event) {
	taskTypeList = new ArrayList<TaskType>();
	try {
	    if (getTaskTypeCategory() != null) {
		taskTypeList = HandlerLookupEjb.getTaskTypeManager().getTaskTypeByCategory(getTaskTypeCategory());
	    }
	} catch (BasePersistenceException e) {
	    LOGGER.error("Error getting the TaskType by category", e);
	} catch (Exception e) {
	    LOGGER.error("Error getting the TaskType by category", e);
	}
    }

    /**
     * On region change.
     *
     * @param event
     *            the event
     */
    public void onRegionChange(AjaxBehaviorEvent event) {
	districtList = new ArrayList<District>();
	try {
	    if (getRegion() != null) {
		districtList = HandlerLookupEjb.getDistrictManager().getDistrictByRegion(getRegion());
		nodeList = HandlerLookupEjb.getNodeManager().getNodesByRegion(region);
	    }
	} catch (BasePersistenceException e) {
	    LOGGER.error("Error getting the TaskType by category", e);
	} catch (Exception e) {
	    LOGGER.error("Error getting the TaskType by category", e);
	}
    }

    /**
     * On disctrict change.
     *
     * @param event
     *            the event
     */
    public void onDisctrictChange(AjaxBehaviorEvent event) {
	nodeList = new ArrayList<Node>();
	try {
	    if (getDistrict() != null) {
		nodeList = HandlerLookupEjb.getNodeManager().getNodes(district, area, region);
		// nodeList =
		// HandlerLookupEjb.getNodeManager().getActiveCompleteList();
	    }
	} catch (BasePersistenceException e) {
	    LOGGER.error("Error getting the TaskType by category", e);
	} catch (Exception e) {
	    LOGGER.error("Error getting the TaskType by category", e);
	}
    }

    /**
     * On task change.
     */
    public void onTaskChange() {

	earlyStartDate = calculateEarlyDate();
	dateInitSearch = earlyStartDate;

	Long margenSearchDate = HandlerLookupEjb.getSystemParameterManager()
		.getSystemParameterLongValue(EnumSystemParameterName.MARGEN_SEARCH_DATE, NumberUtils.LONG_ZERO);

	dateEndSearch = DateUtils.addDays(dateInitSearch, margenSearchDate.intValue());

    }

    /**
     * Consult aviability.
     */
    public void consultAviability() {
	GetAppointmentsDTO slotsAvailability = new GetAppointmentsDTO();
	slotsAvailability.setStartPeriod(dateInitSearch);
	slotsAvailability.setFinishPeriod(dateEndSearch);
	slotsAvailability.setDistrict(district);
	slotsAvailability.setRegion(region);
	slotsAvailability.setCategory(taskTypeCategory);
	slotsAvailability.setTaskType(taskType);
	slotsAvailability.setEarlyStart(earlyStartDate);
	slotsAvailability.setDueDate(dateEndSearch);
	slotsAvailability.setOpenDate(today);
	slotsAvailability.setNode(node);
	slotsAvailability.setCallID(orderNumber);

	// It is required to send longitude and latitude given by the client
	// even though it does not match with the one on the database
	if (longitude != null && latitude != null) {
	    node.setLongitude(longitude);
	    node.setLatitude(latitude);
	}

	try {

	    if (validateEndDate()) {
		slotsList = HandlerLookupEjb.getSyncProcessTaskEx().getAppointments(slotsAvailability);
		slotsConvert = new ArrayList<String>();

		if (slotsList == null || slotsList.isEmpty()) {
		    FacesMessages.printMessageBundle("formOrderWork:slot", "message_error_disp_empty",
			    FacesMessage.SEVERITY_WARN);
		} else {
		    for (ResponseAvailabilityAppointmentDTO temp : slotsList) {
			slotsConvert.add(DateFormatUtils.format(temp.getStart(), LABEL_DATE_FORMAT) + LABEL_SEPARATOR
				+ DateFormatUtils.format(temp.getFinish(), LABEL_DATE_FORMAT));
		    }
		}

	    } else {
		FacesMessages.printMessageBundle("formOrderWork:searchEnd", "message_validation_endDate",
			FacesMessage.SEVERITY_WARN);
	    }

	} catch (Exception e) {
	    FacesMessages.printMessageBundle("formOrderWork:slot", "message_error_process_disp",
		    FacesMessage.SEVERITY_ERROR);
	    LOGGER.error("Exception To Consult a Slots" + e.getMessage());
	}

    }

    /**
     * Generate order number.
     *
     * @return the string
     */
    public String generateOrderNumber() {

	Long consecutivo = HandlerLookupEjb.getSequenceGenerator().nextValue(EnumSequence.NEW_TASK);
	String stringConsecutivo = consecutivo.toString();
	StringBuffer strCode = generateOrderNumber(stringConsecutivo);
	return strCode.toString();

    }

    /**
     * Generate order number.
     *
     * @param stringConsecutivo
     *            the string consecutivo
     * @return the string buffer
     */
    private StringBuffer generateOrderNumber(String stringConsecutivo) {
	StringBuffer strCode = new StringBuffer();

	try {

	    final String taskCountryCode = HandlerLookupEjb.getSystemParameterManager()
		    .getSystemParameterStringValue(EnumSystemParameterName.TASK_COUNTRY_CODE);

	    final String sourceId = HandlerLookupEjb.getSystemParameterManager()
		    .getSystemParameterStringValue(EnumSystemParameterName.SOURCE_ID);

	    Long lengthCallId = HandlerLookupEjb.getSystemParameterManager()
		    .getSystemParameterLongValue(EnumSystemParameterName.LENGTH_CALL_ID, DEFAULT_LENGTH);

	    lengthCallId = lengthCallId - taskCountryCode.length();
	    lengthCallId = lengthCallId - sourceId.length();
	    // lengthCallId = lengthCallId - stringConsecutivo.length();

	    final String leftPad = StringUtils.leftPad(stringConsecutivo, lengthCallId.intValue(), ZERO_STRING);

	    strCode.append(taskCountryCode);
	    strCode.append(sourceId);
	    strCode.append(leftPad);

	} catch (BasePersistenceException e) {
	    LOGGER.error("Exception To Create Order Number" + e.getMessage());
	}
	return strCode;
    }

    /**
     * Calculate early date.
     *
     * @return the date
     */
    public Date calculateEarlyDate() {

	TimeZone defaultTime = TimeZone.getDefault();
	LOGGER.debug("Default Time Zone" + defaultTime.getID());

	Date earlyDate = null;
	Date endDateDuration;
	Date margenAssing;
	int taskDuration;
	String initHour;
	String endHour;
	String earlyMargen;
	int timeAddMargen;

	try {
	    initHour = HandlerLookupEjb.getSystemParameterManager()
		    .getSystemParameterStringValue(EnumSystemParameterName.FIRST_AVAILABE_HOUR);

	    endHour = HandlerLookupEjb.getSystemParameterManager()
		    .getSystemParameterStringValue(EnumSystemParameterName.LAST_AVAILABE_HOUR);

	    earlyMargen = HandlerLookupEjb.getSystemParameterManager()
		    .getSystemParameterStringValue(EnumSystemParameterName.MARGEN_EARLY_DATE);

	    String timeZone = HandlerLookupEjb.getSystemParameterManager()
		    .getSystemParameterStringValue(EnumSystemParameterName.TIME_ZONE);

	    LOGGER.debug("Today " + today.toString());

	    TimeZone localTimeZone = TimeZone.getTimeZone(timeZone);

	    LOGGER.debug("Local Time Zone " + localTimeZone.getID());

	    TimeZone.setDefault(localTimeZone);

	    Calendar call = Calendar.getInstance();
	    call.setTime(new Date(System.currentTimeMillis()));

	    Date auxToday = call.getTime();

	    taskDuration = taskType.getDuration();

	    endDateDuration = DateUtils.setHours(auxToday, Integer.parseInt(endHour));
	    endDateDuration = DateUtils.setMinutes(endDateDuration, NumberUtils.INTEGER_ZERO);
	    endDateDuration = DateUtils.setSeconds(endDateDuration, NumberUtils.INTEGER_ZERO);

	    LOGGER.debug("End Date Duration " + endDateDuration.toString());

	    int earlyMargenInMinuts = Integer.parseInt(earlyMargen) * TIME_FACTOR;
	    timeAddMargen = (taskDuration / TIME_FACTOR) + earlyMargenInMinuts;
	    margenAssing = DateUtils.addMinutes(auxToday, timeAddMargen);

	    LOGGER.debug("End Calculated Date Duration " + margenAssing.toString());

	    if (endDateDuration.before(margenAssing)) {

		earlyDate = DateUtils.addDays(today, NumberUtils.INTEGER_ONE);
		earlyDate = DateUtils.setHours(earlyDate, Integer.parseInt(initHour));
		earlyDate = DateUtils.setMinutes(earlyDate, NumberUtils.INTEGER_ZERO);
		earlyDate = DateUtils.setSeconds(earlyDate, NumberUtils.INTEGER_ZERO);

		LOGGER.debug("Early Calculated Date Duration " + earlyDate.toString());

	    } else {
		earlyDate = today;
	    }

	} catch (BasePersistenceException e) {
	    LOGGER.error("Error error " + e.getMessage(), e);
	} catch (Exception e) {
	    LOGGER.error("Error error " + e.getMessage(), e);
	} finally {
	    TimeZone.setDefault(defaultTime);
	}

	return earlyDate;
    }

    public boolean validateEndDate() {
	Boolean flag = Boolean.FALSE;
	if (getDateEndSearch().after(getDateInitSearch())) {
	    flag = Boolean.TRUE;
	}

	return flag;
    }

    /**
     * Save order.
     */
    /**
     * Save order.
     */
    public void saveOrder() {

	try {

	    if (Boolean.TRUE.equals(newOrder)) {

		Long consecutivo = HandlerLookupEjb.getSequenceGenerator().commitNextValue(EnumSequence.NEW_TASK);
		String stringConsecutivo = consecutivo.toString();
		tskTemp = new Task();
		this.dto.setCallId(generateOrderNumber(stringConsecutivo).toString());
		dto.setContractType(task.getContractType());
		dto.setBuildingType(task.getMcBuildingType());
		dto.setSignContract(task.getSignContract());
		node.setLongitude(longitude);
		node.setLatitude(latitude);
		responseDto = HandlerLookupEjb.getSyncProcessTaskEx().createTask(getDto());
	    } else {

		responseDto = HandlerLookupEjb.getSyncProcessTaskEx().editTask(getDto());
	    }

	    if (responseDto.equals(SUCCESS_RESPONSE_CODE)) {

		FacesMessages.printMessageBundle(null, KeyMessages.INFO_CONFIRMATION_CREATE_OT,
			FacesMessage.SEVERITY_INFO, dto.getCallId());

	    } else if (responseDto.equals(SCHEDULE_FAILED_RESPONSE_CODE)) {

		FacesMessages.printMessageBundle(null, KeyMessages.INFO_CONFIRMATION_NOTASIGNADA_CREATE_OT,
			FacesMessage.SEVERITY_INFO, dto.getCallId());

	    } else {

		FacesMessages.printMessageBundle(null, KeyMessages.ERROR_CONFIRMATION_CREATE_OT,
			FacesMessage.SEVERITY_ERROR);
	    }

	    actionResponseProcess();

	    LOGGER.debug(responseDto);
	} catch (SynchronizationException e) {
	    resetData();
	    cancelModal();
	    if (Boolean.FALSE.equals(newOrder)) {

		FacesUtil.removeVariableSession(SessionVariable.TASK_TO_EDIT);
		actionResponseProcess();
	    }
	    FacesMessages.printMessageBundle(null, KeyMessages.ERROR_CONFIRMATION_CREATE_OT,
		    FacesMessage.SEVERITY_ERROR);
	    LOGGER.error("Error to create order" + e.getMessage());
	} catch (Exception e) {
	    actionResponseProcess();
	    FacesMessages.printMessageBundle(null, "message.error.general.ot", FacesMessage.SEVERITY_ERROR);
	    LOGGER.error("Error General " + e.getMessage(), e);
	}

	cancelModal();

    }

    public void actionResponseProcess() {
	if (Boolean.FALSE.equals(newOrder)) {

	    FacesUtil.removeVariableSession(SessionVariable.TASK_TO_EDIT);
	    setDto(getDto());
	    setTskTemp(new Task());

	} else {
	    resetData();
	    FacesContext.getCurrentInstance().getViewRoot().getViewMap().clear();
	}
	cancelModal();
    }

    /**
     * Show modal confirmation.
     */
    public void showModalConfirmation() {
	dto = new ProcessTaskExDTO();
	Date timeIntervalStart = new Date();
	Date timeIntervalEnd = new Date();
	SimpleDateFormat formatDate = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

	if (getSlot() == null) {
	    setSlot("");
	}
	try {

	    if (validateEndDate()) {

		if (!getSlot().equalsIgnoreCase("")) {
		    String[] tempDates = slot.split("---");
		    timeIntervalEnd = formatDate.parse(tempDates[1].trim());
		    timeIntervalStart = formatDate.parse(tempDates[0].trim());
		}

		dto.setCallId(getOrderNumber());
		dto.setNumber(Long.parseLong(HandlerLookupEjb.getSystemParameterManager()
			.getSystemParameterStringValue(EnumSystemParameterName.MANUAL_WO_NUMBER)));
		dto.setExternalRefId(getExternalRefId());
		dto.setPriority(Long.parseLong(getTaskType().getPriority().toString()));
		dto.setDuration(Long.parseLong(getTaskType().getDuration().toString()));
		dto.setEarlyStart(getEarlyStartDate());

		if (!slot.isEmpty()) {
		    dto.setAppointmentStart(timeIntervalStart);
		    dto.setAppointmentFinish(timeIntervalEnd);
		}

		dto.setOpenDate(getToday());
		dto.setRegion(getRegion());
		dto.setDistrict(getDistrict());
		dto.setmCBillingAccountInfo(getClientAddress());
		dto.setCity(getNode().getCity());
		dto.setCountryId(HandlerLookupEjb.getSystemParameterManager()
			.getSystemParameterStringValue(EnumSystemParameterName.CODE_COUNTRY));
		dto.setNodo(node);
		dto.setNumberOfRequiredEngineers(Long.parseLong(HandlerLookupEjb.getSystemParameterManager()
			.getSystemParameterStringValue(EnumSystemParameterName.REQ_ENGINEERS_NEW_TASK)));
		dto.setTaskType(getTaskType());
		dto.setTaskTypeCategory(getTaskTypeCategory());
		dto.setmCWorkPackageDescription(getDescription());
		dto.setmCConnectionData(getNode().getName());
		dto.setComment(getCrmComment());
		dto.setmCComment(getComment());
		dto.setmCContactEmail(getContactEmail());
		dto.setmCCustomerCode(getClientCode());
		dto.setmCCustomerPhoneNumber(getClientPhone());
		dto.setContactName(getContactName());
		dto.setContactPhoneNumber(getContactPhone());
		dto.setCustomer(getClientName());
		dto.setBuildingType(task.getMcBuildingType());
		dto.setContractType(task.getContractType());
		dto.setSignContract(task.getSignContract());

		RequestContext requestContext = RequestContext.getCurrentInstance();
		requestContext.execute("PF('modalOrderWork').show()");

	    } else {

		FacesMessages.printMessageBundle(null, "message_validation_endDate", FacesMessage.SEVERITY_WARN);
	    }

	} catch (NumberFormatException e) {
	    FacesMessages.printMessageBundle(null, "message.error.create.ot", FacesMessage.SEVERITY_ERROR);
	    LOGGER.error("Error Format in Create Order " + e.getMessage(), e);
	} catch (BasePersistenceException e) {
	    FacesMessages.printMessageBundle(null, "message.error.create.ot", FacesMessage.SEVERITY_ERROR);
	    LOGGER.error("Error no Create Order" + getOrderNumber() + "  " + e.getMessage(), e);
	} catch (ParseException e) {
	    FacesMessages.printMessageBundle(null, "message.error.create.ot", FacesMessage.SEVERITY_ERROR);
	    LOGGER.error("Error to Parse data " + e.getMessage(), e);
	} catch (Exception e) {
	    FacesMessages.printMessageBundle(null, "message.error.general.ot", FacesMessage.SEVERITY_ERROR);
	    LOGGER.error("Error General " + e.getMessage(), e);
	}

    }

    /**
     * Cancel modal.
     */
    public void cancelModal() {
	RequestContext requestContext = RequestContext.getCurrentInstance();
	requestContext.execute("PF('modalOrderWork').hide()");

    }

    /**
     * On new order selected.
     *
     * @param event
     *            the event
     */
    public void onNewOrderSelected(AjaxBehaviorEvent event) {
	setStatus(Boolean.TRUE);
    }

    /**
     * Reset data.
     */
    public void resetData() {
	setClientAddress("");
	setClientCode("");
	setClientName("");
	setClientPhone("");
	setComment("");
	setContactEmail("");
	setCrmComment("");
	setSlot("");
	setDateEndSearch(null);
	setDateInitSearch(null);
	setDateTimeEndSchedule(null);
	setDateTimeInitSchedule(null);
	setEarlyStartDate(null);
	setDistrict(new District());
	setDescription("");
	setClientAddress("");
	setCrmComment("");
	setContactPhone("");
	setExternalRefId("");
	setClientAddress("");
	setNode(new Node());
	setContactName("");

    }

    /**
     * Gets the order number.
     *
     * @return the order number
     */
    public String getOrderNumber() {
	return orderNumber;
    }

    /**
     * Sets the order number.
     *
     * @param orderNumber
     *            the new order number
     */
    public void setOrderNumber(String orderNumber) {
	this.orderNumber = orderNumber;
    }

    /**
     * Gets the external ref id.
     *
     * @return the external ref id
     */
    public String getExternalRefId() {
	return externalRefId;
    }

    /**
     * Sets the external ref id.
     *
     * @param externalRefId
     *            the new external ref id
     */
    public void setExternalRefId(String externalRefId) {
	this.externalRefId = externalRefId;
    }

    /**
     * Gets the description.
     *
     * @return the description
     */
    public String getDescription() {
	return description;
    }

    /**
     * Sets the description.
     *
     * @param description
     *            the new description
     */
    public void setDescription(String description) {
	this.description = description;
    }

    /**
     * Gets the crm comment.
     *
     * @return the crm comment
     */
    public String getCrmComment() {
	return crmComment;
    }

    /**
     * Sets the crm comment.
     *
     * @param crmComment
     *            the new crm comment
     */
    public void setCrmComment(String crmComment) {
	this.crmComment = crmComment;
    }

    /**
     * Gets the comment.
     *
     * @return the comment
     */
    public String getComment() {
	return comment;
    }

    /**
     * Sets the comment.
     *
     * @param comment
     *            the new comment
     */
    public void setComment(String comment) {
	this.comment = comment;
    }

    /**
     * Gets the client name.
     *
     * @return the client name
     */
    public String getClientName() {
	return clientName;
    }

    /**
     * Sets the client name.
     *
     * @param clientName
     *            the new client name
     */
    public void setClientName(String clientName) {
	this.clientName = clientName;
    }

    /**
     * Gets the client code.
     *
     * @return the client code
     */
    public String getClientCode() {
	return clientCode;
    }

    /**
     * Sets the client code.
     *
     * @param clientCode
     *            the new client code
     */
    public void setClientCode(String clientCode) {
	this.clientCode = clientCode;
    }

    /**
     * Gets the client phone.
     *
     * @return the client phone
     */
    public String getClientPhone() {
	return clientPhone;
    }

    /**
     * Sets the client phone.
     *
     * @param clientPhone
     *            the new client phone
     */
    public void setClientPhone(String clientPhone) {
	this.clientPhone = clientPhone;
    }

    /**
     * Gets the contact name.
     *
     * @return the contact name
     */
    public String getContactName() {
	return contactName;
    }

    /**
     * Sets the contact name.
     *
     * @param contactName
     *            the new contact name
     */
    public void setContactName(String contactName) {
	this.contactName = contactName;
    }

    /**
     * Gets the contact phone.
     *
     * @return the contact phone
     */
    public String getContactPhone() {
	return contactPhone;
    }

    /**
     * Sets the contact phone.
     *
     * @param contactPhone
     *            the new contact phone
     */
    public void setContactPhone(String contactPhone) {
	this.contactPhone = contactPhone;
    }

    /**
     * Gets the contact email.
     *
     * @return the contact email
     */
    public String getContactEmail() {
	return contactEmail;
    }

    /**
     * Sets the contact email.
     *
     * @param contactEmail
     *            the new contact email
     */
    public void setContactEmail(String contactEmail) {
	this.contactEmail = contactEmail;
    }

    /**
     * Gets the client address.
     *
     * @return the client address
     */
    public String getClientAddress() {
	return clientAddress;
    }

    /**
     * Sets the client address.
     *
     * @param clientAddress
     *            the new client address
     */
    public void setClientAddress(String clientAddress) {
	this.clientAddress = clientAddress;
    }

    /**
     * Gets the new order.
     *
     * @return the new order
     */
    public Boolean getNewOrder() {
	return newOrder;
    }

    /**
     * Sets the new order.
     *
     * @param newOrder
     *            the new new order
     */
    public void setNewOrder(Boolean newOrder) {
	this.newOrder = newOrder;
    }

    /**
     * Gets the status.
     *
     * @return the status
     */
    public Boolean getStatus() {
	return status;
    }

    /**
     * Sets the status.
     *
     * @param status
     *            the new status
     */
    public void setStatus(Boolean status) {
	this.status = status;
    }

    /**
     * Gets the district list.
     *
     * @return the district list
     */
    public List<District> getDistrictList() {
	return districtList;
    }

    /**
     * Sets the district list.
     *
     * @param districtList
     *            the new district list
     */
    public void setDistrictList(List<District> districtList) {
	this.districtList = districtList;
    }

    /**
     * Gets the work type list.
     *
     * @return the work type list
     */
    public List<TaskTypeCategory> getWorkTypeList() {
	return workTypeList;
    }

    /**
     * Sets the work type list.
     *
     * @param workTypeList
     *            the new work type list
     */
    public void setWorkTypeList(List<TaskTypeCategory> workTypeList) {
	this.workTypeList = workTypeList;
    }

    /**
     * Gets the task type list.
     *
     * @return the task type list
     */
    public List<TaskType> getTaskTypeList() {
	return taskTypeList;
    }

    /**
     * Sets the task type list.
     *
     * @param taskTypeList
     *            the new task type list
     */
    public void setTaskTypeList(List<TaskType> taskTypeList) {
	this.taskTypeList = taskTypeList;
    }

    /**
     * Gets the region list.
     *
     * @return the region list
     */
    public List<Region> getRegionList() {
	return regionList;
    }

    /**
     * Sets the region list.
     *
     * @param regionList
     *            the new region list
     */
    public void setRegionList(List<Region> regionList) {
	this.regionList = regionList;
    }

    /**
     * Gets the today.
     *
     * @return the today
     */
    public Date getToday() {
	return today;
    }

    /**
     * Sets the today.
     *
     * @param today
     *            the new today
     */
    public void setToday(Date today) {
	this.today = today;
    }

    /**
     * Gets the task.
     *
     * @return the task
     */
    public Task getTask() {
	return task;
    }

    /**
     * Sets the task.
     *
     * @param task
     *            the new task
     */
    public void setTask(Task task) {
	this.task = task;
    }

    /**
     * Gets the task type category.
     *
     * @return the task type category
     */
    public TaskTypeCategory getTaskTypeCategory() {
	return taskTypeCategory;
    }

    /**
     * Sets the task type category.
     *
     * @param taskTypeCategory
     *            the new task type category
     */
    public void setTaskTypeCategory(TaskTypeCategory taskTypeCategory) {
	this.taskTypeCategory = taskTypeCategory;
    }

    /**
     * Gets the region.
     *
     * @return the region
     */
    public Region getRegion() {
	return region;
    }

    /**
     * Sets the region.
     *
     * @param region
     *            the new region
     */
    public void setRegion(Region region) {
	this.region = region;
    }

    /**
     * Gets the district.
     *
     * @return the district
     */
    public District getDistrict() {
	return district;
    }

    /**
     * Sets the district.
     *
     * @param district
     *            the new district
     */
    public void setDistrict(District district) {
	this.district = district;
    }

    /**
     * Gets the node list.
     *
     * @return the node list
     */
    public List<Node> getNodeList() {
	return nodeList;
    }

    /**
     * Sets the node list.
     *
     * @param nodeList
     *            the new node list
     */
    public void setNodeList(List<Node> nodeList) {
	this.nodeList = nodeList;
    }

    /**
     * Gets the node.
     *
     * @return the node
     */
    public Node getNode() {
	return node;
    }

    /**
     * Sets the node.
     *
     * @param node
     *            the new node
     */
    public void setNode(Node node) {
	this.node = node;
    }

    /**
     * Gets the slots list.
     *
     * @return the slots list
     */
    public List<ResponseAvailabilityAppointmentDTO> getSlotsList() {
	return slotsList;
    }

    /**
     * Sets the slots list.
     *
     * @param slotsList
     *            the new slots list
     */
    public void setSlotsList(List<ResponseAvailabilityAppointmentDTO> slotsList) {
	this.slotsList = slotsList;
    }

    /**
     * Gets the slot.
     *
     * @return the slot
     */
    public String getSlot() {
	return slot;
    }

    /**
     * Sets the slot.
     *
     * @param slot
     *            the new slot
     */
    public void setSlot(String slot) {
	this.slot = slot;
    }

    /**
     * Gets the task type.
     *
     * @return the task type
     */
    public TaskType getTaskType() {
	return taskType;
    }

    /**
     * Sets the task type.
     *
     * @param taskType
     *            the new task type
     */
    public void setTaskType(TaskType taskType) {
	this.taskType = taskType;
    }

    /**
     * Gets the early start date.
     *
     * @return the early start date
     */
    public Date getEarlyStartDate() {
	return earlyStartDate;
    }

    /**
     * Sets the early start date.
     *
     * @param earlyStartDate
     *            the new early start date
     */
    public void setEarlyStartDate(Date earlyStartDate) {
	this.earlyStartDate = earlyStartDate;
    }

    /**
     * Gets the date time init schedule.
     *
     * @return the date time init schedule
     */
    public Date getDateTimeInitSchedule() {
	return dateTimeInitSchedule;
    }

    /**
     * Sets the date time init schedule.
     *
     * @param dateTimeInitSchedule
     *            the new date time init schedule
     */
    public void setDateTimeInitSchedule(Date dateTimeInitSchedule) {
	this.dateTimeInitSchedule = dateTimeInitSchedule;
    }

    /**
     * Gets the date time end schedule.
     *
     * @return the date time end schedule
     */
    public Date getDateTimeEndSchedule() {
	return dateTimeEndSchedule;
    }

    /**
     * Sets the date time end schedule.
     *
     * @param dateTimeEndSchedule
     *            the new date time end schedule
     */
    public void setDateTimeEndSchedule(Date dateTimeEndSchedule) {
	this.dateTimeEndSchedule = dateTimeEndSchedule;
    }

    /**
     * Gets the date init search.
     *
     * @return the date init search
     */
    public Date getDateInitSearch() {
	return dateInitSearch;
    }

    /**
     * Sets the date init search.
     *
     * @param dateInitSearch
     *            the new date init search
     */
    public void setDateInitSearch(Date dateInitSearch) {
	this.dateInitSearch = dateInitSearch;
    }

    /**
     * Gets the date end search.
     *
     * @return the date end search
     */
    public Date getDateEndSearch() {
	return dateEndSearch;
    }

    /**
     * Sets the date end search.
     *
     * @param dateEndSearch
     *            the new date end search
     */
    public void setDateEndSearch(Date dateEndSearch) {
	this.dateEndSearch = dateEndSearch;
    }

    /**
     * Gets the select slots.
     *
     * @return the select slots
     */
    public String[] getSelectSlots() {
	return selectSlots;
    }

    /**
     * Sets the select slots.
     *
     * @param selectSlots
     *            the new select slots
     */
    public void setSelectSlots(String[] selectSlots) {
	this.selectSlots = selectSlots;
    }

    /**
     * Gets the slots selects.
     *
     * @return the slots selects
     */
    public Map<ResponseAvailabilityAppointmentDTO, String> getSlotsSelects() {
	return slotsSelects;
    }

    /**
     * Sets the slots selects.
     *
     * @param slotsSelects
     *            the slots selects
     */
    public void setSlotsSelects(Map<ResponseAvailabilityAppointmentDTO, String> slotsSelects) {
	this.slotsSelects = slotsSelects;
    }

    /**
     * Gets the slots convert.
     *
     * @return the slots convert
     */
    public List<String> getSlotsConvert() {
	return slotsConvert;
    }

    /**
     * Sets the slots convert.
     *
     * @param slotsConvert
     *            the new slots convert
     */
    public void setSlotsConvert(List<String> slotsConvert) {
	this.slotsConvert = slotsConvert;
    }

    /**
     * Gets the dto.
     *
     * @return the dto
     */
    public ProcessTaskExDTO getDto() {
	return dto;
    }

    /**
     * Sets the dto.
     *
     * @param dto
     *            the new dto
     */
    public void setDto(ProcessTaskExDTO dto) {
	this.dto = dto;
    }

    /**
     * Gets the area.
     *
     * @return the area
     */
    public Area getArea() {
	return area;
    }

    /**
     * Sets the area.
     *
     * @param area
     *            the new area
     */
    public void setArea(Area area) {
	this.area = area;
    }

    public Task getTskTemp() {
	return tskTemp;
    }

    public void setTskTemp(Task tskTemp) {
	this.tskTemp = tskTemp;
    }

    /**
     * @return the longitude
     */
    public Long getLongitude() {
	return longitude;
    }

    /**
     * @param longitude
     *            the longitude to set
     */
    public void setLongitude(Long longitude) {
	this.longitude = longitude;
    }

    /**
     * @return the latitude
     */
    public Long getLatitude() {
	return latitude;
    }

    /**
     * @param latitude
     *            the latitude to set
     */
    public void setLatitude(Long latitude) {
	this.latitude = latitude;
    }

    /**
     * @return the buildingType
     */
    public String getBuildingType() {
	return buildingType;
    }

    /**
     * @param buildingType
     *            the buildingType to set
     */
    public void setBuildingType(String buildingType) {
	this.buildingType = buildingType;
    }

    /**
     * @return the contractType
     */
    public ContractType getContractType() {
	return contractType;
    }

    /**
     * @param contractType
     *            the contractType to set
     */
    public void setContractType(ContractType contractType) {
	this.contractType = contractType;
    }

    public void onCityChanged() {
	nodeChanged();
    }

    public void onNodeChange() {
	nodeChanged();
    }

    private void nodeChanged() {
	if (node != null) {
	    longitude = node.getLongitude();
	    latitude = node.getLatitude();
	} else {
	    longitude = null;
	    latitude = null;
	}
    }

}
