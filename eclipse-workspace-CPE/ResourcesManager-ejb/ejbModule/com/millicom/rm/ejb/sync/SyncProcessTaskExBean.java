package com.millicom.rm.ejb.sync;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.Stateless;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.apache.commons.lang.time.DateUtils;

import com.millicom.rm.api.dto.MCServiceDTO;
import com.millicom.rm.api.dto.RequestGetAvailabilityAppointmentDTO;
import com.millicom.rm.api.dto.ResponseAvailabilityAppointmentDTO;
import com.millicom.rm.api.dto.SyncResponseDTO;
import com.millicom.rm.api.enums.EnumActionTypeSyncPTE;
import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.enums.EnumProcessTaskEx;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.SynchronizationException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.entity.business.ClosingReason;
import com.millicom.rm.entity.business.District;
import com.millicom.rm.entity.business.Node;
import com.millicom.rm.entity.business.Region;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.entity.business.TaskTypeCategory;
import com.millicom.rm.entity.dto.GetAppointmentsDTO;
import com.millicom.rm.entity.dto.ProcessTaskExDTO;
import com.millicom.rm.entity.sync.ServiceParamSync;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.sync.ISyncProcessTaskExRemote;
import com.millicom.rm.sync.client.MCServiceClient;
import com.millicom.rm.sync.client.ProcessTaskExService;

/**
 * @author jhernandezo
 *
 */
@Stateless(mappedName = "syncProcessTaskExBean")
public class SyncProcessTaskExBean implements ISyncProcessTaskExRemote {

    private static final String STRING_EMPTY = "";
    private static final String AM_PM_PROFILE = "AM-PM";

    /**
     * The logger.
     */
    private static RMLogger logger = RMLoggerFactory.getLogger(SyncProcessTaskExBean.class);

    /**
     * The processTaskExService instance
     */
    private static final ProcessTaskExService SYNC_PROCESS_TASK_EX_SERVICE = new ProcessTaskExService();
    private static final SyncAppointment SYNC_APPOINTMENT_SERVICE = new SyncAppointment();

    // System parameter constants
    private String AREA, REQ_CREW_SIZE_NEW_TASK, COUNTRY, TIME_ZONE;

    /**
     * The static security params for sync service ProcessTaskEx
     */
    private Map<EnumProcessTaskEx, Object> processTaskExServiceParams = new HashMap<EnumProcessTaskEx, Object>();

