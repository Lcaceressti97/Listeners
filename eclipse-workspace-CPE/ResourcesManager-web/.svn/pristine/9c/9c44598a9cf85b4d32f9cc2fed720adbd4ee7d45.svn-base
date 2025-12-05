package com.millicom.rm.web.beans.business.location;

import java.io.Serializable;
import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;

/**
 * 
 * @author stefanini
 *
 */
@ManagedBean(name = "adminLocationView")
@SessionScoped
public class AdminLocationView extends ManagedBeanBase implements Serializable{

	/**
	 * The serialVersionUID	
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The adminLocationImpl
	 */
	private AdminLocationImpl adminLocationImpl;
	

	/**
	 * The SECTION_MANAGER_LOCATION constant
	 */
	private static final String SECTION_MANAGER_LOCATION = "sectionAdminLocations";
	
	/**
	 * The SECTION_MANAGER_PROVIDER form
	 */
	private static final String SECTION_LOCATION_FORM = "sectionLocationForm";
	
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
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getImpl()
	 */
	@Override
	public BehaviorGlobal getImpl() {		
		return getAdminLocationImpl();
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_MANAGER_LOCATION;
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_MANAGER_LOCATION, new DataSection(
				EnumSectionType.TABLE, 1));
		sections.put(SECTION_LOCATION_FORM, new DataSection(EnumSectionType.FORM,1));
		return sections;
	}

	/**
	 * @return the adminLocationImpl
	 */
	public AdminLocationImpl getAdminLocationImpl() {
		if(adminLocationImpl == null){
			adminLocationImpl = new AdminLocationImpl();
		}
		return adminLocationImpl;
	}

	/**
	 * @param adminLocationImpl the adminLocationImpl to set
	 */
	public void setAdminLocationImpl(AdminLocationImpl adminLocationImpl) {
		this.adminLocationImpl = adminLocationImpl;
	}
}
