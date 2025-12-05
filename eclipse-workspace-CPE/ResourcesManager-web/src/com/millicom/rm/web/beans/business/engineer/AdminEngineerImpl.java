package com.millicom.rm.web.beans.business.engineer;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import javax.faces.application.FacesMessage;

import org.apache.commons.lang.StringUtils;
import org.primefaces.model.DualListModel;

import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.enums.EnumEngineerPosition;
import com.millicom.rm.api.enums.EnumErrorType;
import com.millicom.rm.api.enums.EnumFileConfiguration;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.EntityWithRelationshipException;
import com.millicom.rm.api.exceptions.SynchronizationException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.ISynchronizer;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.api.util.RMUtil;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.api.validations.DetailValidationRequiredField;
import com.millicom.rm.api.validations.HandlerValidationFormFields;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.entity.business.Area;
import com.millicom.rm.entity.business.Calendar;
import com.millicom.rm.entity.business.Country;
import com.millicom.rm.entity.business.District;
import com.millicom.rm.entity.business.Engineer;
import com.millicom.rm.entity.business.EngineerDistrict;
import com.millicom.rm.entity.business.EngineerHistory;
import com.millicom.rm.entity.business.EngineerHistoryCategory;
import com.millicom.rm.entity.business.EngineerPosition;
import com.millicom.rm.entity.business.EngineerSkill;
import com.millicom.rm.entity.business.EngineerType;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.Region;
import com.millicom.rm.entity.business.Skill;
import com.millicom.rm.entity.security.SystemParameter;
import com.millicom.rm.files.MappedFileClassBase;
import com.millicom.rm.files.mappedclass.EngineerMappedClass;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.business.IManagerEngineerRemote;
import com.millicom.rm.interfaces.sync.SynchronizerFactory;
import com.millicom.rm.web.beans.handler.HandlerEntityValues;
import com.millicom.rm.web.beans.security.auth.LoginView;
import com.millicom.rm.web.common.BehaviorClear;
import com.millicom.rm.web.common.BehaviorDelete;
import com.millicom.rm.web.common.BehaviorEdit;
import com.millicom.rm.web.common.BehaviorForward;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorImport;
import com.millicom.rm.web.common.BehaviorSave;
import com.millicom.rm.web.common.BehaviorSearch;
import com.millicom.rm.web.common.BehaviorSync;
import com.millicom.rm.web.util.FacesMessages;
import com.millicom.rm.web.util.FacesUtil;
import com.millicom.rm.web.util.SessionVariable;

/**
 * 
 * @author stefanini
 *
 */
