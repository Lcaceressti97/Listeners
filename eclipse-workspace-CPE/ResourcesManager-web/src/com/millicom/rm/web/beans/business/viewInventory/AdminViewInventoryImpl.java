/*
 * Classname: AdminViewInventoryImpl.java
 * @version 7/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.business.viewInventory;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.faces.application.FacesMessage;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;

import org.apache.commons.lang.BooleanUtils;
import org.apache.commons.lang.math.NumberUtils;

import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.enums.EnumErrorType;
import com.millicom.rm.api.enums.EnumMaterialOwner;
import com.millicom.rm.api.enums.EnumMaterialStatus;
import com.millicom.rm.api.enums.EnumMaterialType;
import com.millicom.rm.api.enums.EnumProviderType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.UnexpectedException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.api.util.CollectionUtil;
import com.millicom.rm.api.util.Constants;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.api.util.RMUtil;
import com.millicom.rm.api.util.SPNames;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.entity.business.Engineer;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.Provisioning;
import com.millicom.rm.entity.business.ReturnMaterial;
import com.millicom.rm.entity.business.WarehouseMaterial;
import com.millicom.rm.entity.security.SystemParameter;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.entity.sync.ServiceParamSync;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.business.IManagerProvisioningRemote;
import com.millicom.rm.interfaces.manager.business.IManagerWarehouseMaterialRemote;
import com.millicom.rm.interfaces.manager.sync.IManagerServiceParamSyncRemote;
import com.millicom.rm.web.beans.business.shippingProvider.WarehouseMaterialFilteredList;
import com.millicom.rm.web.beans.handler.HandlerEntityValues;
import com.millicom.rm.web.beans.handler.HandlerEnumValues;
import com.millicom.rm.web.common.BehaviorClear;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorSearch;
import com.millicom.rm.web.common.ListDataModelFilterable;
import com.millicom.rm.web.mail.EmailSender;
import com.millicom.rm.web.util.FacesMessages;
import com.millicom.rm.web.util.FacesUtil;
import com.millicom.rm.web.util.SessionVariable;

/**
 * The Class AdminViewInventoryImpl.
 */
public class AdminViewInventoryImpl implements BehaviorGlobal, BehaviorClear, BehaviorSearch, Serializable {

    /**
     * The Constant DATA_TABLE_ID.
     */
    private static final String DATA_TABLE_ID = "formViewInventory:tableViewInventory";

    /**
     * The Constant serialVersionUID.
     */
    private static final long serialVersionUID = -1612379341976596755L;

    /**
     * The Constant ID_FIELD_OWNER.
     */
    private static final String ID_FIELD_OWNER = "formViewInventory:ownerType";

    /**
     * The Constant ID_FIELD_NAME_PROVIDER.
     */
    private static final String ID_FIELD_NAME_PROVIDER = "formViewInventory:providerName";

    /**
     * The Constant ID_FIELD_NAME_TECHNICIAN.
     */
    private static final String ID_FIELD_NAME_TECHNICIAN = "formViewInventory:technicianName";

    /**
     * The provider.
     */
    private Provider provider;

    /**
     * The warehouse material.
     */
    private WarehouseMaterial warehouseMaterial;

    /**
     * The warehouse material list.
     */
    private WarehouseMaterialFilteredList warehouseMaterialList;

    /**
     * The technician list.
     */
    private List<Engineer> technicianList;

    /**
     * The technician selected.
     */
    private Engineer technicianSelected;

    /**
     * The provider list.
     */
    private List<Provider> providerList;

    /**
     * The provider selected.
     */
    private Provider providerSelected;

    /**
     * The enum material owner list.
     */
    private List<EnumMaterialOwner> enumMaterialOwnerList;

    /**
     * The list validations.
     */
    private List<DetailError> listValidations;

    /**
     * The show delete button.
     */
    private Boolean showDeleteButton;

    /**
     * The show return button.
     */
    private Boolean showReturnButton;

    /**
     * The owner type.
     */
    private EnumMaterialOwner ownerType;

    /**
     * The status list for filter.
     */
    private EnumMaterialStatus[] statusListForFilter;

    /**
     * The Constant LOGGER.
     */
    private static final RMLogger LOGGER = RMLoggerFactory.getLogger(AdminViewInventoryImpl.class);

    /**
     * The material selected.
     */
    private WarehouseMaterial materialSelected;

    /** Provisioning list for warehouse material selected in table. */
    private List<Provisioning> provisioningList;

