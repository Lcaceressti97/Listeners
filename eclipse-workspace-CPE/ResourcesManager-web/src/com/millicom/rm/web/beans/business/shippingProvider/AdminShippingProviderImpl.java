/*
 * Classname: AdminShippingProviderImpl
 * @version 3.4.1 1/11/2016
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.business.shippingProvider;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.faces.application.FacesMessage;
import javax.faces.event.ComponentSystemEvent;

import org.apache.commons.lang.BooleanUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.builder.ReflectionToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;
import org.apache.commons.lang.math.NumberUtils;
import org.primefaces.context.RequestContext;
import org.primefaces.event.CloseEvent;

import com.millicom.rm.api.enums.EnumErrorType;
import com.millicom.rm.api.enums.EnumFileConfiguration;
import com.millicom.rm.api.enums.EnumMaterialOwner;
import com.millicom.rm.api.enums.EnumMaterialStatus;
import com.millicom.rm.api.enums.EnumMaterialType;
import com.millicom.rm.api.enums.EnumMeasure;
import com.millicom.rm.api.enums.EnumProviderType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.enums.MaterialTypeCategory;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.logger.RMTimeLogger;
import com.millicom.rm.api.logger.TimerLogLatch;
import com.millicom.rm.api.util.Constants;
import com.millicom.rm.api.util.RMUtil;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.api.validations.HandlerValidationFormFields;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.api.web.DataSortField;
import com.millicom.rm.entity.business.Material;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.ShippingContractWarehouseMaterial;
import com.millicom.rm.entity.business.ShippingProvider;
import com.millicom.rm.entity.business.WarehouseMaterial;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.files.MappedFileClassBase;
import com.millicom.rm.files.mappedclass.WarehouseMaterialMappedClass;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.business.IManagerShippingProviderRemote;
import com.millicom.rm.web.beans.business.shippingContractor.ShippingProviderFilterableList;
import com.millicom.rm.web.common.BehaviorClear;
import com.millicom.rm.web.common.BehaviorDelete;
import com.millicom.rm.web.common.BehaviorEdit;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorImport;
import com.millicom.rm.web.common.BehaviorSave;
import com.millicom.rm.web.common.ListDataModelFilterable;
import com.millicom.rm.web.mail.EmailSender;
import com.millicom.rm.web.util.FacesMessages;
import com.millicom.rm.web.util.FacesUtil;
import com.millicom.rm.web.util.SessionVariable;


/**
 * The Class AdminShippingProviderImpl.
 */
