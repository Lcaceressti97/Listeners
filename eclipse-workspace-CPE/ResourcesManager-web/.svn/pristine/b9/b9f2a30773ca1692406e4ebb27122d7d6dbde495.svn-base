package com.millicom.rm.web.beans.business.manualDownload;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.component.UIComponent;
import javax.faces.event.AjaxBehaviorEvent;

import org.apache.commons.lang.math.NumberUtils;
import org.apache.commons.lang3.StringUtils;
import org.primefaces.context.RequestContext;

import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.enums.EnumErrorType;
import com.millicom.rm.api.enums.EnumMaterialType;
import com.millicom.rm.api.enums.EnumProviderType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.enums.EnumWorkOrderRegistrationType;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.UnexpectedException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.CollectionUtil;
import com.millicom.rm.api.util.EnumSystemParameterName;
import com.millicom.rm.api.util.RMUtil;
import com.millicom.rm.api.util.SPNames;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.api.validations.HandlerValidationFormFields;
import com.millicom.rm.entity.business.Engineer;
import com.millicom.rm.entity.business.Labor;
import com.millicom.rm.entity.business.LaborType;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.Task;
import com.millicom.rm.entity.business.TaskStatus;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.entity.business.TaskTypeCategory;
import com.millicom.rm.entity.business.WarehouseMaterial;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.entity.sync.ServiceParamSync;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.business.IManagerTaskRemote;
import com.millicom.rm.interfaces.manager.business.IManagerWarehouseMaterialRemote;
import com.millicom.rm.interfaces.manager.sync.IManagerServiceParamSyncRemote;
import com.millicom.rm.web.beans.handler.HandlerEntityValues;
import com.millicom.rm.web.common.ListDataModelFilterable;
import com.millicom.rm.web.util.FacesMessages;
import com.millicom.rm.web.util.FacesUtil;
import com.millicom.rm.web.util.SessionVariable;

/**
 * AdminManualDownloadController.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 05-oct-2016 22:57:57 2016
 */
@ManagedBean(name = "adminManualDownloadController")
@ViewScoped
public class AdminManualDownloadController implements Serializable {

	private static final String DATA_TABLE_ID = "formManualDownload:tableWarehouseMaterial";

	private static final String FINISHED_STATUS_TASK = "Finalizada";

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine a Constant of LABOR_SELECTED_KEY. */
	private final static String LABOR_SELECTED_KEY = "laborSelectedKey";

	/** Attribute that determine a Constant of MESSAGES_FORM_LABORS_ID. */
	private final static String MESSAGES_FORM_LABORS_ID = "formCreateEditLabor:message";
	
	/** Attribute that determine a Constant of ID_FIELD_OT. */
	private final static String ID_FIELD_OT = "formManualDownload:woCode";

	/** Attribute that determine provider. */
	private Provider provider;

	/** Attribute that determine username. */
	private String username;

	/** Attribute that determine warehouseMaterial. */
	private WarehouseMaterial warehouseMaterial;

	/** Attribute that determine warehouseMaterialList. */
	private ManualDownloadWarehouseMaterialList manualDownloadMaterialList;

	/** Attribute that determine warehouseMaterialList. */
	private List<WarehouseMaterial> warehouseMaterialList;

	/** Attribute that determine laborList. */
	private List<Labor> laborList;

	/** Attribute that determine laborsToCreate. */
	private List<Labor> laborsToCreate;

	/** Attribute that determine manualDownloadLaborList. */
	private ManualDownloadLaborList manualDownloadLaborList;

	/** Attribute that determine technicianList. */
	private List<Engineer> technicianList;

	/** Attribute that determine technicianSelected. */
	private Engineer technicianSelected;

	/** Attribute that determine task. */
	private Task task;

	/** Attribute that determine newWorkOrder. */
	private Boolean newWorkOrder;

	/** Attribute that determine taskTypeCategoryList. */
	private List<TaskTypeCategory> taskTypeCategoryList;

	/** Attribute that determine taskTypelList. */
	private List<TaskType> taskTypelList;

	/** Attribute that determine laborSelected. */
	private Labor laborSelected;

	/** Attribute that determine laborTypeList. */
	private List<LaborType> laborTypeList;

