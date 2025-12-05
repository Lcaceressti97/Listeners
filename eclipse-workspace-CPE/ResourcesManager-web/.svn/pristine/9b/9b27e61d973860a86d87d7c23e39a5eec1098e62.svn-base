/*
 * Classname: AdminViewShippingImpl.java
 * @version 21/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.business.viewShipping;

import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.faces.application.FacesMessage;
import javax.faces.event.ActionEvent;

import org.apache.commons.io.FilenameUtils;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.DualListModel;

import com.millicom.rm.api.enums.EnumAttachmentType;
import com.millicom.rm.api.enums.EnumProviderType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.CollectionUtil;
import com.millicom.rm.api.util.RMUtil;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.entity.business.Engineer;
import com.millicom.rm.entity.business.Provider;
import com.millicom.rm.entity.business.ShippingContractWarehouseMaterial;
import com.millicom.rm.entity.business.ShippingProvider;
import com.millicom.rm.entity.business.ShippingTechnician;
import com.millicom.rm.entity.business.ShippingTechnicianMaterial;
import com.millicom.rm.entity.business.WarehouseMaterial;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.web.beans.business.viewShipping.pdf.PdfFactory;
import com.millicom.rm.web.common.BehaviorClear;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorSearch;
import com.millicom.rm.web.common.ListDataModelFilterable;
import com.millicom.rm.web.util.FacesMessages;
import com.millicom.rm.web.util.FacesUtil;
import com.millicom.rm.web.util.SessionVariable;

import net.sf.jasperreports.engine.JRException;

/**
 * The Class AdminViewShippingImpl.
 */
public class AdminViewShippingImpl implements BehaviorGlobal, BehaviorClear, BehaviorSearch, Serializable {

	/**
	 * The Constant FIELD_ORDER_PROVIDER_NAME.
	 */
	private static final String FIELD_ORDER_PROVIDER_NAME = "name";

	/**
	 * The Constant CLEAR_FILTERS_PROVIDER.
	 */
	private static final String CLEAR_FILTERS_PROVIDER = "PF('tableViewShipping').clearFilters()";

	/**
	 * The Constant CLEAR_FILTERS_TECHNICIAN.
	 */
	private static final String CLEAR_FILTERS_TECHNICIAN = "PF('tableViewShippingTechnician').clearFilters()";

	/**
	 * The Constant DATA_TABLE_PROVIDER_DETAILS_ID.
	 */
	private static final String DATA_TABLE_PROVIDER_DETAILS_ID = "formViewShipping:tableViewShippingTechnician";

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The warehouse material.
	 */
	private WarehouseMaterial warehouseMaterial;

	/**
	 * The shipping technician.
	 */
	private ShippingTechnician shippingTechnician;

	/**
	 * The shipping provider.
	 */
	private ShippingProvider shippingProvider;

	/**
	 * The technician shiping list.
	 */
	private ViewTechnicianShippingList technicianShipingList;

	/**
	 * The provider shiping list.
	 */
	private ViewProviderShippingList providerShipingList;

	/**
	 * The engineer dual list.
	 */
	private DualListModel<Engineer> engineerDualList;

	/**
	 * The provider list.
	 */
	private List<Provider> providerList;

	/**
	 * The provider selected.
	 */
	private Provider providerSelected;

	/**
	 * The list validations.
	 */
	private List<DetailError> listValidations;

	/**
	 * The initial date.
	 */
	private Date initialDate;

	/**
	 * The final date.
	 */
	private Date finalDate;

	/**
	 * The shipping provider detail list.
	 */
	private ViewShippingProviderDetailList shippingProviderDetailList;

	/**
	 * The shipping technician detail list.
	 */
	private ViewShippingTechnicianDetailList shippingTechnicianDetailList;

	/**
	 * The view technician detail.
	 */
	private Boolean viewTechnicianDetail;

	/**
	 * The shipping technician selected.
	 */
	private ShippingTechnician shippingTechnicianSelected;

	/**
	 * The shipping provider selected.
	 */
	private ShippingProvider shippingProviderSelected;

	/**
	 * The is provider shipping select.
	 */
	private Boolean isProviderShippingSelect;

	/**
	 * The download pdf.
	 */
	private DefaultStreamedContent downloadPdf;

