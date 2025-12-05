/*
 * Classname: AdminShippingContractorImpl
 * @version 3.4.1 3/08/2016
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.business.shippingContractor;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.faces.application.FacesMessage;

import org.primefaces.context.RequestContext;

import com.millicom.rm.api.enums.EnumMaterialOwner;
import com.millicom.rm.api.enums.EnumMaterialStatus;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.RMUtil;
import com.millicom.rm.api.web.DataSortField;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.ShippingProvider;
import com.millicom.rm.entity.business.WarehouseMaterial;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.web.beans.business.shippingProvider.WarehouseMaterialFilteredList;
import com.millicom.rm.web.common.BehaviorClear;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorSearch;
import com.millicom.rm.web.common.ListDataModelFilterable;
import com.millicom.rm.web.mail.EmailSender;
import com.millicom.rm.web.util.FacesMessages;
import com.millicom.rm.web.util.FacesUtil;


/**
 * The Class AdminShippingContractorImpl.
 */
public class AdminShippingContractorImpl implements BehaviorGlobal, BehaviorClear, BehaviorSearch, Serializable {
	
	
	private static final String DATA_TABLE_ID = "formAdminMaterial:tableAdminMaterial";

	/**
	 * The Constant CURRENT_PROVIDER.
	 */
	private static final String CURRENT_PROVIDER = "CURRENT_PROVIDER";

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = -5167413313821697934L;

	/**
	 * The current provider.
	 */
	private Provider currentProvider;
	
	/**
	 * The shipping provider list.
	 */
	private ShippingProviderFilterableList shippingProviderList;
	
	/**
	 * The selected shipping.
	 */
	private ShippingProvider selectedShipping;
	
	/**
	 * The warehouse material list.
	 */
	private WarehouseMaterialFilteredList warehouseMaterialList;

	
	/**
	 * The shipping sort fields.
	 */
	private List<DataSortField> SHIPPING_SORT_FIELDS = Collections.singletonList(new DataSortField("id", true));
	

	/**
	 * The Constant LOGGER.
	 */
	private static final RMLogger LOGGER = RMLoggerFactory.getLogger(AdminShippingContractorImpl.class);
	
	/**
	 * The comment.
	 */
	private String comment;
	

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {

		
		currentProvider = (Provider)FacesUtil.getSessionVariable(CURRENT_PROVIDER);
		
		if(currentProvider == null){
			String userName = RMUtil.getInstance().getUser();
			currentProvider = HandlerLookupEjb.getProviderManager().getProviderByUserName(userName);
			
			if(currentProvider == null){
				FacesMessages.printMessageBundle(null, "message.error.shippingcontractor.provider",
						FacesMessage.SEVERITY_ERROR, userName);
				
				RequestContext.getCurrentInstance().update(":formAdminMaterial");
				
				return;
			} else {
				FacesUtil.setVariableSesion(CURRENT_PROVIDER, currentProvider);
			}
		}
		
		
		ShippingProvider shipping = new ShippingProvider();
		buildDefaultShippingModel(shipping);
		
	}
	

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {
		ShippingProvider shipping = (ShippingProvider)shippingProviderList.getObjNewRow().clone();
		buildDefaultShippingModel(shipping);
		
		return !shippingProviderList.isEmptyResultList();
	}


	/**
	 * Builds the default shipping model.
	 *
	 * @param shipping the shipping
	 */
	private void buildDefaultShippingModel(ShippingProvider shipping) {
		shipping.setStatus(EnumStatus.ACTIVE);
		shipping.setProviderContractor(currentProvider);
		shippingProviderList = new ShippingProviderFilterableList();
		
		String alias = shippingProviderList.getAlias();
		
		String restriccion = " EXISTS (SELECT wm FROM ShippingContractWarehouseMaterial s JOIN s.warehouseMaterial wm "
				+ "WHERE s.shippingProvider.id = "+alias+".id AND wm.materialStatus = :MATERIAL_STATUS AND wm.status = :STATUS AND s.rejectComment IS NULL ) ";
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("MATERIAL_STATUS", EnumMaterialStatus.PENDING);
		params.put("STATUS", EnumStatus.ACTIVE);
		
		shippingProviderList.populateQueryParams(shipping, Collections.singletonList(restriccion), params);
		shippingProviderList.setSortFields(SHIPPING_SORT_FIELDS);
	}
	
	/**
	 * Accept.
	 */
	public void accept(){
		try {
			
			List<WarehouseMaterial> warehouseMaterialsSeleted = warehouseMaterialList.getListSelected();
			
			if(warehouseMaterialsSeleted != null && warehouseMaterialsSeleted.isEmpty()){
				warehouseMaterialList.getFullResultCount();
				warehouseMaterialsSeleted = warehouseMaterialList.getResultList();
			}
			
			HandlerLookupEjb.getWarehouseMaterial().acceptWarehouseMaterialContractor(warehouseMaterialsSeleted, 
					currentProvider, selectedShipping, comment);
			
			
			FacesMessages.printMessageBundle(null, "message.success.materials.accept",
					FacesMessage.SEVERITY_INFO);
			
		} catch (BasePersistenceException e) {
			
			LOGGER.error("Error al aceptar materiales contratista "+e.getMessage(), e);
			FacesMessages.printMessageBundle(null, "message.error.accept",
					FacesMessage.SEVERITY_ERROR, e.getMessage());
			
			return;
		}
		
		try {
			
			String subject = MessagesProperties.getProperty("message.subject.accepted.email",
					currentProvider.getName());
			String currentDate = new SimpleDateFormat("dd/MM/yyyy").format(new Date());
			String textEmail = MessagesProperties.getProperty("message.text.accepted.email",
					currentProvider.getName(), selectedShipping.getId(),
					currentDate, comment);
			String recipients = selectedShipping.getWarehouseSupervisor().getEmail();
			
			EmailSender.sendAsyncMail(subject, textEmail, recipients);
			
		} catch (Exception e) {
			
			LOGGER.error("Error al enviar el correo de aceptación "+e.getMessage(), e);
			FacesMessages.printMessageBundle(null, "message.error.sendmail",
					FacesMessage.SEVERITY_WARN, e.getMessage());
		}
		
		ShippingProvider shipping = new ShippingProvider();
		buildDefaultShippingModel(shipping);
		searchMaterialsShipping();
		ListDataModelFilterable.clearAllFiltersAndUpdateTable(DATA_TABLE_ID);
	}
	
