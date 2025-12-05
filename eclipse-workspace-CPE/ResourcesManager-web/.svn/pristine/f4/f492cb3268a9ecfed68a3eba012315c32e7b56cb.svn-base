package com.millicom.rm.web.beans.business.location;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.millicom.rm.api.enums.EnumErrorType;
import com.millicom.rm.api.enums.EnumFileConfiguration;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.EntityWithRelationshipException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.api.validations.DetailValidationRequiredField;
import com.millicom.rm.api.validations.HandlerValidationFormFields;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.entity.business.Area;
import com.millicom.rm.entity.business.District;
import com.millicom.rm.entity.business.Location;
import com.millicom.rm.entity.business.Node;
import com.millicom.rm.entity.business.Region;
import com.millicom.rm.files.MappedFileClassBase;
import com.millicom.rm.files.mappedclass.LocationMappedClass;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.web.common.BehaviorClear;
import com.millicom.rm.web.common.BehaviorDelete;
import com.millicom.rm.web.common.BehaviorEdit;
import com.millicom.rm.web.common.BehaviorForward;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorImport;
import com.millicom.rm.web.common.BehaviorSave;
import com.millicom.rm.web.common.BehaviorSearch;

/**
 * 
 * @author stefanini
 *
 */
public class AdminLocationImpl implements BehaviorGlobal, BehaviorClear, BehaviorSearch, BehaviorDelete, BehaviorEdit,
		BehaviorSave, BehaviorForward, BehaviorImport, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The location
	 */
	private Location location;

	/**
	 * The locationList
	 */
	private LocationList locationList;

	/**
	 * The locationListEdit
	 */
	private List<Location> locationListEdit;

	/**
	 * The listValidations attribute
	 */
	private List<DetailError> listValidations;

	/**
	 * The logger attribute
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(AdminLocationImpl.class);

	/**
	 * The ID_FIELD_NAME
	 */
	private static final String ID_FIELD_NAME = "formLocationAction:name";

	/**
	 * The ID_FIELD_AREA
	 */
	private static final String ID_FIELD_AREA = "formLocationAction:area";

	/**
	 * The ID_FIELD_REGION
	 */
	private static final String ID_FIELD_REGION = "formLocationAction:region";

	/**
	 * The ID_FIELD_DISTRICT
	 */
	private static final String ID_FIELD_DISTRICT = "formLocationAction:district";

	/**
	 * The ID_FIELD_CITY
	 */
	private static final String ID_FIELD_CITY = "formLocationAction:city";

	/**
	 * The ID_FIELD_STREET
	 */
	private static final String ID_FIELD_STREET = "formLocationAction:street";

	/**
	 * The ID_FIELD_NODE
	 */
	private static final String ID_FIELD_NODE = "formLocationAction:node";

	/**
	 * 
	 */
	private static final String PAGE_LOCATION_FORM = "locationForm.xhtml";

	/**
	 * 
	 */
	private static final String PAGE_ADMIN_LOCATION = "adminLocation.xhtml";

	/**
	 * The regionList
	 */
	private List<Region> regionList;

	/**
	 * The districtList
	 */
	private List<District> districtList;

	/**
	 * The listRequiredFields attribute
	 */
	private List<DetailValidationRequiredField> listRequiredFields = Arrays.asList(new DetailValidationRequiredField(
			ID_FIELD_NAME, "name"), new DetailValidationRequiredField(ID_FIELD_AREA, "area"),
			new DetailValidationRequiredField(ID_FIELD_REGION, "region"), new DetailValidationRequiredField(
					ID_FIELD_DISTRICT, "district"), new DetailValidationRequiredField(ID_FIELD_CITY, "city"),
			new DetailValidationRequiredField(ID_FIELD_STREET, "street"), new DetailValidationRequiredField(
					ID_FIELD_NODE, "node"));

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSave#save()
	 */
	@Override
	public ResultMessage save() throws BaseException {
		if (listValidations.isEmpty() && location.getId() == null) {
			location.setStatus(EnumStatus.ACTIVE);
			location = HandlerLookupEjb.getLocationManager().persist(location);
			String name = location.getName();
			init();
			return new ResultMessage(KeyMessages.INFO_LOCATION_SUCCESS_PERSIST, name);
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

		if (location != null && location.getId() == null) {

			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(location,
					listRequiredFields));

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			Boolean existName = Boolean.FALSE;

			try {
				existName = HandlerLookupEjb.getLocationManager().existName(location);
			} catch (BasePersistenceException e) {
				logger.error("Error validating action save", e);
				throw new ValidationException("Error validating action save");
			}

			if (existName) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_LOCATION_EXISTS);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(location, ID_FIELD_NAME));
				listValidations.add(de);
			}

			existName = Boolean.FALSE;

			try {
				existName = HandlerLookupEjb.getLocationManager().existLocation(location);
			} catch (BasePersistenceException e) {
				logger.error("Error validating action error", e);
				throw new ValidationException("Error validating action save");
			}

			if (existName) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_LOCATION_EXISTS);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(location, ID_FIELD_NAME));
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

		if (location != null && location.getId() == null) {
			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_CREATE_LOCATION,
					location.getName());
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
		if (listValidations.isEmpty() && location.getId() != null) {
			HandlerLookupEjb.getLocationManager().update(location);
			String locationName = location.getName();
			init();
			return new ResultMessage(KeyMessages.INFO_LOCATION_SUCCESS_UPDATE, new Object[] { locationName });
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

		if (location != null && location.getId() != null) {

			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(location,
					listRequiredFields));

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			Boolean existName = Boolean.FALSE;

			try {
				existName = HandlerLookupEjb.getLocationManager().existName(location);
			} catch (BasePersistenceException e) {
				logger.error("Error validating action save", e);
				throw new ValidationException("Error validating action save");
			}

			if (existName) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_LOCATION_EXISTS);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(location, ID_FIELD_NAME));
				listValidations.add(de);
			}

			existName = Boolean.FALSE;

			try {
				existName = HandlerLookupEjb.getLocationManager().existLocation(location);
			} catch (BasePersistenceException e) {
				logger.error("Error validating action save", e);
				throw new ValidationException("Error validating action save");
			}

			if (existName) {
				DetailError de = new DetailError();
				de.setCustomCodeError(KeyMessages.ERROR_LOCATION_EXISTS);
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(location, ID_FIELD_NAME));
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
		
		if(location != null && location.getId() != null){		
			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_EDIT_LOCATION, location.getName());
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

		List<Location> selectedLocationList = locationList.getSelectedRows();

		ResultMessage resultMessage = new ResultMessage();

		if (selectedLocationList == null || selectedLocationList.isEmpty()) {
			return new ResultMessage(KeyMessages.WARN_NOT_RECORDS_DELETE);
		}

		for (Location selected : selectedLocationList) {

			String locationName = selected.getName();

			if (EnumStatus.INACTIVE.equals(selected.getStatus())) {
				resultMessage.addResultMessage(KeyMessages.ERROR_LOCATION_INACTIVE, locationName);
			}

			try {
				HandlerLookupEjb.getLocationManager().markAsDisabled(selected);
			} catch (EntityWithRelationshipException e) {
				logger.debug("The location can not be deleted, it has related information ", e);
				resultMessage.addResultMessage(KeyMessages.ERROR_LOCATION_INFO_ASSOCIATED, locationName);
			}

			resultMessage.addResultMessage(KeyMessages.INFO_LOCATION_SUCCESS_DELETE, locationName);
		}

		init();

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

		List<Location> listSelectedLocation = locationList.getSelectedRows();

		if (listSelectedLocation != null && !listSelectedLocation.isEmpty()) {

			for (Location location : listSelectedLocation) {
				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_DELETE_LOCATION,
						location.getName());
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
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		location = (Location) locationList.getObjNewRow().clone();
		location.setStatus(EnumStatus.ACTIVE);
		locationList = new LocationList();
		locationList.populateQueryParams(location);
		return !locationList.isEmptyResultList();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		locationList.initExclusiveInsertion();
		listValidations = new ArrayList<DetailError>();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		location = new Location();
		location.setStatus(EnumStatus.ACTIVE);
		locationList = new LocationList();
		locationList.populateQueryParams(location);
		listValidations = new ArrayList<DetailError>();
		regionList = new ArrayList<Region>();
		districtList = new ArrayList<District>();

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
	 * @return the location
	 */
	public Location getLocation() {
		return location;
	}

	/**
	 * @param location
	 *            the location to set
	 */
	public void setLocation(Location location) {
		this.location = location;
	}

	/**
	 * @return the locationList
	 */
	public LocationList getLocationList() {
		return locationList;
	}

	/**
	 * @param locationList
	 *            the locationList to set
	 */
	public void setLocationList(LocationList locationList) {
		this.locationList = locationList;
	}

	/**
	 * @return the locationListEdit
	 */
	public List<Location> getLocationListEdit() {
		return locationListEdit;
	}

	/**
	 * @param locationListEdit
	 *            the locationListEdit to set
	 */
	public void setLocationListEdit(List<Location> locationListEdit) {
		this.locationListEdit = locationListEdit;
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
	 * @return the listRequiredFields
	 */
	public List<DetailValidationRequiredField> getListRequiredFields() {
		return listRequiredFields;
	}

	/**
	 * @param listRequiredFields
	 *            the listRequiredFields to set
	 */
	public void setListRequiredFields(List<DetailValidationRequiredField> listRequiredFields) {
		this.listRequiredFields = listRequiredFields;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorForward#forwardCreate()
	 */
	@Override
	public String forwardCreate() throws BaseException {
		location = new Location();
		location.setStatus(EnumStatus.ACTIVE);
		return PAGE_LOCATION_FORM;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorForward#forwardEdit()
	 */
	@Override
	public String forwardEdit() throws BaseException {
		location = locationList.getSelectedRows().get(0);
		regionList = HandlerLookupEjb.getRegionManager().getRegionByParentArea(location.getArea());
		districtList = HandlerLookupEjb.getDistrictManager().getDistrictByRegion(location.getRegion());		
		return PAGE_LOCATION_FORM;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorForward#forwardBack()
	 */
	@Override
	public String forwardBack() throws BaseException {
		location = new Location();
		locationList.getSelectedRows().addAll(new ArrayList<Location>());
		init();
		return PAGE_ADMIN_LOCATION;
	}

	/**
	 * @return the regionList
	 */
	public List<Region> getRegionList() {
		return regionList;
	}

	/**
	 * @param regionList
	 *            the regionList to set
	 */
	public void setRegionList(List<Region> regionList) {
		this.regionList = regionList;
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

	/**
	 * 
	 */
	public void onRegionChange() {
		try {
			regionList = HandlerLookupEjb.getRegionManager().getRegionByParentArea(location.getArea());

		} catch (BasePersistenceException e) {
			logger.error("Error getting the regions of the area", e);
		}
	}

	/**
	 * 
	 */
	public void onDistrictChange() {
		try {
			districtList = HandlerLookupEjb.getDistrictManager().getDistrictByRegion(location.getRegion());

		} catch (BasePersistenceException e) {
			logger.error("Error getting the districts of the region", e);
		}
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorImport#importFile(java.util.List)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void importFile(List<? extends MappedFileClassBase> loadedData) throws BaseException {
		
		List<LocationMappedClass> loadedDataLocation = (List<LocationMappedClass>) loadedData;
		
		List<Location> listLocation = new ArrayList<Location>();
		
		for(LocationMappedClass locationMapped : loadedDataLocation){
			Location location = new Location();
			location.setName(locationMapped.getName());
			location.setStreet(locationMapped.getStreet());
			location.setCity(locationMapped.getCity());
			
			District district = HandlerLookupEjb.getDistrictManager().getDistrictByName(locationMapped.getDistrict());
			Area area = HandlerLookupEjb.getAreaManager().getAreaByName(locationMapped.getArea());
			Region region = HandlerLookupEjb.getRegionManager().getRegionByName(locationMapped.getRegion());
			Node node = HandlerLookupEjb.getNodeManager().getNodeByName(locationMapped.getNode());	
			
			location.setArea(area);
			location.setDistrict(district);
			location.setRegion(region);
			location.setNode(node);
			
			listLocation.add(location);
		}		
		
		HandlerLookupEjb.getLocationManager().persist(listLocation);
		init();
		
	}

	@Override
	public void validateImport(List<? extends MappedFileClassBase> loadedData) throws ValidationException {
		
		
	}

	@Override
	public String getFileConfiguration() {
		return EnumFileConfiguration.LOCATION_FILE_CONFIG.getNameFileConfig();
	}
}