	/**
	 * The Constant LOGGER.
	 */
	private static final RMLogger LOGGER = RMLoggerFactory.getLogger(AdminViewShippingImpl.class);

	/**
	 * The Constant DATA_TABLE_TECHNICIAN_DETAILS_ID.
	 */
	private static final String DATA_TABLE_TECHNICIAN_DETAILS_ID = "formViewShipping:tableViewShippingTechnicianDetail";

	/**
	 * The Constant DATA_TABLE_TECHNICIAN_ID.
	 */
	private static final String DATA_TABLE_TECHNICIAN_ID = "formViewShipping:tableViewShippingTechnician";

	/**
	 * The Constant DATA_TABLE_PROVIDER_ID.
	 */
	private static final String DATA_TABLE_PROVIDER_ID = "formViewShipping:tableViewShipping";

	/*
	 * The providerType
	 */
	/**
	 * The provider type.
	 */
	private EnumProviderType providerType;

	/*
	 * The userProvider
	 */
	/**
	 * The user provider.
	 */
	private Provider userProvider;

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	@SuppressWarnings("unchecked")
	public void init() throws BaseException {

		providerList = new ArrayList<Provider>();

		warehouseMaterial = new WarehouseMaterial();
		initViewShippingFields();
		clearList();

		engineerDualList = new DualListModel<Engineer>(new ArrayList<Engineer>(), new ArrayList<Engineer>());

		listValidations = new ArrayList<DetailError>();

		/***/
		providerType = (EnumProviderType) FacesUtil.getSessionVariable(SessionVariable.USER_PROVIDER_TYPE);
		userProvider = ((User) FacesUtil.getSessionVariable(SessionVariable.USER_LOGGED)).getProvider();
		List<Provider> sessionProviderList = (List<Provider>) FacesUtil
				.getSessionVariable(SessionVariable.USER_PROVIDERS);

		// Load providers for supervisor in case
		switch (providerType) {
		case NONE:
			providerList = HandlerLookupEjb.getProviderManager()
					.getOrderedActiveCompleteList(FIELD_ORDER_PROVIDER_NAME);
			break;
		case SUPERVISOR_GLOBAL:
		case SUPERVISOR:
			CollectionUtil.addAllIfNotNull(providerList, sessionProviderList);
		case PROVIDER:
			providerList.add(userProvider);
			break;
		}

	}

	/**
	 * Charge technical list.
	 */
	public void chargeTechnicalList() {

		try {
			if (providerSelected != null) {
				List<Engineer> engineerList = HandlerLookupEjb.getEngineerManager()
						.getEngineersByProvider(providerSelected);

				engineerDualList = new DualListModel<Engineer>(engineerList, new ArrayList<Engineer>());
			} else {
				engineerDualList = new DualListModel<Engineer>(new ArrayList<Engineer>(), new ArrayList<Engineer>());
			}

		} catch (BasePersistenceException e) {
			LOGGER.error("Error getting the Engineer by its provider", e);
		} catch (Exception e) {
			LOGGER.error("Error getting the Engineer by its provider", e);
		}
	}

	/**
	 * View detail shipping provider.
	 */
	public void viewDetailShippingProvider() {
		shippingTechnicianSelected = null;
		isProviderShippingSelect = Boolean.TRUE;
		viewDetail(shippingProviderSelected, null);

		ListDataModelFilterable.clearAllFiltersAndUpdateTable(DATA_TABLE_PROVIDER_DETAILS_ID);
	}

	/**
	 * View detail shipping technician.
	 */
	public void viewDetailShippingTechnician() {
		shippingProviderSelected = null;
		isProviderShippingSelect = Boolean.FALSE;
		viewDetail(null, shippingTechnicianSelected);

		ListDataModelFilterable.clearAllFiltersAndUpdateTable(DATA_TABLE_TECHNICIAN_DETAILS_ID);
	}

	/**
	 * The list provider to pdf.
	 */
	private List<ShippingContractWarehouseMaterial> listProviderToPdf;

	/**
	 * The list tecnician to pdf.
	 */
	private List<ShippingTechnicianMaterial> listTecnicianToPdf;