	/**
	 * Reject.
	 */
	public void reject(){
		try {
			
			List<WarehouseMaterial> warehouseMaterialsSeleted = warehouseMaterialList.getListSelected();
			
			if(warehouseMaterialsSeleted != null && warehouseMaterialsSeleted.isEmpty()){
				warehouseMaterialList.getFullResultCount();
				warehouseMaterialsSeleted = warehouseMaterialList.getResultList();
			}
			
			HandlerLookupEjb.getWarehouseMaterial().rejectWarehouseMaterialContractor(warehouseMaterialsSeleted, 
					selectedShipping, comment);
			
			
			FacesMessages.printMessageBundle(null, "message.success.materials.reject",
					FacesMessage.SEVERITY_INFO);
			
		} catch (BasePersistenceException e) {
			LOGGER.error("Error al rechazar materiales contratista "+e.getMessage(), e);
			FacesMessages.printMessageBundle(null, "message.error.reject",
					FacesMessage.SEVERITY_ERROR, e.getMessage());
			
			return;
		} 
		
		try {
			
			String subject = MessagesProperties.getProperty("message.subject.reject.email",
					currentProvider.getName());
			String currentDate = new SimpleDateFormat("dd/MM/yyyy").format(new Date());
			String text = MessagesProperties.getProperty("message.text.reject.email",
					currentProvider.getName(), selectedShipping.getId(),
					currentDate, comment);
			String recipients = selectedShipping.getWarehouseSupervisor().getEmail();
			
			EmailSender.sendAsyncMail(subject, text, recipients);
			
		} catch (Exception e) {
			
			LOGGER.error("Error al enviar el correo de aceptación "+e.getMessage(), e);
			FacesMessages.printMessageBundle(null, "message.error.sendmail",
					FacesMessage.SEVERITY_WARN, e.getMessage());
		}
		
		ShippingProvider shipping = new ShippingProvider();
		buildDefaultShippingModel(shipping);
		searchMaterialsShipping();
		
		ListDataModelFilterable.clearAllFiltersAndUpdateTable(DATA_TABLE_ID);
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear() throws BaseException {
		shippingProviderList.initExclusiveInsertion();
	}


	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	@Override
	public void cancel() throws BaseException {
		init();
	}
	
	
	/**
	 * Gets the selected shipping.
	 *
	 * @return the selected shipping
	 */
	public ShippingProvider getSelectedShipping() {
		return selectedShipping;
	}


	
	/**
	 * Sets the selected shipping.
	 *
	 * @param selectedShipping the new selected shipping
	 */
	public void setSelectedShipping(ShippingProvider selectedShipping) {
		this.selectedShipping = selectedShipping;
	}
	
	
	/**
	 * Search materials shipping.
	 */
	public void searchMaterialsShipping(){
		
		WarehouseMaterial material = new WarehouseMaterial();
		material.setStatus(EnumStatus.ACTIVE);
		material.setMaterialStatus(EnumMaterialStatus.PENDING);
		material.setOwnerType(EnumMaterialOwner.WAREHOUSE_SUPERVISOR);
		
		String alias = new WarehouseMaterialFilteredList().getAlias();
		
		String restriccion = alias+".id IN (SELECT wm.id FROM ShippingContractWarehouseMaterial s JOIN s.warehouseMaterial wm WHERE s.shippingProvider.id = :ID_SHIPPING AND s.rejectComment IS NULL) ";
		Map<String, Object> params = Collections.singletonMap("ID_SHIPPING", (Object)selectedShipping.getId());
		
		warehouseMaterialList = new WarehouseMaterialFilteredList();
		warehouseMaterialList.populateQueryParams(material, Collections.singletonList(restriccion), params);
		comment = null;
		
	}


	/**
	 * Gets the shipping provider list.
	 *
	 * @return the shipping provider list
	 */
	public ShippingProviderFilterableList getShippingProviderList() {
		return shippingProviderList;
	}


	
	/**
	 * Sets the shipping provider list.
	 *
	 * @param shippingProviderList the new shipping provider list
	 */
	public void setShippingProviderList(ShippingProviderFilterableList shippingProviderList) {
		this.shippingProviderList = shippingProviderList;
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
	 * @param warehouseMaterialList the new warehouse material list
	 */
	public void setWarehouseMaterialList(WarehouseMaterialFilteredList warehouseMaterialList) {
		this.warehouseMaterialList = warehouseMaterialList;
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
	 * @param comment the new comment
	 */
	public void setComment(String comment) {
		this.comment = comment;
	}


	
	/**
	 * Gets the current provider.
	 *
	 * @return the current provider
	 */
	public Provider getCurrentProvider() {
		return currentProvider;
	}


	
	/**
	 * Sets the current provider.
	 *
	 * @param currentProvider the new current provider
	 */
	public void setCurrentProvider(Provider currentProvider) {
		this.currentProvider = currentProvider;
	}
	

}