    /**
     * Initialize global system params and service security params
     * 
     * @throws BasePersistenceException
     */
    private void initServiceParams() throws BasePersistenceException {
	try {
	    final String codeArea = HandlerLookupEjb.getSystemParameterManager()
		    .getSystemParameter(EnumSystemParameterName.CODE_AREA).getValue();

	    AREA = HandlerLookupEjb.getAreaManager().getAreaById(Long.valueOf(codeArea)).getName();
	    REQ_CREW_SIZE_NEW_TASK = HandlerLookupEjb.getSystemParameterManager()
		    .getSystemParameter(EnumSystemParameterName.REQ_CREW_SIZE_NEW_TASK).getValue();
	    COUNTRY = HandlerLookupEjb.getSystemParameterManager()
		    .getSystemParameterStringValue(EnumSystemParameterName.COUNTRY_NAME);
	    TIME_ZONE = HandlerLookupEjb.getSystemParameterManager()
		    .getSystemParameterStringValue(EnumSystemParameterName.TIME_ZONE);

	    List<ServiceParamSync> params = HandlerLookupEjb.getServiceParamSyncManager()
		    .getListServiceParamsSync(EnumDataSync.SYNC_PROCESS_TASK_EX.getId());

	    processTaskExServiceParams = new HashMap<EnumProcessTaskEx, Object>();
	    for (ServiceParamSync param : params) {
		processTaskExServiceParams.put(EnumProcessTaskEx.valueOf(param.getName()), param.getValue());
	    }

	} catch (BasePersistenceException e) {
	    logger.error("Error getting param list for ProcessTaskEx service", e);
	    throw e;
	}
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.interfaces.sync.ISyncProcessTaskExRemote#createTask(com.
     * millicom.rm.api.dto.ProcessTaskExDTO)
     */
    @Override
    public String createTask(ProcessTaskExDTO task) throws SynchronizationException {
	final Map<EnumProcessTaskEx, Object> parameters = new HashMap<EnumProcessTaskEx, Object>();
	final SyncResponseDTO response;

	try {
	    initServiceParams();
	    if (task.isSignContract()) {
		try {
		    SimpleDateFormat format = new SimpleDateFormat("yyyyMMddHH:MM:SS");
		    String mcService = HandlerLookupEjb.getSystemParameterManager()
			    .getSystemParameter(EnumSystemParameterName.MCSERVICE_SIGN_CONTRACT).getValue();
		    MCServiceClient client = new MCServiceClient();
		    ArrayList<MCServiceDTO> services = new ArrayList<MCServiceDTO>();
		    services.add(new MCServiceDTO(mcService + format.format(new Date()), mcService));
		    client.createUpdateServices(services);
		    task.setMcServiceSignContract(services.get(0).getExternalRefId());
		} catch (Exception e) {
		    logger.debug("New work order process, error creating sign contract mc service " + e.getMessage());
		}
	    }
	    parameters.putAll(processTaskExServiceParams);
	    parameters.putAll(getCreateServiceParams(task));
	    response = SYNC_PROCESS_TASK_EX_SERVICE.execute(parameters, EnumActionTypeSyncPTE.CREATE, task);
	} catch (BaseException e) {
	    logger.error("Error creating task with CallId " + task.getCallId(), e);
	    throw new SynchronizationException(e.getMessage());
	}

	return (String) response.getParams().get(SyncParameterKey.RESPONSE_RETURN_CODE);
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.interfaces.sync.ISyncProcessTaskExRemote#editTask(com.
     * millicom.rm.api.dto.ProcessTaskExDTO)
     */
    @Override
    public String editTask(ProcessTaskExDTO task) throws SynchronizationException {
	final Map<EnumProcessTaskEx, Object> parameters = new HashMap<EnumProcessTaskEx, Object>();
	final SyncResponseDTO response;

	try {
	    initServiceParams();
	    parameters.putAll(processTaskExServiceParams);
	    parameters.putAll(getEditServiceParams(task));
	    response = SYNC_PROCESS_TASK_EX_SERVICE.execute(parameters, EnumActionTypeSyncPTE.EDIT, task);
	} catch (BaseException e) {
	    logger.error("Error editing task with CallId " + task.getCallId(), e);
	    throw new SynchronizationException(e.getMessage());
	}

	return (String) response.getParams().get(SyncParameterKey.RESPONSE_RETURN_CODE);
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.interfaces.sync.ISyncProcessTaskExRemote#cancelTask(com.
     * millicom.rm.api.dto.ProcessTaskExDTO)
     */
    @Override
    public String cancelTask(ProcessTaskExDTO task) throws SynchronizationException {
	final Map<EnumProcessTaskEx, Object> parameters = new HashMap<EnumProcessTaskEx, Object>();
	final SyncResponseDTO response;

	try {
	    initServiceParams();
	    parameters.putAll(processTaskExServiceParams);
	    parameters.putAll(getCancelServiceParams(task));
	    response = SYNC_PROCESS_TASK_EX_SERVICE.execute(parameters, EnumActionTypeSyncPTE.CANCEL, task);
	} catch (BaseException e) {
	    logger.error("Error canceling task with CallId " + task.getCallId(), e);
	    throw new SynchronizationException(e.getMessage());
	}

	return (String) response.getParams().get(SyncParameterKey.RESPONSE_RETURN_CODE);
    }