	/**
	 * View detail.
	 *
	 * @param shippingProvider
	 *            the shipping provider
	 * @param shippingTechnician
	 *            the shipping technician
	 */
	private void viewDetail(ShippingProvider shippingProvider, ShippingTechnician shippingTechnician) {

		if (shippingProvider != null) {

			shippingProviderDetailList = new ViewShippingProviderDetailList(Boolean.TRUE);

			viewTechnicianDetail = Boolean.FALSE;
			ShippingContractWarehouseMaterial shippingContractWarehouseMaterialDetail = new ShippingContractWarehouseMaterial();
			shippingContractWarehouseMaterialDetail.setStatus(EnumStatus.ACTIVE);
			shippingContractWarehouseMaterialDetail.setShippingProvider(shippingProvider);

			shippingProviderDetailList.populateQueryParams(shippingContractWarehouseMaterialDetail);

			if (shippingProviderDetailList.isEmptyResultList()) {
				shippingProviderDetailList = new ViewShippingProviderDetailList(Boolean.FALSE);
			} else {
				listProviderToPdf = shippingProviderDetailList.getResultFullList();
			}

		} else {

			shippingTechnicianDetailList = new ViewShippingTechnicianDetailList(Boolean.TRUE);

			viewTechnicianDetail = Boolean.TRUE;

			ShippingTechnicianMaterial shippingTechnicianMaterial = new ShippingTechnicianMaterial();
			shippingTechnicianMaterial.setStatus(EnumStatus.ACTIVE);
			shippingTechnicianMaterial.setShippingTechnician(shippingTechnician);

			shippingTechnicianDetailList.populateQueryParams(shippingTechnicianMaterial);

			if (shippingTechnicianDetailList.isEmptyResultList()) {
				shippingTechnicianDetailList = new ViewShippingTechnicianDetailList(Boolean.FALSE);
			} else {
				listTecnicianToPdf = shippingTechnicianDetailList.getResultFullList();
			}
		}
	}

	/**
	 * Export to pdf.
	 *
	 * @param event
	 *            the event
	 */
	public void exportToPdf(ActionEvent event) {
		InputStream generatePdf = null;

		try {
			String userName = RMUtil.getInstance().getUser();

			if (isProviderShippingSelect) {

				generatePdf = PdfFactory.generatePdf(shippingProviderSelected, listProviderToPdf, userName);
				downloadPdf = new DefaultStreamedContent(generatePdf, EnumAttachmentType.PDF.getMimeType(),
						"Provider_Shipping_" + shippingProviderSelected.getId() + FilenameUtils.EXTENSION_SEPARATOR_STR
								+ EnumAttachmentType.PDF.getExtension());
			} else {
				generatePdf = PdfFactory.generatePdf(shippingTechnicianSelected, listTecnicianToPdf, userName);
				downloadPdf = new DefaultStreamedContent(generatePdf, EnumAttachmentType.PDF.getMimeType(),
						"Technician_Shipping_" + shippingTechnicianSelected.getId()
								+ FilenameUtils.EXTENSION_SEPARATOR_STR + EnumAttachmentType.PDF.getExtension());
			}
		} catch (JRException e) {
			LOGGER.error("Error on generate PDF ", e);
		} catch (IOException e) {
			LOGGER.error("Error on generate PDF ", e);
		} finally {
			closeResource(generatePdf);
		}
	}

	/**
	 * Close resource.
	 *
	 * @param generatePdf
	 *            the generate pdf
	 */
	private void closeResource(InputStream generatePdf) {
		if (generatePdf == null) {
			return;
		}
		try {
			generatePdf.close();
		} catch (IOException e) {
			LOGGER.error("Error on close resource " + e.getMessage(), e);
		}
	}

	/**
	 * Gets the download.
	 *
	 * @return the download
	 */
	public DefaultStreamedContent getDownloadPdf() {
		return downloadPdf;
	}

