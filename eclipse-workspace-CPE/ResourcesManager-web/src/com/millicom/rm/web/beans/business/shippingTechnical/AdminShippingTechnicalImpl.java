/*
 * Classname: AdminShippingTechnicalImpl.java
 * @version 25/02/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.business.shippingTechnical;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import javax.faces.application.FacesMessage;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.math.NumberUtils;
import org.primefaces.context.RequestContext;

import com.millicom.rm.api.enums.EnumDataSync;
import com.millicom.rm.api.enums.EnumErrorType;
import com.millicom.rm.api.enums.EnumMaterialOwner;
import com.millicom.rm.api.enums.EnumMaterialStatus;
import com.millicom.rm.api.enums.EnumMaterialType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.sync.SyncParameterKey;
import com.millicom.rm.api.util.RMUtil;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.entity.business.Engineer;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.ShippingTechnician;
import com.millicom.rm.entity.business.WarehouseMaterial;
import com.millicom.rm.entity.sync.ServiceParamSync;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.business.IManagerWarehouseMaterialRemote;
import com.millicom.rm.interfaces.manager.sync.IManagerServiceParamSyncRemote;
import com.millicom.rm.web.beans.business.shippingProvider.WarehouseMaterialFilteredList;
import com.millicom.rm.web.beans.handler.HandlerEntityValues;
import com.millicom.rm.web.common.BehaviorClear;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorSearch;
import com.millicom.rm.web.common.ListDataModelFilterable;
import com.millicom.rm.web.util.FacesMessages;
import com.millicom.rm.web.util.FacesUtil;

/**
 * The Class AdminShippingTechnicalImpl.
 */