    /**
     * Gets parameters for create task
     * 
     * @param task
     * @return
     * @throws BasePersistenceException
     */
    private Map<EnumProcessTaskEx, Object> getCreateServiceParams(ProcessTaskExDTO task)
	    throws BasePersistenceException {
	final Map<EnumProcessTaskEx, Object> parameters = new HashMap<EnumProcessTaskEx, Object>();

	final Node nodo = task.getNodo();
	final Region region = task.getRegion();
	final District district = task.getDistrict();
	final TaskTypeCategory ttc = task.getTaskTypeCategory();
	final TaskType tt = task.getTaskType();

	parameters.put(EnumProcessTaskEx.NODO_NAME, nodo != null ? nodo.getName() : STRING_EMPTY);
	parameters.put(EnumProcessTaskEx.CALL_ID, task.getCallId());
	parameters.put(EnumProcessTaskEx.NUMBER, task.getNumber());
	parameters.put(EnumProcessTaskEx.PRIORITY, task.getPriority());
	parameters.put(EnumProcessTaskEx.DURATION, task.getDuration());
	parameters.put(EnumProcessTaskEx.EARLY_START, task.getEarlyStart());
	parameters.put(EnumProcessTaskEx.DUE_DATE, calculateOpenDueDate(task.getEarlyStart(), task.getDuration()));
	parameters.put(EnumProcessTaskEx.OPEN_DATE, task.getOpenDate());
	parameters.put(EnumProcessTaskEx.AREA, AREA);
	parameters.put(EnumProcessTaskEx.REGION_NAME, region != null ? region.getName() : STRING_EMPTY);
	parameters.put(EnumProcessTaskEx.DISTRICT, district != null ? district.getName() : STRING_EMPTY);
	parameters.put(EnumProcessTaskEx.STREET, task.getmCBillingAccountInfo());
	parameters.put(EnumProcessTaskEx.MC_BILLING_ACCOUNT_INFO, task.getmCBillingAccountInfo());
	parameters.put(EnumProcessTaskEx.CITY, task.getCity());
	parameters.put(EnumProcessTaskEx.TASK_TYPE_CATEGORY, ttc != null ? ttc.getName() : STRING_EMPTY);
	parameters.put(EnumProcessTaskEx.TASK_TYPE, tt != null ? tt.getName() : STRING_EMPTY);
	parameters.put(EnumProcessTaskEx.APPOINTMENT_START, task.getAppointmentStart());
	parameters.put(EnumProcessTaskEx.APPOINTMENT_FINISH, task.getAppointmentFinish());
	parameters.put(EnumProcessTaskEx.CUSTOMER, task.getCustomer());
	parameters.put(EnumProcessTaskEx.NUMBER_OF_REQ_ENGINEERS, task.getNumberOfRequiredEngineers());
	parameters.put(EnumProcessTaskEx.CONTACT_PHONE_NUMBER, task.getContactPhoneNumber());
	parameters.put(EnumProcessTaskEx.REQUIRED_CREW_SIZE, REQ_CREW_SIZE_NEW_TASK);
	parameters.put(EnumProcessTaskEx.MC_WORK_PACKAGE_DESCRIPTION, task.getmCWorkPackageDescription());
	parameters.put(EnumProcessTaskEx.MC_CUSTOMER_CODE, task.getmCCustomerCode());
	parameters.put(EnumProcessTaskEx.MC_CUSTOMER_PHONE_NUMBER, task.getmCCustomerPhoneNumber());
	parameters.put(EnumProcessTaskEx.MC_CONNECTION_DATA, task.getmCConnectionData());
	parameters.put(EnumProcessTaskEx.EXTERNAL_REF_ID, task.getExternalRefId());
	parameters.put(EnumProcessTaskEx.MC_COMMENT, task.getmCComment());
	parameters.put(EnumProcessTaskEx.COMMENT, task.getComment());
	parameters.put(EnumProcessTaskEx.CONTACT_NAME, task.getContactName());
	parameters.put(EnumProcessTaskEx.MC_CONTACT_EMAIL, task.getmCContactEmail());
	parameters.put(EnumProcessTaskEx.TIME_ZONE, TIME_ZONE);
	parameters.put(EnumProcessTaskEx.MC_SERVICE_SIGN_CONTRACT, task.getMcServiceSignContract());

	return parameters;
    }

    /**
     * @param earlyStart
     * @param taskDuration
     * @return
     * @throws BasePersistenceException
     */
    private Date calculateOpenDueDate(Date earlyStart, Long taskDuration) throws BasePersistenceException {

	String earlyMargen = HandlerLookupEjb.getSystemParameterManager()
		.getSystemParameterStringValue(EnumSystemParameterName.MARGEN_EARLY_DATE);

	Date auxOpenDueDate = DateUtils.addHours(earlyStart, NumberUtils.toInt(earlyMargen));
	Long durationMinuts = (taskDuration / 60);
	auxOpenDueDate = DateUtils.addMinutes(auxOpenDueDate, durationMinuts.intValue());

	return auxOpenDueDate;
    }