	/**
	 * Sets the download.
	 *
	 * @param downloadPdf
	 *            the new download
	 */
	public void setDownloadPdf(DefaultStreamedContent downloadPdf) {
		this.downloadPdf = downloadPdf;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	/**
	 * Cancel.
	 *
	 * @throws BaseException
	 *             the base exception
	 */
	@Override
	public void cancel() throws BaseException {
		init();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSearch#search()
	 */
	/**
	 * Search.
	 *
	 * @return the boolean
	 * @throws BaseException
	 *             the base exception
	 * @throws ValidationException
	 *             the validation exception
	 */
	@Override
	public Boolean search() throws BaseException, ValidationException {

		Boolean result = Boolean.FALSE;

		if (providerSelected != null) {

			initViewShippingFields();
			clearList();

			String alias = "";
			String restriction = "";
			String dateRestiction = "";
			Boolean dateSelected = Boolean.FALSE;
			List<String> restrictions = new ArrayList<String>();
			Map<String, Object> params = new HashMap<String, Object>();
			params.put("STATUS", EnumStatus.ACTIVE);

			if (initialDate != null && finalDate != null) {
				if (!validateDateRange()) {
					return Boolean.TRUE;
				} else {
					dateSelected = Boolean.TRUE;
				}
			} else if (initialDate != null || finalDate != null) {
				return Boolean.TRUE;
			}

			if (engineerDualList.getTarget() != null && !engineerDualList.getTarget().isEmpty()) {

				technicianShipingList = new ViewTechnicianShippingList(Boolean.TRUE);
				alias = technicianShipingList.getAlias();
				List<Long> engineerSelectedList = new ArrayList<Long>();

				for (Engineer engineer : engineerDualList.getTarget()) {
					engineerSelectedList.add(engineer.getId());
				}

				if (dateSelected) {

					dateRestiction = alias + ".dateShipping BETWEEN :INITIAL_DATE AND :FINAL_DATE ";
					restrictions.add(dateRestiction);
					params.put("INITIAL_DATE", initialDate);
					params.put("FINAL_DATE", finalDate);
				}

				String engineerRestriction = alias + ".technician.id IN :ENGINEER_LIST ";
				restrictions.add(engineerRestriction);
				params.put("ENGINEER_LIST", engineerSelectedList);

				restriction = " EXISTS (SELECT wm FROM ShippingTechnicianMaterial s JOIN s.warehouseMaterial wm "
						+ "WHERE s.shippingTechnician.id = " + alias + ".id ) ";
				restrictions.add(restriction);

				technicianShipingList.populateQueryParams(shippingTechnician, restrictions, params);
				result = technicianShipingList.isEmptyResultList();

				if (result) {
					technicianShipingList = new ViewTechnicianShippingList(Boolean.FALSE);
				}

			} else {
				providerShipingList = new ViewProviderShippingList(Boolean.TRUE);

				shippingProvider.setProviderContractor(providerSelected);
				alias = providerShipingList.getAlias();

				if (dateSelected) {

					dateRestiction = alias + ".dateShipping BETWEEN :INITIAL_DATE AND :FINAL_DATE ";
					restrictions.add(dateRestiction);
					params.put("INITIAL_DATE", initialDate);
					params.put("FINAL_DATE", finalDate);
				}

				restriction = " EXISTS (SELECT wm FROM ShippingContractWarehouseMaterial s JOIN s.warehouseMaterial wm "
						+ "WHERE s.shippingProvider.id = " + alias + ".id)";
				restrictions.add(restriction);

				providerShipingList.populateQueryParams(shippingProvider, restrictions, params);
				result = providerShipingList.isEmptyResultList();
				if (result) {
					providerShipingList = new ViewProviderShippingList(Boolean.FALSE);
				}
			}
		} else {
			FacesMessages.printMessageBundle(null, "message.error.labor.required_feilds", FacesMessage.SEVERITY_ERROR);
			return Boolean.TRUE;
		}

		if (getTechnicianSelected()) {
			ListDataModelFilterable.clearAllFiltersAndUpdateTable(DATA_TABLE_TECHNICIAN_ID);
		} else {
			ListDataModelFilterable.clearAllFiltersAndUpdateTable(DATA_TABLE_PROVIDER_ID);
		}

		return !result;
	}

	/**
	 * Validate date range.
	 *
	 * @return the boolean
	 */
	private Boolean validateDateRange() {

		// Validating if the initial date is less or equals than the final date
		if (initialDate.after(finalDate)) {
			FacesMessages.printMessageBundle(null, "message.error.reexcute.invalidDateRange",
					FacesMessage.SEVERITY_ERROR);
			return Boolean.FALSE;
		}
		return Boolean.TRUE;
	}

	/**
	 * Inits the view shipping fields.
	 */
	private void initViewShippingFields() {
		shippingTechnician = new ShippingTechnician();
		shippingTechnician.setStatus(EnumStatus.ACTIVE);
		shippingProvider = new ShippingProvider();
		shippingProvider.setStatus(EnumStatus.ACTIVE);
		viewTechnicianDetail = Boolean.FALSE;
		technicianShipingList = new ViewTechnicianShippingList();
		providerShipingList = new ViewProviderShippingList(Boolean.FALSE);
		shippingProviderDetailList = new ViewShippingProviderDetailList(Boolean.FALSE);
		shippingTechnicianDetailList = new ViewShippingTechnicianDetailList(Boolean.FALSE);
		listValidations = new ArrayList<DetailError>();
		isProviderShippingSelect = null;
	}

	/**
	 * Clear list.
	 */
	private void clearList() {
		if (technicianShipingList.getResultList() != null) {
			technicianShipingList.getResultList().clear();
		}

		if (providerShipingList.getResultList() != null) {
			providerShipingList.getResultList().clear();
		}

		if (shippingProviderDetailList.getResultList() != null) {
			shippingProviderDetailList.getResultList().clear();
		}

		if (shippingTechnicianDetailList.getResultList() != null) {
			shippingTechnicianDetailList.getResultList().clear();
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	/**
	 * Clear.
	 *
	 * @throws BaseException
	 *             the base exception
	 */
	@Override
	public void clear() throws BaseException {
		clearList();
		engineerDualList = new DualListModel<Engineer>(new ArrayList<Engineer>(), new ArrayList<Engineer>());
		providerSelected = null;
		initialDate = null;
		finalDate = null;
		warehouseMaterial = new WarehouseMaterial();
		listValidations = new ArrayList<DetailError>();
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
	 * Gets the attribute that determine technicianShipingList.
	 *
	 * @return the attribute that determine technicianShipingList
	 */
	public ViewTechnicianShippingList getTechnicianShipingList() {
		return technicianShipingList;
	}

	/**
	 * Sets the attribute that determine technicianShipingList.
	 *
	 * @param technicianShipingList
	 *            the new attribute that determine technicianShipingList
	 */
	public void setTechnicianShipingList(ViewTechnicianShippingList technicianShipingList) {
		this.technicianShipingList = technicianShipingList;
	}

	/**
	 * Gets the attribute that determine providerShipingList.
	 *
	 * @return the attribute that determine providerShipingList
	 */
	public ViewProviderShippingList getProviderShipingList() {
		return providerShipingList;
	}

	/**
	 * Sets the attribute that determine providerShipingList.
	 *
	 * @param providerShipingList
	 *            the new attribute that determine providerShipingList
	 */
	public void setProviderShipingList(ViewProviderShippingList providerShipingList) {
		this.providerShipingList = providerShipingList;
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
	 * Gets the engineerDualList.
	 *
	 * @return the engineerDualList
	 */
	public DualListModel<Engineer> getEngineerDualList() {
		return engineerDualList;
	}

	/**
	 * Sets the engineerDualList.
	 *
	 * @param engineerDualList
	 *            the new engineerDualList
	 */
	public void setEngineerDualList(DualListModel<Engineer> engineerDualList) {
		this.engineerDualList = engineerDualList;
	}

	/**
	 * Gets the technician selected.
	 *
	 * @return the technician selected
	 */
	public Boolean getTechnicianSelected() {
		return !engineerDualList.getTarget().isEmpty();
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
	 * Gets the attribute that determine shippingTechnician.
	 *
	 * @return the attribute that determine shippingTechnician
	 */
	public ShippingTechnician getShippingTechnician() {
		return shippingTechnician;
	}

	/**
	 * Sets the attribute that determine shippingTechnician.
	 *
	 * @param shippingTechnician
	 *            the new attribute that determine shippingTechnician
	 */
	public void setShippingTechnician(ShippingTechnician shippingTechnician) {
		this.shippingTechnician = shippingTechnician;
	}

	/**
	 * Gets the attribute that determine shippingProvider.
	 *
	 * @return the attribute that determine shippingProvider
	 */
	public ShippingProvider getShippingProvider() {
		return shippingProvider;
	}

	/**
	 * Sets the attribute that determine shippingProvider.
	 *
	 * @param shippingProvider
	 *            the new attribute that determine shippingProvider
	 */
	public void setShippingProvider(ShippingProvider shippingProvider) {
		this.shippingProvider = shippingProvider;
	}

	/**
	 * Gets the attribute that determine initialDate.
	 *
	 * @return the attribute that determine initialDate
	 */
	public Date getInitialDate() {
		return initialDate;
	}

	/**
	 * Sets the attribute that determine initialDate.
	 *
	 * @param initialDate
	 *            the new attribute that determine initialDate
	 */
	public void setInitialDate(Date initialDate) {
		this.initialDate = initialDate;
	}

	/**
	 * Gets the attribute that determine finalDate.
	 *
	 * @return the attribute that determine finalDate
	 */
	public Date getFinalDate() {
		return finalDate;
	}

	/**
	 * Sets the attribute that determine finalDate.
	 *
	 * @param finalDate
	 *            the new attribute that determine finalDate
	 */
	public void setFinalDate(Date finalDate) {
		this.finalDate = finalDate;
	}

	/**
	 * Gets the attribute that determine shippingTechnicianSelected.
	 *
	 * @return the attribute that determine shippingTechnicianSelected
	 */
	public ShippingTechnician getShippingTechnicianSelected() {
		return shippingTechnicianSelected;
	}

	/**
	 * Sets the attribute that determine shippingTechnicianSelected.
	 *
	 * @param shippingTechnicianSelected
	 *            the new attribute that determine shippingTechnicianSelected
	 */
	public void setShippingTechnicianSelected(ShippingTechnician shippingTechnicianSelected) {
		this.shippingTechnicianSelected = shippingTechnicianSelected;
	}

	/**
	 * Gets the attribute that determine shippingProviderSelected.
	 *
	 * @return the attribute that determine shippingProviderSelected
	 */
	public ShippingProvider getShippingProviderSelected() {
		return shippingProviderSelected;
	}

	/**
	 * Sets the attribute that determine shippingProviderSelected.
	 *
	 * @param shippingProviderSelected
	 *            the new attribute that determine shippingProviderSelected
	 */
	public void setShippingProviderSelected(ShippingProvider shippingProviderSelected) {
		this.shippingProviderSelected = shippingProviderSelected;
	}

	/**
	 * Gets the attribute that determine shippingProviderDetailList.
	 *
	 * @return the attribute that determine shippingProviderDetailList
	 */
	public ViewShippingProviderDetailList getShippingProviderDetailList() {
		return shippingProviderDetailList;
	}

	/**
	 * Sets the attribute that determine shippingProviderDetailList.
	 *
	 * @param shippingProviderDetailList
	 *            the new attribute that determine shippingProviderDetailList
	 */
	public void setShippingProviderDetailList(ViewShippingProviderDetailList shippingProviderDetailList) {
		this.shippingProviderDetailList = shippingProviderDetailList;
	}

	/**
	 * Gets the attribute that determine shippingTechnicianDetailList.
	 *
	 * @return the attribute that determine shippingTechnicianDetailList
	 */
	public ViewShippingTechnicianDetailList getShippingTechnicianDetailList() {
		return shippingTechnicianDetailList;
	}

	/**
	 * Sets the attribute that determine shippingTechnicianDetailList.
	 *
	 * @param shippingTechnicianDetailList
	 *            the new attribute that determine shippingTechnicianDetailList
	 */
	public void setShippingTechnicianDetailList(ViewShippingTechnicianDetailList shippingTechnicianDetailList) {
		this.shippingTechnicianDetailList = shippingTechnicianDetailList;
	}

	/**
	 * Gets the attribute that determine viewTechnicianDetail.
	 *
	 * @return the attribute that determine viewTechnicianDetail
	 */
	public Boolean getViewTechnicianDetail() {
		return viewTechnicianDetail;
	}

	/**
	 * Sets the attribute that determine viewTechnicianDetail.
	 *
	 * @param viewTechnicianDetail
	 *            the new attribute that determine viewTechnicianDetail
	 */
	public void setViewTechnicianDetail(Boolean viewTechnicianDetail) {
		this.viewTechnicianDetail = viewTechnicianDetail;
	}
}