public class AdminShippingTechnicalImpl implements BehaviorGlobal, BehaviorClear, BehaviorSearch,
		Serializable {

	/**
	 * The Constant SEPARATOR.
	 */
	private static final String SEPARATOR = "-";

	/**
	 * The Constant MESSAGE_SUCCESS_SHIPPING_TECHNICIAN.
	 */
	private static final String MESSAGE_SUCCESS_SHIPPING_TECHNICIAN = "message.success.shippingTechnician";

	/**
	 * The Constant MESSAGE_ERROR_SHIPPING_TECHNICIAN.
	 */
	private static final String MESSAGE_ERROR_SHIPPING_TECHNICIAN = "message.error.shippingTechnician";

	/**
	 * The Constant MESSAGE_ERROR_QUANTITY_MATERIAL_SEND.
	 */
	private static final String MESSAGE_ERROR_QUANTITY_MATERIAL_SEND = "message.error.quantity.material.send";

	/**
	 * The Constant DATA_TABLE_ID.
	 */
	private static final String DATA_TABLE_ID = "formAdminShippingTechnical:tableAdminShippingTechcnical";

	/**
	 * The Constant FORM_ID.
	 */
	private static final String FORM_ID = "formAdminShippingTechnical";

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The Constant ID_FIELD_TECHNICIAN.
	 */
	private static final String ID_FIELD_TECHNICIAN = "formAdminShippingTechnical:technician";

	/**
	 * The provider.
	 */
	private Provider provider;

	/**
	 * The username.
	 */
	private String username;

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
	 * The list validations.
	 */
	private List<DetailError> listValidations;

	/**
	 * The Constant LOGGER.
	 */
	private static final RMLogger LOGGER = RMLoggerFactory.getLogger(AdminShippingTechnicalImpl.class);

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {

		username = RMUtil.getInstance().getUser();

		provider = HandlerLookupEjb.getProviderManager().getProviderByUserName(username);

		HandlerEntityValues handlerEntityValues = (HandlerEntityValues) FacesUtil.getBean(
				HandlerEntityValues.class, "handlerEntityValues");
		technicianList = new ArrayList<Engineer>();

		if (provider != null) {
			technicianList = (List<Engineer>) handlerEntityValues.getEngineerByProvider(provider);
		}
		warehouseMaterialList = new WarehouseMaterialFilteredList();
		search();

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

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	@Override
	public void cancel() throws BaseException {
		init();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		return search(null);
	}

	/**
	 * Search.
	 *
	 * @param tempList
	 *            the temp list
	 * @return the boolean
	 * @throws BaseException
	 *             the base exception
	 * @throws ValidationException
	 *             the validation exception
	 */
	private Boolean search(Map<Long, Long> tempList) throws BaseException, ValidationException {

		Boolean result = Boolean.FALSE;

		WarehouseMaterial cloneMaterial = new WarehouseMaterial();
		if (warehouseMaterialList.getObjNewRow() != null) {
			cloneMaterial = (WarehouseMaterial) warehouseMaterialList.getObjNewRow().clone();
		}
		initWareHouseMaterial(Boolean.TRUE);

		warehouseMaterial.setCode(cloneMaterial.getCode());
		warehouseMaterial.setType(cloneMaterial.getType());
		warehouseMaterial.setName(cloneMaterial.getName());
		warehouseMaterial.setDescription(cloneMaterial.getDescription());
		warehouseMaterial.setSerial(cloneMaterial.getSerial());
		warehouseMaterial.setAvailable(cloneMaterial.getAvailable());
		warehouseMaterial.setQuantity(cloneMaterial.getQuantity());

		List<EnumMaterialStatus> enumStatusList = new ArrayList<EnumMaterialStatus>();
		List<String> restrictions = new ArrayList<String>();
		Map<String, Object> queryParms = new HashMap<String, Object>();
		String alias = warehouseMaterialList.getAlias();

		String restriction = alias + ".materialStatus IN :MATERIAL_STATUS_LIST ";
		restrictions.add(restriction);

		queryParms.put("MATERIAL_STATUS_LIST", enumStatusList);

		enumStatusList.add(EnumMaterialStatus.ACCEPTED);
		enumStatusList.add(EnumMaterialStatus.RETURNED);

		warehouseMaterialList.populateQueryParams(warehouseMaterial, restrictions, queryParms, tempList);

		result = warehouseMaterialList.isEmptyResultList();

		return !result;
	}

	/**
	 * Inits the ware house material.
	 *
	 * @param isInit
	 *            the is init
	 */
	private void initWareHouseMaterial(Boolean isInit) {

		warehouseMaterial = new WarehouseMaterial();
		warehouseMaterial.setProviderOwner(provider);
		warehouseMaterial.setStatus(EnumStatus.ACTIVE);
		warehouseMaterial.setOwnerType(EnumMaterialOwner.PROVIDER);

		if (isInit) {
			warehouseMaterialList = new WarehouseMaterialFilteredList();
		} else {
			warehouseMaterialList = new WarehouseMaterialFilteredList(Boolean.TRUE);
		}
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
		warehouseMaterialList = new WarehouseMaterialFilteredList(Boolean.TRUE);
		warehouseMaterialList.initExclusiveInsertion();
		listValidations = new ArrayList<DetailError>();
	}

	/**
	 * Send shipping.
	 *
	 * @throws BaseException
	 *             the base exception
	 */
	public void sendShipping() throws BaseException {

		LOGGER.debug("Start shipping material to technician");

		//Materiales seleccionados
		List<WarehouseMaterial> materialToSendList = warehouseMaterialList.getListSelected();

		// Material list to send
		List<WarehouseMaterial> sendList = new ArrayList<WarehouseMaterial>();
		// Material list to update in warehouse
		List<WarehouseMaterial> updateList = new ArrayList<WarehouseMaterial>();

		//Validacion de los stock
		Integer totalErrors = validateShipping(materialToSendList);

		if (totalErrors.compareTo(NumberUtils.INTEGER_ZERO) > 0) {

			FacesMessages.printMessageBundle(null, MESSAGE_ERROR_QUANTITY_MATERIAL_SEND,
					FacesMessage.SEVERITY_ERROR, totalErrors);
			warehouseMaterialList.refreshIvalidData();
			ListDataModelFilterable.clearAllFiltersAndUpdateTable(DATA_TABLE_ID);

			return;
		}

		Map<Long, Long> preselectStock = getPreselectStock(materialToSendList);	
		String idTechnician = String.valueOf(technicianSelected.getId());

		try {

			for (WarehouseMaterial warehouseMaterial : materialToSendList) {

				if (warehouseMaterial.getQuantity() != null) {

					String uuidToSend = generateExternalRefId(idTechnician, warehouseMaterial);

					// Subtract quantity to available
					if (EnumMaterialType.NO_SERIAL.equals(warehouseMaterial.getType())) {
						warehouseMaterial.setAvailable(warehouseMaterial.getAvailable()
								- warehouseMaterial.getQuantity());
					} else {
						warehouseMaterial.setStatus(EnumStatus.INACTIVE);
					}

					WarehouseMaterial tmp = cloneMaterial(warehouseMaterial, uuidToSend);
					sendList.add(tmp);

					// Update available quantity in provider warehouse
					warehouseMaterial.setQuantity(null);
					warehouseMaterial.setMaterialStatus(EnumMaterialStatus.ACCEPTED);
					updateList.add(warehouseMaterial);

				}
			}
		} catch (Exception e1) {
			LOGGER.error("Error on build list to send "+e1.getMessage(), e1);

			FacesMessages.printMessageBundle(null, MESSAGE_ERROR_SHIPPING_TECHNICIAN,
					FacesMessage.SEVERITY_ERROR, e1.getMessage());
			search();

			return;

		} finally {
			RequestContext.getCurrentInstance().update(FORM_ID);
		}

		LOGGER.debug("Start new row shipping material to technician");

		ShippingTechnician shippingTechnician = newShippingTechnicianRow();

		try {

			LOGGER.debug("Start sync shipping material to technician");
			// Sending shipping
			getWareHouseMaterialBean().sentShippingToTechnician(
					buildParameters(sendList, updateList, shippingTechnician));


			init();

			// result message
			FacesMessages.printMessageBundle(null, MESSAGE_SUCCESS_SHIPPING_TECHNICIAN,
					FacesMessage.SEVERITY_INFO);
			search();

		} catch (BasePersistenceException e) {
			LOGGER.error("Error sending shipping to technician " + e.getMessage(), e);

			if(StringUtils.isNotEmpty(e.getMessageCode())){

				FacesMessages.printMessageBundle(null, e.getMessageCode(),
						FacesMessage.SEVERITY_WARN, e.getMessage());

			} else {
				FacesMessages.printMessageBundle(null, MESSAGE_ERROR_SHIPPING_TECHNICIAN,
						FacesMessage.SEVERITY_ERROR, e.getMessage());					
			}


			search(preselectStock);

		} catch (BaseException e) {
			
			LOGGER.error("Error sending shipping to technician " + e.getMessage(), e);
			FacesMessages.printMessageBundle(null, MESSAGE_ERROR_SHIPPING_TECHNICIAN,
					FacesMessage.SEVERITY_ERROR, e.getMessage());
			search();

		} catch (Exception e) {

			LOGGER.error("Error sending shipping to technician " + e.getMessage(), e);
			FacesMessages.printMessageBundle(null, MESSAGE_ERROR_SHIPPING_TECHNICIAN,
					FacesMessage.SEVERITY_ERROR, e.getMessage());
			search();

		} finally {
			RequestContext.getCurrentInstance().update(FORM_ID);
			ListDataModelFilterable.clearAllFiltersAndUpdateTable(DATA_TABLE_ID);

			LOGGER.debug("End shipping material to technician");
		}

	}

	/**
	 * New shipping technician row.
	 *
	 * @return the shipping technician
	 */
	private ShippingTechnician newShippingTechnicianRow() {
		// Shipping register
		ShippingTechnician shippingTechnician = new ShippingTechnician();
		shippingTechnician.setDateShipping(new Date());
		shippingTechnician.setTechnician(technicianSelected);
		shippingTechnician.setWarehouseSupervisor(provider);
		shippingTechnician.setUserNameProvider(username);
		return shippingTechnician;
	}

	/**
	 * Clone material.
	 *
	 * @param warehouseMaterial
	 *            the warehouse material
	 * @param uuidToSend
	 *            the uuid to send
	 * @return the warehouse material
	 */
	private WarehouseMaterial cloneMaterial(WarehouseMaterial warehouseMaterial, String uuidToSend) {
		//TODO reutilizar el clone de WarehouseMaterial

		// Temporal variable
		WarehouseMaterial tmp = warehouseMaterial;
		tmp = new WarehouseMaterial();
		tmp.setCode(warehouseMaterial.getCode());
		tmp.setName(warehouseMaterial.getName());
		tmp.setDescription(warehouseMaterial.getDescription());
		tmp.setType(warehouseMaterial.getType());
		tmp.setSerial(warehouseMaterial.getSerial());
		tmp.setMeasure(warehouseMaterial.getMeasure());
		tmp.setAvailable(warehouseMaterial.getQuantity());
		tmp.setMaterialTypeCategory(warehouseMaterial.getMaterialTypeCategory());
		tmp.setIdentifier_1(warehouseMaterial.getIdentifier_1());
		tmp.setIdentifier_2(warehouseMaterial.getIdentifier_2());
		tmp.setIdentifier_3(warehouseMaterial.getIdentifier_3());
		tmp.setIdentifier_4(warehouseMaterial.getIdentifier_4());
		tmp.setIdentifier_5(warehouseMaterial.getIdentifier_5());
		tmp.setIdentifier_6(warehouseMaterial.getIdentifier_6());
		tmp.setIdentifier_7(warehouseMaterial.getIdentifier_7());
		tmp.setIdentifier_8(warehouseMaterial.getIdentifier_8());
		tmp.setIdentifier_9(warehouseMaterial.getIdentifier_9());

		// Updating material status
		tmp.setMaterialStatus(EnumMaterialStatus.ACCEPTED);
		tmp.setOwnerType(EnumMaterialOwner.TECHNICIAN);
		tmp.setStatus(EnumStatus.ACTIVE);
		tmp.setSupervisorOwner(warehouseMaterial.getSupervisorOwner());
		tmp.setProviderOwner(provider);
		tmp.setTechnicianOwner(technicianSelected);

		tmp.setExternalRefId(uuidToSend);
		return tmp;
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
	 * Generate external ref id.
	 *
	 * @param idTechnician
	 *            the id technician
	 * @param warehouseMaterial
	 *            the warehouse material
	 * @return the string
	 */
	private String generateExternalRefId(String idTechnician, WarehouseMaterial warehouseMaterial) {
		
		StringBuilder uuid = new StringBuilder(idTechnician).append(SEPARATOR)
				.append(warehouseMaterial.getCode()).append(SEPARATOR)
				.append(Calendar.getInstance().getTimeInMillis())
				.append(UUID.randomUUID().toString());
		
		String uuidToSend = uuid.toString();
		return uuidToSend;
	}

	/**
	 * Validate shipping.
	 *
	 * @param materialToSendList
	 *            the material to send list
	 * @return the integer
	 * @throws BaseException
	 *             the base exception
	 * @throws ValidationException
	 *             the validation exception
	 */
	public Integer validateShipping(List<WarehouseMaterial> materialToSendList) throws BaseException, ValidationException {
		
		Integer totalErrors = NumberUtils.INTEGER_ZERO;
		
		listValidations = new ArrayList<DetailError>();
		
		if (technicianSelected != null && technicianSelected.getId() != null) {
			
			for (WarehouseMaterial warehouseMaterial : materialToSendList) {
				
				if(EnumMaterialType.SERIAL.equals(warehouseMaterial.getType())){
					
					warehouseMaterial.setQuantity(NumberUtils.LONG_ONE);
					
				} else if(warehouseMaterial.getQuantity() == null 
						|| warehouseMaterial.getQuantity().compareTo(NumberUtils.LONG_ONE) < 0
						|| warehouseMaterial.getQuantity().compareTo(warehouseMaterial.getAvailable()) > 0) {
					
					warehouseMaterial.setInvalidAvalaible(Boolean.TRUE);
					totalErrors++;
				} else {
					//Se limpia los que son validos
					warehouseMaterial.setInvalidAvalaible(null);
				}

			}
		} else {
			DetailError errorDetail = new DetailError();
			errorDetail.setErrorType(EnumErrorType.REQUIRED_FIELD);
			errorDetail.setHiddenGlobalMessage(Boolean.FALSE);
			errorDetail.setIdFieldError(ID_FIELD_TECHNICIAN);
			listValidations.add(errorDetail);
			throw new ValidationException(listValidations);
		}

		return totalErrors;
	}

	/**
	 * Builds the parameters.
	 *
	 * @param sendList
	 *            the send list
	 * @param updateList
	 *            the update list
	 * @param shippingTechnician
	 *            the shipping technician
	 * @return the map
	 * @throws BaseException
	 *             the base exception
	 */
	private Map<String, Object> buildParameters(List<WarehouseMaterial> sendList,
			List<WarehouseMaterial> updateList, ShippingTechnician shippingTechnician) throws BaseException {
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

			parameters.put(SyncParameterKey.TECHNICIAN_SHIPPING_SEND_LIST, sendList);
			parameters.put(SyncParameterKey.TECHNICIAN_SHIPPING_UPDATE_LIST, updateList);
			parameters.put(SyncParameterKey.TECHNICIAN_SHIPPING_ENTITY, shippingTechnician);

		} catch (BasePersistenceException e) {
			LOGGER.error("Error al getting shipping to techncian service parameters " + e.getMessage(), e);
			throw e;
		}

		return parameters;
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
}