    /**
     * The Constant MESSAGE_EMAIL_TEXT_SEND.
     */
    private static final String MESSAGE_EMAIL_TEXT_SEND_PROVIDER = "message.email.text.send.contractor";

    /**
     * The Constant MESSAGE_EMAIL_SUBJECT_SEND.
     */
    private static final String MESSAGE_EMAIL_SUBJECT_SEND_CONTRACTOR = "message.email.subject.send.contractor";

    /**
     * The Constant DATE_FORMAT.
     */
    private static final String DATE_FORMAT = "dd/MM/yyyy";

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorGlobal#init()
     */

    @SuppressWarnings("unchecked")
    @Override
    public void init() throws BaseException {

	ExternalContext externalContext = FacesContext.getCurrentInstance().getExternalContext();
	externalContext.getSessionMap().put(Constants.VIEW_INVENTORY_CALLED, Boolean.TRUE);

	enumMaterialOwnerList = new ArrayList<EnumMaterialOwner>();

	initWareHouseMaterial();
	if (warehouseMaterialList.getResultList() != null) {
	    warehouseMaterialList.getResultList().clear();
	}

	provider = ((User) FacesUtil.getSessionVariable(SessionVariable.USER_LOGGED)).getProvider();

	HandlerEntityValues handlerEntityValues = (HandlerEntityValues) FacesUtil.getBean(HandlerEntityValues.class,
		"handlerEntityValues");
	providerList = new ArrayList<Provider>();
	technicianList = new ArrayList<Engineer>();

	if (provider != null && provider.getId() != null) {
	    if (BooleanUtils.isTrue(provider.getSupervisor())) {
		enumMaterialOwnerList.add(EnumMaterialOwner.WAREHOUSE_SUPERVISOR);
		enumMaterialOwnerList.add(EnumMaterialOwner.PROVIDER);
		enumMaterialOwnerList.add(EnumMaterialOwner.TECHNICIAN);

		CollectionUtil.addAllIfNotNull(providerList,
			(List<Provider>) FacesUtil.getSessionVariable(SessionVariable.USER_PROVIDERS));
		technicianList.addAll(handlerEntityValues.getEngineer(providerList));
		technicianList.addAll(handlerEntityValues.getEngineerByProvider(provider));
	    } else {
		enumMaterialOwnerList.add(EnumMaterialOwner.PROVIDER);
		enumMaterialOwnerList.add(EnumMaterialOwner.TECHNICIAN);
		technicianList = handlerEntityValues.getEngineerByProvider(provider);
		providerList.add(provider);
	    }
	}
	listValidations = new ArrayList<DetailError>();
    }

    /**
     * Checks if is supervisor.
     *
     * @return true, if is supervisor
     */
    public boolean isSupervisor() {
	EnumProviderType providerType = (EnumProviderType) FacesUtil
		.getSessionVariable(SessionVariable.USER_PROVIDER_TYPE);

	return EnumProviderType.SUPERVISOR.equals(providerType)
		|| EnumProviderType.SUPERVISOR_GLOBAL.equals(providerType);
    }

    /**
     * On owner change.
     */
    @SuppressWarnings("unchecked")
    public void onOwnerChange() {
	providerSelected = null;
	technicianSelected = null;

	if (ownerType != null) {

	    if (provider != null) {

		if (BooleanUtils.isTrue(provider.getSupervisor())) {

		    if (ownerType.equals(EnumMaterialOwner.WAREHOUSE_SUPERVISOR)) {

			providerList = new ArrayList<Provider>();
			providerList.add(provider);
			setProviderSelected(provider);

		    } else {
			CollectionUtil.addAllIfNotNull(providerList,
				(List<Provider>) FacesUtil.getSessionVariable(SessionVariable.USER_PROVIDERS));
		    }

		} else {
		    providerList = new ArrayList<Provider>();
		    providerList.add(provider);
		    setProviderSelected(provider);
		}
	    }
	}
    }

    /**
     * Gets the ware house material bean.
     *
     * @return the ware house material bean
     */
    private IManagerWarehouseMaterialRemote getWareHouseMaterialBean() {
	return (IManagerWarehouseMaterialRemote) HandlerLookupEjb.getManagerInstance("managerWarehouseMaterialBean",
		IManagerWarehouseMaterialRemote.class);
    }