    /**
     * Gets parameters for edit task
     * 
     * @param task
     * @return
     * @throws BasePersistenceException
     */
    private Map<EnumProcessTaskEx, Object> getEditServiceParams(ProcessTaskExDTO task) throws BasePersistenceException {
	final Map<EnumProcessTaskEx, Object> parameters = new HashMap<EnumProcessTaskEx, Object>();

	final Node nodo = task.getNodo();
	final Region region = task.getRegion();
	final District district = task.getDistrict();
	final TaskTypeCategory ttc = task.getTaskTypeCategory();
	final TaskType tt = task.getTaskType();

	parameters.put(EnumProcessTaskEx.NODO_NAME, nodo != null ? nodo.getName() : STRING_EMPTY);
	parameters.put(EnumProcessTaskEx.CALL_ID, task.getCallId());
	parameters.put(EnumProcessTaskEx.EXTERNAL_REF_ID, task.getExternalRefId());
	parameters.put(EnumProcessTaskEx.NUMBER, task.getNumber());
	parameters.put(EnumProcessTaskEx.PRIORITY, task.getPriority());
	parameters.put(EnumProcessTaskEx.DURATION, task.getDuration());
	parameters.put(EnumProcessTaskEx.EARLY_START, task.getEarlyStart());
	parameters.put(EnumProcessTaskEx.DUE_DATE, calculateOpenDueDate(task.getEarlyStart(), task.getDuration()));
	parameters.put(EnumProcessTaskEx.OPEN_DATE, task.getOpenDate());
	parameters.put(EnumProcessTaskEx.AREA, AREA);
	parameters.put(EnumProcessTaskEx.REGION_NAME, region != null ? region.getName() : STRING_EMPTY);
	parameters.put(EnumProcessTaskEx.DISTRICT, district != null ? district.getName() : STRING_EMPTY);
	parameters.put(EnumProcessTaskEx.STREET, task.getmCBillingAccountInfo());
	parameters.put(EnumProcessTaskEx.CITY, task.getCity());
	parameters.put(EnumProcessTaskEx.TASK_TYPE_CATEGORY, ttc != null ? ttc.getName() : STRING_EMPTY);
	parameters.put(EnumProcessTaskEx.TASK_TYPE, tt != null ? tt.getName() : STRING_EMPTY);
	parameters.put(EnumProcessTaskEx.APPOINTMENT_START, task.getAppointmentStart());
	parameters.put(EnumProcessTaskEx.APPOINTMENT_FINISH, task.getAppointmentFinish());
	parameters.put(EnumProcessTaskEx.CUSTOMER, task.getCustomer());
	parameters.put(EnumProcessTaskEx.NUMBER_OF_REQ_ENGINEERS, task.getNumberOfRequiredEngineers());
	parameters.put(EnumProcessTaskEx.CONTACT_PHONE_NUMBER, task.getContactPhoneNumber());
	parameters.put(EnumProcessTaskEx.REQUIRED_CREW_SIZE, REQ_CREW_SIZE_NEW_TASK);
	parameters.put(EnumProcessTaskEx.MC_WORK_PACKAGE_DESCRIPTION, task.getmCWorkPackageDescription());
	parameters.put(EnumProcessTaskEx.MC_CUSTOMER_CODE, task.getmCCustomerCode());
	parameters.put(EnumProcessTaskEx.MC_CUSTOMER_PHONE_NUMBER, task.getmCCustomerPhoneNumber());
	parameters.put(EnumProcessTaskEx.MC_CONNECTION_DATA, task.getmCConnectionData());
	parameters.put(EnumProcessTaskEx.CONTACT_NAME, task.getContactName());
	parameters.put(EnumProcessTaskEx.MC_CONTACT_EMAIL, task.getmCContactEmail());
	parameters.put(EnumProcessTaskEx.TIME_ZONE, TIME_ZONE);
	parameters.put(EnumProcessTaskEx.MC_COMMENT,
		!StringUtils.isEmpty(task.getmCComment()) ? task.getmCComment() : task.getComment());
	parameters.put(EnumProcessTaskEx.COMMENT, task.getComment());
	parameters.put(EnumProcessTaskEx.CONTRACT_TYPE, task.getContractType().getName());
	parameters.put(EnumProcessTaskEx.MC_BUILDING_TYPE, task.getBuildingType());

	return parameters;
    }