	/** Attribute that determine laborsToUpdate. */
	private List<Labor> laborsToUpdate;

	/** Attribute that determine isEditLabor. */
	private Boolean isEditLabor;

	/**
	 * The logger.
	 */
	private static final RMLogger LOGGER = RMLoggerFactory.getLogger(AdminManualDownloadController.class);
	
	/**
	 * The Constant REDIRECT_PAGE_ERROR.
	 */
	private static final String REDIRECT_PAGE_ERROR = "/pages/business/manualDownload/manualDownloadError.xhtml";

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	/**
	 * Inits the.
	 *
	 * @throws BaseException
	 *             the base exception
	 */
	@PostConstruct
	public void init() throws BaseException {
		User user = (User) FacesUtil.getSessionVariable(SessionVariable.USER_LOGGED);
		username = user.getUsername();
		provider = user.getProvider();
		
		if(provider == null || provider.getId() == null){
			FacesUtil.redirect(FacesUtil.getRequestContextPath()+REDIRECT_PAGE_ERROR);
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_MANUAL_DOWNLOAD_PROVIDER,
					FacesMessage.SEVERITY_ERROR, username);
			
			return;
		}

		HandlerEntityValues handlerEntityValues = (HandlerEntityValues) FacesUtil.getBean(HandlerEntityValues.class, "handlerEntityValues");
		technicianList = new ArrayList<Engineer>();

		technicianList = (List<Engineer>) handlerEntityValues.getEngineerByProvider(provider);
		