    /**
     * Gets the service param sync bean.
     *
     * @return the service param sync bean
     */
    private IManagerServiceParamSyncRemote getServiceParamSyncBean() {
	return (IManagerServiceParamSyncRemote) HandlerLookupEjb.getManagerInstance("managerServiceParamSyncBean",
		IManagerServiceParamSyncRemote.class);
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
     */
    @Override
    public void cancel() throws BaseException {
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorSearch#search()
     */
    @Override
    public Boolean search() throws BaseException, ValidationException {

	Boolean result = Boolean.FALSE;

	if (ownerType != null) {

	    initWareHouseMaterial();
	    warehouseMaterialList = new WarehouseMaterialFilteredList();

	    if (ownerType.equals(EnumMaterialOwner.PROVIDER)) {
		if (providerSelected == null) {
		    DetailError errorDetail = new DetailError();
		    errorDetail.setErrorType(EnumErrorType.REQUIRED_FIELD);
		    errorDetail.setHiddenGlobalMessage(Boolean.FALSE);
		    errorDetail.setIdFieldError(ID_FIELD_NAME_PROVIDER);
		    listValidations.add(errorDetail);
		    warehouseMaterialList = new WarehouseMaterialFilteredList();
		    throw new ValidationException(listValidations);
		}
	    }

	    if (ownerType.equals(EnumMaterialOwner.TECHNICIAN)) {
		if (technicianSelected == null) {
		    DetailError errorDetail = new DetailError();
		    errorDetail.setErrorType(EnumErrorType.REQUIRED_FIELD);
		    errorDetail.setHiddenGlobalMessage(Boolean.FALSE);
		    errorDetail.setIdFieldError(ID_FIELD_NAME_TECHNICIAN);
		    listValidations.add(errorDetail);
		    warehouseMaterialList = new WarehouseMaterialFilteredList();
		    throw new ValidationException(listValidations);
		}
	    }

	    List<EnumMaterialStatus> enumStatusList = new ArrayList<EnumMaterialStatus>();

	    List<String> restrictions = new ArrayList<String>();
	    Map<String, Object> queryParms = new HashMap<String, Object>();

	    String alias = warehouseMaterialList.getAlias();

	    restrictions.add(alias + ".materialStatus IN :MATERIAL_STATUS_LIST ");
	    restrictions.add(alias + ".available != :AVAILABLE_ZERO ");

	    queryParms.put("MATERIAL_STATUS_LIST", enumStatusList);
	    queryParms.put("AVAILABLE_ZERO", NumberUtils.LONG_ZERO);

	    queryParms.put("MATERIAL_STATUS_LIST", enumStatusList);

	    if (ownerType.equals(EnumMaterialOwner.WAREHOUSE_SUPERVISOR)) {
		warehouseMaterial.setOwnerType(ownerType);
		warehouseMaterial.setSupervisorOwner(providerSelected);
		enumStatusList.addAll(HandlerEnumValues.SUPERVISOR_MATERIAL_STATUS_LIST);
	    }

	    if (ownerType.equals(EnumMaterialOwner.PROVIDER)) {

		enumStatusList.addAll(HandlerEnumValues.PROVIDER_MATERIAL_STATUS_LIST);
		warehouseMaterial.setProviderOwner(providerSelected);

		List<EnumMaterialOwner> enumOwnerList = new ArrayList<EnumMaterialOwner>();
		enumOwnerList.add(EnumMaterialOwner.PROVIDER);
		enumOwnerList.add(EnumMaterialOwner.TECHNICIAN);
		String ownerRestriction = alias + ".ownerType IN :MATERIAL_OWNER_LIST ";
		restrictions.add(ownerRestriction);
		queryParms.put("MATERIAL_OWNER_LIST", enumOwnerList);
	    }

	    if (ownerType.equals(EnumMaterialOwner.TECHNICIAN)) {
		warehouseMaterial.setOwnerType(ownerType);
		enumStatusList.addAll(HandlerEnumValues.TECHNICIAN_MATERIAL_STATUS_LIST);
		warehouseMaterial.setTechnicianOwner(technicianSelected);
	    }

	    statusListForFilter = new EnumMaterialStatus[enumStatusList.size()];
	    int i = 0;
	    for (EnumMaterialStatus enumMaterialStatus : enumStatusList) {
		statusListForFilter[i++] = enumMaterialStatus;
	    }

	    warehouseMaterialList.populateQueryParams(warehouseMaterial, restrictions, queryParms);

	    result = warehouseMaterialList.isEmptyResultList();

	    if (!result) {

		if (ownerType.equals(EnumMaterialOwner.WAREHOUSE_SUPERVISOR)) {
		    showDeleteButton = Boolean.TRUE;
		} else {
		    showReturnButton = Boolean.TRUE;
		}

	    } else {
		warehouseMaterialList = new WarehouseMaterialFilteredList(Boolean.FALSE);
	    }
	} else {
	    DetailError errorDetail = new DetailError();
	    errorDetail.setErrorType(EnumErrorType.REQUIRED_FIELD);
	    errorDetail.setHiddenGlobalMessage(Boolean.FALSE);
	    errorDetail.setIdFieldError(ID_FIELD_OWNER);
	    listValidations.add(errorDetail);
	    throw new ValidationException(listValidations);
	}
	return !result;
    }

    /**
     * Inits the ware house material.
     */
    private void initWareHouseMaterial() {
	showDeleteButton = Boolean.FALSE;
	showReturnButton = Boolean.FALSE;
	warehouseMaterial = new WarehouseMaterial();
	warehouseMaterial.setStatus(EnumStatus.ACTIVE);
	warehouseMaterialList = new WarehouseMaterialFilteredList(Boolean.FALSE);
	listValidations = new ArrayList<DetailError>();
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.BehaviorClear#clear()
     */
    @Override
    public void clear() throws BaseException {
	warehouseMaterial = new WarehouseMaterial();
	technicianSelected = null;
	providerSelected = null;
	ownerType = null;
	listValidations = new ArrayList<DetailError>();
    }

    /**
     * Delete materials.
     *
     * @throws ValidationException
     *             the validation exception
     */
    public void deleteMaterials() throws ValidationException {

	List<WarehouseMaterial> materialsToDelete = warehouseMaterialList.getListSelected();

	if (!materialsToDelete.isEmpty()) {

	    Integer totalErrors = validateQuantities(materialsToDelete);

	    if (totalErrors.compareTo(NumberUtils.INTEGER_ZERO) == 0) {

		updateInventory(materialsToDelete);
		clearTable();

	    } else {
		FacesMessages.printMessageBundle(null, "message.error.quantity.material.delete",
			FacesMessage.SEVERITY_ERROR, totalErrors);
		warehouseMaterialList.refreshIvalidData();
		ListDataModelFilterable.clearAllFiltersAndUpdateTable(DATA_TABLE_ID);
	    }

	} else {
	    LOGGER.warn("Materials without quantity to send ");
	    FacesMessages.printMessageBundle(null, "message.war.viewInventory.noQuantities",
		    FacesMessage.SEVERITY_WARN);
	}
    }

    /**
     * Clear table.
     */
    private void clearTable() {
	try {
	    search();
	    ListDataModelFilterable.clearAllFiltersAndUpdateTable(DATA_TABLE_ID);
	} catch (BaseException e) {
	    LOGGER.warn("Error searching materilas ", e);
	}
    }

    /**
     * Return materials.
     *
     * @throws ValidationException
     *             the validation exception
     */
    public void returnMaterials() throws ValidationException {
	// Getting materials selected to return
	Integer totalErrors = NumberUtils.INTEGER_ZERO;
	List<WarehouseMaterial> materialList = null;
	for (WarehouseMaterial whsValue : warehouseMaterialList.getListSelected()) {
	    // if anyone of Materials dont have quantity
	    if (!validateQuantitie(whsValue)) {
		totalErrors++;
	    }
	}
	materialList = warehouseMaterialList.getListSelected();
	// if all have quantity
	if (totalErrors.compareTo(NumberUtils.INTEGER_ZERO) == 0) {

	    // phase5 return material
	    try {
		Provider provider = HandlerLookupEjb.getUserManager().getUser(RMUtil.getInstance().getUser())
			.getProvider();
		if (provider.getSupervisor() == null || !provider.getSupervisor()) {
		    List<WarehouseMaterial> providerMaterial = getMaterialsByOwner(materialList,
			    EnumMaterialOwner.PROVIDER);
		    List<WarehouseMaterial> technicianMaterial = getMaterialsByOwner(materialList,
			    EnumMaterialOwner.TECHNICIAN);

		    if (!providerMaterial.isEmpty()) {
			providerMaterial.get(0).setReturnStatus(warehouseMaterial.getReturnStatus());
			ReturnMaterial returnM = HandlerLookupEjb.getReturnMaterialBean()
				.insertReturnMaterial(providerMaterial);
			// The id and comment of the return material table
			Long returnId = returnM.getId();
			String subject = MessagesProperties.getProperty(MESSAGE_EMAIL_SUBJECT_SEND_CONTRACTOR,
				returnId);
			// Gets email of the supervisor to send the notification email
			String recipients = materialList.get(0).getSupervisorOwner().getEmail();
			String currentDate = new SimpleDateFormat(DATE_FORMAT).format(new Date());
			String text = MessagesProperties.getProperty(MESSAGE_EMAIL_TEXT_SEND_PROVIDER,
				provider.getName(), returnId, currentDate, "");
			EmailSender.sendAsyncMail(subject, text, recipients);
			FacesMessages.printMessageBundle(null, "message.success.returnMaterials.supervisor",
				FacesMessage.SEVERITY_INFO);
		    }
		    if (!technicianMaterial.isEmpty()) {
			updateInventory(technicianMaterial);
		    }
		} else {
		    updateInventory(materialList);
		}
		clearTable();
	    } catch (Exception e) {
		LOGGER.debug(e.getMessage());
		throw new ValidationException("Error returning materials");
	    }
	} else {
	    FacesMessages.printMessageBundle(null, "message.error.quantity.material.return",
		    FacesMessage.SEVERITY_ERROR, totalErrors);
	    warehouseMaterialList.refreshIvalidData();
	    ListDataModelFilterable.clearAllFiltersAndUpdateTable(DATA_TABLE_ID);
	}

    }

    /**
     * Builds the parameters.
     *
     * @param updateList
     *            the update list
     * @return the map
     * @throws BaseException
     *             the base exception
     */
    private Map<String, Object> buildParameters(List<WarehouseMaterial> updateList) throws BaseException {
	Map<String, Object> parameters = new HashMap<String, Object>();

	List<ServiceParamSync> listServiceParamSync;
	try {
	    listServiceParamSync = getServiceParamSyncBean()
		    .getListServiceParamsSync(EnumDataSync.SYNC_SHIPPING_TECHNICIAN.getId());
	    if (listServiceParamSync != null) {
		for (ServiceParamSync paramSync : listServiceParamSync) {
		    parameters.put(paramSync.getName(), paramSync.getValue());
		}
	    } else {
		throw new BaseException("ShippingTechnician service parameters not found");
	    }

	    SystemParameter countryParameter = HandlerLookupEjb.getSystemParameterManager()
		    .getSystemParameter(EnumSystemParameterName.COUNTRY_NAME);
	    parameters.put(EnumSystemParameterName.COUNTRY_NAME.toString(), countryParameter.getValue());

	    // Technician selected
	    parameters.put(SPNames.MANUAL_DOWNLOAD_TECHNICIAN, technicianSelected);
	    parameters.put(SyncParameterKey.TECHNICIAN_SHIPPING_SEND_LIST, updateList);

	} catch (BasePersistenceException e) {
	    LOGGER.error("Error al getting shipping to techncian service parameters " + e.getMessage(), e);
	    throw e;
	}
	return parameters;
    }

    /**
     * Validate quantities.
     *
     * @param materialsToDelete
     *            the materials to delete
     * @return the integer
     * @throws ValidationException
     *             the validation exception
     */
    private Integer validateQuantities(List<WarehouseMaterial> materialsToDelete) throws ValidationException {

	Integer totalErrors = NumberUtils.INTEGER_ZERO;

	for (WarehouseMaterial warehouseMaterial : materialsToDelete) {
	    if (!validateQuantitie(warehouseMaterial)) {
		totalErrors++;
	    }

	}

	return totalErrors;
    }

    /**
     * Update inventory.
     *
     * @param materialList
     *            the material list
     */
    private void updateInventory(List<WarehouseMaterial> materialList) {

	List<WarehouseMaterial> materialListToSincronize = new ArrayList<WarehouseMaterial>();

	for (WarehouseMaterial warehouseMaterial : materialList) {

	    if (EnumMaterialOwner.TECHNICIAN.equals(warehouseMaterial.getOwnerType())
		    && !EnumMaterialStatus.RECOVERED.equals(warehouseMaterial.getMaterialStatus())) {

		WarehouseMaterial clone = (WarehouseMaterial) warehouseMaterial.clone();
		clone.setAvailable(warehouseMaterial.getAvailable() - warehouseMaterial.getQuantity());
		clone.setExist(Boolean.TRUE);
		materialListToSincronize.add(clone);
	    }
	}

	if (!materialListToSincronize.isEmpty()) {
	    try {
		getWareHouseMaterialBean().sincronizeReturnMaterial(buildParameters(materialListToSincronize));
	    } catch (UnexpectedException e) {
		// Error message
		LOGGER.error("Error on sincronize return materials " + e.getMessage(), e);
		FacesMessages.printMessageBundle(null, "message.error.sincronizedReturn", FacesMessage.SEVERITY_ERROR,
			e.getMessage());
	    } catch (BaseException e) {
		// Error message
		LOGGER.error("Error on sincronize return materials " + e.getMessage(), e);
		FacesMessages.printMessageBundle(null, "message.error.sincronizedReturn", FacesMessage.SEVERITY_ERROR,
			e.getMessage());

	    }
	}

	// Materials list to delete or return
	List<WarehouseMaterial> persistList = new ArrayList<WarehouseMaterial>();
	// Material list to update in warehouse
	List<WarehouseMaterial> updateList = new ArrayList<WarehouseMaterial>();

	if (showReturnButton) {

	    for (WarehouseMaterial warehouseMaterial : materialList) {

		if (EnumMaterialType.NO_SERIAL.equals(warehouseMaterial.getType())) {

		    Long newAvailable = warehouseMaterial.getAvailable() - warehouseMaterial.getQuantity();

		    if (newAvailable.compareTo(NumberUtils.LONG_ZERO) > 0) {

			WarehouseMaterial toReturn = (WarehouseMaterial) warehouseMaterial.clone();
			toReturn.setId(null);
			toReturn.setMaterialStatus(EnumMaterialStatus.RETURNED);
			toReturn.setAvailable(warehouseMaterial.getQuantity());
			toReturn.setQuantity(null);
			toReturn.setExternalRefId(null);
			toReturn.setReturnStatus(this.warehouseMaterial.getReturnStatus());
			changeOwner(toReturn);
			warehouseMaterial.setAvailable(newAvailable);
			updateList.add(warehouseMaterial);
			persistList.add(toReturn);

		    } else {
			warehouseMaterial.setMaterialStatus(EnumMaterialStatus.RETURNED);
			warehouseMaterial.setReturnStatus(this.warehouseMaterial.getReturnStatus());
			warehouseMaterial.setExternalRefId(null);
			changeOwner(warehouseMaterial);
			updateList.add(warehouseMaterial);
		    }

		} else {
		    warehouseMaterial.setMaterialStatus(EnumMaterialStatus.RETURNED);
		    warehouseMaterial.setReturnStatus(this.warehouseMaterial.getReturnStatus());
		    warehouseMaterial.setExternalRefId(null);
		    changeOwner(warehouseMaterial);
		    updateList.add(warehouseMaterial);
		}

		warehouseMaterial.setQuantity(null);
	    }

	} else {
	    for (WarehouseMaterial warehouseMaterial : materialList) {

		if (EnumMaterialType.NO_SERIAL.equals(warehouseMaterial.getType())) {

		    Long newAvailable = warehouseMaterial.getAvailable() - warehouseMaterial.getQuantity();

		    if (newAvailable.compareTo(NumberUtils.LONG_ZERO) > 0) {
			WarehouseMaterial toDelete = (WarehouseMaterial) warehouseMaterial.clone();
			toDelete.setId(null);
			toDelete.setMaterialStatus(EnumMaterialStatus.REMOVED);
			toDelete.setAvailable(warehouseMaterial.getQuantity());
			toDelete.setQuantity(null);

			warehouseMaterial.setAvailable(newAvailable);

			persistList.add(toDelete);
			updateList.add(warehouseMaterial);
		    } else {
			warehouseMaterial.setMaterialStatus(EnumMaterialStatus.REMOVED);
			updateList.add(warehouseMaterial);
		    }

		} else {
		    warehouseMaterial.setMaterialStatus(EnumMaterialStatus.REMOVED);
		    updateList.add(warehouseMaterial);
		}

		warehouseMaterial.setQuantity(null);
	    }
	}

	try {

	    // Update Inventory
	    getWareHouseMaterialBean().updateInventory(persistList, updateList);

	    // result message
	    if (showReturnButton) {
		FacesMessages.printMessageBundle(null, "message.success.returnMaterials", FacesMessage.SEVERITY_INFO,
			materialList.size());

	    } else {
		FacesMessages.printMessageBundle(null, "message.success.deleteMaterials", FacesMessage.SEVERITY_INFO,
			materialList.size());

	    }

	} catch (BaseException e) {
	    LOGGER.error("Error deleting o returning the material " + e.getMessage(), e);

	    // Error message
	    if (showReturnButton) {
		FacesMessages.printMessageBundle(null, "message.error.returnMaterials", FacesMessage.SEVERITY_ERROR);

	    } else {
		FacesMessages.printMessageBundle(null, "message.error.deleteMaterials", FacesMessage.SEVERITY_ERROR);

	    }

	}
    }

    /**
     * Change owner.
     *
     * @param toReturn
     *            the to return
     */
    private void changeOwner(WarehouseMaterial toReturn) {
	if (EnumMaterialOwner.TECHNICIAN.equals(toReturn.getOwnerType())) {
	    toReturn.setOwnerType(EnumMaterialOwner.PROVIDER);
	    toReturn.setProviderOwner(toReturn.getTechnicianOwner().getProvider());
	    toReturn.setTechnicianOwner(null);
	} else {
	    toReturn.setOwnerType(EnumMaterialOwner.WAREHOUSE_SUPERVISOR);
	    toReturn.setSupervisorOwner(toReturn.getSupervisorOwner());
	    toReturn.setProviderOwner(null);
	}
    }

    /**
     * Validate quantitie.
     *
     * @param warehouseMaterial
     *            the warehouse material
     * @return the boolean
     * @throws ValidationException
     *             the validation exception
     */
    private Boolean validateQuantitie(WarehouseMaterial warehouseMaterial) throws ValidationException {

	if (EnumMaterialType.SERIAL.equals(warehouseMaterial.getType())) {
	    warehouseMaterial.setQuantity(NumberUtils.LONG_ONE);
	    warehouseMaterial.setInvalidAvalaible(Boolean.FALSE);

	} else if (warehouseMaterial.getQuantity() == null
		|| warehouseMaterial.getQuantity().compareTo(NumberUtils.LONG_ONE) < 0
		|| warehouseMaterial.getQuantity().compareTo(warehouseMaterial.getAvailable()) > 0) {

	    warehouseMaterial.setInvalidAvalaible(Boolean.TRUE);
	} else {
	    warehouseMaterial.setInvalidAvalaible(Boolean.FALSE);
	}

	return !warehouseMaterial.getInvalidAvalaible();
    }

    /**
     * Gets the provisioning list.
     *
     * @return the provisioning list
     */
    public List<Provisioning> getProvisioningList() {
	return provisioningList;
    }

    /**
     * Inits the provisioning list.
     */
    public void initProvisioningList() {
	IManagerProvisioningRemote managerProvisioning = (IManagerProvisioningRemote) HandlerLookupEjb
		.getManagerInstance("managerProvisioningBean", IManagerProvisioningRemote.class);

	try {
	    provisioningList = managerProvisioning
		    .getProvisioningListByWarehouseMaterial(this.materialSelected.getId());
	} catch (BasePersistenceException e) {
	    LOGGER.error("Error getting provisioining list " + e.getMessage(), e);
	}
    }

    /**
     * Inits the return status modal.
     */
    public void initReturnStatusModal() {
	warehouseMaterial.setReturnStatus(null);
    }

    /**
     * Gets the attribute that determine warehouseMaterial.
     *
     * @return the attribute that determine warehouseMaterial
     */
    public WarehouseMaterial getWarehouseMaterial() {
	return warehouseMaterial;
    }

    /**
     * Sets the attribute that determine warehouseMaterial.
     *
     * @param warehouseMaterial
     *            the new attribute that determine warehouseMaterial
     */
    public void setWarehouseMaterial(WarehouseMaterial warehouseMaterial) {
	this.warehouseMaterial = warehouseMaterial;
    }

    /**
     * Gets the attribute that determine warehouseMaterialList.
     *
     * @return the attribute that determine warehouseMaterialList
     */
    public WarehouseMaterialFilteredList getWarehouseMaterialList() {
	return warehouseMaterialList;
    }

    /**
     * Sets the attribute that determine warehouseMaterialList.
     *
     * @param warehouseMaterialList
     *            the new attribute that determine warehouseMaterialList
     */
    public void setWarehouseMaterialList(WarehouseMaterialFilteredList warehouseMaterialList) {
	this.warehouseMaterialList = warehouseMaterialList;
    }

    /**
     * Gets the listValidations attribute.
     *
     * @return the listValidations attribute
     */
    public List<DetailError> getListValidations() {
	return listValidations;
    }

    /**
     * Sets the listValidations attribute.
     *
     * @param listValidations
     *            the new listValidations attribute
     */
    public void setListValidations(List<DetailError> listValidations) {
	this.listValidations = listValidations;
    }

    /**
     * Gets the attribute that determine provider.
     *
     * @return the attribute that determine provider
     */
    public Provider getProvider() {
	return provider;
    }

    /**
     * Sets the attribute that determine provider.
     *
     * @param provider
     *            the new attribute that determine provider
     */
    public void setProvider(Provider provider) {
	this.provider = provider;
    }

    /**
     * Gets the attribute that determine technicianList.
     *
     * @return the attribute that determine technicianList
     */
    public List<Engineer> getTechnicianList() {
	return technicianList;
    }

    /**
     * Sets the attribute that determine technicianList.
     *
     * @param technicianList
     *            the new attribute that determine technicianList
     */
    public void setTechnicianList(List<Engineer> technicianList) {
	this.technicianList = technicianList;
    }

    /**
     * Gets the attribute that determine technicianSelected.
     *
     * @return the attribute that determine technicianSelected
     */
    public Engineer getTechnicianSelected() {
	return technicianSelected;
    }

    /**
     * Sets the attribute that determine technicianSelected.
     *
     * @param technicianSelected
     *            the new attribute that determine technicianSelected
     */
    public void setTechnicianSelected(Engineer technicianSelected) {
	this.technicianSelected = technicianSelected;
    }

    /**
     * Gets the attribute that determine providerList.
     *
     * @return the attribute that determine providerList
     */
    public List<Provider> getProviderList() {
	return providerList;
    }

    /**
     * Sets the attribute that determine providerList.
     *
     * @param providerList
     *            the new attribute that determine providerList
     */
    public void setProviderList(List<Provider> providerList) {
	this.providerList = providerList;
    }

    /**
     * Gets the attribute that determine providerSelected.
     *
     * @return the attribute that determine providerSelected
     */
    public Provider getProviderSelected() {
	return providerSelected;
    }

    /**
     * Sets the attribute that determine providerSelected.
     *
     * @param providerSelected
     *            the new attribute that determine providerSelected
     */
    public void setProviderSelected(Provider providerSelected) {
	this.providerSelected = providerSelected;
    }

    /**
     * Gets the attribute that determine showDeleteButton.
     *
     * @return the attribute that determine showDeleteButton
     */
    public Boolean getShowDeleteButton() {
	return showDeleteButton;
    }

    /**
     * Sets the attribute that determine showDeleteButton.
     *
     * @param showDeleteButton
     *            the new attribute that determine showDeleteButton
     */
    public void setShowDeleteButton(Boolean showDeleteButton) {
	this.showDeleteButton = showDeleteButton;
    }

    /**
     * Gets the attribute that determine showReturnButton.
     *
     * @return the attribute that determine showReturnButton
     */
    public Boolean getShowReturnButton() {
	return showReturnButton;
    }

    /**
     * Sets the attribute that determine showReturnButton.
     *
     * @param showReturnButton
     *            the new attribute that determine showReturnButton
     */
    public void setShowReturnButton(Boolean showReturnButton) {
	this.showReturnButton = showReturnButton;
    }

    /**
     * Gets the attribute that determine enumMaterialOwnerList.
     *
     * @return the attribute that determine enumMaterialOwnerList
     */
    public List<EnumMaterialOwner> getEnumMaterialOwnerList() {
	return enumMaterialOwnerList;
    }

    /**
     * Sets the attribute that determine enumMaterialOwnerList.
     *
     * @param enumMaterialOwnerList
     *            the new attribute that determine enumMaterialOwnerList
     */
    public void setEnumMaterialOwnerList(List<EnumMaterialOwner> enumMaterialOwnerList) {
	this.enumMaterialOwnerList = enumMaterialOwnerList;
    }

    /**
     * Gets the attribute that determine ownerType.
     *
     * @return the attribute that determine ownerType
     */
    public EnumMaterialOwner getOwnerType() {
	return ownerType;
    }

    /**
     * Sets the attribute that determine ownerType.
     *
     * @param ownerType
     *            the new attribute that determine ownerType
     */
    public void setOwnerType(EnumMaterialOwner ownerType) {
	this.ownerType = ownerType;
    }

    /**
     * Gets the status list for filter.
     *
     * @return the status list for filter
     */
    public EnumMaterialStatus[] getStatusListForFilter() {
	return statusListForFilter;
    }

    /**
     * Gets the material selected.
     *
     * @return the materialSelected
     */
    public WarehouseMaterial getMaterialSelected() {
	return materialSelected;
    }

    /**
     * Sets the material selected.
     *
     * @param materialSelected
     *            the materialSelected to set
     */
    public void setMaterialSelected(WarehouseMaterial materialSelected) {
	this.materialSelected = materialSelected;
    }

    private List<WarehouseMaterial> getMaterialsByOwner(List<WarehouseMaterial> materials, EnumMaterialOwner owner) {
	List<WarehouseMaterial> newList = new ArrayList<WarehouseMaterial>();
	for (WarehouseMaterial x : materials) {
	    if (x.getOwnerType().equals(owner)) {
		newList.add(x);
	    }
	}
	return newList;
    }
}