    /**
     * Gets parameters for cancel task
     * 
     * @param task
     * @return
     */
    private Map<EnumProcessTaskEx, Object> getCancelServiceParams(ProcessTaskExDTO task) {
	final Map<EnumProcessTaskEx, Object> parameters = new HashMap<EnumProcessTaskEx, Object>();

	final Node nodo = task.getNodo();
	final Region region = task.getRegion();
	final District district = task.getDistrict();
	final ClosingReason cr = task.getCancellationReason();

	parameters.put(EnumProcessTaskEx.NODO_NAME, nodo != null ? nodo.getName() : STRING_EMPTY);
	parameters.put(EnumProcessTaskEx.CALL_ID, task.getCallId());
	parameters.put(EnumProcessTaskEx.NUMBER, task.getNumber());
	parameters.put(EnumProcessTaskEx.AREA, AREA);
	parameters.put(EnumProcessTaskEx.REGION_NAME, region != null ? region.getName() : STRING_EMPTY);
	parameters.put(EnumProcessTaskEx.DISTRICT, district != null ? district.getName() : STRING_EMPTY);
	parameters.put(EnumProcessTaskEx.STREET, task.getmCBillingAccountInfo());
	parameters.put(EnumProcessTaskEx.CITY, task.getCity());
	parameters.put(EnumProcessTaskEx.CANCELLATION_REASON, cr != null ? cr.getName() : STRING_EMPTY);

	return parameters;
    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.millicom.rm.interfaces.sync.ISyncProcessTaskExRemote#getAppointments(
     * com.millicom.rm.entity.dto.GetAppointmentsDTO)
     */
    public List<ResponseAvailabilityAppointmentDTO> getAppointments(GetAppointmentsDTO data)
	    throws SynchronizationException, BasePersistenceException {
	initServiceParams();
	RequestGetAvailabilityAppointmentDTO requestAppointmentDTO = new RequestGetAvailabilityAppointmentDTO();

	requestAppointmentDTO.setArea(AREA);
	requestAppointmentDTO.setCallID(data.getCallID());
	requestAppointmentDTO.setCity(data.getNode().getCity());
	requestAppointmentDTO.setCountryID(COUNTRY);
	requestAppointmentDTO.setDistrict(data.getDistrict().getName());
	requestAppointmentDTO.setDueDate(data.getDueDate());
	requestAppointmentDTO.setDuration(data.getTaskType().getDuration());
	requestAppointmentDTO.setEarlyStart(data.getEarlyStart());
	requestAppointmentDTO.setExcludeCurrentAppointment(Boolean.FALSE);
	requestAppointmentDTO.setLateStart(null);
	requestAppointmentDTO.setMCBillingAccountInfo(null);
	requestAppointmentDTO.setNodeName(data.getNode().getName());
	requestAppointmentDTO.setNumber(NumberUtils.INTEGER_ONE);
	requestAppointmentDTO.setNumberOfRequiredEngineers(NumberUtils.INTEGER_ONE);
	requestAppointmentDTO.setOpenDate(data.getOpenDate());
	requestAppointmentDTO.setPeriodStart(data.getStartPeriod());
	requestAppointmentDTO.setPeriodFinish(data.getFinishPeriod());
	requestAppointmentDTO.setPriority(data.getTaskType().getPriority());
	requestAppointmentDTO.setProfile(AM_PM_PROFILE);
	requestAppointmentDTO.setRegion(data.getRegion().getName());
	requestAppointmentDTO.setTaskType(data.getTaskType().getName());
	requestAppointmentDTO.setTaskTypeCategory(data.getCategory().getName());
	requestAppointmentDTO.setTimeZone(TIME_ZONE);
	requestAppointmentDTO.setLongitude(data.getNode().getLongitude().toString());
	requestAppointmentDTO.setLatitude(data.getNode().getLatitude().toString());

	return SYNC_APPOINTMENT_SERVICE.getAppointments(requestAppointmentDTO);
    }

}