public class AdminEngineerImpl implements BehaviorGlobal, BehaviorClear, BehaviorSearch, BehaviorDelete, BehaviorEdit,
	BehaviorSave, BehaviorForward, BehaviorSync, BehaviorImport, Serializable {
    /**
     * The serialVersionUID
     */
    private static final long serialVersionUID = 1L;

    /**
     * The logger attribute
     */
    private static RMLogger logger = RMLoggerFactory.getLogger(AdminEngineerImpl.class);

    /**
     * The listValidations attribute
     */
    private List<DetailError> listValidations;

    /**
     * The engineer attribute
     */
    private Engineer engineer;

    /**
     * The engineer history attribute
     */
    private EngineerHistory engineerHistory;

    private EngineerHistory selectedEngineerHistory;
    /**
     * The engineer history category attribute
     */
    private EngineerHistoryCategory engineerCategory;

    /**
     * The engineerHistortList attribute
     */
    private List<EngineerHistory> engineerHistoryList;
    /**
     * The engineerList attribute
     */
    /**
     * Variable for list of the engineer history category
     */
    private List<EngineerHistoryCategory> categories;

    private EngineerList engineerList;
    /**
     * The show delete button.
     */
    private Boolean showEditButton;
    /**
     * The ID_FIELD_NAME constant
     */
    private static final String ID_FIELD_NAME = "formEngineerActions:engineerTab:name";

    /**
     * The ID_FIELD_LOGGING_NAME constant
     */
    private static final String ID_FIELD_LOGGING_NAME = "formEngineerActions:engineerTab:loginName";

    /**
     * The ID_FIELD_LOGGING_NAME constant
     */
    private static final String ID_FIELD_VEHICLE_REGISTRATION = "formEngineerActions:engineerTab:vehicleRegistration";

    /**
     * The ID_FIELD_IDENTIFICATION constant
     */
    private static final String ID_FIELD_IDENTIFICATION = "formEngineerActions:engineerTab:identification";

    /**
     * The ID_FIELD_ENGINEER_CODE constant
     */
    private static final String ID_FIELD_ENGINEER_EMAIL = "formEngineerActions:engineerTab:email";

    /**
     * The ID_FIELD_PHONE_CONTACT1 constant
     */
    private static final String ID_FIELD_PHONE_CONTACT1 = "formEngineerActions:engineerTab:contactPhone1";

    /**
     * The ID_FIELD_CITY constant
     */
    private static final String ID_FIELD_CITY = "formEngineerActions:engineerTab:city";

    /**
     * The ID_FIELD_CITY constant
     */
    private static final String ID_FIELD_LONGITUDE = "formEngineerActions:engineerTab:longitude";

    /**
     * The ID_FIELD_CITY constant
     */
    private static final String ID_FIELD_LATITUDE = "formEngineerActions:engineerTab:latitude";

    /**
     * The ID_FIELD_STREET constant
     */
    private static final String ID_FIELD_STREET = "formEngineerActions:engineerTab:street";

    /**
     * The ID_FIELD_STREET constant
     */
    private static final String ID_FIELD_DISTRICT = "formEngineerActions:engineerTab:district";

    /**
     * The HISTORY_ENGINEER CONSTANT
     */

    private static final String ID_FIELD_HISTORY_CLASIFICATION = "formEngineerActions:engineerTab:clasification";

    private static final String ID_FIELD_HISTORY_DATE = "formEngineerActions:engineerTab:entryHistoryDate";

    private static final String ID_FIELD_HISTORY_DESCRIPTION = "formEngineerActions:engineerTab:engineerHistoryDescription";

    /**
     * The technicianList
     */
    private List<Engineer> technicianList;

    /**
     * The auxiliaryList
     */
    private List<Engineer> auxiliaryList;

    /**
     * The TAB_INDEX_2 constant
     */
    private static final int TAB_INDEX_2 = 2;

    /**
     * The TAB_INDEX_4 constant
     */
    private static final int TAB_INDEX_4 = 4;

    /**
     * The TAB_INDEX_5 constant
     */
    private static final int TAB_INDEX_5 = 5;

    /**
     * The districtList
     */
    private List<District> districtList;

    /**
     * The today constant
     */
    private Date today;

    /**
     * 
     */
    private Long supervisorId;

    /**
     * 
     */
    private SystemParameter countryParameter;

    /**
     * 
     */
    private SystemParameter areaParameter;

    /**
     * 
     */
    private SystemParameter countryParameterName;

    /**
     * The listRequiredFieldsTab1 attribute
     */
    private List<DetailValidationRequiredField> listRequiredFieldsTab1 = Arrays.asList(
	    new DetailValidationRequiredField(ID_FIELD_NAME, "name"),
	    new DetailValidationRequiredField(ID_FIELD_LOGGING_NAME, "loginName"),
	    new DetailValidationRequiredField(ID_FIELD_IDENTIFICATION, "engineerId"),
	    new DetailValidationRequiredField(ID_FIELD_PHONE_CONTACT1, "phoneContact1"),
	    new DetailValidationRequiredField(ID_FIELD_ENGINEER_EMAIL, "email"));

    /**
     * The listRequiredFieldsTab2 attribute
     */
    private List<DetailValidationRequiredField> listRequiredFieldsTab2 = Arrays.asList(
	    new DetailValidationRequiredField(ID_FIELD_STREET, "street"),
	    new DetailValidationRequiredField(ID_FIELD_CITY, "city"),
	    new DetailValidationRequiredField(ID_FIELD_LONGITUDE, "longitudeLong"),
	    new DetailValidationRequiredField(ID_FIELD_LATITUDE, "latitudeLong"),
	    new DetailValidationRequiredField(ID_FIELD_AREA, "area"),
	    new DetailValidationRequiredField(ID_FIELD_REGION, "region"),
	    new DetailValidationRequiredField(ID_FIELD_DISTRICT, "district"));

    /**
     * The listRequiredFieldsTab6 attribute
     */
    private List<DetailValidationRequiredField> listRequiredFieldsTab6 = Arrays.asList(
	    new DetailValidationRequiredField(ID_FIELD_HISTORY_CLASIFICATION, "clasification"),
	    new DetailValidationRequiredField(ID_FIELD_HISTORY_DATE, "entryHistoryDate"),
	    new DetailValidationRequiredField(ID_FIELD_HISTORY_DESCRIPTION, "engineerHistoryDescription"));
    /**
     * The ID_FIELD_PROVIDER constant
     */
    private static final String ID_FIELD_PROVIDER = "formEngineerActions:engineerTab:provider";

    /**
     * The ID_FIELD_ENGINEER_POSITION constant
     */
    private static final String ID_FIELD_ENGINEER_POSITION = "formEngineerActions:engineerTab:engineerPosition";

    /**
     * The ID_FIELD_ENGINEER_TYPE constant
     */
    private static final String ID_FIELD_ENGINEER_TYPE = "formEngineerActions:engineerTab:engineerType";

    /**
     * The ID_FIELD_AREA constant
     */
    private static final String ID_FIELD_AREA = "formEngineerActions:engineerTab:area";

    /**
     * The ID_FIELD_REGION constant
     */
    private static final String ID_FIELD_REGION = "formEngineerActions:engineerTab:region";

    /**
     * The ID_FIELD_CALENDAR constant
     */
    private static final String ID_FIELD_CALENDAR = "formEngineerActions:engineerTab:calendar";

    /**
     * The ID_FIELD_TECHNICAL_CODE constant
     */
    private static final String ID_FIELD_TECHNICAL_CODE = "formEngineerActions:engineerTab:engineerCode";

    /**
     * The listRequiredFieldsTab1 attribute
     */
    private List<DetailValidationRequiredField> listRequiredFieldsTab5 = Arrays.asList(
	    new DetailValidationRequiredField(ID_FIELD_PROVIDER, "provider"),
	    new DetailValidationRequiredField(ID_FIELD_ENGINEER_POSITION, "engineerPosition"),
	    new DetailValidationRequiredField(ID_FIELD_ENGINEER_TYPE, "engineerType"),
	    new DetailValidationRequiredField(ID_FIELD_CALENDAR, "calendar"),
	    new DetailValidationRequiredField(ID_FIELD_TECHNICAL_CODE, "technicalCode"));

    /**
     * The activeIndex attribute
     */
    private Integer activeIndex;

    /**
     * The isEdit attribute
     */
    private Boolean isEdit;

    /**
     * The skills attribute
     */
    private DualListModel<Skill> skills;

    /**
     * The districts attribute
     */
    private DualListModel<District> districts;

    /**
     * 
     */
    private List<Region> regionsOfArea;

    /**
     * 
     */
    private Calendar originalBaseCalendar;

    /**
     * 
     */
    private Calendar originalEngineerCalendar;

    /**
     * 
     */
    private boolean disabledSaveButton;

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorGlobal#init()
     */
    @Override
    public void init() throws BaseException {

	engineer = new Engineer();
	engineer.setStatus(EnumStatus.ACTIVE);
	engineerList = new EngineerList();
	engineerList.populateQueryParams(engineer);
	listValidations = new ArrayList<DetailError>();
	countryParameter = HandlerLookupEjb.getSystemParameterManager()
		.getSystemParameter(EnumSystemParameterName.CODE_COUNTRY);
	countryParameterName = HandlerLookupEjb.getSystemParameterManager()
		.getSystemParameter(EnumSystemParameterName.COUNTRY_NAME);
	areaParameter = HandlerLookupEjb.getSystemParameterManager()
		.getSystemParameter(EnumSystemParameterName.CODE_AREA);
	districtList = new ArrayList<District>();
	engineerHistory = new EngineerHistory();
	engineerHistoryList = new ArrayList<EngineerHistory>();
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorClear#clear()
     */
    @Override
    public void clear() throws BaseException {
	engineerList.initExclusiveInsertion();
	listValidations = new ArrayList<DetailError>();
	setFocus(ID_FIELD_NAME.replace("%", String.valueOf(0)));

    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorSearch#search()
     */
    @Override
    public Boolean search() throws BaseException, ValidationException {
	engineer = (Engineer) engineerList.getObjNewRow().clone();
	engineer.setStatus(EnumStatus.ACTIVE);
	engineerList = new EngineerList();
	engineerList.populateQueryParams(engineer);
	return !engineerList.isEmptyResultList();
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorDelete#delete()
     */
    @Override
    public ResultMessage delete() throws BaseException, ValidationException {
	listValidations = new ArrayList<DetailError>();

	List<Engineer> selectedEngineerList = engineerList.getSelectedRows();

	ResultMessage resultMessage = new ResultMessage();

	if (selectedEngineerList == null || selectedEngineerList.isEmpty()) {
	    return new ResultMessage(KeyMessages.WARN_NOT_RECORDS_DELETE);
	}

	for (Engineer selected : selectedEngineerList) {

	    String engineerName = selected.getName();

	    if (EnumStatus.INACTIVE.equals(selected.getStatus())) {
		resultMessage.addResultMessage(KeyMessages.ERROR_ENGINEER_INACTIVE, engineerName);
	    }

	    selected.setDateInactivation(new Date());
	    selected.setActive(false);

	    try {
		getSynchronizer().delete(selected, EnumDataSync.SYNC_ENGINEER);
	    } catch (EntityWithRelationshipException e) {
		logger.debug("The engineer can not be deleted, it has related information", e);
		resultMessage.addResultMessage(KeyMessages.ERROR_ENGINEER_INFO_ASSOCIATED, engineerName);
	    }

	    init();
	    engineerList.markDataAsDirty();

	    resultMessage.addResultMessage(KeyMessages.INFO_ENGINEER_SUCCESS_DELETE, engineerName);

	    // Phase 5 REF003 Click license begin
	    int licenses = 0, usedLicenses = 0;
	    try {
		usedLicenses = HandlerLookupEjb.getEngineerManager().getUsedClickLicenses();
		licenses = HandlerLookupEjb.getEngineerManager().getClickLicenses();
	    } catch (Exception e) {
		logger.debug(e.getStackTrace());
	    }
	    FacesMessages.printMessage(null, MessagesProperties
		    .getProperty(KeyMessages.MSG_WARN_ENGINEER_CLICK_LICENSE_RELEASE, licenses - usedLicenses),
		    FacesMessage.SEVERITY_WARN);
	    // Phase 5 REF003 Click license end
	}

	return resultMessage;
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorEdit#edit()
     */
    @Override
    public ResultMessage edit() throws BaseException {
	if (listValidations.isEmpty() && engineer.getId() != null) {
	    // Phase 5 REF003 Click license begin
	    int licenses = 0, usedLicenses = 0;
	    IManagerEngineerRemote engineerBean = HandlerLookupEjb.getEngineerManager();
	    try {
		licenses = engineerBean.getClickLicenses();
	    } catch (Exception e) {
		logger.debug(e.getMessage());
		throw new ValidationException(
			MessagesProperties.getProperty(KeyMessages.MSG_ERROR_ENGINEER_CLICK_LICENSE_CONSUME));
	    }

	    usedLicenses = engineerBean.getUsedClickLicenses();
	    Engineer engineerDBState = null;
	    if (engineer.getId() != null) {
		try {
		    engineerDBState = engineerBean.findById(engineer.getId());
		} catch (BasePersistenceException e) {
		    logger.debug(e.getStackTrace());
		}
	    }

	    if (!engineerDBState.getActive().equals(engineer.getActive())) {

		if (engineer.getActive() && (usedLicenses + 1) > licenses) {
		    engineer.setActive(false);
		    FacesMessages.printMessage(null,
			    MessagesProperties.getProperty(KeyMessages.MSG_WARN_ENGINEER_CLICK_LICENSE, usedLicenses),
			    FacesMessage.SEVERITY_WARN);
		} else if (engineer.getActive()) {
		    FacesMessages.printMessage(null,
			    MessagesProperties.getProperty(KeyMessages.MSG_WARN_ENGINEER_CLICK_LICENSE_ACTIVATED,
				    licenses - (usedLicenses + 1)),
			    FacesMessage.SEVERITY_WARN);
		} else if (!engineer.getActive()) {
		    FacesMessages.printMessage(null,
			    MessagesProperties.getProperty(KeyMessages.MSG_WARN_ENGINEER_CLICK_LICENSE_RELEASE,
				    String.valueOf((licenses + 1) - usedLicenses)),
			    FacesMessage.SEVERITY_WARN);
		}
	    }
	    // Phase 5 REF003 Click license end
	    engineer.setMobileClient(Boolean.TRUE);

	    if (engineer.getCrewForInternalUse() == null) {
		engineer.setCrewForInternalUse(Boolean.FALSE);
	    }

	    List<EngineerSkill> engineerSkillsToInactivate = HandlerLookupEjb.getEngineerSkillManager()
		    .getEngineerSkillByEngineerId(engineer.getId());

	    List<EngineerDistrict> engineerDistrictsToInactivate = HandlerLookupEjb.getEngineerDistrictManager()
		    .getEngineerDistrictsByEngineerId(engineer.getId());

	    if (engineerSkillsToInactivate != null && !engineerSkillsToInactivate.isEmpty()) {
		HandlerLookupEjb.getEngineerSkillManager().delete(engineerSkillsToInactivate);
	    }
	    if (engineerDistrictsToInactivate != null && !engineerDistrictsToInactivate.isEmpty()) {
		HandlerLookupEjb.getEngineerDistrictManager().delete(engineerDistrictsToInactivate);
	    }

	    for (Skill skill : skills.getTarget()) {
		EngineerSkill engineerSkill = new EngineerSkill();
		engineerSkill.setSkill(skill);
		engineerSkill.setEngineer(engineer);
		HandlerLookupEjb.getEngineerSkillManager().persist(engineerSkill);
	    }
	    for (District district : districts.getTarget()) {
		EngineerDistrict engineerDistrict = new EngineerDistrict();
		engineerDistrict.setEngineer(engineer);
		engineerDistrict.setDistrict(district);

		HandlerLookupEjb.getEngineerDistrictManager().persist(engineerDistrict);
	    }

	    engineer.setDistricts(districts.getTarget());
	    if (!districts.getTarget().contains(engineer.getDistrict())) {
		engineer.getDistricts().add(engineer.getDistrict());
	    }
	    engineer.setSkills(skills.getTarget());
	    engineer.setCountry(new Country(Long.parseLong(countryParameter.getValue())));
	    engineer.getCountry().setName(countryParameterName.getValue());

	    Calendar calendar = engineer.getCalendar();

	    if (originalBaseCalendar != null && calendar != null) {
		if (originalBaseCalendar.getKey().longValue() != calendar.getKey().longValue()) {

		    originalEngineerCalendar.setBaseCalendar(calendar);
		    originalEngineerCalendar.setName(engineer.getTechnicalCode());
		    getCalendarSynchronizer().edit(originalEngineerCalendar, EnumDataSync.SYNC_CALENDAR);

		    Calendar cal = new Calendar(originalEngineerCalendar.getId());
		    cal.setBaseCalendar(calendar);
		    originalEngineerCalendar.setBaseCalendar(cal);
		    engineer.setCalendar(originalEngineerCalendar);

		} else {
		    originalEngineerCalendar.setName(engineer.getTechnicalCode());
		    engineer.setCalendar(originalEngineerCalendar);
		    getCalendarSynchronizer().edit(originalEngineerCalendar, EnumDataSync.SYNC_CALENDAR);

		}
	    }

	    getSynchronizer().edit(engineer, EnumDataSync.SYNC_ENGINEER);

	    engineerList.markDataAsDirty();
	    return new ResultMessage(KeyMessages.INFO_ENGINEER_SUCCESS_UPDATE, new Object[] { engineer.getName() });
	}

	return null;
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorEdit#validateEdit()
     */
    @Override
    public void validateEdit() throws ValidationException {

	listValidations = new ArrayList<DetailError>();

	if (engineer != null && engineer.getId() != null) {

	    switch (activeIndex.intValue()) {
	    case 0:
		validateTab1();
		break;
	    case 1:
		validateTab2();
		break;
	    case 2:
		break;
	    case 3:
		break;
	    case 4:
		listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(engineer,
			listRequiredFieldsTab5));
		validateTab5();
		break;

	    case 5:
		if (engineer.getVehicleRegistration() != null && !engineer.getVehicleRegistration().equals("")) {
		    Boolean existItem = Boolean.FALSE;

		    try {
			existItem = HandlerLookupEjb.getEngineerManager().existEngineerItem(engineer,
				"vehicleRegistration", engineer.getVehicleRegistration());
		    } catch (BasePersistenceException e) {
			logger.error("Error validating the engineer's vehicle registration", e);
			throw new ValidationException("Error validating action save");
		    }

		    if (existItem) {
			DetailError de = new DetailError();
			de.setCustomCodeError(KeyMessages.ERROR_ENGINEER_REGISTRATION_EXISTS);
			de.setErrorType(EnumErrorType.CUSTOM);
			de.setIdFieldError(
				HandlerValidationFormFields.getIdField(engineer, ID_FIELD_VEHICLE_REGISTRATION));
			listValidations.add(de);
		    }
		}
		break;
	    default:
		break;
	    }

	}
	if (!listValidations.isEmpty()) {
	    throw new ValidationException(listValidations);
	}

    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorSave#save()
     */
    @Override
    public ResultMessage save() throws BaseException {

	if (listValidations.isEmpty() && engineer.getId() == null) {
	    // Phase5 REF003 click license begin
	    int licenses = 0, usedLicenses = 0;
	    IManagerEngineerRemote engineerBean = HandlerLookupEjb.getEngineerManager();
	    try {
		licenses = engineerBean.getClickLicenses();
	    } catch (Exception e) {
		logger.debug(e.getStackTrace());
		throw new ValidationException(
			MessagesProperties.getProperty(KeyMessages.MSG_ERROR_ENGINEER_CLICK_LICENSE_CONSUME));
	    }

	    usedLicenses = engineerBean.getUsedClickLicenses();

	    if (engineer.getActive() && (usedLicenses + 1) > licenses) {
		engineer.setActive(false);
		FacesMessages.printMessage(null,
			MessagesProperties.getProperty(KeyMessages.MSG_WARN_ENGINEER_CLICK_LICENSE, usedLicenses),
			FacesMessage.SEVERITY_WARN);
	    } else if (engineer.getActive()) {
		FacesMessages.printMessage(null,
			MessagesProperties.getProperty(KeyMessages.MSG_WARN_ENGINEER_CLICK_LICENSE_ACTIVATED,
				licenses - (usedLicenses + 1)),
			FacesMessage.SEVERITY_WARN);
	    }
	    // Phase5 REF003 click license end

	    engineer.setCountry(new Country(Long.parseLong(countryParameter.getValue())));

	    engineer.setMobileClient(Boolean.TRUE);

	    if (engineer.getCrewForInternalUse() == null) {
		engineer.setCrewForInternalUse(Boolean.FALSE);
	    }
	    if (engineer.getDateOfEntry() == null) {
		engineer.setDateOfEntry(new Date());
	    }

	    engineer.setLongitude(engineer.getLongitudeLong().doubleValue());
	    engineer.setLatitude(engineer.getLatitudeLong().doubleValue());

	    engineer.setDistricts(districts.getTarget());
	    if (!districts.getTarget().contains(engineer.getDistrict())) {
		engineer.getDistricts().add(engineer.getDistrict());
	    }
	    engineer.setSkills(skills.getTarget());
	    engineer.getCountry().setName(countryParameterName.getValue());

	    Calendar engineerCalendar = new Calendar();
	    engineerCalendar.setName(engineer.getTechnicalCode());
	    engineerCalendar.setBase(Boolean.FALSE);
	    engineerCalendar.setBaseCalendar(engineer.getCalendar());
	    engineerCalendar.setLoginName(null);
	    engineerCalendar.setIntervalsAux(null);

	    engineerCalendar = getCalendarSynchronizer().create(engineerCalendar, EnumDataSync.SYNC_CALENDAR);

	    engineer.setCalendar(engineerCalendar);

	    engineer = getSynchronizer().create(engineer, EnumDataSync.SYNC_ENGINEER);

	    for (Skill skill : skills.getTarget()) {
		EngineerSkill engineerSkill = new EngineerSkill();
		engineerSkill.setSkill(skill);
		engineerSkill.setEngineer(engineer);
		HandlerLookupEjb.getEngineerSkillManager().persist(engineerSkill);
	    }
	    for (District district : districts.getTarget()) {
		EngineerDistrict engineerDistrict = new EngineerDistrict();
		engineerDistrict.setEngineer(engineer);
		engineerDistrict.setDistrict(district);

		HandlerLookupEjb.getEngineerDistrictManager().persist(engineerDistrict);
	    }

	    final String engineerName = engineer.getName();

	    engineer = new Engineer();
	    engineerList.markDataAsDirtyFull();

	    forwardCreate();
	    return new ResultMessage(KeyMessages.INFO_ENGINEER_SUCCESS_PERSIST, new Object[] { engineerName });
	}
	return null;
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorSave#validateSave()
     */
    // Phase5 REF012 Engineer History

    // public void engineerHistory() throws ValidationException{
    // engineerHList = new EngineerHistoryList();
    // List<EngineerHistory>engineerHistoryL = null;
    // EngineerHistoryCategoryList engCat;
    // try {
    // engineerHistoryL =
    // HandlerLookupEjb.getEngineerHistoryManageBean().getEnginnerHistoryData();
    // } catch (BasePersistenceException e) {
    // // TODO Auto-generated catch block
    // e.printStackTrace();
    // }
    // for(EngineerHistory engineerI : engineerHistoryL) {
    // engineerI.setEngineerId(getEngineer());
    //
    // }
    // updateHistory(this.engineerHList.getListSelected());
    // }
    //
    // private void updateHistory(List<EngineerHistory> listSelected) {
    // try {
    // HandlerLookupEjb.getEngineerHistoryManageBean().insertEngineerHistory(listSelected);
    // } catch (BasePersistenceException e) {
    // // TODO Auto-generated catch block
    // e.printStackTrace();
    // }
    // }
    //
    // // Phase5 REF012 Engineer History end

    @Override
    public void validateSave() throws ValidationException {

	listValidations = new ArrayList<DetailError>();

	if (engineer != null && engineer.getId() == null) {

	    if (engineer.getVehicleRegistration() != null && !engineer.getVehicleRegistration().equals("")) {
		Boolean existItem = Boolean.FALSE;

		try {
		    existItem = HandlerLookupEjb.getEngineerManager().existEngineerItem(engineer, "vehicleRegistration",
			    engineer.getVehicleRegistration());
		} catch (BasePersistenceException e) {
		    logger.error("Error validating the engineer's vehicle registration", e);
		    throw new ValidationException("Error validating action save");
		}

		if (existItem) {
		    DetailError de = new DetailError();

		    de.setCustomCodeError(KeyMessages.ERROR_ENGINEER_REGISTRATION_EXISTS);
		    de.setErrorType(EnumErrorType.CUSTOM);
		    de.setIdFieldError(HandlerValidationFormFields.getIdField(engineer, ID_FIELD_VEHICLE_REGISTRATION));
		    listValidations.add(de);
		}
	    }

	    if (!listValidations.isEmpty()) {
		throw new ValidationException(listValidations);
	    }
	}
    }

    /**
     * 
     * @param fieldId
     */
    public void setFocus(String fieldId) {
	FacesUtil.setVariableSesion(SessionVariable.FIELD_FOCUS, fieldId);
    }

    /**
     * @return the listValidations
     */
    public List<DetailError> getListValidations() {
	return listValidations;
    }

    /**
     * @param listValidations
     *            the listValidations to set
     */
    public void setListValidations(List<DetailError> listValidations) {
	this.listValidations = listValidations;
    }

    /**
     * @return the engineer
     */
    public Engineer getEngineer() {
	return engineer;
    }

    /**
     * @param engineer
     *            the engineer to set
     */
    public void setEngineer(Engineer engineer) {
	this.engineer = engineer;
    }

    /**
     * @return the engineerList
     */
    public EngineerList getEngineerList() {
	return engineerList;
    }

    /**
     * @param engineerList
     *            the engineerList to set
     */
    public void setEngineerList(EngineerList engineerList) {
	this.engineerList = engineerList;
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorForward#forwardCreate()
     */
    @SuppressWarnings("unchecked")
    @Override
    public String forwardCreate() throws BaseException {
	engineer = new Engineer();
	engineer.setArea(new Area());
	engineer.setRegion(new Region());
	today = new Date();
	engineer.setTechnicalCodeCountry(countryParameter.getValue());
	activeIndex = 0;

	HandlerEntityValues managedProvider = (HandlerEntityValues) FacesUtil.getBean(HandlerEntityValues.class,
		"handlerEntityValues");
	List<Skill> skillListSource = (List<Skill>) managedProvider.getList(new Skill(), null);
	skills = new DualListModel<Skill>(skillListSource, new ArrayList<Skill>());

	Area area = HandlerLookupEjb.getAreaManager().findById(Long.parseLong(areaParameter.getValue()));
	engineer.setArea(area);
	regionsOfArea = HandlerLookupEjb.getRegionManager().getRegionByParentArea(engineer.getArea());
	List<District> districtByArea = HandlerLookupEjb.getDistrictManager().getDistrictByArea(area);

	districts = new DualListModel<District>(districtByArea, new ArrayList<District>());
	auxiliaryList = (List<Engineer>) managedProvider
		.getEngineerListByPosition(EnumEngineerPosition.AUXILIAR.getId());
	technicianList = (List<Engineer>) managedProvider
		.getEngineerListByPosition(EnumEngineerPosition.TECHNICIAN.getId());
	engineer.setStatus(EnumStatus.ACTIVE);
	isEdit = Boolean.FALSE;
	disabledSaveButton = true;

	return "engineerForm.xhtml";
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorForward#forwardEdit()
     */
    @SuppressWarnings("unchecked")
    @Override
    public String forwardEdit() throws BaseException {
	engineer = engineerList.getSelectedRows().get(0);
	originalEngineerCalendar = engineer.getCalendar();
	originalBaseCalendar = engineer.getCalendar().getBaseCalendar();
	engineer.setCalendar(originalBaseCalendar);
	today = new Date();

	String technicalCodePrefix = engineer.getCountry().getId() + "" + engineer.getProvider().getId();
	engineer.setTechnicalCodeCountry(String.valueOf(engineer.getCountry().getId()));
	engineer.setTechnicalCodeProvider(String.valueOf(engineer.getProvider().getId()));

	if (StringUtils.contains(engineer.getTechnicalCode(), technicalCodePrefix)) {
	    engineer.setTechnicalCodeAux(engineer.getTechnicalCode().substring(technicalCodePrefix.length()));
	} else {
	    engineer.setTechnicalCodeAux(engineer.getTechnicalCode());
	}

	engineer.setLongitudeLong(engineer.getLongitude().longValue());
	engineer.setLatitudeLong(engineer.getLatitude().longValue());
	activeIndex = 0;
	regionsOfArea = HandlerLookupEjb.getRegionManager().getRegionByParentArea(engineer.getArea());
	districtList = HandlerLookupEjb.getDistrictManager().getDistrictByRegion(engineer.getRegion());
	HandlerEntityValues managedProvider = (HandlerEntityValues) FacesUtil.getBean(HandlerEntityValues.class,
		"handlerEntityValues");

	List<Skill> allSkillList = (List<Skill>) managedProvider.getList(new Skill(), null);
	List<EngineerSkill> engineerSkillsOfEngineer = HandlerLookupEjb.getEngineerSkillManager()
		.getEngineerSkillByEngineerId(engineer.getId());
	List<Skill> engineerSkills = new ArrayList<Skill>();
	List<Skill> skillSource = new ArrayList<Skill>();
	List<Skill> skillTarget = new ArrayList<Skill>();
	if (engineerSkillsOfEngineer != null) {
	    for (EngineerSkill es : engineerSkillsOfEngineer) {
		engineerSkills.add(es.getSkill());
	    }

	    if (allSkillList != null) {
		for (Skill skill : allSkillList) {
		    if (engineerSkills.contains(skill)) {
			skillTarget.add(skill);
		    } else {
			skillSource.add(skill);
		    }
		}
	    }
	}
	skills = new DualListModel<Skill>(skillSource, skillTarget);

	Area area = new Area();
	area.setId(Long.parseLong(areaParameter.getValue()));
	List<District> districtByArea = HandlerLookupEjb.getDistrictManager().getDistrictByArea(area);

	List<EngineerDistrict> engineerDistrictsOfEngineer = HandlerLookupEjb.getEngineerDistrictManager()
		.getEngineerDistrictsByEngineerId(engineer.getId());

	List<District> engineerDistricts = new ArrayList<District>();
	List<District> districtSource = new ArrayList<District>();
	List<District> districtTarget = new ArrayList<District>();
	if (engineerDistrictsOfEngineer != null) {
	    for (EngineerDistrict ed : engineerDistrictsOfEngineer) {
		engineerDistricts.add(ed.getDistrict());
	    }
	    if (districtByArea != null) {
		for (District district : districtByArea) {
		    if (engineerDistricts.contains(district)) {
			districtTarget.add(district);
		    } else {
			districtSource.add(district);
		    }
		}
	    }
	}
	districts = new DualListModel<District>(districtSource, districtTarget);
	technicianList = (List<Engineer>) managedProvider
		.getEngineerListByPosition(EnumEngineerPosition.TECHNICIAN.getId());
	if (technicianList != null && !technicianList.isEmpty()) {
	    if (technicianList.contains(engineer)) {
		technicianList.remove(engineer);
	    }
	}
	auxiliaryList = (List<Engineer>) managedProvider
		.getEngineerListByPosition(EnumEngineerPosition.AUXILIAR.getId());
	if (auxiliaryList != null && !auxiliaryList.isEmpty()) {
	    if (auxiliaryList.contains(engineer)) {
		auxiliaryList.remove(engineer);
	    }
	}
	isEdit = Boolean.TRUE;
	disabledSaveButton = false;

	engineerHistoryList = HandlerLookupEjb.getEngineerHistoryManageBean().getEnginnerHistoryData(engineer);

	return "engineerForm.xhtml";
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorForward#forwardCancel()
     */
    @Override
    public String forwardBack() throws BaseException {
	engineer = new Engineer();
	engineerList.getSelectedRows().addAll(new ArrayList<Engineer>());
	activeIndex = 0;
	init();

	return "adminEngineer.xhtml";
    }

    /**
     * Validates the fields
     * 
     * @throws ValidationException
     */
    public void validateStep() throws ValidationException {
	listValidations = new ArrayList<DetailError>();

	if (engineer != null) {

	    switch (activeIndex.intValue()) {
	    case 0:
		validateTab1();
		break;
	    case 1:
		validateTab2();
		break;
	    case 2:

		break;
	    case 3:

		break;
	    case 4:
		listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(engineer,
			listRequiredFieldsTab5));
		validateTab5();
		break;

	    case 5:
		break;

	    case 6:
		listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(engineerHistory,
			listRequiredFieldsTab6));
		validateTab6();
		break;

	    default:
		break;
	    }

	}

    }

    /**
     * Validates all fields of the tab 5
     * 
     * @throws ValidationException
     */
    private void validateTab5() throws ValidationException {

	Boolean existItem = Boolean.FALSE;

	try {
	    existItem = HandlerLookupEjb.getEngineerManager().existEngineerItem(engineer, "technicalCode",
		    engineer.getTechnicalCode());
	} catch (BasePersistenceException e) {
	    logger.error("Error validating the engineer's technical code", e);
	    throw new ValidationException("Error validating action save");
	}

	if (existItem) {
	    DetailError de = new DetailError();
	    de.setCustomCodeError(KeyMessages.ERROR_ENGINEER_TECHNICAL_CODE_EXISTS);
	    de.setErrorType(EnumErrorType.CUSTOM);
	    de.setIdFieldError(HandlerValidationFormFields.getIdField(engineer, ID_FIELD_TECHNICAL_CODE));
	    listValidations.add(de);
	}
	if (!listValidations.isEmpty()) {
	    throw new ValidationException(listValidations);
	}
    }

    private void validateTab6() throws ValidationException {
	// validates assignment date when creating a new engineerHistory
	if (engineerHistory.getAssigmentDate() == null) {
	    listValidations.add(
		    new DetailError(MessagesProperties.getProperty(KeyMessages.MSG_ERROR_ENGINEER_VALUE_REQUIRED)));
	}
	// validates categories when creating a new engineerHistory
	if (engineerHistory.getEngineerHCId() == null) {
	    listValidations.add(
		    new DetailError(MessagesProperties.getProperty(KeyMessages.MSG_ERROR_ENGINEER_VALUE_REQUIRED)));
	}
	// validates assignment date when creating a new engineerHistory
	if (engineerHistory.getDescription() == null) {
	    listValidations.add(
		    new DetailError(MessagesProperties.getProperty(KeyMessages.MSG_ERROR_ENGINEER_VALUE_REQUIRED)));
	}

    }

    /**
     * Validates all fields of the tab 1
     * 
     * @throws ValidationException
     */
    private void validateTab1() throws ValidationException {
	listValidations.addAll(
		HandlerValidationFormFields.getInstance().validateRequiredFields(engineer, listRequiredFieldsTab1));
	// Phase5 REF003 Login name validation begin
	boolean existsLoginName = HandlerLookupEjb.getEngineerManager().existsLoginName(engineer.getLoginName());
	Engineer engineerDB = null;

	if (engineer.getId() != null) {
	    try {
		engineerDB = HandlerLookupEjb.getEngineerManager().findById(engineer.getId());
	    } catch (Exception e) {
		logger.debug(e.getStackTrace());
	    }
	}
	// validates login name when creating a new engineer
	if (engineer.getId() == null && existsLoginName) {
	    listValidations.add(new DetailError(
		    MessagesProperties.getProperty(KeyMessages.MSG_ERROR_ENGINEER_CLICK_LOGIN_NAME_EXISTS)));
	}

	// validates login name when updating an engineer
	if (engineerDB != null && engineerDB.getLoginName() != engineer.getLoginName() && existsLoginName) {
	    listValidations.add(new DetailError(
		    MessagesProperties.getProperty(KeyMessages.MSG_ERROR_ENGINEER_CLICK_LOGIN_NAME_EXISTS)));
	}

	// Phase5 REF003 Login name validation end
	if (!listValidations.isEmpty()) {
	    throw new ValidationException(listValidations);
	}

	Boolean existItem = Boolean.FALSE;

	try {
	    existItem = HandlerLookupEjb.getEngineerManager().existEngineerItem(engineer, "loginName",
		    engineer.getLoginName());
	} catch (BasePersistenceException e) {
	    logger.error("Error validating the engineer's login name", e);
	    throw new ValidationException("Error validating action save");
	}

	if (existItem) {
	    DetailError de = new DetailError();
	    de.setCustomCodeError(KeyMessages.ERROR_ENGINEER_LOGIN_NAME_EXISTS);
	    de.setErrorType(EnumErrorType.CUSTOM);
	    de.setIdFieldError(HandlerValidationFormFields.getIdField(engineer, ID_FIELD_LOGGING_NAME));
	    listValidations.add(de);
	}

	try {
	    existItem = HandlerLookupEjb.getEngineerManager().existEngineerItem(engineer, "engineerId",
		    engineer.getEngineerId());
	} catch (BasePersistenceException e) {
	    logger.error("Error validating the engineer's identification name", e);
	    throw new ValidationException("Error validating action save");
	}

	if (existItem) {
	    DetailError de = new DetailError();
	    de.setCustomCodeError(KeyMessages.ERROR_ENGINEER_IDENTIFICATION_EXISTS);
	    de.setErrorType(EnumErrorType.CUSTOM);
	    de.setIdFieldError(HandlerValidationFormFields.getIdField(engineer, ID_FIELD_IDENTIFICATION));
	    listValidations.add(de);
	}

	try {
	    existItem = HandlerLookupEjb.getEngineerManager().existEngineerItem(engineer, "email", engineer.getEmail());
	} catch (BasePersistenceException e) {
	    logger.error("Error validating the engineer's email", e);
	    throw new ValidationException("Error validating action save");
	}

	if (!RMUtil.getInstance().isValidEmail(engineer.getEmail())) {
	    DetailError de = new DetailError();
	    de.setCustomCodeError(KeyMessages.ERROR_EMAIL_MALFORMED);
	    de.setErrorType(EnumErrorType.CUSTOM);
	    de.setIdFieldError(HandlerValidationFormFields.getIdField(engineer, ID_FIELD_ENGINEER_EMAIL));
	    listValidations.add(de);
	} else if (existItem) {
	    DetailError de = new DetailError();
	    de.setCustomCodeError(KeyMessages.ERROR_ENGINEER_EMAIL_EXISTS);
	    de.setErrorType(EnumErrorType.CUSTOM);
	    de.setIdFieldError(HandlerValidationFormFields.getIdField(engineer, ID_FIELD_ENGINEER_EMAIL));
	    listValidations.add(de);
	}

	if (!listValidations.isEmpty()) {
	    throw new ValidationException(listValidations);
	}
    }

    private void validateTab2() throws ValidationException {
	listValidations.addAll(
		HandlerValidationFormFields.getInstance().validateRequiredFields(engineer, listRequiredFieldsTab2));
	if (!listValidations.isEmpty()) {
	    throw new ValidationException(listValidations);
	}

	String ubication = String.valueOf(engineer.getLatitudeLong());

	if (ubication.startsWith("-")) {
	    if (ubication.length() != 9) {
		DetailError de = new DetailError();
		de.setCustomCodeError(KeyMessages.ERROR_UBICATION_SIZE);
		de.setErrorType(EnumErrorType.CUSTOM);
		de.setIdFieldError(HandlerValidationFormFields.getIdField(engineer, ID_FIELD_LATITUDE));
		listValidations.add(de);
	    }
	} else if (ubication.length() != 8) {
	    DetailError de = new DetailError();
	    de.setCustomCodeError(KeyMessages.ERROR_UBICATION_SIZE);
	    de.setErrorType(EnumErrorType.CUSTOM);
	    de.setIdFieldError(HandlerValidationFormFields.getIdField(engineer, ID_FIELD_LATITUDE));
	    listValidations.add(de);
	}

	ubication = String.valueOf(engineer.getLongitudeLong());

	if (ubication.startsWith("-")) {
	    if (ubication.length() != 9) {
		DetailError de = new DetailError();
		de.setCustomCodeError(KeyMessages.ERROR_UBICATION_SIZE);
		de.setErrorType(EnumErrorType.CUSTOM);
		de.setIdFieldError(HandlerValidationFormFields.getIdField(engineer, ID_FIELD_LONGITUDE));
		listValidations.add(de);
	    }
	} else if (ubication.length() != 8) {
	    DetailError de = new DetailError();
	    de.setCustomCodeError(KeyMessages.ERROR_UBICATION_SIZE);
	    de.setErrorType(EnumErrorType.CUSTOM);
	    de.setIdFieldError(HandlerValidationFormFields.getIdField(engineer, ID_FIELD_LONGITUDE));
	    listValidations.add(de);
	}

	if (!listValidations.isEmpty()) {
	    throw new ValidationException(listValidations);
	}

    }

    /**
     * Manage the next step for the tabs
     * 
     * @throws ValidationException
     */
    @SuppressWarnings("unchecked")
    public void nextStep() throws ValidationException {

	if (activeIndex == null) {
	    activeIndex = 0;
	}

	try {
	    validateStep();

	    if (activeIndex == TAB_INDEX_2) {
		if ((districts.getSource() == null || districts.getSource().isEmpty())
			&& (districts.getTarget() == null || districts.getTarget().isEmpty())) {
		    HandlerEntityValues managedProvider = (HandlerEntityValues) FacesUtil
			    .getBean(HandlerEntityValues.class, "handlerEntityValues");
		    districts.setSource((List<District>) managedProvider.getList(new District(), null));
		    districts.setTarget(new ArrayList<District>());
		}
	    }
	    if (activeIndex == TAB_INDEX_4) {
		disabledSaveButton = false;
	    }

	    activeIndex++;
	} catch (ValidationException e) {
	    logger.error("Error validating the data", e);
	    throw e;
	}
    }

    /**
     * 
     */
    public void onRegionChange() {
	try {
	    if (engineer.getArea() == null || engineer.getArea().getId() == null) {
		regionsOfArea = new ArrayList<Region>();
	    } else {
		regionsOfArea = HandlerLookupEjb.getRegionManager().getRegionByParentArea(engineer.getArea());
	    }
	    districtList = new ArrayList<District>();
	} catch (BasePersistenceException e) {
	    logger.error("Error getting the regions of the area", e);
	}
    }

    /**
     * 
     */
    public void onDistrictChange() {
	try {
	    districtList = HandlerLookupEjb.getDistrictManager().getDistrictByRegion(engineer.getRegion());

	} catch (BasePersistenceException e) {
	    logger.error("Error getting the districts of the region", e);
	}
    }

    /**
     * 
     */
    public void onProviderChange() {
	try {
	    if (engineer.getProvider() == null) {
		engineer.setTechnicalCodeProvider(null);
	    } else {
		engineer.setTechnicalCodeProvider(String.valueOf(engineer.getProvider().getId()));
	    }

	} catch (Exception e) {
	    logger.error("Error setting the provider code to the technical code", e);
	}
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorSave#preConfirmationSave()
     */
    @Override
    public String preConfirmationSave() {

	StringBuilder messageConfirmation = new StringBuilder();

	if (engineer != null && engineer.getId() == null) {
	    String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_CREATE_ENGINEER,
		    engineer.getName());
	    messageConfirmation.append("<p>");
	    messageConfirmation.append(message);
	    messageConfirmation.append("</p>");
	}

	return messageConfirmation.toString();

    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorEdit#preConfirmationEdit()
     */
    @Override
    public String preConfirmationEdit() {

	StringBuilder messageConfirmation = new StringBuilder();

	if (engineer != null && engineer.getId() != null) {
	    String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_EDIT_ENGINEER, engineer.getName());
	    messageConfirmation.append("<p>");
	    messageConfirmation.append(message);
	    messageConfirmation.append("</p>");
	}

	return messageConfirmation.toString();
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorDelete#preConfirmationDelete()
     */
    @Override
    public String preConfirmationDelete() {

	StringBuilder messageConfirmation = new StringBuilder();

	List<Engineer> listSelectedEngineer = engineerList.getSelectedRows();

	if (listSelectedEngineer != null && !listSelectedEngineer.isEmpty()) {

	    for (Engineer engineer : listSelectedEngineer) {
		String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_DELETE_ENGINEER,
			engineer.getName());
		messageConfirmation.append("<p>");
		messageConfirmation.append(message);
		messageConfirmation.append("</p>");
	    }
	}

	return messageConfirmation.toString();
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorSync#sync()
     */
    @Override
    public void synchronize() throws SynchronizationException {
	getSynchronizer().getData(EnumDataSync.SYNC_ENGINEER);
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorSync#getSynchronizer()
     */
    @Override
    @SuppressWarnings("unchecked")
    public ISynchronizer<Engineer> getSynchronizer() {
	return (ISynchronizer<Engineer>) SynchronizerFactory.getInstance().getSynchronizer(EnumDataSync.SYNC_ENGINEER);
    }

    /**
     * Gets the synchronizer for Calendar
     * 
     * @return
     */
    @SuppressWarnings("unchecked")
    public ISynchronizer<Calendar> getCalendarSynchronizer() {
	return (ISynchronizer<Calendar>) SynchronizerFactory.getInstance().getSynchronizer(EnumDataSync.SYNC_CALENDAR);
    }

    /**
     * Manage the previous step for the tabs
     */
    public void previousStep() {
	if (activeIndex == TAB_INDEX_5 && !isEdit) {
	    disabledSaveButton = true;
	}
	activeIndex--;
    }

    /**
     * @return the activeIndex
     */
    public Integer getActiveIndex() {
	return activeIndex;
    }

    /**
     * @param activeIndex
     *            the activeIndex to set
     */
    public void setActiveIndex(Integer activeIndex) {
	this.activeIndex = activeIndex;
    }

    /**
     * @return the isEdit
     */
    public Boolean getIsEdit() {
	return isEdit;
    }

    /**
     * @param isEdit
     *            the isEdit to set
     */
    public void setIsEdit(Boolean isEdit) {
	this.isEdit = isEdit;
    }

    /**
     * @return the skills
     */
    public DualListModel<Skill> getSkills() {
	return skills;
    }

    /**
     * @param skills
     *            the skills to set
     */
    public void setSkills(DualListModel<Skill> skills) {
	this.skills = skills;
    }

    /**
     * @return the districts
     */
    public DualListModel<District> getDistricts() {
	return districts;
    }

    /**
     * @param districts
     *            the districts to set
     */
    public void setDistricts(DualListModel<District> districts) {
	this.districts = districts;
    }

    /**
     * @return the regionsOfArea
     */
    public List<Region> getRegionsOfArea() {
	return regionsOfArea;
    }

    /**
     * @param regionsOfArea
     *            the regionsOfArea to set
     */
    public void setRegionsOfArea(List<Region> regionsOfArea) {
	this.regionsOfArea = regionsOfArea;
    }

    /**
     * @return the today
     */
    public Date getToday() {
	return today;
    }

    /**
     * @param today
     *            the today to set
     */
    public void setToday(Date today) {
	this.today = today;
    }

    /**
     * @return the supervisorId
     */
    public Long getSupervisorId() {
	return supervisorId;
    }

    /**
     * @param supervisorId
     *            the supervisorId to set
     */
    public void setSupervisorId(Long supervisorId) {
	this.supervisorId = supervisorId;
    }

    /**
     * @return the technicianList
     */
    public List<Engineer> getTechnicianList() {
	return technicianList;
    }

    /**
     * @param technicianList
     *            the technicianList to set
     */
    public void setTechnicianList(List<Engineer> technicianList) {
	this.technicianList = technicianList;
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
     */
    @Override
    public void cancel() throws BaseException {
    }

    /**
     * @return the auxiliaryList
     */
    public List<Engineer> getAuxiliaryList() {
	return auxiliaryList;
    }

    /**
     * @param auxiliaryList
     *            the auxiliaryList to set
     */
    public void setAuxiliaryList(List<Engineer> auxiliaryList) {
	this.auxiliaryList = auxiliaryList;
    }

    /**
     * @return the districtList
     */
    public List<District> getDistrictList() {
	return districtList;
    }

    /**
     * @param districtList
     *            the districtList to set
     */
    public void setDistrictList(List<District> districtList) {
	this.districtList = districtList;
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorImport#importFile(java.util.List)
     */
    @SuppressWarnings("unchecked")
    @Override
    public void importFile(List<? extends MappedFileClassBase> loadedData) throws BaseException {

	List<EngineerMappedClass> loadedDataEngineer = (List<EngineerMappedClass>) loadedData;

	for (EngineerMappedClass engineerMapped : loadedDataEngineer) {
	    Engineer eng = new Engineer();
	    eng.setName(engineerMapped.getName());
	    eng.setLoginName(engineerMapped.getLoginName());
	    eng.setEngineerId(engineerMapped.getEngineerId());
	    if (engineerMapped.getDateOfEntry() == null) {
		eng.setDateOfEntry(new Date());
	    }

	    Area area = HandlerLookupEjb.getAreaManager().findById(Long.parseLong(areaParameter.getValue()));
	    eng.setArea(area);

	    eng.setsOLicenseInactive(Boolean.FALSE);

	    eng.setActive(Boolean.TRUE);
	    eng.setPhoneContact1(engineerMapped.getPhoneContact1());
	    eng.setEmail(engineerMapped.getEmail());
	    eng.setStreet(engineerMapped.getStreet());
	    eng.setPostCode(engineerMapped.getPostCode());
	    eng.setCity(engineerMapped.getCity());
	    eng.setLongitude(engineerMapped.getLongitude().doubleValue());
	    eng.setLatitude(engineerMapped.getLatitude().doubleValue());

	    eng.setLongitudeLong(engineerMapped.getLongitude());
	    eng.setLatitudeLong(engineerMapped.getLatitude());

	    Region region = HandlerLookupEjb.getRegionManager().getRegionByName(engineerMapped.getRegionName());
	    eng.setRegion(region);

	    District district = HandlerLookupEjb.getDistrictManager()
		    .getDistrictByName(engineerMapped.getDistrictName());
	    eng.setDistrict(district);

	    Provider provider = HandlerLookupEjb.getProviderManager()
		    .getProviderByName(engineerMapped.getProviderName());
	    eng.setProvider(provider);

	    EngineerPosition position = HandlerLookupEjb.getEngineerPositionManager()
		    .getPositionByName(engineerMapped.getPosition());
	    eng.setEngineerPosition(position);

	    EngineerType engineerType = HandlerLookupEjb.getEngineerTypeManager()
		    .getTypeByName(engineerMapped.getEngineerType());
	    eng.setEngineerType(engineerType);

	    Calendar calendar = HandlerLookupEjb.getCalendarManager().getCalendarByName(engineerMapped.getCalendar());
	    eng.setCalendar(calendar);

	    eng.setCountry(new Country(Long.parseLong(countryParameter.getValue())));

	    eng.setMobileClient(Boolean.TRUE);

	    eng.setCrewForInternalUse(Boolean.FALSE);

	    eng.setTechnicalCode(engineerMapped.getTechnicalCode());

	    List<Skill> engineerSkills = getEngineerSkills(engineerMapped.getSkills());
	    List<District> workingDistricts = getWorkingDistricts(engineerMapped.getWorkingDistricts());

	    eng.setDistricts(workingDistricts);
	    if (!workingDistricts.contains(eng.getDistrict())) {
		eng.getDistricts().add(eng.getDistrict());
	    }
	    eng.setSkills(engineerSkills);
	    eng.getCountry().setName(countryParameterName.getValue());

	    eng = getSynchronizer().create(eng, EnumDataSync.SYNC_ENGINEER);

	    for (Skill skill : engineerSkills) {
		EngineerSkill engineerSkill = new EngineerSkill();
		engineerSkill.setSkill(skill);
		engineerSkill.setEngineer(eng);
		HandlerLookupEjb.getEngineerSkillManager().persist(engineerSkill);
	    }
	    for (District wdistrict : workingDistricts) {
		EngineerDistrict engineerDistrict = new EngineerDistrict();
		engineerDistrict.setEngineer(eng);
		engineerDistrict.setDistrict(wdistrict);

		HandlerLookupEjb.getEngineerDistrictManager().persist(engineerDistrict);
	    }
	}

	init();

    }

    /**
     * 
     * @param skills
     * @return
     */
    private List<Skill> getEngineerSkills(String skills) {
	List<Skill> taskTypeSkilss = new ArrayList<Skill>();

	String[] mappedSkills = skills.split(",");

	for (int i = 0; i < mappedSkills.length; i++) {
	    String s = mappedSkills[i];
	    try {
		Skill skill = HandlerLookupEjb.getSkillManager().getSkillsByName(s);
		if (skill != null) {
		    taskTypeSkilss.add(skill);
		}
	    } catch (BasePersistenceException e) {
		logger.error("Error getting the skill with name " + s, e);
	    }
	}

	return taskTypeSkilss;

    }

    /**
     * 
     * @param skills
     * @return
     */
    private List<District> getWorkingDistricts(String skills) {
	List<District> workingDistricts = new ArrayList<District>();

	String[] mappedDistricts = skills.split(",");

	for (int i = 0; i < mappedDistricts.length; i++) {
	    String d = mappedDistricts[i];
	    try {
		District district = HandlerLookupEjb.getDistrictManager().getDistrictByName(d);
		if (district != null) {
		    workingDistricts.add(district);
		}
	    } catch (BasePersistenceException e) {
		logger.error("Error getting the district with name " + d, e);
	    }
	}

	return workingDistricts;

    }

    @Override
    public void validateImport(List<? extends MappedFileClassBase> loadedData) throws ValidationException {

    }

    @Override
    public String getFileConfiguration() {
	return EnumFileConfiguration.ENGINEER_FILE_CONFIG.getNameFileConfig();
    }

    /**
     * @return the disabledSaveButton
     */
    public boolean isDisabledSaveButton() {
	return disabledSaveButton;
    }

    /**
     * @param disabledSaveButton
     *            the disabledSaveButton to set
     */
    public void setDisabledSaveButton(boolean disabledSaveButton) {
	this.disabledSaveButton = disabledSaveButton;
    }

    /**
     * @return the engineerHistory
     */
    public EngineerHistory getEngineerHistory() {
	if (engineerHistory == null) {
	    engineerHistory = new EngineerHistory();
	}
	return engineerHistory;
    }

    /**
     * @param engineerHistory
     *            the engineerHistory to set
     */
    public void setEngineerHistory(EngineerHistory engineerHistory) {
	this.engineerHistory = engineerHistory;
    }

    /**
     * @return the categories
     */
    public List<EngineerHistoryCategory> getCategories() {
	try {
	    categories = HandlerLookupEjb.getEngineerHistoryCategoryManagerBean().getEngineerHistoryCategoryData();
	} catch (BasePersistenceException e) {
	    // TODO Auto-generated catch block
	    logger.debug(e.getStackTrace());
	}
	return categories;
    }

    /**
     * @param categories
     *            the categories to set
     */
    public void setCategories(List<EngineerHistoryCategory> categories) {
	this.categories = categories;
    }

    public void saveEngineerHistory() throws ValidationException {
	validateEngineerHistoryFields(engineerHistory);
	try {
	    engineerHistory.setEngineerId(engineer);
	    engineerHistory.setRegistryDate(new Date());
	    String username = ((LoginView) (FacesUtil.getBean(LoginView.class, "loginView"))).getUsername();
	    engineerHistory.setRegistryCreator(HandlerLookupEjb.getEngineerHistoryManageBean().getUser(username));
	    
	    engineerHistory = HandlerLookupEjb.getEngineerHistoryManageBean().insertEngineerHistory(engineerHistory);
	    
	    engineerHistoryList.add(engineerHistory);

	} catch (BasePersistenceException e) {

	    logger.debug(e.getStackTrace());
	}
		engineerHistory = new EngineerHistory();
		engineerHistory.setAssigmentDate(null);
		engineerHistory.setDescription(null);
		engineerHistory.setEngineerHCId(null);
	
    }

    public void editEngineerHistory() {
	try {
	    selectedEngineerHistory.setRegistryCreator(HandlerLookupEjb.getEngineerHistoryManageBean()
		    .getUser(((LoginView) (FacesUtil.getBean(LoginView.class, "loginView"))).getUsername()));
	    selectedEngineerHistory.setRegistryDate(new Date());
	    HandlerLookupEjb.getEngineerHistoryManageBean().updateEngineerHistory(selectedEngineerHistory);
	} catch (BasePersistenceException e) {
	    logger.debug(e.getMessage());
	}
    }

    public void deleteEngineerHistory() {
	try {
		engineerHistoryList.remove(selectedEngineerHistory);
	    HandlerLookupEjb.getEngineerHistoryManageBean().deleteEngineerHistory(selectedEngineerHistory);
	} catch (BasePersistenceException e) {
	    // TODO Auto-generated catch block
	    logger.debug(e.getStackTrace());
	}
	
    }

    public void selectedHistoryEngineerAction(EngineerHistory selectedEngineerHistoryId) {

	this.selectedEngineerHistory = selectedEngineerHistoryId;
    }

    public EngineerHistoryCategory getEngineerCategory() {
	if (engineerCategory == null) {
	    engineerCategory = new EngineerHistoryCategory();
	}
	return engineerCategory;
    }

    /**
     * @param engineerCategory
     *            the engineerCategory to set
     */
    public void setEngineerCategory(EngineerHistoryCategory engineerCategory) {
	this.engineerCategory = engineerCategory;
    }

    /**
     * @return the showDeleteButton
     */
    public Boolean getshowEditButton() {
	return showEditButton;
    }

    /**
     * @param showDeleteButton
     *            the showDeleteButton to set
     */
    public void setshowEditButton(Boolean showEditButton) {
	this.showEditButton = showEditButton;
    }

    /**
     * @return the selectedEngineerHistory
     */
    public EngineerHistory getSelectedEngineerHistory() {
	if (selectedEngineerHistory == null) {
	    selectedEngineerHistory = new EngineerHistory();
	}
	return selectedEngineerHistory;

    }

    /**
     * @param selectedEngineerHistory
     *            the selectedEngineerHistory to set
     */
    public void setSelectedEngineerHistory(EngineerHistory selectedEngineerHistory) {
	this.selectedEngineerHistory = selectedEngineerHistory;
    }

    /**
     * @return the engineerHistoryList
     */
    public List<EngineerHistory> getEngineerHistoryList() {
	return engineerHistoryList;
    }

    /**
     * @param engineerHistoryList
     *            the engineerHistoryList to set
     */
    public void setEngineerHistoryList(List<EngineerHistory> engineerHistoryList) {
	this.engineerHistoryList = engineerHistoryList;
    }

    // Validate the history engineer fields
    private void validateEngineerHistoryFields(EngineerHistory engineerHistory) throws ValidationException {
	List<DetailError> errors = new ArrayList<DetailError>();

	if (engineerHistory.getAssigmentDate() == null) {
	    DetailError error = new DetailError();
	    error.setDescriptionError(KeyMessages.MSG_ERROR_ENGINEER_VALUE_REQUIRED);
	    error.setCustomCodeError(KeyMessages.MSG_ERROR_ENGINEER_VALUE_REQUIRED);
	    error.setIdFieldError(ID_FIELD_HISTORY_DATE);
	    errors.add(error);

	}
	if (engineerHistory.getEngineerHCId() == null) {
	    DetailError error = new DetailError();
	    error.setDescriptionError(KeyMessages.MSG_ERROR_ENGINEER_VALUE_REQUIRED);
	    error.setCustomCodeError(KeyMessages.MSG_ERROR_ENGINEER_VALUE_REQUIRED);
	    error.setIdFieldError(ID_FIELD_HISTORY_CLASIFICATION);
	    errors.add(error);
	}
	if (engineerHistory.getDescription() == null) {
	    DetailError error = new DetailError();
	    error.setDescriptionError(KeyMessages.MSG_ERROR_ENGINEER_VALUE_REQUIRED);
	    error.setCustomCodeError(KeyMessages.MSG_ERROR_ENGINEER_VALUE_REQUIRED);
	    error.setIdFieldError(ID_FIELD_HISTORY_DESCRIPTION);
	    errors.add(error);
	}
	if (!errors.isEmpty()) {
	    throw new ValidationException(errors);
	}
    }

}