package com.millicom.rm.web.beans.security.menu;

import java.io.Serializable;
import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;

/**
 * @author gquinones
 *
 */
@ManagedBean(name = "adminMenuView")
@ViewScoped
public class AdminMenuView extends ManagedBeanBase implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private static final String SECTION_MANAGER_MENU = "sectionAdminMenus";
	
	/**
	 * 
	 */
	private AdminMenuImpl adminMenuImpl;
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#init()
	 */
	@PostConstruct
	@Override
	public void init(){
		super.init();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getImpl()
	 */
	@Override
	public BehaviorGlobal getImpl() {		
		return getAdminMenuImpl();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_MANAGER_MENU;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_MANAGER_MENU, new DataSection(EnumSectionType.TABLE,1));
		return sections;		
	}
	
	/**
	 * @return
	 */
	public AdminMenuImpl getAdminMenuImpl() {
		if(adminMenuImpl == null){
			adminMenuImpl = new AdminMenuImpl();
		}
		return adminMenuImpl;
	}

	/**
	 * @param adminMenuImpl
	 */
	public void setAdminMenuImpl(AdminMenuImpl adminMenuImpl) {
		this.adminMenuImpl = adminMenuImpl;
	}
}
