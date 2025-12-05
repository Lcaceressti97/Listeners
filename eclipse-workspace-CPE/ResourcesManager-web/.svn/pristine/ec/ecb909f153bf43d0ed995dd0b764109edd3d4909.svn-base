/*
 * Classname: AdminShippingProviderView
 * @version 3.4.1 14/10/2016
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.business.shippingProvider;

import java.util.Arrays;
import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.event.ActionEvent;

import org.apache.commons.lang.math.NumberUtils;
import org.primefaces.component.datatable.DataTable;
import org.primefaces.context.RequestContext;
import org.primefaces.event.CellEditEvent;

import com.millicom.rm.api.enums.EnumMaterialType;
import com.millicom.rm.api.enums.EnumMeasure;
import com.millicom.rm.api.enums.EnumPageActions;
import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.entity.business.Material;
import com.millicom.rm.entity.business.WarehouseMaterial;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;

/**
 * The Class AdminShippingProviderView.
 */
@ViewScoped
@ManagedBean(name = "adminShippingProviderView")
public class AdminShippingProviderView extends ManagedBeanBase {
	
	/**
	 * The Constant LOGGER.
	 */
	private static final RMLogger LOGGER = RMLoggerFactory
			.getLogger(AdminShippingProviderView.class);

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 3320434563525498071L;

	/**
	 * The Constant SECTION_WAREHOUSE_INVENTORY_TABLE.
	 */
	private static final String SECTION_WAREHOUSE_INVENTORY_TABLE = "sectionAdminMaterial";

	/**
	 * The Constant SECTION_LOAD_MATERIAL_TABLE.
	 */
	private static final String SECTION_LOAD_MATERIAL_TABLE = "sectionAdminOMS";

	/**
	 * The Constant SECTION_ADMIN_MATERIAL_FORM.
	 */
	public static final String SECTION_ADMIN_MATERIAL_FORM = "formAdminMaterial";

	/**
	 * The admin shipping provider impl.
	 */
	private AdminShippingProviderImpl adminShippingProviderImpl;

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#init()
	 */
	@Override
	@PostConstruct
	public void init() {
		super.init();
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getImpl()
	 */
	@Override
	public BehaviorGlobal getImpl() {
		return getAdminShippingProviderImpl();
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_LOAD_MATERIAL_TABLE;
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_ADMIN_MATERIAL_FORM, new DataSection(EnumSectionType.FORM, 1));

		sections.put(SECTION_WAREHOUSE_INVENTORY_TABLE, new DataSection(EnumSectionType.TABLE, 2,
				getAdminShippingProviderImpl().getWarehouseMaterialList()));

		sections.put(
				SECTION_LOAD_MATERIAL_TABLE,
				new DataSection(EnumSectionType.TABLE, 3, Arrays.asList(EnumPageActions.SAVE, EnumPageActions.DELETE,
						EnumPageActions.IMPORT)));

		return sections;
	}

	/**
	 * Gets the attribute that determine adminShippingProviderImpl.
	 *
	 * @return the attribute that determine adminShippingProviderImpl
	 */
	public AdminShippingProviderImpl getAdminShippingProviderImpl() {

		if (adminShippingProviderImpl == null) {
			adminShippingProviderImpl = new AdminShippingProviderImpl();
		}

		return adminShippingProviderImpl;
	}

	/**
	 * Sets the attribute that determine adminShippingProviderImpl.
	 *
	 * @param adminShippingProviderImpl the new attribute that determine adminShippingProviderImpl
	 */
	public void setAdminShippingProviderImpl(AdminShippingProviderImpl adminShippingProviderImpl) {
		this.adminShippingProviderImpl = adminShippingProviderImpl;
	}

	/**
	 * Send shipping.
	 */
	public void sendShipping() {
		getAdminShippingProviderImpl().sendShipping();

	}

	/**
	 * On edit label.
	 *
	 * @param event the event
	 */
	public void onEditLabel(CellEditEvent event) {
		try {
			Object newValue = event.getNewValue();
			
			DataTable s = (DataTable) event.getSource();
			WarehouseMaterial warehouseMaterial = (WarehouseMaterial) s.getRowData();
			
			if(newValue instanceof Material){
				
				WarehouseMaterialLoadedList list = getAdminShippingProviderImpl().getWarehouseMaterialLoadedList();
				
				WarehouseMaterial m = list.getMaterialByRow(warehouseMaterial.getRow());
				
				Material material = (Material)newValue;
				
				m.setCode(material.getCode());
				m.setName(material.getName());
				m.setType(material.getType());
				m.setDescription(material.getDescription());
				m.setMeasure(material.getMeasure());
				m.setMaterialTypeCategory(material.getMaterialTypeCategory());
				
				if (EnumMaterialType.SERIAL.equals(m.getType())) {
					m.setAvailable(NumberUtils.LONG_ONE);
					m.setQuantity(NumberUtils.LONG_ONE);
				}
				else {
					m.setSerial(null);
					m.setAvailable(null);
					m.setQuantity(null);
				}
				
				RequestContext.getCurrentInstance().execute("updateTable()");
				
			}
		} catch (Exception e) {
			LOGGER.error("Error en editar material", e);
		}

	}

	/**
	 * Handle type serial.
	 */
	public void handleTypeSerial() {

		WarehouseMaterial warehouseMaterial = getAdminShippingProviderImpl().getWarehouseMaterial();

		if (EnumMaterialType.SERIAL.equals(warehouseMaterial.getType())) {
			warehouseMaterial.setQuantity(NumberUtils.LONG_ONE);
			warehouseMaterial.setMeasure(EnumMeasure.UNITS);
		}
		else {
			warehouseMaterial.setSerial(null);
			warehouseMaterial.setQuantity(null);
			warehouseMaterial.setMeasure(null);
		}

	}

	/**
	 * Handle event clear.
	 *
	 * @param actionEvent the action event
	 */
	public void handleEventClear(ActionEvent actionEvent) {
		getAdminShippingProviderImpl().clearWarehouseMaterialList();
	}

	/**
	 * Handle event search.
	 *
	 * @param actionEvent the action event
	 */
	public void handleEventSearch(ActionEvent actionEvent) {
		getAdminShippingProviderImpl().searchWarehouseMaterialLoadedList();
	}

}
