package com.millicom.rm.web.beans.business.calendar;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.faces.context.FacesContext;

import com.millicom.rm.api.enums.EnumDataSync;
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
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.api.validations.DetailValidationRequiredField;
import com.millicom.rm.api.validations.HandlerValidationFormFields;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.entity.business.Calendar;
import com.millicom.rm.entity.business.CalendarInterval;
import com.millicom.rm.files.MappedFileClassBase;
import com.millicom.rm.files.mappedclass.CalendarMappedClass;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.sync.SynchronizerFactory;
import com.millicom.rm.web.common.BehaviorClear;
import com.millicom.rm.web.common.BehaviorDelete;
import com.millicom.rm.web.common.BehaviorEdit;
import com.millicom.rm.web.common.BehaviorForward;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorImport;
import com.millicom.rm.web.common.BehaviorSave;
import com.millicom.rm.web.common.BehaviorSearch;
import com.millicom.rm.web.common.BehaviorSync;

/**
 * 
 * @author stefanini
 *
 */
public class AdminCalendarImpl implements BehaviorGlobal, BehaviorClear, BehaviorSearch, BehaviorDelete, BehaviorEdit,
		BehaviorSave, BehaviorForward, BehaviorSync, BehaviorImport, Serializable {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The calendar
	 */
	private Calendar calendar;

	/**
	 * The calendarList
	 */
	private CalendarList calendarList;

	/**
	 * The listValidations attribute
	 */
	private List<DetailError> listValidations;

	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(AdminCalendarImpl.class);

	/**
	 * The ID_FIELD_LEGAL_NAME constant
	 */
	private static final String ID_FIELD_NAME = "formCalendarActions:name";

	/**
	 * The PAGE_CALENDAR_FORM
	 */
	private static final String PAGE_CALENDAR_FORM = "calendarForm.xhtml";

	/**
	 * 
	 */
	private static final String PAGE_ADMIN_CALENDAR = "adminCalendar.xhtml";

	/**
	 * The ID_FIELD_LEGAL_NAME constant
	 */
	private static final String ID_FIELD_DAY = "formCalendarActions:day";

	/**
	 * The ID_FIELD_LEGAL_NAME constant
	 */
	private static final String ID_FIELD_START_TIME = "formCalendarActions:startTime";

	/**
	 * The ID_FIELD_LEGAL_NAME constant
	 */
	private static final String ID_FIELD_FINISH_TIME = "formCalendarActions:finishTime";

	/**
	 * The ID_FIELD_TYPE constant
	 */
	private static final String ID_FIELD_TYPE = "formCalendarActions:work";

	/**
	 * The calendarIntervalList
	 */
	private List<CalendarInterval> calendarIntervalList;

	/**
	 * The calendarIntervalSelected
	 */
	private CalendarInterval intervalCalendar;
	
	/**
	 * The isEdit
	 */
	private Boolean isEdit;
	
	/**
	 * 
	 */
	private Integer indexIntervalValue;

	/**
	 * The listRequiredFields
	 */
	private List<DetailValidationRequiredField> listRequiredFields = Arrays.asList(new DetailValidationRequiredField(
			ID_FIELD_NAME, "name"));

	/**
	 * The listRequiredFields
	 */
	private List<DetailValidationRequiredField> intervalRequiredFields = Arrays.asList(
			new DetailValidationRequiredField(ID_FIELD_DAY, "startDay"), new DetailValidationRequiredField(
					ID_FIELD_START_TIME, "timeIntervalStart"), new DetailValidationRequiredField(ID_FIELD_FINISH_TIME,
					"timeIntervalFinish"), new DetailValidationRequiredField(ID_FIELD_TYPE, "type"));

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorForward#forwardCreate()
	 */
	@Override
	public String forwardCreate() throws BaseException {
		calendar = new Calendar();
		calendar.setBase(Boolean.TRUE);
		calendar.setStatus(EnumStatus.ACTIVE);
		calendar.setBaseCalendar(new Calendar());

		intervalCalendar = new CalendarInterval();

		isEdit = Boolean.FALSE;

		return PAGE_CALENDAR_FORM;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorForward#forwardEdit()
	 */
	@Override
	public String forwardEdit() throws BaseException {
		calendar = calendarList.getSelectedRows().get(0);

		calendarIntervalList = new ArrayList<CalendarInterval>();
		
		List<CalendarInterval> calendarInterval = HandlerLookupEjb.getCalendarIntervalManager().getIntervalByCalendarId(calendar.getId());		
		calendarIntervalList.addAll(calendarInterval);

		intervalCalendar = new CalendarInterval();

		isEdit = Boolean.TRUE;
		return PAGE_CALENDAR_FORM;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorForward#forwardBack()
	 */
	@Override
	public String forwardBack() throws BaseException {
		calendar = new Calendar();
		calendarList.getSelectedRows().addAll(new ArrayList<Calendar>());
		init();
		return PAGE_ADMIN_CALENDAR;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSave#save()
	 */
	@Override
	public ResultMessage save() throws BaseException {
		if (listValidations.isEmpty() && calendar.getId() == null) {
			if (calendarIntervalList != null && !calendarIntervalList.isEmpty()) {
				for (CalendarInterval interval : calendarIntervalList) {
					interval.setId(null);
					interval.setOverWriteExisting(false);
				}
			}			
			calendar.setBase(Boolean.TRUE);
			calendar.setBaseCalendar(null);
			calendar.setLoginName(null);			
			calendar.setIntervalsAux(calendarIntervalList);
			calendar.setIntervals(null);
			calendar = getSynchronizer().create(calendar, EnumDataSync.SYNC_CALENDAR);

			for (CalendarInterval interval : calendarIntervalList) {
				interval.setCalendar(new Calendar(calendar.getId()));
				HandlerLookupEjb.getCalendarIntervalManager().persist(interval);
			}			
			

			String calendarName = calendar.getName();
			init();
			return new ResultMessage(KeyMessages.INFO_CALENDAR_SUCCESS_PERSIST, calendarName);
		}
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSave#validateSave()
	 */
	@Override
	public void validateSave() throws ValidationException {
		listValidations = new ArrayList<DetailError>();

		if (calendar != null && calendar.getId() == null) {

			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(calendar,
					listRequiredFields));

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}			

			Boolean existItem = Boolean.FALSE;

			try {
				existItem = HandlerLookupEjb.getCalendarManager().existCalendarItem(calendar, "name",
						calendar.getName());
			} catch (BasePersistenceException e) {
				logger.error("Error validating the calendar's name", e);
				throw new ValidationException("Error validating action save");
			}

			if (existItem) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_CALENDAR_NAME_EXISTS);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(calendar, ID_FIELD_NAME));
				listValidations.add(de);
			}
				
		}

		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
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

		if (calendar != null && calendar.getId() == null) {
			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_CREATE_CALENDAR,
					calendar.getName());
			messageConfirmation.append("<p>");
			messageConfirmation.append(message);
			messageConfirmation.append("</p>");
		}

		return messageConfirmation.toString();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorEdit#edit()
	 */
	@Override
	public ResultMessage edit() throws BaseException {
		if (listValidations.isEmpty() && calendar.getId() != null) {

			List<CalendarInterval> calendarIntervalToInactivate = HandlerLookupEjb.getCalendarIntervalManager().getIntervalByCalendarId(calendar.getId());			
			
			for (CalendarInterval interval : calendarIntervalToInactivate) {
				HandlerLookupEjb.getCalendarIntervalManager().delete(interval);
			}
			
			if(!calendar.getBase()){
				calendarIntervalList = new ArrayList<CalendarInterval>();
			}

			for (CalendarInterval interval : calendarIntervalList) {
				interval.setId(null);
				interval.setOverWriteExisting(false);
				Calendar calendarAux =new Calendar();
				calendarAux.setId(calendar.getId());
				interval.setCalendar(calendarAux);
				HandlerLookupEjb.getCalendarIntervalManager().persist(interval);
			}
			
			calendar.setIntervalsAux(calendarIntervalList);
			
			getSynchronizer().edit(calendar, EnumDataSync.SYNC_CALENDAR);

			String calendarName = calendar.getName();
			calendarList.markDataAsDirty();
			return new ResultMessage(KeyMessages.INFO_CALENDAR_SUCCESS_UPDATE, new Object[] { calendarName });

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

		if (calendar != null && calendar.getId() != null) {

			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(calendar,
					listRequiredFields));

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}			

			Boolean existItem = Boolean.FALSE;

			try {
				existItem = HandlerLookupEjb.getCalendarManager().existCalendarItem(calendar, "name",
						calendar.getName());
			} catch (BasePersistenceException e) {
				logger.error("Error validating the calendar's name", e);
				throw new ValidationException("Error validating action edit");
			}

			if (existItem) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_CALENDAR_NAME_EXISTS);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(calendar, ID_FIELD_NAME));
				listValidations.add(de);
			}
			
		}
		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorEdit#preConfirmationEdit()
	 */
	@Override
	public String preConfirmationEdit() {
		StringBuilder messageConfirmation = new StringBuilder();

		if (calendar != null && calendar.getId() != null) {
			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_EDIT_CALENDAR, calendar.getName());
			messageConfirmation.append("<p>");
			messageConfirmation.append(message);
			messageConfirmation.append("</p>");
		}

		return messageConfirmation.toString();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorDelete#delete()
	 */
	@Override
	public ResultMessage delete() throws BaseException, ValidationException {
		listValidations = new ArrayList<DetailError>();

		List<Calendar> selectedCalendarList = calendarList.getSelectedRows();

		ResultMessage resultMessage = new ResultMessage();

		if (selectedCalendarList == null || selectedCalendarList.isEmpty()) {
			return new ResultMessage(KeyMessages.WARN_NOT_RECORDS_DELETE);
		}

		for (Calendar selected : selectedCalendarList) {

			String calendarName = selected.getName();

			if (EnumStatus.INACTIVE.equals(selected.getStatus())) {
				resultMessage.addResultMessage(KeyMessages.ERROR_CALENDAR_INACTIVE, calendarName);
			}
			
			List<CalendarInterval> calendarIntervalToDelete = HandlerLookupEjb.getCalendarIntervalManager().getIntervalByCalendarId(selected.getId());

			if (calendarIntervalToDelete != null && !calendarIntervalToDelete.isEmpty()) {
				for (CalendarInterval interval : calendarIntervalToDelete) {
					HandlerLookupEjb.getCalendarIntervalManager().delete(interval);
				}
			}

			try {
				getSynchronizer().delete(selected, EnumDataSync.SYNC_CALENDAR);
			} catch (EntityWithRelationshipException e) {
				logger.debug("The calendar can not be deleted, it has related information ", e);
				resultMessage.addResultMessage(KeyMessages.ERROR_CALENDAR_INFO_ASSOCIATED, calendarName);
			}
			
			

			init();

			resultMessage.addResultMessage(KeyMessages.INFO_CALENDAR_SUCCESS_DELETE, calendarName);
		}

		return resultMessage;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorDelete#preConfirmationDelete()
	 */
	@Override
	public String preConfirmationDelete() {
		StringBuilder messageConfirmation = new StringBuilder();

		List<Calendar> listSelectedCalendar = calendarList.getSelectedRows();

		if (listSelectedCalendar != null && !listSelectedCalendar.isEmpty()) {

			for (Calendar calendar : listSelectedCalendar) {
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_DELETE_CALENDAR,
						calendar.getName());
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
		getSynchronizer().getData(EnumDataSync.SYNC_CALENDAR);
	}
	

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSync#getSynchronizer()
	 */
	@Override
	@SuppressWarnings("unchecked")
	public ISynchronizer<Calendar> getSynchronizer() {
		return (ISynchronizer<Calendar>) SynchronizerFactory.getInstance().getSynchronizer(
				EnumDataSync.SYNC_CALENDAR);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		calendar = (Calendar) calendarList.getObjNewRow().clone();
		calendar.setStatus(EnumStatus.ACTIVE);
		calendarList = new CalendarList();
		calendarList.populateQueryParams(calendar);
		return !calendarList.isEmptyResultList();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		calendarList.initExclusiveInsertion();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		calendar = new Calendar();
		calendar.setStatus(EnumStatus.ACTIVE);
		calendarList = new CalendarList();
		calendarList.populateQueryParams(calendar);
		calendarIntervalList = new ArrayList<CalendarInterval>();
		calendar.setIntervals(calendarIntervalList);

		listValidations = new ArrayList<DetailError>();
		calendar.setBase(Boolean.TRUE);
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
	 * 
	 * @throws ValidationException
	 */
	public void addInterval() throws ValidationException {
		listValidations = new ArrayList<DetailError>();
		listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(intervalCalendar,
				intervalRequiredFields));

		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}

		compareDates(intervalCalendar.getTimeIntervalStart(), intervalCalendar.getTimeIntervalFinish());

		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}

		compareTimeIntervals(intervalCalendar);

		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}

		if (intervalCalendar != null) {
			if (intervalCalendar.getId() == null) {
				intervalCalendar.setId((long) (calendarIntervalList.size() + 1));
				intervalCalendar.setIndex(calendarIntervalList.size());
			}
			calendarIntervalList.add(intervalCalendar);
		}
		intervalCalendar = new CalendarInterval();
	}
	
	/**
	 * 
	 */
	public void deleteInterval() {
		try{
			if(indexIntervalValue != null){
				
				for(int i=0; i< calendarIntervalList.size(); i++){
					if(indexIntervalValue.intValue() == calendarIntervalList.get(i).getIndex().intValue()){
						calendarIntervalList.remove(i);
						break;
					}
				}			
			}else{
				logger.info("The interval index is not available");
			}
			
			//Re calculate index
			if(calendarIntervalList != null && !calendarIntervalList.isEmpty()){
				for(int i=0; i< calendarIntervalList.size(); i++){
					calendarIntervalList.get(i).setIndex(i);
				}
			}
			
		}catch(Exception ex){
			logger.error("Error removing the interval", ex);
		}
		
		
	}

	/**
	 * 
	 * @param newCalendar
	 * @throws ValidationException
	 */
	private void compareTimeIntervals(CalendarInterval newCalendar) throws ValidationException {

		for (CalendarInterval interval : calendarIntervalList) {
			java.util.Calendar newCalendarStart = java.util.Calendar.getInstance();
			newCalendarStart.setTime(newCalendar.getTimeIntervalStart());
			java.util.Calendar newCalendarFinish = java.util.Calendar.getInstance();
			newCalendarFinish.setTime(newCalendar.getTimeIntervalFinish());

			if (interval.getStartDay().getValue().equals(newCalendar.getStartDay().getValue())) {

				java.util.Calendar startCalendarAux = java.util.Calendar.getInstance();
				startCalendarAux.setTime(interval.getTimeIntervalStart());
				java.util.Calendar finishCalendarAux = java.util.Calendar.getInstance();
				finishCalendarAux.setTime(interval.getTimeIntervalFinish());

				if (transformDateToInteger(newCalendarStart) >= transformDateToInteger(startCalendarAux)
						&& transformDateToInteger(newCalendarStart) < transformDateToInteger(finishCalendarAux)) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_CALENDAR_INVALID_RANGE);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(intervalCalendar,
							ID_FIELD_FINISH_TIME));
					listValidations.add(de);

					throw new ValidationException(listValidations);

				}

				if (transformDateToInteger(newCalendarFinish) > transformDateToInteger(startCalendarAux)
						&& transformDateToInteger(newCalendarFinish) <= transformDateToInteger(finishCalendarAux)) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_CALENDAR_INVALID_RANGE);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(intervalCalendar,
							ID_FIELD_FINISH_TIME));
					listValidations.add(de);
					throw new ValidationException(listValidations);

				}

				if (transformDateToInteger(startCalendarAux) >= transformDateToInteger(newCalendarStart)
						&& transformDateToInteger(startCalendarAux) < transformDateToInteger(newCalendarFinish)) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_CALENDAR_INVALID_RANGE);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(intervalCalendar,
							ID_FIELD_FINISH_TIME));
					listValidations.add(de);

					throw new ValidationException(listValidations);

				}

				if (transformDateToInteger(finishCalendarAux) > transformDateToInteger(newCalendarStart)
						&& transformDateToInteger(finishCalendarAux) < transformDateToInteger(newCalendarFinish)) {
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_CALENDAR_INVALID_RANGE);
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setIdFieldError(HandlerValidationFormFields.getIdField(intervalCalendar,
							ID_FIELD_FINISH_TIME));
					listValidations.add(de);
					throw new ValidationException(listValidations);

				}

			}
		}

	}

	/**
	 * 
	 * @param calendar
	 * @return
	 */
	private int transformDateToInteger(java.util.Calendar calendar) {

		StringBuilder stringDate = new StringBuilder();
		stringDate.append(calendar.get(java.util.Calendar.HOUR_OF_DAY));
		
		if(calendar.get(java.util.Calendar.MINUTE)< 10){
			stringDate.append("0");
		}		
		stringDate.append(calendar.get(java.util.Calendar.MINUTE));

		return Integer.parseInt(stringDate.toString());

	}

	/**
	 * 
	 * @param start
	 * @param finish
	 * @throws ValidationException
	 */
	private void compareDates(Date start, Date finish) throws ValidationException {
		java.util.Calendar calendarStart = java.util.Calendar.getInstance();
		calendarStart.setTime(start);
		java.util.Calendar calendarFinish = java.util.Calendar.getInstance();
		calendarFinish.setTime(finish);

		int hourStart = calendarStart.get(java.util.Calendar.HOUR_OF_DAY);
		int minuteStart = calendarStart.get(java.util.Calendar.MINUTE);

		int hourFinish = calendarFinish.get(java.util.Calendar.HOUR_OF_DAY);
		int minuteFinish = calendarFinish.get(java.util.Calendar.MINUTE);

		if (hourStart > hourFinish) {
			DetailError de = new DetailError();
			de.setCustomCodeError(KeyMessages.ERROR_CALENDAR_INVALID_RANGE);
			de.setErrorType(EnumErrorType.CUSTOM);
			de.setIdFieldError(HandlerValidationFormFields.getIdField(intervalCalendar, ID_FIELD_FINISH_TIME));
			listValidations.add(de);
			throw new ValidationException(listValidations);
		} else if (hourStart == hourFinish) {
			if (minuteStart >= minuteFinish) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_CALENDAR_INVALID_RANGE);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(intervalCalendar, ID_FIELD_FINISH_TIME));
				listValidations.add(de);
				throw new ValidationException(listValidations);
			}
		}
	}

	/**
	 * @return the calendar
	 */
	public Calendar getCalendar() {
		return calendar;
	}

	/**
	 * @param calendar
	 *            the calendar to set
	 */
	public void setCalendar(Calendar calendar) {
		this.calendar = calendar;
	}

	/**
	 * @return the calendarList
	 */
	public CalendarList getCalendarList() {
		return calendarList;
	}

	/**
	 * @param calendarList
	 *            the calendarList to set
	 */
	public void setCalendarList(CalendarList calendarList) {
		this.calendarList = calendarList;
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
	 * @return the calendarIntervalList
	 */
	public List<CalendarInterval> getCalendarIntervalList() {
		return calendarIntervalList;
	}

	/**
	 * @param calendarIntervalList
	 *            the calendarIntervalList to set
	 */
	public void setCalendarIntervalList(List<CalendarInterval> calendarIntervalList) {
		this.calendarIntervalList = calendarIntervalList;
	}

	/**
	 * @return the intervalCalendar
	 */
	public CalendarInterval getIntervalCalendar() {
		return intervalCalendar;
	}

	/**
	 * @param intervalCalendar
	 *            the intervalCalendar to set
	 */
	public void setIntervalCalendar(CalendarInterval intervalCalendar) {
		this.intervalCalendar = intervalCalendar;
	}

	/**
	 * @return the isEdit
	 */
	public Boolean getIsEdit() {
		return isEdit;
	}

	/**
	 * @param isEdit the isEdit to set
	 */
	public void setIsEdit(Boolean isEdit) {
		this.isEdit = isEdit;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorImport#importFile(java.util.List)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void importFile(List<? extends MappedFileClassBase> loadedData) throws BaseException {

		List<CalendarMappedClass> loadedDataCalendar = (List<CalendarMappedClass>) loadedData;
		
		for(CalendarMappedClass calendarMapped : loadedDataCalendar){
			
			Calendar engineerCalendar = new Calendar();
			engineerCalendar.setName(calendarMapped.getName());
			engineerCalendar.setBase(Boolean.FALSE);
			Calendar baseCalendar = HandlerLookupEjb.getCalendarManager().getCalendarByName(calendarMapped.getBaseCalendar());
			engineerCalendar.setBaseCalendar(baseCalendar);
			engineerCalendar.setLoginName(null);			
			engineerCalendar.setIntervalsAux(null);	
			
			engineerCalendar = getCalendarSynchronizer().create(engineerCalendar, EnumDataSync.SYNC_CALENDAR);
		}		
		
		init();
		
	}
	
	/**
	 * Gets the synchronizer for Calendar
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public ISynchronizer<Calendar> getCalendarSynchronizer() {
		return (ISynchronizer<Calendar>) SynchronizerFactory
				.getInstance().getSynchronizer(EnumDataSync.SYNC_CALENDAR);	
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorImport#validateImport(java.util.List)
	 */
	@Override
	public void validateImport(List<? extends MappedFileClassBase> loadedData) throws ValidationException {
		
		
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorImport#getFileConfiguration()
	 */
	@Override
	public String getFileConfiguration() {
		return EnumFileConfiguration.CALENDAR_FILE_CONFIG.getNameFileConfig();
	}

	/**
	 * @return the indexIntervalValue
	 */
	public Integer getIndexIntervalValue() {
		return indexIntervalValue;
	}

	/**
	 * @param indexIntervalValue the indexIntervalValue to set
	 */
	public void setIndexIntervalValue(Integer indexIntervalValue) {
		this.indexIntervalValue = indexIntervalValue;
	}	
	
}
