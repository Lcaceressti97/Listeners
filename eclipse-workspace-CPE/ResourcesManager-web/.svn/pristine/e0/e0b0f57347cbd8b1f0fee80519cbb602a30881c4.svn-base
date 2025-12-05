package com.millicom.rm.web.beans.business.viewShipping;

import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;

/**
 * AdminViewShippingView.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 29-ago-2016 14:17:20 2016
 */
@ViewScoped
@ManagedBean(name = "adminViewShippingView")
public class AdminViewShippingView extends ManagedBeanBase {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1818777640619541018L;

	/** Attribute that determine a Constant of SECTION_MANAGER_VIEW_SHIPPING. */
	private static final String SECTION_MANAGER_VIEW_SHIPPING = "sectionAdminViewShipping";

	/** Attribute that determine a Constant of SECTION_MANAGER_VIEW_SHIPPING. */
	private static final String SECTION_MANAGER_VIEW_SHIPPING_TECHNICIAN = "sectionAdminViewShippingTechnician";

	private static final String SECTION_MANAGER_VIEW_SHIPPING_DETAIL = "sectionAdminViewShippingDetail";

	private static final String SECTION_MANAGER_VIEW_SHIPPING_DETAIL_TECHNICIAN = "sectionAdminViewShippingDetailTechnician";

	/** Attribute that determine adminViewShippingImpl. */
	private AdminViewShippingImpl adminViewShippingImpl;

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.ManagedBeanBase#init()
	 */
	@Override
	@PostConstruct
	public void init() {
		super.init();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getImpl()
	 */
	@Override
	public BehaviorGlobal getImpl() {
		return getAdminViewShippingImpl();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		Boolean technicianSelected = getAdminViewShippingImpl().getTechnicianSelected();
		if (technicianSelected == null || !technicianSelected) {			
			return SECTION_MANAGER_VIEW_SHIPPING;
		}else{
			return SECTION_MANAGER_VIEW_SHIPPING_TECHNICIAN;
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		Boolean technicianSelected = getAdminViewShippingImpl().getTechnicianSelected();
		if (technicianSelected == null || !technicianSelected) {
			sections.put(SECTION_MANAGER_VIEW_SHIPPING, new DataSection(EnumSectionType.TABLE, 1,
					getAdminViewShippingImpl().getProviderShipingList()));
			sections.put(SECTION_MANAGER_VIEW_SHIPPING_DETAIL, new DataSection(EnumSectionType.TABLE, 2,
					getAdminViewShippingImpl().getShippingProviderDetailList()));
		} else {

			sections.put(SECTION_MANAGER_VIEW_SHIPPING_TECHNICIAN, new DataSection(EnumSectionType.TABLE, 1,
					getAdminViewShippingImpl().getTechnicianShipingList()));
			sections.put(SECTION_MANAGER_VIEW_SHIPPING_DETAIL_TECHNICIAN, new DataSection(
					EnumSectionType.TABLE, 2, getAdminViewShippingImpl().getShippingTechnicianDetailList()));
		}

		return sections;
	}

	/**
	 * Gets the admin view shipping impl.
	 *
	 * @return the admin view shipping impl
	 */
	public AdminViewShippingImpl getAdminViewShippingImpl() {
		if (adminViewShippingImpl == null) {
			adminViewShippingImpl = new AdminViewShippingImpl();
		}
		return adminViewShippingImpl;
	}

	/**
	 * Sets the admin view shipping impl.
	 *
	 * @param adminViewShippingImpl
	 *            the new admin view shipping impl
	 */
	public void setAdminViewShippingImpl(AdminViewShippingImpl adminViewShippingImpl) {
		this.adminViewShippingImpl = adminViewShippingImpl;
	}
}
