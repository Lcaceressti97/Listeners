package com.millicom.rm.web.beans.business.tasktypecategory;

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
 * 
 * @author stefanini
 *
 */
@ManagedBean(name = "adminTaskTypeCategoryView")
@ViewScoped
public class AdminTaskTypeCategoryView extends ManagedBeanBase implements Serializable{

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The adminTaskTypeCategoryImpl attribute
	 */
	private AdminTaskTypeCategoryImpl adminTaskTypeCategoryImpl; 
	
	/**
	 * The SECTION_MANAGER_TASK_TYPE_CATEGORY constant 
	 */
	private static final String SECTION_MANAGER_TASK_TYPE_CATEGORY = "sectionAdminTaskTypeCategory";

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#init()
	 */
	@Override
	@PostConstruct
	public void init(){
		super.init();
	}
	
	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getImpl()
	 */
	@Override
	public BehaviorGlobal getImpl() {		
		return getAdminTaskTypeCategoryImpl();
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_MANAGER_TASK_TYPE_CATEGORY;
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_MANAGER_TASK_TYPE_CATEGORY, new DataSection(EnumSectionType.TABLE,1));
		return sections;		
	}

	/**
	 * @return the adminTaskTypeCategoryImpl
	 */
	public AdminTaskTypeCategoryImpl getAdminTaskTypeCategoryImpl() {
		if(adminTaskTypeCategoryImpl == null){
			adminTaskTypeCategoryImpl = new AdminTaskTypeCategoryImpl();
		}
		return adminTaskTypeCategoryImpl;
	}

	/**
	 * @param adminTaskTypeCategoryImpl the adminTaskTypeCategoryImpl to set
	 */
	public void setAdminTaskTypeCategoryImpl(
			AdminTaskTypeCategoryImpl adminTaskTypeCategoryImpl) {
		this.adminTaskTypeCategoryImpl = adminTaskTypeCategoryImpl;
	}
	
	

}
