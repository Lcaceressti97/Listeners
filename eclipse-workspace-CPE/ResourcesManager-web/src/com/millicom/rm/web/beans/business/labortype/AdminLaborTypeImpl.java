package com.millicom.rm.web.beans.business.labortype;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.primefaces.model.DualListModel;

import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.enums.EnumErrorType;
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
import com.millicom.rm.entity.business.LaborType;
import com.millicom.rm.entity.business.LaborTypeProvider;
import com.millicom.rm.entity.business.LaborTypeTaskTypeCat;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.TaskTypeCategory;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.business.IManagerLaborTypeProviderRemote;
import com.millicom.rm.interfaces.manager.business.IManagerLaborTypeTaskTypeCatRemote;
import com.millicom.rm.interfaces.sync.SynchronizerFactory;
import com.millicom.rm.web.common.BehaviorClear;
import com.millicom.rm.web.common.BehaviorDelete;
import com.millicom.rm.web.common.BehaviorEdit;
import com.millicom.rm.web.common.BehaviorForward;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorSave;
import com.millicom.rm.web.common.BehaviorSearch;
import com.millicom.rm.web.common.BehaviorSync;

/**
 * 
 * @author stefanini
 *
 */
public class AdminLaborTypeImpl implements BehaviorGlobal, BehaviorClear, BehaviorSearch, BehaviorDelete, BehaviorEdit,
		BehaviorSave, BehaviorSync, BehaviorForward, Serializable {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger attribute
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(AdminLaborTypeImpl.class);

	/**
	 * The taskTypeList attribute
	 */
	private LaborTypeList laborTypeList;

	/**
	 * The listValidations attribute
	 */
	private List<DetailError> listValidations;

	/**
	 * The laborType attribute
	 */
	private LaborType laborType;

	private DualListModel<Provider> providerDualList;

	private DualListModel<TaskTypeCategory> taskTypeCategoryDualList;

	/**
	 * The ID_FIELD_EMAIL attribute
	 */
	private static final String ID_FIELD_NAME = "formManualDownload:woCode";

	/**
	 * The ID_INPUT_NAME attribute
	 */
	private static final String ID_FIELD_INPUT_PRICE = "formLaborTypeActions:price";
	
	/**
	 * The ID_INPUT_DESCRIPTION attribute
	 */
	private static final String ID_FIELD_INPUT_DESCRIPTION = "formLaborTypeActions:description";

	/**
	 * The PAGE_LABOR_TYPE_FORM attribute
	 */
	private static final String PAGE_LABOR_TYPE_FORM = "laborTypeForm.xhtml";

	/**
	 * The PAGE_LABOR_TYPE_FORM attribute
	 */
	private static final String PAGE_ADMIN_LABOR_TYPE = "adminLaborType.xhtml";
	
	/**
	 * The listRequiredFields attribute
	 */
	private List<DetailValidationRequiredField> listRequiredFields = Arrays.asList(
			new DetailValidationRequiredField(ID_FIELD_NAME, "name"), 
			new DetailValidationRequiredField(ID_FIELD_INPUT_PRICE, "price"),
			new DetailValidationRequiredField(ID_FIELD_INPUT_DESCRIPTION, "description"));

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		initLaborTypeObject();
		laborTypeList = new LaborTypeList();
		laborTypeList.populateQueryParams(laborType);
		listValidations = new ArrayList<DetailError>();
		laborType.setCode(HandlerLookupEjb.getLaborTypeManager().nextLaborTypeCode());
	}

	private void initDualLists() throws BasePersistenceException {
		List<Provider> providerSourceList = HandlerLookupEjb.getProviderManager().getOrderedActiveCompleteList("name");
		providerDualList = new DualListModel<Provider>(providerSourceList, new ArrayList<Provider>());
		List<TaskTypeCategory> taskTypeCatSourceList = 
				HandlerLookupEjb.getTaskTypeCategoryManager().getOrderedActiveCompleteList("name");
		taskTypeCategoryDualList = new DualListModel<TaskTypeCategory>(taskTypeCatSourceList,
				new ArrayList<TaskTypeCategory>());
	}

	private void initLaborTypeObject() throws BasePersistenceException {
		laborType = new LaborType();
		laborType.setStatus(EnumStatus.ACTIVE);
		initDualLists();
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		laborTypeList.initExclusiveInsertion();
		listValidations = new ArrayList<DetailError>();
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		laborType = (LaborType) laborTypeList.getObjNewRow().clone();
		
		if(laborType.getStatus() == null){			
			laborType.setStatus(EnumStatus.ACTIVE);
		}
		
		laborTypeList = new LaborTypeList();
		laborTypeList.populateQueryParams(laborType);
		return !laborTypeList.isEmptyResultList();
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorDelete#delete()
	 */
	@Override
	public ResultMessage delete() throws BaseException, ValidationException {
		listValidations = new ArrayList<DetailError>();

		List<LaborType> selectedLaborTypeList = laborTypeList.getSelectedRows();

		ResultMessage resultMessage = new ResultMessage();

		if (selectedLaborTypeList == null || selectedLaborTypeList.isEmpty()) {
			return new ResultMessage(KeyMessages.WARN_NOT_RECORDS_DELETE);
		}

		for (LaborType selected : selectedLaborTypeList) {
			
			String laborTypeName = selected.getName();

			if (EnumStatus.INACTIVE.equals(selected.getStatus())) {
				resultMessage.addResultMessage(KeyMessages.ERROR_LABOR_TYPE_INACTIVE, laborTypeName);
			} else {
				try{
					List<LaborTypeProvider> providers = HandlerLookupEjb.getLaborTypeProviderManager().getByLaborType(selected);
					List<LaborTypeTaskTypeCat> categories = HandlerLookupEjb.getLaborTypeTaskTypeCatManager().getByLaborType(selected);
					selected.setLaborTypeTaskTypeCategoriesDelete(categories);
					getSynchronizer().delete(selected, EnumDataSync.SYNC_LABOR_TYPE);
					
					if(providers != null && !providers.isEmpty()){
						IManagerLaborTypeProviderRemote providerManager = HandlerLookupEjb.getLaborTypeProviderManager();
						
						for(LaborTypeProvider provider : providers){
							providerManager.markAsDisabled(provider);
						}
					}
					
					if(categories != null && !categories.isEmpty()){
						IManagerLaborTypeTaskTypeCatRemote categoryManager = HandlerLookupEjb.getLaborTypeTaskTypeCatManager();
						
						for(LaborTypeTaskTypeCat category : categories){
							categoryManager.markAsDisabled(category);
						}
					}
					
				} catch(EntityWithRelationshipException e){
					logger.debug("Error delete labor type: " + selected, e);
				}
				
				resultMessage.addResultMessage(KeyMessages.INFO_LABOR_TYPE_SUCCESS_DELETE, selected.getName());
			}
		}

		selectedLaborTypeList = null;

		init();

		return resultMessage;
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorEdit#edit()
	 */
	@Override
	public ResultMessage edit() throws BaseException {

		if (listValidations.isEmpty() && laborType.getId() != null) {
			laborType.setTaskTypeCategories(taskTypeCategoryDualList.getTarget());

			getSynchronizer().edit(laborType, EnumDataSync.SYNC_LABOR_TYPE);
			editProviders();
			
			String laborTypeName = laborType.getName();
			init();
			
			return new ResultMessage(KeyMessages.INFO_LABOR_TYPE_SUCCESS_UPDATE, new Object[] { laborTypeName });
		}
		
		return null;
	}
	
	/**
	 * Mark as disable the relationships with providers that was deleted.
	 * Insert new relationships with providers that was included.
	 * 
	 * @throws BasePersistenceException 
	 */
	private void editProviders() throws BasePersistenceException{
		IManagerLaborTypeProviderRemote providerManager = HandlerLookupEjb.getLaborTypeProviderManager();
		List<LaborTypeProvider> providersInDB = providerManager.getByLaborType(laborType);
		List<Provider> providersInView = providerDualList.getTarget();
		boolean exist;
		
		for(LaborTypeProvider ltp : providersInDB){
			exist = false;
			for(Provider p : providersInView){
				if(ltp.getProvider().equals(p)){
					exist = true;
					break;
				}
			}
			
			if(!exist){
				providerManager.markAsDisabled(ltp);
			}
		}
		
		for(Provider p : providersInView){
			exist = false;
			for(LaborTypeProvider ltp : providersInDB){
				if(p.equals(ltp.getProvider())){
					exist = true;
					break;
				}
			}
			
			if(!exist){
				LaborTypeProvider laborTypeProvider = new LaborTypeProvider();
				
				Provider newProvider = new Provider();
				newProvider.setId(p.getId());
				laborTypeProvider.setProvider(newProvider);
				
				LaborType newlaborType = new LaborType();
				newlaborType.setId(laborType.getId());
				laborTypeProvider.setLaborType(newlaborType);
				
				providerManager.persist(laborTypeProvider);
			}
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorEdit#validateEdit()
	 */
	@Override
	public void validateEdit() throws ValidationException {
		
		listValidations = new ArrayList<DetailError>(); 
		
		if (laborType != null && laborType.getId() != null) {
			
			listValidations = HandlerValidationFormFields.getInstance().validateRequiredFields(laborType,
					listRequiredFields);

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			Boolean existName = null;
			try {
				existName = HandlerLookupEjb.getLaborTypeManager().existName(laborType);
			} catch (BasePersistenceException e) {
				logger.debug("Error trying exist name for labor type: " + laborType, e);
			}
			
			if (existName == null || existName) {
				DetailError de = new DetailError();
				de.setCustomCodeError("message.error.laborType.nameExists");
				de.setErrorType(EnumErrorType.CUSTOM);

				de.setIdFieldError(HandlerValidationFormFields.getIdField(laborType, ID_FIELD_NAME));
				listValidations.add(de);
			}
			
			if (taskTypeCategoryDualList == null || taskTypeCategoryDualList.getTarget() == null
					|| taskTypeCategoryDualList.getTarget().isEmpty()) {
				DetailError de = new DetailError();
				de.setCustomCodeError("message.error.laborType.categoriesRequired");
				de.setErrorType(EnumErrorType.CUSTOM);
				listValidations.add(de);
			}
		}

		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}

	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSave#save()
	 */
	@Override
	public ResultMessage save() throws BaseException {
		
		if(laborType.getId() == null && listValidations.isEmpty()){
			laborType.setProviders(providerDualList.getTarget());
			laborType.setTaskTypeCategories(taskTypeCategoryDualList.getTarget());
			laborType.setLaborTypeTaskTypeCategories(new ArrayList<LaborTypeTaskTypeCat>());
			
			LaborType newlaborType = getSynchronizer().create(laborType, EnumDataSync.SYNC_LABOR_TYPE);
			
			if(providerDualList.getTarget() != null){
				for(Provider p : providerDualList.getTarget()){
					LaborTypeProvider laborTypeProvider = new LaborTypeProvider();
					
					Provider newProvider = new Provider();
					newProvider.setId(p.getId());
					laborTypeProvider.setProvider(newProvider);
					laborTypeProvider.setLaborType(newlaborType);
					
					HandlerLookupEjb.getLaborTypeProviderManager().persist(laborTypeProvider);
				}
			}
			
			String name = laborType.getName();
			init();
			
			return new ResultMessage("message.info.laborType.successPersist", name);
		}
		
		return null;
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSave#validateSave()
	 */
	@Override
	public void validateSave() throws ValidationException {

		listValidations = new ArrayList<DetailError>();

		if (laborType != null && laborType.getId() == null) {
			listValidations.addAll(HandlerValidationFormFields.getInstance().validateRequiredFields(laborType,
					listRequiredFields));

			if (!listValidations.isEmpty()) {
				throw new ValidationException(listValidations);
			}

			Boolean existName = null;
			
			try {
				existName = HandlerLookupEjb.getLaborTypeManager().existName(laborType);
			} catch (BasePersistenceException e) {
				logger.error("Error validating action save", e);
				throw new ValidationException("Error validating action save");
			}

			if (existName == null || existName) {
				DetailError de = new DetailError();
				de.setCustomCodeError("message.error.laborType.nameExists");
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(laborType, ID_FIELD_NAME));
				listValidations.add(de);
			}
			
			if (taskTypeCategoryDualList == null || taskTypeCategoryDualList.getTarget() == null
					|| taskTypeCategoryDualList.getTarget().isEmpty()) {
				DetailError de = new DetailError();
				de.setCustomCodeError("message.error.laborType.categoriesRequired");
				de.setErrorType(EnumErrorType.CUSTOM);
				listValidations.add(de);
			}

		}

		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSave#preConfirmationSave()
	 */
	@Override
	public String preConfirmationSave() {

		StringBuilder messageConfirmation = new StringBuilder();

		if (laborType != null && laborType.getId() == null) {

			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_CREATE_LABOR_TYPE,
					laborType.getName());
			messageConfirmation.append("<p>");
			messageConfirmation.append(message);
			messageConfirmation.append("</p>");
		}

		return messageConfirmation.toString();

	}

	/*
	 * (non-Javadoc)
	 * @see co m.millicom.rm.web.common.BehaviorEdit#preConfirmationEdit()
	 */
	@Override
	public String preConfirmationEdit() {

		StringBuilder messageConfirmation = new StringBuilder();

		if (laborType != null && laborType.getId() != null) {

			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_EDIT_LABOR_TYPE, laborType.getName());
			messageConfirmation.append("<p>");
			messageConfirmation.append(message);
			messageConfirmation.append("</p>");
		}

		return messageConfirmation.toString();
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorDelete#preConfirmationDelete()
	 */
	@Override
	public String preConfirmationDelete() {

		StringBuilder messageConfirmation = new StringBuilder();

		List<LaborType> listSelectedTaskType = laborTypeList.getSelectedRows();

		if (listSelectedTaskType != null && !listSelectedTaskType.isEmpty()) {

			for (LaborType laborType : listSelectedTaskType) {

				String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_DELETE_LABOR_TYPE,
						laborType.getName());

				messageConfirmation.append("<p>");
				messageConfirmation.append(message);
				messageConfirmation.append("</p>");
			}
		}

		return messageConfirmation.toString();
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSync#sync()
	 */
	@Override
	public void synchronize() throws SynchronizationException {
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSync#getSynchronizer()
	 */
	@Override
	@SuppressWarnings("unchecked")
	public ISynchronizer<LaborType> getSynchronizer() {
		return (ISynchronizer<LaborType>) SynchronizerFactory.getInstance().getSynchronizer(EnumDataSync.SYNC_LABOR_TYPE);
	}

	public LaborTypeList getLaborTypeList() {
		return laborTypeList;
	}

	public void setLaborTypeList(LaborTypeList laborTypeList) {
		this.laborTypeList = laborTypeList;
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

	public LaborType getLaborType() {
		return laborType;
	}

	public void setLaborType(LaborType laborType) {
		this.laborType = laborType;
	}

	public DualListModel<Provider> getProviderDualList() {
		return providerDualList;
	}

	public void setProviderDualList(DualListModel<Provider> providerDualList) {
		this.providerDualList = providerDualList;
	}

	public DualListModel<TaskTypeCategory> getTaskTypeCategoryDualList() {
		return taskTypeCategoryDualList;
	}

	public void setTaskTypeCategoryDualList(DualListModel<TaskTypeCategory> taskTypeCategoryDualList) {
		this.taskTypeCategoryDualList = taskTypeCategoryDualList;
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	@Override
	public void cancel() throws BaseException {}

	@Override
	public String forwardCreate() throws BaseException {
		initLaborTypeObject();;
		laborType.setCode(HandlerLookupEjb.getLaborTypeManager().nextLaborTypeCode());
		return PAGE_LABOR_TYPE_FORM;
	}

	@Override
	public String forwardEdit() throws BaseException {
		laborType = laborTypeList.getSelectedRows().get(0);
		
		LaborType laborTypeClone = new LaborType();
		laborTypeClone.setId(this.laborType.getId());
		laborTypeClone.setCode(this.laborType.getCode());
		laborTypeClone.setDescription(this.laborType.getDescription());
		laborTypeClone.setHasErrors(this.laborType.getHasErrors());
		laborTypeClone.setIsLastTable(this.laborType.getIsLastTable());
		laborTypeClone.setName(this.laborType.getName());
		laborTypeClone.setPrice(this.laborType.getPrice());
		laborTypeClone.setProviders(this.laborType.getProviders());
		laborTypeClone.setRevision(this.laborType.getRevision());
		laborTypeClone.setRow(this.laborType.getRow());
		laborTypeClone.setSelected(this.laborType.getSelected());
		laborTypeClone.setStatus(this.laborType.getStatus());
		laborTypeClone.setTaskTypeCategories(this.laborType.getTaskTypeCategories());
		laborTypeClone.setVersion(this.laborType.getVersion());
		
		laborType = laborTypeClone;
		
		List<Provider> providers = HandlerLookupEjb.getProviderManager().getProvidersByLaborType(laborType);
		
		if(providers != null && !providers.isEmpty()){
			providerDualList.getSource().removeAll(providers);
			providerDualList.setTarget(providers);
		}
		
		List<TaskTypeCategory> categories = HandlerLookupEjb.getTaskTypeCategoryManager().getTaskTypeCategoriesByLaborType(laborType);
		
		if(categories != null && !categories.isEmpty()){
			taskTypeCategoryDualList.getSource().removeAll(categories);
			taskTypeCategoryDualList.setTarget(categories);
		}
		
		return PAGE_LABOR_TYPE_FORM;
	}

	@Override
	public String forwardBack() throws BaseException {
		initLaborTypeObject();
		laborTypeList.getSelectedRows().addAll(new ArrayList<LaborType>());
		return PAGE_ADMIN_LABOR_TYPE;
	}

}