		technicianSelected = null;
		warehouseMaterial = new WarehouseMaterial();
		task = new Task();
		newWorkOrder = Boolean.FALSE;
		// Technician material list
		warehouseMaterialList = new ArrayList<WarehouseMaterial>();
		manualDownloadMaterialList = new ManualDownloadWarehouseMaterialList(warehouseMaterialList);
		// Labors
		laborList = new ArrayList<Labor>();
		manualDownloadLaborList = new ManualDownloadLaborList(laborList);
		taskTypeCategoryList = new ArrayList<TaskTypeCategory>();
		taskTypeCategoryList = HandlerLookupEjb.getTaskTypeCategoryManager().getOrderedActiveCompleteList("name");
		taskTypelList = new ArrayList<TaskType>();
		// Labor instance
		laborSelected = new Labor();
		laborTypeList = new ArrayList<LaborType>();
		// Labors to create list
		laborsToCreate = new ArrayList<Labor>();
		// Labors to update
		laborsToUpdate = new ArrayList<Labor>();

	}

	/**
	 * On techncian change.
	 */
	public void onTechncianChange() {
		warehouseMaterial = new WarehouseMaterial();
		if (technicianSelected != null) {
			// Charge technician labors
			warehouseMaterial.setTechnicianOwner(technicianSelected);
			warehouseMaterialList = getWareHouseMaterialBean().searchTechnicianWarehouseMaterials(
					warehouseMaterial);
			manualDownloadMaterialList = new ManualDownloadWarehouseMaterialList(warehouseMaterialList);
		} else {
			warehouseMaterialList = new ArrayList<WarehouseMaterial>();
			manualDownloadMaterialList = new ManualDownloadWarehouseMaterialList(warehouseMaterialList);
		}
		// Clean labors
		laborList = new ArrayList<Labor>();
		task = new Task();
		newWorkOrder = Boolean.FALSE;
		manualDownloadLaborList = new ManualDownloadLaborList(laborList);
	}

	/**
	 * Search work order.
	 * @throws ValidationException 
	 */
	@SuppressWarnings({ "unchecked", "incomplete-switch" })
	public void searchWorkOrder() throws ValidationException {
		HandlerEntityValues handlerEntityValues = (HandlerEntityValues) FacesUtil.getBean(
				HandlerEntityValues.class, "handlerEntityValues");
		List<Provider> userProviderList = new ArrayList<Provider>();
		EnumProviderType providerType = (EnumProviderType) FacesUtil.getSessionVariable(SessionVariable.USER_PROVIDER_TYPE);
		Provider userProvider = ((User) FacesUtil.getSessionVariable(SessionVariable.USER_LOGGED)).getProvider();
		
		// Load providers for supervisor in case
		switch(providerType){
			case SUPERVISOR_GLOBAL:
			case SUPERVISOR:
				CollectionUtil.addAllIfNotNull(
						userProviderList,
						(List<Provider>) FacesUtil.getSessionVariable(SessionVariable.USER_PROVIDERS)
				);
			case PROVIDER:
				userProviderList.add(userProvider);
				break;
		}
		
		Task tmp = new Task();
		tmp = getTaskBean().getTaskByCallId(task.getCallId());
		laborList = new ArrayList<Labor>();
		laborsToCreate = new ArrayList<Labor>();
		
		if (tmp.getId() != null) {
			boolean exist = false;
			newWorkOrder = Boolean.FALSE;
			
			Long lastAssignmentEngineerId = tmp.getLastAssignmentEngineerId() 
					!= null ? tmp.getLastAssignmentEngineerId() : NumberUtils.LONG_MINUS_ONE;
			
			for(Engineer e : handlerEntityValues.getEngineer(userProviderList)) {
				if(e.getId().equals(lastAssignmentEngineerId)){					
					exist = true;				
				}
			}
			
			if(!exist){
				DetailError de = new DetailError();
				de.setCustomCodeError("message.error.manualDownload.taskExists");
				de.setErrorType(EnumErrorType.CUSTOM);
				de.setIdFieldError(HandlerValidationFormFields.getIdField(task, ID_FIELD_OT));
				
				FacesMessages.printMessageBundle(
						ID_FIELD_OT,
						KeyMessages.ERROR_MANUAL_DOWNLOAD_OT,
						FacesMessage.SEVERITY_ERROR
				);
			} else {
				task = tmp;
				task.setResgitrationType(EnumWorkOrderRegistrationType.CLICK);
				// Charge work ordes labors
				laborList = HandlerLookupEjb.getLaborManager().searchWorkOrderLabors(task);
				onCategoryChange();
			}
		} else {
			newWorkOrder = Boolean.TRUE;
			onNewOrderSelected(null);
			task.setResgitrationType(EnumWorkOrderRegistrationType.AR);
		}
		
		manualDownloadLaborList = new ManualDownloadLaborList(laborList);
	}

	/**
	 * Validate task and technician.
	 *
	 * @return the boolean
	 */
	public Boolean validateTaskAndTechnician() {

		// Validate task
		Boolean isValid = Boolean.TRUE;

		if (!newWorkOrder) {
			isValid = task.getId() != null;
		}
		isValid = (isValid == Boolean.TRUE) ? (task.getCallId() != null) : Boolean.FALSE;
		isValid = (isValid == Boolean.TRUE) ? (task.getTaskType() != null) : Boolean.FALSE;
		isValid = (isValid == Boolean.TRUE) ? (task.getDuration() != null) : Boolean.FALSE;
		isValid = (isValid == Boolean.TRUE) ? (task.getMcCustomerCode() != null) : Boolean.FALSE;
		isValid = (isValid == Boolean.TRUE) ? (task.getOpenDate() != null) : Boolean.FALSE;
		isValid = (isValid == Boolean.TRUE) ? (task.getTaskTypeCategory() != null) : Boolean.FALSE;

		// Validate technician
		isValid = (isValid == Boolean.TRUE) ? (technicianSelected != null) : Boolean.FALSE;
		

		if (!isValid) {
			FacesMessages.printMessageBundle(null,
					"message.error.manualDownload.taskAndTechnicianRequired",
					FacesMessage.SEVERITY_ERROR);
		} else if (newWorkOrder) {

			if (!RMUtil.getInstance().isValidAlphanumeric(task.getCallId())) {
				isValid = Boolean.FALSE;
				FacesMessages.printMessageBundle(null,
						"message.error.manualDownload.callIdMustBeAlphanumeric",
						FacesMessage.SEVERITY_ERROR);
			} else {

				Task tmp = new Task();
				tmp = getTaskBean().getTaskByCallId(task.getCallId());

				if (tmp.getId() != null) {
					isValid = Boolean.FALSE;
					FacesMessages.printMessageBundle(null,
							"message.error.manualDownload.existingCallId",
							FacesMessage.SEVERITY_ERROR);

				}
			}
		}
		
		return isValid;
	}

	/**
	 * On category change.
	 */
	public void onCategoryChange() {
		taskTypelList = new ArrayList<TaskType>();
		try {
			if (task.getTaskTypeCategory() != null) {
				taskTypelList = HandlerLookupEjb.getTaskTypeManager().getTaskTypeByCategory(
						task.getTaskTypeCategory());
			}
		} catch (BasePersistenceException e) {
			LOGGER.error("Error getting the TaskType by category", e);
		} catch (Exception e) {
			LOGGER.error("Error getting the TaskType by category", e);
		}
	}

	/**
	 * On new order selected.
	 *
	 * @param event
	 *            the event
	 */
	public void onNewOrderSelected(AjaxBehaviorEvent event) {
		task = new Task();
		laborList = new ArrayList<Labor>();
		manualDownloadLaborList = new ManualDownloadLaborList(laborList);
	}


	/**
	 * On labor selected.
	 *
	 * @param event
	 *            the event
	 */
	public void onLaborSelected(AjaxBehaviorEvent event) {

		// Getting the selected labor
		UIComponent component = event.getComponent();
		Labor labor = (Labor) component.getAttributes().get(LABOR_SELECTED_KEY);
		if (labor != null && labor.getId() != null) {
			// Add or remove a selected labor
			if (labor.getSelected()) {
				if (labor.getIsNew() == null || !labor.getIsNew()) {
					laborsToUpdate.add(labor);
				}
			} else {
				if (laborsToUpdate.contains(labor)) {
					laborsToUpdate.remove(labor);
				}
			}
		}
	}

	/**
	 * Inits the add labor.
	 */
	public void initAddLabor() {
		isEditLabor = Boolean.FALSE;
		laborSelected = new Labor();
		laborTypeList = new ArrayList<LaborType>();
		if (validateTaskAndTechnician()) {
			laborTypeList = HandlerLookupEjb.getLaborManager().searchLaborTypeByTaskTypeCategory(task);
			RequestContext requestContext = RequestContext.getCurrentInstance();
			requestContext.execute("PF('createEditLabor').show()");
		}
	}

	/**
	 * Adds the labor.
	 */
	public void addLabor() {
		// Validate required fields
		if (laborSelected.getLaborType() != null && laborSelected.getQuantity() != null) {
			Labor labor = new Labor();
			labor.setId(Calendar.getInstance().getTimeInMillis());
			labor.setCreationDate(new Date());
			labor.setEngineer(technicianSelected);
			labor.setLaborType(laborSelected.getLaborType());
			labor.setProvider(technicianSelected.getProvider());
			labor.setQuantity(laborSelected.getQuantity());
			labor.setTask(task);
			labor.setStatus(EnumStatus.ACTIVE);
			labor.setWoNumber(task.getCallId());
			labor.setIsNew(Boolean.TRUE);
			laborsToCreate.add(labor);
			laborList.add(labor);
			manualDownloadLaborList = new ManualDownloadLaborList(laborList);
			laborSelected = new Labor();
			RequestContext requestContext = RequestContext.getCurrentInstance();
			requestContext.execute("PF('createEditLabor').hide()");
		} else {
			FacesMessages.printMessageBundle(MESSAGES_FORM_LABORS_ID,
					"message.error.manualDownload.createEditLabor", FacesMessage.SEVERITY_ERROR);
		}
	}

	/**
	 * Inits the edit labor.
	 */
	public void initEditLabor() {
		laborTypeList = new ArrayList<LaborType>();
		isEditLabor = Boolean.TRUE;
		if (validateTaskAndTechnician()) {
			laborTypeList = HandlerLookupEjb.getLaborManager().searchLaborTypeByTaskTypeCategory(task);
			RequestContext requestContext = RequestContext.getCurrentInstance();
			requestContext.execute("PF('createEditLabor').show()");
		}
	}

	/**
	 * Edits the labor.
	 */
	public void editLabor() {

		if (laborSelected.getLaborType() != null && laborSelected.getQuantity() != null) {
			laborSelected = new Labor();
			RequestContext requestContext = RequestContext.getCurrentInstance();
			requestContext.execute("PF('createEditLabor').hide()");
		} else {
			FacesMessages.printMessageBundle(MESSAGES_FORM_LABORS_ID,
					"message.error.manualDownload.createEditLabor", FacesMessage.SEVERITY_ERROR);
		}
	}

	/**
	 * Inits the delete labor.
	 */
	public void initDeleteLabor() {

		RequestContext requestContext = RequestContext.getCurrentInstance();
		requestContext.execute("PF('modalConfirm').show()");
	}

	/**
	 * Delete labor.
	 */
	public void deleteLabor() {
		if (laborsToCreate.contains(laborSelected)) {
			laborsToCreate.remove(laborSelected);
		}
		laborList.remove(laborSelected);
		manualDownloadLaborList = new ManualDownloadLaborList(laborList);

		RequestContext requestContext = RequestContext.getCurrentInstance();
		requestContext.execute("PF('modalConfirm').hide()");
	}

	/**
	 * Consume.
	 */
	public void consume() {

		// Validate materials and labors to consume
		List<WarehouseMaterial> warehouseMaterialListToUpdate = manualDownloadMaterialList.getListSelected();
		
		
		Boolean validConsume = validateConsume(warehouseMaterialListToUpdate, laborsToCreate, laborsToUpdate);
		if (validConsume) {

			// If is new task
			if (task.getId() == null) {
				try {
					// Get finished task status
					TaskStatus taskStatus = HandlerLookupEjb.getTaskStatusManager().getTaskStatusByName(
							FINISHED_STATUS_TASK);
					task.setTaskStatus(taskStatus);
				} catch (BasePersistenceException e) {
					LOGGER.error("Error getting taskStatus by name : finalizada " + e.getMessage(), e);
				}
			}

			try {

				// Consume
				getWareHouseMaterialBean().consume(warehouseMaterialListToUpdate, laborsToCreate,
						laborsToUpdate, task, username, buildParameters(warehouseMaterialListToUpdate));

				// Reload view
				postConsume();

				// Success message
				FacesMessages.printMessageBundle(null, "message.success.manualDownload",
						FacesMessage.SEVERITY_INFO);

			} catch (UnexpectedException e) {
				// Error message
				LOGGER.error("Error consuming matirials and labors " + e.getMessage(), e);
				FacesMessages.printMessageBundle(null, "message.error.manualDownload",
						FacesMessage.SEVERITY_ERROR);
			} catch (BaseException e) {
				// Error message
				LOGGER.error("Error consuming matirials and labors " + e.getMessage(), e);
				FacesMessages.printMessageBundle(null, "message.error.manualDownload",
						FacesMessage.SEVERITY_ERROR);
			}

		}
		
		ListDataModelFilterable.clearAllFiltersAndUpdateTable(DATA_TABLE_ID);

	}

	/**
	 * Post consume.
	 */
	private void postConsume() {
		laborsToUpdate = new ArrayList<Labor>();
		laborsToCreate = new ArrayList<Labor>();
		laborList = new ArrayList<Labor>();
		laborSelected = new Labor();
		
		if(newWorkOrder){
			task = getTaskBean().getTaskByCallId(task.getCallId());
		}
		laborList = HandlerLookupEjb.getLaborManager().searchWorkOrderLabors(task);
		manualDownloadLaborList = new ManualDownloadLaborList(laborList);
		warehouseMaterial.setTechnicianOwner(technicianSelected);
		warehouseMaterialList = getWareHouseMaterialBean().searchTechnicianWarehouseMaterials(
				warehouseMaterial);
		manualDownloadMaterialList = new ManualDownloadWarehouseMaterialList(warehouseMaterialList);
		newWorkOrder = Boolean.FALSE;
		
	}

	/**
	 * Build cosnume and synchronization parameters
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
			listServiceParamSync = getServiceParamSyncBean().getListServiceParamsSync(
					EnumDataSync.SYNC_SHIPPING_TECHNICIAN.getId());
			if (listServiceParamSync != null) {
				for (ServiceParamSync paramSync : listServiceParamSync) {
					parameters.put(paramSync.getName(), paramSync.getValue());
				}
			} else {
				throw new BaseException("ShippingTechnician service parameters not found");
			}
			
			parameters.put(SPNames.PARAM_COUNTRY_NAME,  HandlerLookupEjb.getSystemParameterManager().getSystemParameterStringValue(EnumSystemParameterName.COUNTRY_NAME, 
					StringUtils.EMPTY));
			
			// Technician selected
			parameters.put(SPNames.MANUAL_DOWNLOAD_TECHNICIAN, technicianSelected);

		} catch (BasePersistenceException e) {
			LOGGER.error("Error al getting shipping to techncian service parameters " + e.getMessage(), e);
			throw e;
		}
		return parameters;
	}

	/**
	 * Validate consume.
	 *
	 * @param materialsUpdateList
	 *            the materials update list
	 * @param laborsCreateList
	 *            the labors create list
	 * @param laborsUpdateList
	 *            the labors update list
	 * @return the boolean
	 */
	public Boolean validateConsume(List<WarehouseMaterial> materialsUpdateList, List<Labor> laborsCreateList,
			List<Labor> laborsUpdateList) {
		
		Boolean valid = Boolean.TRUE;
		
		// Validate tas and technician
		valid = validateTaskAndTechnician();
		
		if (valid) {

			// Validate material and labor quantities
			if (!materialsUpdateList.isEmpty() || !laborsCreateList.isEmpty() || !laborsUpdateList.isEmpty()) {
				
				return validateQuantities(materialsUpdateList, laborsCreateList, laborsUpdateList);
				
			} else {
				valid = Boolean.FALSE;
				// Warning message
				LOGGER.warn("Materials or labors no selected to consume ");

				FacesMessages.printMessageBundle(null, "message.war.manualDownload.noQuantities",
						FacesMessage.SEVERITY_WARN);
			}
		}
		return valid;
	}

	/**
	 * Validate quantities.
	 *
	 * @param materialsUpdateList
	 *            the materials update list
	 * @param laborsCreateList
	 *            the labors create list
	 * @param laborsUpdateList
	 *            the labors update list
	 * @return the boolean
	 */
	private Boolean validateQuantities(List<WarehouseMaterial> materialsUpdateList,
			List<Labor> laborsCreateList, List<Labor> laborsUpdateList) {
		Boolean valid = Boolean.TRUE;

		Integer totalErrors = NumberUtils.INTEGER_ZERO;
		
		// Materials quantities validation
		for (WarehouseMaterial warehouseMaterial : materialsUpdateList) {
			if (!validateQuantitie(warehouseMaterial, null)) {
				totalErrors++;
				valid = Boolean.FALSE;
			}
		}
		
		if(!valid){
			FacesMessages.printMessageBundle(null, "message.error.quantity.material.consume",
					FacesMessage.SEVERITY_ERROR, totalErrors);
			
			manualDownloadMaterialList.refreshIvalidData();
			ListDataModelFilterable.clearAllFiltersAndUpdateTable(DATA_TABLE_ID);
			
			return valid;
		}
		

		List<Labor> labors = new ArrayList<Labor>();
		labors.addAll(laborsUpdateList);
		labors.addAll(laborsCreateList);
		
		if (!labors.isEmpty()) {
			// Labor quantities validation
			Integer validLabors = NumberUtils.INTEGER_ZERO;

			for (Labor labor : labors) {

				if (!validateQuantitie(null, labor)) {
					valid = Boolean.FALSE;
					break;
				} else {
					if (labor.getSelected()) {
						validLabors++;
					}
				}
			}

			// Evaluate if new labors to consume were selected
			if (validLabors.compareTo(NumberUtils.INTEGER_ZERO) == 0 
					&& materialsUpdateList.isEmpty() ) {
				valid = Boolean.FALSE;
				
				FacesMessages.printMessageBundle(null, "message.war.manualDownload.noQuantities",
						FacesMessage.SEVERITY_WARN);
				
				manualDownloadMaterialList.refreshIvalidData();
				ListDataModelFilterable.clearAllFiltersAndUpdateTable(DATA_TABLE_ID);
			}
		}
		return valid;
	}

	/**
	 * Validate quantitie.
	 *
	 * @param warehouseMaterial
	 *            the warehouse material
	 * @param labor
	 *            the labor
	 * @return the boolean
	 */
	private Boolean validateQuantitie(WarehouseMaterial warehouseMaterial, Labor labor) {
		Boolean valid = Boolean.TRUE;

		// Material validations
		if (warehouseMaterial != null) {
			
			//Los seriales por defecto tienen el valor 1
			if(EnumMaterialType.SERIAL.equals(warehouseMaterial.getType())){
				warehouseMaterial.setQuantity(NumberUtils.LONG_ONE);
			}else if (warehouseMaterial.getQuantity() == null) {
				//Si está seleccionado y es no serial y no tiene valor, es un error
			    valid = Boolean.FALSE;
				warehouseMaterial.setInvalidAvalaible(Boolean.TRUE);
				
			} else if (warehouseMaterial.getQuantity().compareTo(NumberUtils.LONG_ONE) < 0 
					|| warehouseMaterial.getQuantity().compareTo(warehouseMaterial.getAvailable()) > 0) {
				//Si tiene una cantidad menor a uno y mayor a la cantidad
				valid = Boolean.FALSE;
				warehouseMaterial.setInvalidAvalaible(Boolean.TRUE);
			} else {
				//Si está seleccionado y tiene una cantidad valida
				warehouseMaterial.setInvalidAvalaible(null);
			}
		}

		// Labor validations
		if (labor != null) {
			if (labor.getQuantity() == null) {
				FacesMessages.printMessageBundle(null, "message.error.manualDownload.labor.min.quantity",
						FacesMessage.SEVERITY_ERROR, labor.getLaborType().getCode(), labor.getQuantity());
				valid = Boolean.FALSE;
			}

			else if (labor.getQuantity().compareTo(NumberUtils.LONG_ONE) < 0) {
				FacesMessages.printMessageBundle(null, "message.error.manualDownload.labor.min.quantity",
						FacesMessage.SEVERITY_ERROR, labor.getLaborType().getCode(), labor.getQuantity());
				valid = Boolean.FALSE;

			}
		}

		return valid;
	}

	/**
	 * Gets the task bean.
	 *
	 * @return the task bean
	 */
	private IManagerTaskRemote getTaskBean() {
		return HandlerLookupEjb.getTaskManager();
	}

	/**
	 * Gets the ware house material bean.
	 *
	 * @return the ware house material bean
	 */
	private IManagerWarehouseMaterialRemote getWareHouseMaterialBean() {
		return (IManagerWarehouseMaterialRemote) HandlerLookupEjb.getManagerInstance(
				"managerWarehouseMaterialBean", IManagerWarehouseMaterialRemote.class);
	}

	/**
	 * Gets the service param sync bean.
	 *
	 * @return the service param sync bean
	 */
	private IManagerServiceParamSyncRemote getServiceParamSyncBean() {
		return (IManagerServiceParamSyncRemote) HandlerLookupEjb.getManagerInstance(
				"managerServiceParamSyncBean", IManagerServiceParamSyncRemote.class);
	}

	/**
	 * Cancel.
	 *
	 * @throws BaseException
	 *             the base exception
	 */
	public void cancel() throws BaseException {
		init();
	}

	/**
	 * Cancel modal.
	 *
	 * @throws BaseException
	 *             the base exception
	 */
	public void cancelModal() throws BaseException {
		laborSelected = new Labor();
	}

	/**
	 * Clear.
	 *
	 * @throws BaseException
	 *             the base exception
	 */
	public void clear() throws BaseException {
		init();
	}

	/**
	 * Gets the provider.
	 *
	 * @return the provider
	 */
	public Provider getProvider() {
		return provider;
	}

	/**
	 * Sets the provider.
	 *
	 * @param provider
	 *            the new provider
	 */
	public void setProvider(Provider provider) {
		this.provider = provider;
	}

	/**
	 * Gets the technician list.
	 *
	 * @return the technician list
	 */
	public List<Engineer> getTechnicianList() {
		return technicianList;
	}

	/**
	 * Sets the technician list.
	 *
	 * @param technicianList
	 *            the new technician list
	 */
	public void setTechnicianList(List<Engineer> technicianList) {
		this.technicianList = technicianList;
	}

	/**
	 * Gets the technician selected.
	 *
	 * @return the technician selected
	 */
	public Engineer getTechnicianSelected() {
		return technicianSelected;
	}

	/**
	 * Sets the technician selected.
	 *
	 * @param technicianSelected
	 *            the new technician selected
	 */
	public void setTechnicianSelected(Engineer technicianSelected) {
		this.technicianSelected = technicianSelected;
	}

	/**
	 * Gets the manual download material list.
	 *
	 * @return the manual download material list
	 */
	public ManualDownloadWarehouseMaterialList getManualDownloadMaterialList() {
		return manualDownloadMaterialList;
	}

	/**
	 * Sets the manual download material list.
	 *
	 * @param manualDownloadMaterialList
	 *            the new manual download material list
	 */
	public void setManualDownloadMaterialList(ManualDownloadWarehouseMaterialList manualDownloadMaterialList) {
		this.manualDownloadMaterialList = manualDownloadMaterialList;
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
	 * Gets the new work order.
	 *
	 * @return the new work order
	 */
	public Boolean getNewWorkOrder() {
		return newWorkOrder;
	}

	/**
	 * Sets the new work order.
	 *
	 * @param newWorkOrder
	 *            the new new work order
	 */
	public void setNewWorkOrder(Boolean newWorkOrder) {
		this.newWorkOrder = newWorkOrder;
	}

	/**
	 * Gets the task type category list.
	 *
	 * @return the task type category list
	 */
	public List<TaskTypeCategory> getTaskTypeCategoryList() {
		return taskTypeCategoryList;
	}

	/**
	 * Sets the task type category list.
	 *
	 * @param taskTypeCategoryList
	 *            the new task type category list
	 */
	public void setTaskTypeCategoryList(List<TaskTypeCategory> taskTypeCategoryList) {
		this.taskTypeCategoryList = taskTypeCategoryList;
	}

	/**
	 * Gets the task typel list.
	 *
	 * @return the task typel list
	 */
	public List<TaskType> getTaskTypelList() {
		return taskTypelList;
	}

	/**
	 * Sets the task typel list.
	 *
	 * @param taskTypelList
	 *            the new task typel list
	 */
	public void setTaskTypelList(List<TaskType> taskTypelList) {
		this.taskTypelList = taskTypelList;
	}

	/**
	 * Gets the manual download labor list.
	 *
	 * @return the manual download labor list
	 */
	public ManualDownloadLaborList getManualDownloadLaborList() {
		return manualDownloadLaborList;
	}

	/**
	 * Sets the manual download labor list.
	 *
	 * @param manualDownloadLaborList
	 *            the new manual download labor list
	 */
	public void setManualDownloadLaborList(ManualDownloadLaborList manualDownloadLaborList) {
		this.manualDownloadLaborList = manualDownloadLaborList;
	}

	/**
	 * Gets the labor selected.
	 *
	 * @return the labor selected
	 */
	public Labor getLaborSelected() {
		return laborSelected;
	}

	/**
	 * Sets the labor selected.
	 *
	 * @param laborSelected
	 *            the new labor selected
	 */
	public void setLaborSelected(Labor laborSelected) {
		this.laborSelected = laborSelected;
	}

	/**
	 * Gets the labor type list.
	 *
	 * @return the labor type list
	 */
	public List<LaborType> getLaborTypeList() {
		return laborTypeList;
	}

	/**
	 * Sets the labor type list.
	 *
	 * @param laborTypeList
	 *            the new labor type list
	 */
	public void setLaborTypeList(List<LaborType> laborTypeList) {
		this.laborTypeList = laborTypeList;
	}

	/**
	 * Gets the checks if is edit labor.
	 *
	 * @return the checks if is edit labor
	 */
	public Boolean getIsEditLabor() {
		return isEditLabor;
	}

	/**
	 * Sets the checks if is edit labor.
	 *
	 * @param isEditLabor
	 *            the new checks if is edit labor
	 */
	public void setIsEditLabor(Boolean isEditLabor) {
		this.isEditLabor = isEditLabor;
	}
}