public class AdminShippingProviderImpl implements BehaviorGlobal,
		BehaviorClear, BehaviorDelete, BehaviorSave, BehaviorEdit,
		BehaviorImport, Serializable {
	
	/**
	 * The Constant MESSAGE_INFO_ROW_SUCCESS_DELETE.
	 */
	private static final String MESSAGE_INFO_ROW_SUCCESS_DELETE = "message.info.row.successDelete";

	/**
	 * The Constant MESSAGE_INFO_CONFIRMATION_MATERIAL.
	 */
	private static final String MESSAGE_INFO_CONFIRMATION_MATERIAL = "message.info.confirmation.material";

	/**
	 * The Constant MESSAGE_ERROR_SEND_SHIPPING_PROVIDER_NEW_WAREHOUSE_MATERIAL.
	 */
	private static final String MESSAGE_ERROR_SEND_SHIPPING_PROVIDER_NEW_WAREHOUSE_MATERIAL = "message.error.send_shipping_provider.new_warehouse_material";

	/**
	 * The Constant MESSAGE_INFO_SEND_SHIPPING_PROVIDER_ALL_WAREHOUSE_MATERIAL.
	 */
	private static final String MESSAGE_INFO_SEND_SHIPPING_PROVIDER_ALL_WAREHOUSE_MATERIAL = "message.info.send_shipping_provider.all_warehouse_material";

	/**
	 * The Constant WAREHOUSEMATERIAL_ERROR_FILE_NAME.
	 */
	private static final String WAREHOUSEMATERIAL_ERROR_FILE_NAME = "warehousematerial.error.file_name";

	/**
	 * The Constant MESSAGE_ERROR_IMPORT_TEXT_EMAIL.
	 */
	private static final String MESSAGE_ERROR_IMPORT_TEXT_EMAIL = "message.error.import.text.email";

	/**
	 * The Constant MESSAGE_ERROR_IMPORT_SUBJECT_EMAIL.
	 */
	private static final String MESSAGE_ERROR_IMPORT_SUBJECT_EMAIL = "message.error.import.subject.email";

	/**
	 * The Constant MESSAGE_ERROR_MATERIAL_NO_EQUAL_CODE.
	 */
	private static final String MESSAGE_ERROR_MATERIAL_NO_EQUAL_CODE = "message.error.material.no_equal_code";

	/**
	 * The Constant MESSAGE_ERROR_MATERIAL_NO_EQUAL_TYPE.
	 */
	private static final String MESSAGE_ERROR_MATERIAL_NO_EQUAL_TYPE = "message.error.material.no_equal_type";

	/**
	 * The Constant MESSAGE_ERROR_MATERIAL_NO_EQUAL_MEASURE.
	 */
	private static final String MESSAGE_ERROR_MATERIAL_NO_EQUAL_MEASURE = "message.error.material.no_equal_measure";

	/**
	 * The Constant MESSAGE_ERROR_MATERIAL_NO_EQUAL_CATEGORY.
	 */
	private static final String MESSAGE_ERROR_MATERIAL_NO_EQUAL_CATEGORY = "message.error.material.no_equal_category";

	/**
	 * The Constant MESSAGE_ERROR_MATERIAL_NO_EQUAL_DESCRIPTION.
	 */
	private static final String MESSAGE_ERROR_MATERIAL_NO_EQUAL_DESCRIPTION = "message.error.material.no_equal_description";

	/**
	 * The Constant MESSAGE_ERROR_MATERIAL_NO_EQUAL_NAME.
	 */
	private static final String MESSAGE_ERROR_MATERIAL_NO_EQUAL_NAME = "message.error.material.no_equal_name";

	/**
	 * The Constant MANAGER_SHIPPING_PROVIDER_BEAN.
	 */
	private static final String MANAGER_SHIPPING_PROVIDER_BEAN = "managerShippingProviderBean";

	/**
	 * The Constant FORM_ADMIN_MATERIAL.
	 */
	private static final String FORM_ADMIN_MATERIAL = ":formAdminMaterial";

	/**
	 * The Constant DIALOG_COMMENT.
	 */
	private static final String DIALOG_COMMENT = ":dialogComment";

	/**
	 * The Constant MESSAGE_ERROR_COMMON_VALUE_REQUIRED.
	 */
	private static final String MESSAGE_ERROR_COMMON_VALUE_REQUIRED = "message.error.common.valueRequired";

	/**
	 * The Constant MESSAGE_ERROR_MATERIAL_TABLE_NO_EQUAL.
	 */
	private static final String MESSAGE_ERROR_MATERIAL_TABLE_NO_EQUAL = "message.error.material.table.no_equal";

	/**
	 * The Constant MESSAGE_ERROR_QUANTITY_MATERIAL_SEND.
	 */
	private static final String MESSAGE_ERROR_QUANTITY_MATERIAL_SEND = "message.error.quantity.material.send";

	/**
	 * The Constant MESSAGE_ERROR_MANDATORY_PROVIDER.
	 */
	private static final String MESSAGE_ERROR_MANDATORY_PROVIDER = "message.error.mandatory.provider";

	/**
	 * The Constant MESSAGE_EMAIL_TEXT_SEND.
	 */
	private static final String MESSAGE_EMAIL_TEXT_SEND = "message.email.text.send";

	/**
	 * The Constant MESSAGE_EMAIL_SUBJECT_SEND.
	 */
	private static final String MESSAGE_EMAIL_SUBJECT_SEND = "message.email.subject.send";

	/**
	 * The Constant DATE_FORMAT.
	 */
	private static final String DATE_FORMAT = "dd/MM/yyyy";

	/**
	 * The Constant MESSAGE_SUCCESS_SHIPPING.
	 */
	private static final String MESSAGE_SUCCESS_SHIPPING = "message.success.shipping";

	/**
	 * The Constant MESSAGE_ERROR_SHIPPING.
	 */
	private static final String MESSAGE_ERROR_SHIPPING = "message.error.shipping";

	/**
	 * The Constant START_LOG_IMPORT_FILE_LOG.
	 */
	private static final String START_LOG_IMPORT_FILE_LOG = "import file materials";

	/**
	 * The Constant START_LOG_VALIDATE_IMPORT_LOG.
	 */
	private static final String START_LOG_VALIDATE_IMPORT_LOG = "validate import materials";
	
	/**
	 * The Constant START_LOG_VALIDATE_IMPORT_LOG.
	 */
	private static final String START_LOG_VALIDATE_SAVE_LOG = "save import materials";

	/**
	 * The Constant START_LOG_SHIPPING_LOG.
	 */
	private static final String START_LOG_SHIPPING_LOG = "send shipping to contractor";

	/**
	 * The Constant DATA_TABLE_LOADED_ID.
	 */
	private static final String DATA_TABLE_LOADED_ID = "formAdminMaterial:tableUpdateOMSatatus";

	/**
	 * The Constant FORM_ID.
	 */
	private static final String FORM_ID = "formAdminMaterial";

	/**
	 * The Constant CLOSE_DIALOG.
	 */
	private static final String CLOSE_DIALOG = "PF('dialogShippingComment').hide()";

	/**
	 * The Constant SHOW_DIALOG.
	 */
	private static final String SHOW_DIALOG = "PF('dialogShippingComment').show()";

	/**
	 * The Constant DATA_TABLE_ID.
	 */
	private static final String DATA_TABLE_ID = "formAdminMaterial:tableAdminMaterial";

	/**
	 * The Constant MAX_LENGTH_MATERIAL_SERIAL.
	 */
	private static final int MAX_LENGTH_MATERIAL_SERIAL = 30;

	/**
	 * The Constant LOGGER.
	 */
	private static final RMLogger LOGGER = RMLoggerFactory
			.getLogger(AdminShippingProviderImpl.class);
	
	/**
	 * The time logger.
	 */
	private static RMTimeLogger TIME_LOGGER = RMLoggerFactory
			.getTimeLogger(AdminShippingProviderImpl.class);

	/**
	 * The Constant PARAMS_MAPS.
	 */
	private static final Map<String, Object> PARAMS_MAPS = Collections.singletonMap("NO_MATERIAL_STATUS", 
			(Object) Arrays.asList(EnumMaterialStatus.PENDING, EnumMaterialStatus.REMOVED));

	/**
	 * The Constant WAREHOUSE_MATERIAL_SESSION_KEY.
	 */
	private static final String WAREHOUSE_MATERIAL_SESSION_KEY = "WAREHOUSE_MATERIAL";
	
	/**
	 * The Constant ID_TABLE_FORM.
	 */
	private static final String ID_TABLE_FORM = AdminShippingProviderView.SECTION_ADMIN_MATERIAL_FORM+":tableUpdateOMSatatus";
	
	/**
	 * The Constant ID_TABLE_FIELD_QUANTITY_LOAD.
	 */
	private static final String ID_TABLE_FIELD_QUANTITY_LOAD = ID_TABLE_FORM + ":%:outputLoadedQuantity";
	
	/**
	 * The Constant ID_TABLE_FIELD_CODE.
	 */
	private static final String ID_TABLE_FIELD_CODE = ID_TABLE_FORM+":%:outputLoadedCode";
	
	/**
	 * The Constant ID_TABLE_FIELD_NAME.
	 */
	private static final String ID_TABLE_FIELD_NAME = ID_TABLE_FORM+":%:outputLoadedName";
	
	/**
	 * The Constant ID_TABLE_FIELD_DESCRIPTION.
	 */
	private static final String ID_TABLE_FIELD_DESCRIPTION = ID_TABLE_FORM+":%:outputLoadedDescription";
	
	/**
	 * The Constant ID_TABLE_FIELD_TYPE.
	 */
	private static final String ID_TABLE_FIELD_TYPE = ID_TABLE_FORM+":%:outputLoadedType";
	
	/**
	 * The Constant ID_TABLE_FIELD_SERIAL.
	 */
	private static final String ID_TABLE_FIELD_SERIAL = ID_TABLE_FORM+":%:outputLoadedSerial";
	
	/**
	 * The Constant ID_TABLE_FIELD_MEASURE.
	 */
	private static final String ID_TABLE_FIELD_MEASURE = ID_TABLE_FORM+":%:outputLoadedMeasure";

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = -4090872893515354184L;
	
	/**
	 * The provider.
	 */
	private Provider provider;
	
	/**
	 * The shipping id.
	 */
	private Long shippingId;
	
	/**
	 * The shipping comment.
	 */
	private String shippingComment;
	
	/**
	 * The shipping provider.
	 */
	private ShippingProvider shippingProvider;
	
	/**
	 * The shipping Contract.
	 */
	private ShippingContractWarehouseMaterial shippingContract;
	
	/**
	 * The warehouse material.
	 */
	private WarehouseMaterial warehouseMaterial;
	
	/**
	 * The warehouse material list.
	 */
	private WarehouseMaterialFilteredList warehouseMaterialList;

	/**
	 * The warehouse material loaded list.
	 */
	private WarehouseMaterialLoadedList warehouseMaterialLoadedList;
	
	/**
	 * The list validations.
	 */
	private List<DetailError> listValidations;
	
	/**
	 * The is edit.
	 */
	private Boolean isEdit = Boolean.FALSE;
	
	/**
	 * The warehouse supervisor.
	 */
	private Provider warehouseSupervisor;
	
	/**
	 * The list material.
	 */
	private List<Material> listMaterial;
	
	/**
	 * The username logged.
	 */
	private static final String USERNAME_LOGGED = RMUtil.getInstance().getUser();
	
	/**
	 * The id field provider.
	 */
	private static final String ID_FIELD_PROVIDER = "formAdminMaterial:inputProvider";
	
	/**
	 * The comment.
	 */
	private String comment;
	
	/**
	 * The current provider.
	 */
	private Provider currentProvider;
	
	/**
	 * The selected shipping.
	 */
	
	private ShippingProvider selectedShipping;
	
	/**
	 * The shipping provider list.
	 */
	private ShippingProviderFilterableList shippingProviderList;
	
	/**
	 * The shipping sort fields.
	 */
	private List<DataSortField> SHIPPING_SORT_FIELDS = Collections.singletonList(new DataSortField("id", true));
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		LOGGER.debug("Start AdminShippingProvider");
		
		warehouseSupervisor = ((User) FacesUtil.getSessionVariable(SessionVariable.USER_LOGGED)).getProvider();
		
		if(!isSupervisor()){
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_SHIPPING_CONTRACTOR_PROVIDER,
					FacesMessage.SEVERITY_ERROR, USERNAME_LOGGED);
			
			return;
		} 
		
		initData(null);
		
		isEdit = Boolean.FALSE;
		
		if(listMaterial == null || listMaterial.isEmpty()){				
			listMaterial = HandlerLookupEjb.getMaterialManager().getActiveCompleteList();
		}
		
	}

	/**
	 * Inits the data.
	 *
	 * @param preselectStock
	 *            the preselect stock
	 */
	private void initData(Map<Long, Long> preselectStock) {
		shippingProvider = new ShippingProvider();
		shippingProvider.setStatus(EnumStatus.ACTIVE);
		
		initWarehouseMaterial();
		initWarehouseInventory(preselectStock);
		
		warehouseMaterialLoadedList = new WarehouseMaterialLoadedList(getLoadedMaterials());
		listValidations = new ArrayList<DetailError>();
		
		shippingId = getShippingProviderBean().nextShippingId();
		shippingComment = null;
	}
	
	/**
	 * Checks if is supervisor.
	 *
	 * @return true, if is supervisor
	 */
	public boolean isSupervisor() {
		EnumProviderType providerType = (EnumProviderType) FacesUtil.getSessionVariable(SessionVariable.USER_PROVIDER_TYPE);
		
		return EnumProviderType.SUPERVISOR.equals(providerType) || EnumProviderType.SUPERVISOR_GLOBAL.equals(providerType);
	}

	
	/**
	 * Pre render view listener.
	 *
	 * @param event
	 *            the event
	 */
	public void preRenderViewListener(ComponentSystemEvent event){
		if(BooleanUtils.toBoolean((Boolean)FacesUtil.getSessionVariable(Constants.VIEW_INVENTORY_CALLED))){
			LOGGER.debug("Redirect from view inventory");
			initWarehouseInventory(null);	
			FacesUtil.removeVariableSession(Constants.VIEW_INVENTORY_CALLED);
		}
	}
	

	/**
	 * Inits the warehouse inventory.
	 */
	private void initWarehouseInventory(Map<Long, Long> preselectStock) {
		warehouseMaterialList = new WarehouseMaterialFilteredList();
		
		WarehouseMaterial filter = new WarehouseMaterial();
		filter.setStatus(EnumStatus.ACTIVE);
		filter.setOwnerType(EnumMaterialOwner.WAREHOUSE_SUPERVISOR);
		filter.setSupervisorOwner(warehouseSupervisor);
		
		String alias = warehouseMaterialList.getAlias();
		
		List<String> singletonList = Collections.singletonList(" " + alias + ".materialStatus NOT IN :NO_MATERIAL_STATUS ");
		
		warehouseMaterialList.populateQueryParams(filter, singletonList, PARAMS_MAPS, preselectStock);
	}
	
	/**
	 * Gets the loaded materials.
	 *
	 * @return the loaded materials
	 */
	@SuppressWarnings("unchecked")
	private List<WarehouseMaterial> getLoadedMaterials(){
		List<WarehouseMaterial> load = (List<WarehouseMaterial>)FacesUtil.getSessionVariable(WAREHOUSE_MATERIAL_SESSION_KEY);
		
		if(load == null){
			load = new ArrayList<WarehouseMaterial>();
			FacesUtil.setVariableSesion(WAREHOUSE_MATERIAL_SESSION_KEY, load);
		}
		
		return load;
	}
	
	/**
	 * Adds the loaded materials.
	 *
	 * @param warehouseMaterial
	 *            the warehouse material
	 */
	private void addLoadedMaterials(WarehouseMaterial warehouseMaterial){
		
		if(warehouseMaterial.getIsLastTable() != null && 
				warehouseMaterial.getIsLastTable()){
			return;
		}
		
		List<WarehouseMaterial> load = new ArrayList<WarehouseMaterial>(getLoadedMaterials());	
		load.add(warehouseMaterial);
		FacesUtil.setVariableSesion(WAREHOUSE_MATERIAL_SESSION_KEY, load);
	}
	
	/**
	 * Clear loaded materials.
	 */
	private void clearLoadedMaterials(){
		FacesUtil.removeVariableSession(WAREHOUSE_MATERIAL_SESSION_KEY);
		
		RequestContext requestContext = RequestContext.getCurrentInstance();
	    requestContext.update(DIALOG_COMMENT);
	    requestContext.update(FORM_ADMIN_MATERIAL);
	}


	/**
	 * Inits the warehouse material.
	 */
	private void initWarehouseMaterial() {
		
		if(!isEdit){
			warehouseMaterial = new WarehouseMaterial();
			warehouseMaterial.setStatus(EnumStatus.ACTIVE);
		}
		
	}
	
	/**
	 * Pre send shipping.
	 */
	public void preSendShipping(){
		LOGGER.debug("Start preSendShipping");
		
		//Se valida que se seleccione el proveedor para enviar
		if(provider == null){
			FacesMessages.printMessageBundle(ID_FIELD_PROVIDER, MESSAGE_ERROR_MANDATORY_PROVIDER,
					FacesMessage.SEVERITY_ERROR);
			
			return;
		}
		
		List<WarehouseMaterial> resultList = warehouseMaterialList.getListSelected();
		List<WarehouseMaterial> loadedMaterials = getAllLoadedMaterials();
		
		//Se valida que existan materiales para enviar
		if(resultList.isEmpty() && loadedMaterials.isEmpty()){
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_SHIPPING_MATERIALS_MANDATORY,
					FacesMessage.SEVERITY_ERROR);
			
			warehouseMaterialList.refreshIvalidData();
			ListDataModelFilterable.clearAllFiltersAndUpdateTable(DATA_TABLE_ID);
			
			return;
		}
		
		Long totalInvalids = NumberUtils.LONG_ZERO;
		//Se validan las cantidades a enviar
		for (WarehouseMaterial warehouseMaterial : resultList) {
			
			warehouseMaterial.setInvalidAvalaible(Boolean.FALSE);
			
			if(EnumMaterialType.SERIAL.equals(warehouseMaterial.getType())){//para SERIAL siempre es 1
				warehouseMaterial.setQuantity(NumberUtils.LONG_ONE);
			
			} else if(warehouseMaterial.getQuantity() == null
					|| warehouseMaterial.getQuantity().compareTo(NumberUtils.LONG_ONE) < 0
					|| warehouseMaterial.getQuantity().compareTo(warehouseMaterial.getAvailable()) > 0){ //Para NO SERIAL se valida la cantidad seleccionada
				
				warehouseMaterial.setInvalidAvalaible(Boolean.TRUE);
				totalInvalids++;
			} else {
				//Se limpia los que son validos
				warehouseMaterial.setInvalidAvalaible(null);
			}
		}
		
		//Se validan los materiales cargados
		for (WarehouseMaterial warehouseMaterial : loadedMaterials) {
			if(!validateWarehouseMaterialToSend(warehouseMaterial)){
				totalInvalids++;
			}

		}
		
		RequestContext requestContext = RequestContext.getCurrentInstance();
		
		//Se genera mensaje de error en caso de datos invalidos
		if(totalInvalids.compareTo(NumberUtils.LONG_ZERO) > 0){
			
			FacesMessages.printMessageBundle(null, MESSAGE_ERROR_QUANTITY_MATERIAL_SEND,
					FacesMessage.SEVERITY_ERROR, totalInvalids);
			
			warehouseMaterialList.refreshIvalidData();
			ListDataModelFilterable.clearAllFiltersAndUpdateTable(DATA_TABLE_ID);
			
			return;
		}
		
		//Se muestra el mensaje de confirmaciÃ³n para continuar con el envio
	    requestContext.execute(SHOW_DIALOG);
		
	}

	/**
	 * Gets the all loaded materials.
	 *
	 * @return the all loaded materials
	 */
	private List<WarehouseMaterial> getAllLoadedMaterials() {
		List<WarehouseMaterial> loadedMaterials = new ArrayList<WarehouseMaterial>(getLoadedMaterials());
		
		WarehouseMaterial newMaterial = warehouseMaterialLoadedList.getObjNewRow();
		
		if(newMaterial != null && !(StringUtils.isEmpty(newMaterial.getCode()) 
				&& StringUtils.isEmpty(newMaterial.getName())
				&& StringUtils.isEmpty(newMaterial.getSerial())
				&& newMaterial.getAvailable() == null)){
			
			loadedMaterials.add(newMaterial);
			
		}
		return loadedMaterials;
	}
	
	/**
	 * Validate warehouse material to send.
	 *
	 * @param warehouseMaterial
	 *            the warehouse material
	 * @return true, if successful
	 */
	private boolean validateWarehouseMaterialToSend(WarehouseMaterial warehouseMaterial){
	
		boolean valid = Boolean.TRUE;
		boolean exist = validateMaterialCatalog(warehouseMaterial);
		
		if(StringUtils.isNotEmpty(warehouseMaterial.getCode()) 
				&& StringUtils.isNotEmpty(warehouseMaterial.getName())
				&& StringUtils.isNotEmpty(warehouseMaterial.getDescription())
				&& !exist){
			
			LOGGER.debug("The warehouseMaterial "+ReflectionToStringBuilder.toString(warehouseMaterial, ToStringStyle.DEFAULT_STYLE)+" does not exist in the catalog of materials");
			
			FacesMessages.printMessageBundle(HandlerValidationFormFields.getIdField(warehouseMaterial, ID_TABLE_FIELD_NAME), MESSAGE_ERROR_MATERIAL_TABLE_NO_EQUAL,
					FacesMessage.SEVERITY_ERROR, (String)FacesUtil.getSessionVariable(SessionVariable.USERNAME_LOGGED));
			
			FacesMessages.printMessageBundle(HandlerValidationFormFields.getIdField(warehouseMaterial, ID_TABLE_FIELD_CODE), MESSAGE_ERROR_MATERIAL_TABLE_NO_EQUAL,
					FacesMessage.SEVERITY_ERROR, (String)FacesUtil.getSessionVariable(SessionVariable.USERNAME_LOGGED));
			
			FacesMessages.printMessageBundle(HandlerValidationFormFields.getIdField(warehouseMaterial, ID_TABLE_FIELD_DESCRIPTION), MESSAGE_ERROR_MATERIAL_TABLE_NO_EQUAL,
					FacesMessage.SEVERITY_ERROR, (String)FacesUtil.getSessionVariable(SessionVariable.USERNAME_LOGGED));
			
			valid = Boolean.FALSE;
			
			warehouseMaterial.setInvalidAvalaible(Boolean.TRUE);

		}


		if(!EnumMaterialType.SERIAL.equals(warehouseMaterial.getType()) 
				&& warehouseMaterial.getAvailable() == null){ //Se valida la cantidad de los materiales NO SERIAL
			
			LOGGER.debug("The available warehouse materia is empty "+ReflectionToStringBuilder.toString(warehouseMaterial, ToStringStyle.DEFAULT_STYLE));
			
			FacesMessages.printMessageBundle(HandlerValidationFormFields.getIdField(warehouseMaterial, ID_TABLE_FIELD_QUANTITY_LOAD), MESSAGE_ERROR_COMMON_VALUE_REQUIRED,
					FacesMessage.SEVERITY_ERROR, (String)FacesUtil.getSessionVariable(SessionVariable.USERNAME_LOGGED));
			
			valid = Boolean.FALSE;
			
			warehouseMaterial.setInvalidAvalaible(Boolean.TRUE);

		}

		if(EnumMaterialType.SERIAL.equals(warehouseMaterial.getType()) 
				&& StringUtils.isEmpty(warehouseMaterial.getSerial())){
			
			LOGGER.debug("The serial warehouse materia is empty "+ReflectionToStringBuilder.toString(warehouseMaterial, ToStringStyle.DEFAULT_STYLE));
			FacesMessages.printMessageBundle(HandlerValidationFormFields.getIdField(warehouseMaterial, ID_TABLE_FIELD_SERIAL), MESSAGE_ERROR_COMMON_VALUE_REQUIRED,
					FacesMessage.SEVERITY_ERROR, (String)FacesUtil.getSessionVariable(SessionVariable.USERNAME_LOGGED));
			
			valid = Boolean.FALSE;
			
			warehouseMaterial.setInvalidAvalaible(Boolean.TRUE);
		
		}
		
		return valid;
	}
	
	/**
	 * Send shipping.
	 */
	public void sendShipping(){
		LOGGER.debug("Start send shipping provider");
		final TimerLogLatch latch = TIME_LOGGER.startTimeLog(START_LOG_SHIPPING_LOG);
		
		List<WarehouseMaterial> materialesInventoryToSend = warehouseMaterialList.getListSelected();
		
		
		//Lista de materiales para enviar
		List<WarehouseMaterial> sendList = new ArrayList<WarehouseMaterial>();
		
		//Lista de materiales para actualizar en bodega
		List<WarehouseMaterial> updateList = new ArrayList<WarehouseMaterial>();
		
		//Lista de materiales nuevos a persistir
		List<WarehouseMaterial> persisList = new ArrayList<WarehouseMaterial>();
		
		//Lista de materiales cargados
		List<WarehouseMaterial> loadedMaterials = getAllLoadedMaterials();

		//Se actualiza estados y se agrega a la lista para persistir de los materiales cargados
		for (WarehouseMaterial warehouseMaterial : loadedMaterials) {
			warehouseMaterial.setStatus(EnumStatus.ACTIVE);
			warehouseMaterial.setMaterialStatus(EnumMaterialStatus.PENDING);
			warehouseMaterial.setOwnerType(EnumMaterialOwner.WAREHOUSE_SUPERVISOR);
			warehouseMaterial.setSupervisorOwner(warehouseSupervisor);
			
			persisList.add(warehouseMaterial);
		}
		
		Map<Long, Long> preselectStock = null;
		
		if (materialesInventoryToSend != null && !materialesInventoryToSend.isEmpty()) {
			
			preselectStock = getPreselectStock(materialesInventoryToSend);
			
			//Se realiza el proceso para verificar si se crea un nuevo registro o se actualiza el que existe
			for (WarehouseMaterial warehouseMaterial : materialesInventoryToSend) {

				WarehouseMaterial tmp = warehouseMaterial;

				if (EnumMaterialType.NO_SERIAL.equals(warehouseMaterial.getType()) //Si es NO SERIAL
						&& tmp.getAvailable().compareTo(warehouseMaterial.getQuantity()) > 0) { // y si la cantidad a enviar es menor al disponible se genera nuevo registro

					// Se resta el disponible
					warehouseMaterial.setAvailable(warehouseMaterial.getAvailable() - warehouseMaterial.getQuantity());

					// Se clona el material de bodega como nuevo material por la
					// cantidad a enviar
					tmp = warehouseMaterial.buildNewNoSerial(warehouseMaterial.getQuantity());

					// Se agrega a la lista para actualizar cantidad
					warehouseMaterial.setQuantity(null);
					updateList.add(warehouseMaterial);

				}

				//Actualizamos el estado del material a enviar
				tmp.setMaterialStatus(EnumMaterialStatus.PENDING);
				tmp.setOwnerType(EnumMaterialOwner.WAREHOUSE_SUPERVISOR);
				tmp.setSupervisorOwner(warehouseSupervisor);

				if (tmp.getId() != null) {
					sendList.add(tmp); //Si ya existe se actualiza
				} else {
					persisList.add(tmp); //Si no existe se crea
				}
			} 
		}
		//Creamos el registro del envio
		shippingProvider.setDateShipping(new Date());
		shippingProvider.setProviderContractor(provider);
		shippingProvider.setWarehouseSupervisor(warehouseSupervisor);
		shippingProvider.setUserNameProvider(USERNAME_LOGGED);
		shippingProvider.setComment(shippingComment);
		
		
		try {
			//Se persiste el registro del envio
			shippingProvider = getShippingProviderBean().persist(shippingProvider);
			shippingId = shippingProvider.getId(); 
			
			sendList =  HandlerLookupEjb.getWarehouseMaterial().updateSupervisorInventory(sendList, persisList, updateList);
			

			
			//Se genera la relaciÃ³n de los materiales a enviar y el registro del envio
			getShippingProviderBean().persistWarehouseMaterialShipping(sendList, shippingProvider);
			
			
			sendMail();
			
			//Limpiamos las variables no usadas
			clearLoadedMaterials();
			
			init();
			
			ListDataModelFilterable.clearAllFiltersAndUpdateTable(DATA_TABLE_LOADED_ID);
			ListDataModelFilterable.clearAllFiltersAndUpdateTable(DATA_TABLE_ID);
			
			FacesMessages.printMessageBundle(null, MESSAGE_SUCCESS_SHIPPING,
					FacesMessage.SEVERITY_INFO);
			
		} catch (BasePersistenceException e) {
			LOGGER.error("Error al persistir Shipping "+e.getMessage(), e);
			
			if(StringUtils.isNotEmpty(e.getMessageCode())){

				initData(preselectStock);
				
				FacesMessages.printMessageBundle(null, e.getMessageCode(),
						FacesMessage.SEVERITY_WARN, e.getMessage());

			} else {
				FacesMessages.printMessageBundle(null, MESSAGE_ERROR_SHIPPING,
						FacesMessage.SEVERITY_ERROR);				
			}

			
		} catch (BaseException e) {
			LOGGER.error("Error al persistir Shipping "+e.getMessage(), e);
			
			FacesMessages.printMessageBundle(null, MESSAGE_ERROR_SHIPPING,
					FacesMessage.SEVERITY_ERROR);
		} finally {
			RequestContext requestContext = RequestContext.getCurrentInstance();
		    requestContext.execute(CLOSE_DIALOG);
		    requestContext.update(FORM_ID);
		    
		    ListDataModelFilterable.clearAllFiltersAndUpdateTable(DATA_TABLE_ID);
		    
		    TIME_LOGGER.stoptTimeLog(latch);
		}
	}

	/**
	 * Send mail.
	 */
	private void sendMail() {
		try {
			// Se realiza el envio del correo
			String subject = MessagesProperties.getProperty(
					MESSAGE_EMAIL_SUBJECT_SEND, shippingId);
			
			String recipients = provider.getEmail();
			
			String currentDate = new SimpleDateFormat(DATE_FORMAT)
					.format(new Date());
			
			String text = MessagesProperties.getProperty(
					MESSAGE_EMAIL_TEXT_SEND,
					warehouseSupervisor.getContactName(), shippingId,
					currentDate, shippingComment);

			EmailSender.sendAsyncMail(subject, text, recipients);
			
		} catch (Exception e) {
			LOGGER.error("Error enviando correo electronico", e);
		}
	}

	
	/**
	 * Gets the preselect stock.
	 *
	 * @param materialToSendList
	 *            the material to send list
	 * @return the preselect stock
	 */
	private Map<Long, Long> getPreselectStock(List<WarehouseMaterial> materialToSendList) {
		Map<Long, Long> preselectStock = new HashMap<Long, Long>(materialToSendList.size());
		
		for (WarehouseMaterial warehouseMaterial : materialToSendList) {
			preselectStock.put(warehouseMaterial.getId(), warehouseMaterial.getQuantity());
		}
		return preselectStock;
	}


	/**
	 * Gets the shipping provider bean.
	 *
	 * @return the shipping provider bean
	 */
	private IManagerShippingProviderRemote getShippingProviderBean(){
		return (IManagerShippingProviderRemote)HandlerLookupEjb.getManagerInstance(MANAGER_SHIPPING_PROVIDER_BEAN, IManagerShippingProviderRemote.class);
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorImport#importFile(java.util.List)
	 */
	@Override
	@SuppressWarnings("unchecked")
	public void importFile(List<? extends MappedFileClassBase> loadedData) throws BaseException {
		LOGGER.debug("Start import file warehouse material for "+ReflectionToStringBuilder.toString(loadedData, ToStringStyle.MULTI_LINE_STYLE));
		
		final TimerLogLatch latch = TIME_LOGGER.startTimeLog(START_LOG_IMPORT_FILE_LOG);
		
		try {
			List<WarehouseMaterialMappedClass> data = (List<WarehouseMaterialMappedClass>) loadedData;
			StringBuilder erros = new StringBuilder();
			boolean isErrors = Boolean.FALSE;
			
			for(WarehouseMaterialMappedClass mapped : data){

				WarehouseMaterial material = new WarehouseMaterial();
				material.setRow((short)getLoadedMaterials().size());
				material.setCode(mapped.getCode());
				material.setName(mapped.getName());
				material.setDescription(mapped.getDescription());
				material.setType(EnumMaterialType.valueOf(mapped.getType()));
				
				if(EnumMaterialType.SERIAL.equals(material.getType())){				
					material.setSerial(mapped.getSerial());
				}
				
				material.setMeasure(EnumMeasure.valueOf(mapped.getMeasure()));
				material.setAvailable(mapped.getQuantity());
				material.setMaterialStatus(EnumMaterialStatus.PENDING);
				material.setOwnerType(EnumMaterialOwner.WAREHOUSE_SUPERVISOR);
				material.setSupervisorOwner(warehouseSupervisor);
				material.setStatus(EnumStatus.ACTIVE);
				material.setMaterialTypeCategory(MaterialTypeCategory.valueOf(mapped.getMaterialTypeCategory()));
				
				if (EnumMaterialType.NO_SERIAL.equals(material.getType()) && !mapped.getIdentifier_1().isEmpty()){
					material.setIdentifier_1(null);
				} else if (EnumMaterialType.SERIAL.equals(material.getType()) && mapped.getIdentifier_1().equals("N/A")) {
					material.setIdentifier_1(null);
				} else {
					material.setIdentifier_1(mapped.getIdentifier_1());
				}
				if (EnumMaterialType.NO_SERIAL.equals(material.getType()) && !mapped.getIdentifier_2().isEmpty()){
					material.setIdentifier_2(null);
				} else if (EnumMaterialType.SERIAL.equals(material.getType()) && mapped.getIdentifier_2().equals("N/A")) {
					material.setIdentifier_2(null);
				} else {
					material.setIdentifier_2(mapped.getIdentifier_2());
				}
				if (EnumMaterialType.NO_SERIAL.equals(material.getType()) && !mapped.getIdentifier_3().isEmpty()){
					material.setIdentifier_3(null);
				} else if (EnumMaterialType.SERIAL.equals(material.getType()) && mapped.getIdentifier_3().equals("N/A")) {
					material.setIdentifier_3(null);
				} else {
					material.setIdentifier_3(mapped.getIdentifier_3());
				}
				if (EnumMaterialType.NO_SERIAL.equals(material.getType()) && !mapped.getIdentifier_4().isEmpty()){
					material.setIdentifier_4(null);
				} else if (EnumMaterialType.SERIAL.equals(material.getType()) && mapped.getIdentifier_4().equals("N/A")) {
					material.setIdentifier_4(null);
				} else {
					material.setIdentifier_4(mapped.getIdentifier_4());
				}
				if (EnumMaterialType.NO_SERIAL.equals(material.getType()) && !mapped.getIdentifier_5().isEmpty()){
					material.setIdentifier_5(null);
				} else if (EnumMaterialType.SERIAL.equals(material.getType()) && mapped.getIdentifier_5().equals("N/A")) {
					material.setIdentifier_5(null);
				} else {
					material.setIdentifier_5(mapped.getIdentifier_5());
				}
				if (EnumMaterialType.NO_SERIAL.equals(material.getType()) && !mapped.getIdentifier_6().isEmpty()){
					material.setIdentifier_6(null);
				} else if (EnumMaterialType.SERIAL.equals(material.getType()) && mapped.getIdentifier_6().equals("N/A")) {
					material.setIdentifier_6(null);
				} else {
					material.setIdentifier_6(mapped.getIdentifier_6());
				}
				if (EnumMaterialType.NO_SERIAL.equals(material.getType()) && !mapped.getIdentifier_7().isEmpty()){
					material.setIdentifier_7(null);
				} else if (EnumMaterialType.SERIAL.equals(material.getType()) && mapped.getIdentifier_7().equals("N/A")) {
					material.setIdentifier_7(null);
				} else {
					material.setIdentifier_7(mapped.getIdentifier_7());
				}
				if (EnumMaterialType.NO_SERIAL.equals(material.getType()) && !mapped.getIdentifier_8().isEmpty()){
					material.setIdentifier_8(null);
				} else if (EnumMaterialType.SERIAL.equals(material.getType()) && mapped.getIdentifier_8().equals("N/A")) {
					material.setIdentifier_8(null);
				} else {
					material.setIdentifier_8(mapped.getIdentifier_8());
				}
				if (EnumMaterialType.NO_SERIAL.equals(material.getType()) && !mapped.getIdentifier_9().isEmpty()){
					material.setIdentifier_9(null);
				} else if (EnumMaterialType.SERIAL.equals(material.getType()) && mapped.getIdentifier_9().equals("N/A")) {
					material.setIdentifier_9(null);
				} else {
					material.setIdentifier_9(mapped.getIdentifier_9());
				}
				
				Material found = null;
				
				for (Material material2 : listMaterial) {
					if(StringUtils.equals(material2.getCode(), material.getCode())){
						found = material2;
						break;
					}
				}

				
				if(found != null){

					if (!StringUtils.equals(found.getName(), mapped.getName())) {
						erros.append(MessagesProperties.getProperty(MESSAGE_ERROR_MATERIAL_NO_EQUAL_NAME,
								mapped.getRowNumber(), mapped.getCode(), mapped.getName()));
						isErrors = Boolean.TRUE;
					} else if (!StringUtils.equals(found.getDescription(), mapped.getDescription())) {

						erros.append(MessagesProperties.getProperty(MESSAGE_ERROR_MATERIAL_NO_EQUAL_DESCRIPTION,
								mapped.getRowNumber(), mapped.getCode(), mapped.getName(), mapped.getDescription()));
						isErrors = Boolean.TRUE;
					} else if (!StringUtils.equals(found.getMaterialTypeCategory().toString(),
							mapped.getMaterialTypeCategory())) {

						erros.append(MessagesProperties.getProperty(MESSAGE_ERROR_MATERIAL_NO_EQUAL_CATEGORY,
								mapped.getRowNumber(), mapped.getCode(), mapped.getName(), mapped.getDescription(),
								mapped.getMaterialTypeCategory()));
						isErrors = Boolean.TRUE;
					} else if (!StringUtils.equals(found.getMeasure().toString(), mapped.getMeasure())) {

						erros.append(MessagesProperties.getProperty(MESSAGE_ERROR_MATERIAL_NO_EQUAL_MEASURE,
								mapped.getRowNumber(), mapped.getCode(), mapped.getName(), mapped.getDescription(),
								mapped.getMaterialTypeCategory(), mapped.getMeasure()));
						isErrors = Boolean.TRUE;
					} else if (!StringUtils.equals(found.getType().toString(), mapped.getType())) {

						erros.append(MessagesProperties.getProperty(MESSAGE_ERROR_MATERIAL_NO_EQUAL_TYPE,
								mapped.getRowNumber(), mapped.getCode(), mapped.getName(), mapped.getDescription(),
								mapped.getMaterialTypeCategory(), mapped.getMeasure(), mapped.getType()));
						isErrors = Boolean.TRUE;
					} else {
						addLoadedMaterials(material);
					}

				} else {
					erros.append(MessagesProperties.getProperty(MESSAGE_ERROR_MATERIAL_NO_EQUAL_CODE, mapped.getRowNumber(), mapped.getCode()));
					isErrors = Boolean.TRUE;
				}
				
			}
			
			if (isErrors) {
				
				String subject = MessagesProperties.getProperty(MESSAGE_ERROR_IMPORT_SUBJECT_EMAIL);
				String text = MessagesProperties.getProperty(MESSAGE_ERROR_IMPORT_TEXT_EMAIL);
				String recipients = warehouseSupervisor.getEmail();
				String fileName = MessagesProperties.getProperty(WAREHOUSEMATERIAL_ERROR_FILE_NAME);
				String textTofile = erros.toString();
				
				LOGGER.warn("Errors on import file warehouse material ");
				
				EmailSender.sendAsyncMail(subject, text, recipients, textTofile, fileName);
				
			}
		} catch (Exception e) {
			LOGGER.error("Error on import file "+e.getMessage(), e);
		} finally {
			LOGGER.debug("End import file");
			TIME_LOGGER.stoptTimeLog(latch);
		}
		
		init();
	}

	/**
	 * Validate material catalog.
	 *
	 * @param material
	 *            the material
	 * @return true, if successful
	 */
	private boolean validateMaterialCatalog(WarehouseMaterial material) {
		Material key = new Material();
		key.setCode(material.getCode());
		key.setName(material.getName());
		key.setType(material.getType());
		key.setMeasure(material.getMeasure());
		key.setDescription(material.getDescription());
		
		
		boolean exist = Boolean.FALSE;
		
		for (Material material2 : listMaterial) {
			
			if(StringUtils.equals(material2.getCode(), key.getCode())
					&& StringUtils.equals(material2.getName(), key.getName())
					&& StringUtils.equals(material2.getDescription(), key.getDescription())){
				
				if(material2.getType().equals(key.getType()) 
						&& material2.getMeasure().equals(key.getMeasure())){
					exist = Boolean.TRUE;
				}
			}
		}
		return exist;
	}
	

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorImport#validateImport(java.util.List)
	 */
	@Override
	@SuppressWarnings("unchecked")
	public void validateImport(List<? extends MappedFileClassBase> loadedData) throws ValidationException {
		
		LOGGER.debug("Start validate import file warehouse material for "+ReflectionToStringBuilder.toString(loadedData, ToStringStyle.MULTI_LINE_STYLE));
		
		final TimerLogLatch latch = TIME_LOGGER.startTimeLog(START_LOG_VALIDATE_IMPORT_LOG);
		
		
		List<WarehouseMaterialMappedClass> data = (List<WarehouseMaterialMappedClass>) loadedData;
		
		List<WarehouseMaterial> listTemp = new ArrayList<WarehouseMaterial>();
		
		try {
			
			List<WarehouseMaterial> loaded = warehouseMaterialLoadedList.getResultList();
			
			if(loaded == null || loaded.isEmpty()){
				loaded = getLoadedMaterials();
			}

			
			listValidations = new ArrayList<DetailError>();
			
			for(WarehouseMaterialMappedClass mapped : data){
				
				WarehouseMaterial m = new WarehouseMaterial();
				m.setName(mapped.getName());
				m.setCode(mapped.getCode());		

				
				try {			
					MaterialTypeCategory.valueOf(mapped.getMaterialTypeCategory());
				} catch (Exception e) {
					
					LOGGER.debug("Error...", e);
					
					String names = StringUtils.EMPTY;
					
					for (MaterialTypeCategory category : MaterialTypeCategory.values()) {
						names += StringUtils.isEmpty(names) ? StringUtils.EMPTY : ", ";
						names += category.toString();
					}
					
					DetailError de = new DetailError();
					de.setCustomCodeError("message.error.material.measure");
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setParamsCodeError(mapped.getRowNumber(), mapped.getMaterialTypeCategory(), names);
					listValidations.add(de);
				}
				
				EnumMaterialType type = null;
				
				try {
					type = EnumMaterialType.valueOf(mapped.getType());
				} catch (Exception e) {
					LOGGER.debug("Error...", e);
					DetailError de = new DetailError();
					de.setCustomCodeError("message.error.material.typeError");
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setParamsCodeError(mapped.getRowNumber(), mapped.getType());
					listValidations.add(de);
				}
				
				if(type != null && EnumMaterialType.SERIAL.equals(type) 
						&& StringUtils.isEmpty(mapped.getSerial())){
					
					DetailError de = new DetailError();
					de.setCustomCodeError("message.error.mandatory.serial");
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setParamsCodeError(mapped.getRowNumber(), mapped.getSerial());
					listValidations.add(de);
					
				} else if(EnumMaterialType.SERIAL.equals(type) 
						&& StringUtils.isNotEmpty(mapped.getSerial())
						&& mapped.getSerial().length() > MAX_LENGTH_MATERIAL_SERIAL){
					
					DetailError de = new DetailError();
					de.setCustomCodeError("message.error.mandatory.maxlenghtserial");
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setParamsCodeError(mapped.getRowNumber(), mapped.getSerial());
					listValidations.add(de);
					
				}
				
				
				try {			
					EnumMeasure measure = EnumMeasure.valueOf(mapped.getMeasure());
					
					if(type != null && EnumMaterialType.SERIAL.equals(type) 
							&& !EnumMeasure.UNITS.equals(measure)){
						DetailError de = new DetailError();
						de.setCustomCodeError("message.error.serial.units");
						de.setErrorType(EnumErrorType.CUSTOM);
						de.setParamsCodeError(mapped.getRowNumber(), mapped.getSerial());
						listValidations.add(de);
					}
					
					
				} catch (Exception e) {
					LOGGER.debug("Error...", e);
					DetailError de = new DetailError();
					de.setCustomCodeError("message.error.material.measure");
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setParamsCodeError(mapped.getRowNumber(), mapped.getMeasure());
					listValidations.add(de);
				}
				

				
				
				if(type != null && EnumMaterialType.SERIAL.equals(type) 
						&& mapped.getQuantity().compareTo(NumberUtils.LONG_ONE) > 0){
					
					DetailError de = new DetailError();
					de.setCustomCodeError("message.error.maximum.quantity");
					de.setErrorType(EnumErrorType.CUSTOM);
					de.setParamsCodeError(mapped.getRowNumber(), mapped.getMeasure());
					listValidations.add(de);
				}
				
				listTemp.add(m);
				
			}
			
			if (!listValidations.isEmpty()) {
				LOGGER.debug("Errors on validate import file "+ReflectionToStringBuilder.toString(listValidations, ToStringStyle.MULTI_LINE_STYLE));
				throw new ValidationException("Error on validate rows of file", listValidations);
			}
		} finally {
			TIME_LOGGER.stoptTimeLog(latch);
		}
		
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorImport#getFileConfiguration()
	 */
	@Override
	public String getFileConfiguration() {
		return EnumFileConfiguration.WAREHOUSE_MATERIAL_FILE_CONFIG.getNameFileConfig();
	}
	
    /**
	 * Handle close file upload dialog.
	 *
	 * @param event
	 *            the event
	 */
    public void handleCloseFileUploadDialog(CloseEvent event) {
		warehouseMaterialLoadedList = new WarehouseMaterialLoadedList(getLoadedMaterials());
		listValidations = new ArrayList<DetailError>();
		
		RequestContext requestContext = RequestContext.getCurrentInstance();
	    requestContext.update(FORM_ID+":matarialLoadedPanel");
	    
		ListDataModelFilterable.clearAllFiltersAndUpdateTable(DATA_TABLE_ID);
    }

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSave#save()
	 */
	@Override
	public ResultMessage save() throws BaseException {
		LOGGER.debug("Start save method for warehouse material");
		
		final TimerLogLatch latch = TIME_LOGGER.startTimeLog(START_LOG_VALIDATE_SAVE_LOG);
		
		try {
			List<WarehouseMaterial> list = new ArrayList<WarehouseMaterial>(getLoadedMaterials());
			
			ResultMessage result = new ResultMessage();
			
			List<WarehouseMaterial> listToPersist = new ArrayList<WarehouseMaterial>();
			
			WarehouseMaterial newMaterial = warehouseMaterialLoadedList.getObjNewRow();
			
			if(!(StringUtils.isEmpty(newMaterial.getCode()) 
					&& StringUtils.isEmpty(newMaterial.getName())
					&& StringUtils.isEmpty(newMaterial.getSerial())
					&& newMaterial.getAvailable() == null)){
				
				newMaterial.setQuantity(null);
				newMaterial.setIsLastTable(Boolean.FALSE);
				
				list.add(newMaterial);
			}
			
			
			for (WarehouseMaterial warehouseMaterial : list) {
				
				WarehouseMaterial toPersist = warehouseMaterial;
				
				if(EnumMaterialType.NO_SERIAL.equals(warehouseMaterial.getType())){
					
					WarehouseMaterial old = HandlerLookupEjb.getWarehouseMaterial().getWarehouseMaterialByOwner(warehouseMaterial, 
							EnumMaterialStatus.NEW, EnumMaterialOwner.WAREHOUSE_SUPERVISOR, warehouseSupervisor.getId(), Boolean.FALSE);
					
					if(old != null){
						old.setAvailable(old.getAvailable() + toPersist.getAvailable());
						
						try {
							HandlerLookupEjb.getWarehouseMaterial().update(old);					
						} catch (BasePersistenceException e) {
							LOGGER.error("Error al persistir el material "+old.getName(), e);
						}
						
						continue;
					}
					
				}
				
				toPersist.setStatus(EnumStatus.ACTIVE);
				toPersist.setMaterialStatus(EnumMaterialStatus.NEW);
				toPersist.setOwnerType(EnumMaterialOwner.WAREHOUSE_SUPERVISOR);
				toPersist.setSupervisorOwner(warehouseSupervisor);
				
				listToPersist.add(toPersist);
				
				if(LOGGER.isDebugEnabled()){				
					LOGGER.debug("Persist warehousematerial "+ReflectionToStringBuilder.toString(toPersist, ToStringStyle.DEFAULT_STYLE));
				}

			}
			
			try {
				HandlerLookupEjb.getWarehouseMaterial().persist(listToPersist);
			} catch (BasePersistenceException e) {
				LOGGER.error("Error al persistir el materiales ", e);
			}

			
			clearLoadedMaterials();

			warehouseMaterialLoadedList = new WarehouseMaterialLoadedList(new ArrayList<WarehouseMaterial>());
			
			
			FacesMessages.printMessageBundle(null, MESSAGE_INFO_SEND_SHIPPING_PROVIDER_ALL_WAREHOUSE_MATERIAL,
					FacesMessage.SEVERITY_INFO);
			
			init();
			
			ListDataModelFilterable.clearAllFiltersAndUpdateTable(DATA_TABLE_LOADED_ID);
			ListDataModelFilterable.clearAllFiltersAndUpdateTable(DATA_TABLE_ID);
			
			RequestContext.getCurrentInstance().update(FORM_ID);
			
			return result;
			
		} catch (Exception e) {
			LOGGER.error("Error en guardar material "+e.getMessage(), e);
			return new ResultMessage(MESSAGE_ERROR_SEND_SHIPPING_PROVIDER_NEW_WAREHOUSE_MATERIAL, e.getMessage());
		} finally {
			TIME_LOGGER.stoptTimeLog(latch);
		}
	}


	
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSave#validateSave()
	 */
	@Override
	public void validateSave() throws ValidationException {
		
		// se obtiene el registro nuevo
		listValidations = new ArrayList<DetailError>();

		List<WarehouseMaterial> list = warehouseMaterialLoadedList.getResultList();
		
		for (WarehouseMaterial warehouseMaterial : list) {
			validateWarehouseMaterial(warehouseMaterial);
		}
		
		if (!listValidations.isEmpty()) {
			throw new ValidationException(listValidations);
		}
		
	}


	/**
	 * Validate warehouse material.
	 *
	 * @param warehouseMaterial
	 *            the warehouse material
	 * @throws ValidationException
	 *             the validation exception
	 */
	private void validateWarehouseMaterial(WarehouseMaterial warehouseMaterial) throws ValidationException {

		if(StringUtils.isEmpty(warehouseMaterial.getCode()) 
				&& StringUtils.isEmpty(warehouseMaterial.getName())
				&& StringUtils.isEmpty(warehouseMaterial.getSerial())
				&& warehouseMaterial.getAvailable() == null){
			return;
		}
		
		
		if(StringUtils.isEmpty(warehouseMaterial.getCode())){
			DetailError de = new DetailError();
			de.setCustomCodeError(MESSAGE_ERROR_COMMON_VALUE_REQUIRED);
			de.setErrorType(EnumErrorType.CUSTOM);
			de.setIdFieldError(HandlerValidationFormFields.getIdField(warehouseMaterial, ID_TABLE_FIELD_CODE));
			listValidations.add(de);

		} else if (!RMUtil.getInstance().isValidAlphanumeric(warehouseMaterial.getCode())) {
			DetailError de = new DetailError();
			de.setCustomCodeError(KeyMessages.ERROR_MUST_BE_ALPHANUMERIC);
			de.setErrorType(EnumErrorType.CUSTOM);
			de.setIdFieldError(HandlerValidationFormFields.getIdField(warehouseMaterial, ID_TABLE_FIELD_CODE));
			listValidations.add(de);

		} 

		if(StringUtils.isEmpty(warehouseMaterial.getName())){
			DetailError de = new DetailError();
			de.setCustomCodeError(MESSAGE_ERROR_COMMON_VALUE_REQUIRED);
			de.setErrorType(EnumErrorType.CUSTOM);
			de.setIdFieldError(HandlerValidationFormFields.getIdField(warehouseMaterial, ID_TABLE_FIELD_NAME));
			listValidations.add(de);

		} else if (!RMUtil.getInstance().isValidAlphanumeric(warehouseMaterial.getName())) {

			DetailError de = new DetailError();
			de.setCustomCodeError(KeyMessages.ERROR_MUST_BE_ALPHANUMERIC);
			de.setErrorType(EnumErrorType.CUSTOM);
			de.setIdFieldError(HandlerValidationFormFields.getIdField(warehouseMaterial, ID_TABLE_FIELD_NAME));
			listValidations.add(de);

		}

		if(StringUtils.isEmpty(warehouseMaterial.getDescription())){
			DetailError de = new DetailError();
			de.setCustomCodeError(MESSAGE_ERROR_COMMON_VALUE_REQUIRED);
			de.setErrorType(EnumErrorType.CUSTOM);
			de.setIdFieldError(HandlerValidationFormFields.getIdField(warehouseMaterial, ID_TABLE_FIELD_DESCRIPTION));
			listValidations.add(de);

		}
		
		boolean exist = validateMaterialCatalog(warehouseMaterial);
		
		if(StringUtils.isNotEmpty(warehouseMaterial.getCode()) 
				&& StringUtils.isNotEmpty(warehouseMaterial.getName())
				&& StringUtils.isNotEmpty(warehouseMaterial.getDescription())
				&& !exist){
			
			DetailError de = new DetailError();
			de.setCustomCodeError(MESSAGE_ERROR_MATERIAL_TABLE_NO_EQUAL);
			de.setErrorType(EnumErrorType.CUSTOM);
			de.setIdFieldError(HandlerValidationFormFields.getIdField(warehouseMaterial, ID_TABLE_FIELD_NAME));
			listValidations.add(de);
			
			de = new DetailError();
			de.setCustomCodeError(MESSAGE_ERROR_MATERIAL_TABLE_NO_EQUAL);
			de.setErrorType(EnumErrorType.CUSTOM);
			de.setIdFieldError(HandlerValidationFormFields.getIdField(warehouseMaterial, ID_TABLE_FIELD_CODE));
			listValidations.add(de);
			
			de = new DetailError();
			de.setCustomCodeError(MESSAGE_ERROR_MATERIAL_TABLE_NO_EQUAL);
			de.setErrorType(EnumErrorType.CUSTOM);
			de.setIdFieldError(HandlerValidationFormFields.getIdField(warehouseMaterial, ID_TABLE_FIELD_DESCRIPTION));
			listValidations.add(de);
		}

		if(warehouseMaterial.getType() == null){
			DetailError de = new DetailError();
			de.setCustomCodeError(MESSAGE_ERROR_COMMON_VALUE_REQUIRED);
			de.setErrorType(EnumErrorType.CUSTOM);
			de.setIdFieldError(HandlerValidationFormFields.getIdField(warehouseMaterial, ID_TABLE_FIELD_TYPE));
			listValidations.add(de);

			return;
		}
		
		if(warehouseMaterial.getMeasure() == null){
			DetailError de = new DetailError();
			de.setCustomCodeError(MESSAGE_ERROR_COMMON_VALUE_REQUIRED);
			de.setErrorType(EnumErrorType.CUSTOM);
			de.setIdFieldError(HandlerValidationFormFields.getIdField(warehouseMaterial, ID_TABLE_FIELD_MEASURE));
			listValidations.add(de);	
		}

		if(warehouseMaterial.getAvailable() == null){
			DetailError de = new DetailError();
			de.setCustomCodeError(MESSAGE_ERROR_COMMON_VALUE_REQUIRED);
			de.setErrorType(EnumErrorType.CUSTOM);
			de.setIdFieldError(HandlerValidationFormFields.getIdField(warehouseMaterial, ID_TABLE_FIELD_QUANTITY_LOAD));
			listValidations.add(de);	
		}

		if(EnumMaterialType.SERIAL.equals(warehouseMaterial.getType()) 
				&& StringUtils.isEmpty(warehouseMaterial.getSerial())){

			DetailError de = new DetailError();
			de.setCustomCodeError(MESSAGE_ERROR_COMMON_VALUE_REQUIRED);
			de.setErrorType(EnumErrorType.CUSTOM);
			de.setIdFieldError(HandlerValidationFormFields.getIdField(warehouseMaterial, ID_TABLE_FIELD_SERIAL));
			listValidations.add(de);			
		}
	}

	

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSave#preConfirmationSave()
	 */
	@Override
	public String preConfirmationSave() {
		LOGGER.debug("Start preconfirmationsave");
		List<WarehouseMaterial> list = getLoadedMaterials();
	
		int size = list.size();
		
		WarehouseMaterial newMaterial = warehouseMaterialLoadedList.getObjNewRow();
		
		
		if(!(StringUtils.isEmpty(newMaterial.getCode()) 
				&& StringUtils.isEmpty(newMaterial.getName())
				&& StringUtils.isEmpty(newMaterial.getSerial())
				&& newMaterial.getAvailable() == null)){
			size++;
		}
		
		
		return MessagesProperties.getProperty(MESSAGE_INFO_CONFIRMATION_MATERIAL, size);
	}



	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorDelete#delete()
	 */
	@Override
	public ResultMessage delete() throws BaseException, ValidationException {
		LOGGER.debug("Start delete");
		
		listValidations = new ArrayList<DetailError>();
		
		List<WarehouseMaterial> selectedMaterialList = warehouseMaterialLoadedList.getSelectedRows();
		
		
		ResultMessage resultMessage = new ResultMessage();

		if (selectedMaterialList == null || selectedMaterialList.isEmpty()) {
			return new ResultMessage(KeyMessages.WARN_NOT_RECORDS_DELETE);
		}
		

		List<WarehouseMaterial> loadedMaterials = new ArrayList<WarehouseMaterial>(getLoadedMaterials());
		
		int t = NumberUtils.INTEGER_ZERO;
		
		for (WarehouseMaterial selected : selectedMaterialList) {

			Iterator<WarehouseMaterial> it = loadedMaterials.iterator();
			
			while (it.hasNext()) {
				WarehouseMaterial warehouseMaterial = it.next();
				
				if(warehouseMaterial.getRow().equals(selected.getRow())){
					it.remove();
					t++;
				}
			}
		}
		
		resultMessage.addResultMessage(MESSAGE_INFO_ROW_SUCCESS_DELETE, t);
		
		FacesUtil.setVariableSesion(WAREHOUSE_MATERIAL_SESSION_KEY, loadedMaterials);
		ListDataModelFilterable.clearAllFiltersAndUpdateTable(DATA_TABLE_LOADED_ID);
		warehouseMaterialLoadedList = new WarehouseMaterialLoadedList(loadedMaterials);

		init();
		
		return resultMessage;
	}
	
	

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorDelete#preConfirmationDelete()
	 */
	@Override
	public String preConfirmationDelete() {
		LOGGER.debug("Start preConfirmationDelete");
		
		List<WarehouseMaterial> listSelectedReason = warehouseMaterialLoadedList.getSelectedRows();
		
		int size = listSelectedReason.size();
		
		WarehouseMaterial newMaterial = warehouseMaterialLoadedList.getObjNewRow();
		
		
		if(!(StringUtils.isEmpty(newMaterial.getCode()) 
				&& StringUtils.isEmpty(newMaterial.getName())
				&& StringUtils.isEmpty(newMaterial.getSerial())
				&& newMaterial.getAvailable() == null)){
			size++;
		}
		
		
		return MessagesProperties.getProperty(MESSAGE_INFO_CONFIRMATION_MATERIAL, size);
		
	}

		
	/**
	 * Search warehouse material loaded list.
	 *
	 * @return the boolean
	 */
	public Boolean searchWarehouseMaterialLoadedList(){
		WarehouseMaterial filter = (WarehouseMaterial)warehouseMaterialList.getObjNewRow().clone();
		filter.setStatus(EnumStatus.ACTIVE);
		filter.setOwnerType(EnumMaterialOwner.WAREHOUSE_SUPERVISOR);
		String alias = warehouseMaterialList.getAlias();
		
		warehouseMaterialList = new WarehouseMaterialFilteredList();
		warehouseMaterialList.populateQueryParams(filter,
				Collections.singletonList(" " + alias + ".materialStatus NOT IN :NO_MATERIAL_STATUS "),
				PARAMS_MAPS);
		
		return !warehouseMaterialList.isEmptyResultList();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		LOGGER.debug("Start clear");
		warehouseMaterialLoadedList = new WarehouseMaterialLoadedList(new ArrayList<WarehouseMaterial>());
		warehouseMaterialLoadedList.initExclusiveInsertion();
		
		listValidations = new ArrayList<DetailError>();
	}
	
	/** 
	 * 
	 * */
	

	/**
	 * Clear warehouse material list.
	 */
	public void clearWarehouseMaterialList() {
		warehouseMaterialList.initExclusiveInsertion();
		listValidations = new ArrayList<DetailError>();
	}


	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	@Override
	public void cancel() throws BaseException {	

	}


	
	/**
	 * Gets the shipping provider.
	 *
	 * @return the shipping provider
	 */
	public ShippingProvider getShippingProvider() {
		return shippingProvider;
	}


	
	/**
	 * Sets the shipping provider.
	 *
	 * @param shippingProvider
	 *            the new shipping provider
	 */
	public void setShippingProvider(ShippingProvider shippingProvider) {
		this.shippingProvider = shippingProvider;
	}


	
	/**
	 * Gets the warehouse material.
	 *
	 * @return the warehouse material
	 */
	public WarehouseMaterial getWarehouseMaterial() {
		return warehouseMaterial;
	}


	
	/**
	 * Sets the warehouse material.
	 *
	 * @param warehouseMaterial
	 *            the new warehouse material
	 */
	public void setWarehouseMaterial(WarehouseMaterial warehouseMaterial) {
		this.warehouseMaterial = warehouseMaterial;
	}


	
	/**
	 * Gets the list validations.
	 *
	 * @return the list validations
	 */
	public List<DetailError> getListValidations() {
		return listValidations;
	}


	
	/**
	 * Sets the list validations.
	 *
	 * @param listValidations
	 *            the new list validations
	 */
	public void setListValidations(List<DetailError> listValidations) {
		this.listValidations = listValidations;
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
	 * Gets the shipping id.
	 *
	 * @return the shipping id
	 */
	public Long getShippingId() {
		return shippingId;
	}
	
	/**
	 * Sets the shipping id.
	 *
	 * @param shippingId
	 *            the new shipping id
	 */
	public void setShippingId(Long shippingId) {
		this.shippingId = shippingId;
	}
	
	/**
	 * Gets the warehouse material loaded list.
	 *
	 * @return the warehouse material loaded list
	 */
	public WarehouseMaterialLoadedList getWarehouseMaterialLoadedList() {
		if(warehouseMaterialLoadedList != null && !warehouseMaterialLoadedList.getExclusiveInsertionActivaded()){
			
			if(warehouseMaterialLoadedList.getResultList().size() < getLoadedMaterials().size()){				
				warehouseMaterialLoadedList.setResultList(getLoadedMaterials());
			}
			
		}
		return warehouseMaterialLoadedList;
	}
	
	/**
	 * Sets the warehouse material loaded list.
	 *
	 * @param warehouseMaterialLoadedList
	 *            the new warehouse material loaded list
	 */
	public void setWarehouseMaterialLoadedList(WarehouseMaterialLoadedList warehouseMaterialLoadedList) {
		this.warehouseMaterialLoadedList = warehouseMaterialLoadedList;
	}

	
	/**
	 * Gets the shipping comment.
	 *
	 * @return the shipping comment
	 */
	public String getShippingComment() {
		return shippingComment;
	}

	
	/**
	 * Sets the shipping comment.
	 *
	 * @param shippingComment
	 *            the new shipping comment
	 */
	public void setShippingComment(String shippingComment) {
		this.shippingComment = shippingComment;
	}

	
	/**
	 * Gets the warehouse supervisor.
	 *
	 * @return the warehouse supervisor
	 */
	public Provider getWarehouseSupervisor() {
		return warehouseSupervisor;
	}

	
	/**
	 * Sets the warehouse supervisor.
	 *
	 * @param warehouseSupervisor
	 *            the new warehouse supervisor
	 */
	public void setWarehouseSupervisor(Provider warehouseSupervisor) {
		this.warehouseSupervisor = warehouseSupervisor;
	}

	
	/**
	 * Gets the list material.
	 *
	 * @return the list material
	 */
	public List<Material> getListMaterial() {
		return listMaterial;
	}

	
	/**
	 * Sets the list material.
	 *
	 * @param listMaterial
	 *            the new list material
	 */
	public void setListMaterial(List<Material> listMaterial) {
		this.listMaterial = listMaterial;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorEdit#edit()
	 */
	@Override
	public ResultMessage edit() throws BaseException {
		return null;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorEdit#validateEdit()
	 */
	@Override
	public void validateEdit() throws ValidationException {
		
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorEdit#preConfirmationEdit()
	 */
	@Override
	public String preConfirmationEdit() {
		return StringUtils.EMPTY;
	}


	/**
	 * Gets the warehouse material list.
	 *
	 * @return the warehouse material list
	 */
	public WarehouseMaterialFilteredList getWarehouseMaterialList() {
		return warehouseMaterialList;
	}

	/**
	 * Sets the warehouse material list.
	 *
	 * @param warehouseMaterialList
	 *            the new warehouse material list
	 */
	public void setWarehouseMaterialList(
			WarehouseMaterialFilteredList warehouseMaterialList) {
		this.warehouseMaterialList = warehouseMaterialList;
	}
	
	
	
	
}
