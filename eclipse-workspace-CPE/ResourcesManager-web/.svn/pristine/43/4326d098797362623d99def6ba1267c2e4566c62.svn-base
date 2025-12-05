package com.millicom.rm.web.beans.business.viewInventory;

import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;

/**
 * AdminViewInventoryView.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 22-ago-2016 14:33:12 2016
 */
@ViewScoped
@ManagedBean(name = "adminViewInventoryView")
public class AdminViewInventoryView extends ManagedBeanBase {


	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1818777640619541018L;

	/** Attribute that determine a Constant of SECTION_MANAGER_VIEW_INVENTORY. */
	private static final String SECTION_MANAGER_VIEW_INVENTORY = "sectionAdminViewInventory";


	/** Attribute that determine adminViewInventoryImpl. */
	private AdminViewInventoryImpl adminViewInventoryImpl;

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#init()
	 */
	@Override
	@PostConstruct
	public void init() {
		super.init();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getImpl()
	 */
	@Override
	public BehaviorGlobal getImpl() {
		return getAdminViewInventoryImpl();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_MANAGER_VIEW_INVENTORY;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_MANAGER_VIEW_INVENTORY, new DataSection(EnumSectionType.TABLE, 1, getAdminViewInventoryImpl().getWarehouseMaterialList()));
		return sections;
	}
	
	
	/**
	 * Gets the admin view inventory impl.
	 *
	 * @return the admin view inventory impl
	 */
	public AdminViewInventoryImpl getAdminViewInventoryImpl() {
		if(adminViewInventoryImpl == null){
			adminViewInventoryImpl = new AdminViewInventoryImpl();
		}
		return adminViewInventoryImpl;
	}

	/**
	 * Sets the admin view inventory impl.
	 *
	 * @param adminViewInventoryImpl the new admin view inventory impl
	 */
	public void setAdminViewInventoryImpl(AdminViewInventoryImpl adminViewInventoryImpl) {
		this.adminViewInventoryImpl = adminViewInventoryImpl;
	}

	
}
