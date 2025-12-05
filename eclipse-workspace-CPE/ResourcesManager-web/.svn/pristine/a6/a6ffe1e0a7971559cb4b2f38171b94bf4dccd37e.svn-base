package com.millicom.rm.web.beans.business.task;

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
 * @author Stefanini
 *
 */
@ManagedBean(name = "adminTaskView")
@SessionScoped
public class AdminTaskView  extends ManagedBeanBase implements Serializable{

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The SECTION_MANAGER_TASK constant
	 */
	private static final String SECTION_MANAGER_TASK = "sectionAdminTasks";
	
	/**
	 * The SECTION_MANAGER_TASK constant
	 */
	private static final String SECTION_FORM_TASK = "sectionGetTask";
	
	private AdminTaskImpl adminTaskImpl;
	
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
		return getAdminTaskImpl();
	}
	
	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {		
		return SECTION_MANAGER_TASK;
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_MANAGER_TASK, new DataSection(EnumSectionType.TABLE,1,getAdminTaskImpl().getTaskList()));
		sections.put(SECTION_FORM_TASK, new DataSection(EnumSectionType.FORM,1));
		return sections;
	}

	/**
	 * @return the adminTaskImpl
	 */
	public AdminTaskImpl getAdminTaskImpl() {
		if(adminTaskImpl == null){
			adminTaskImpl = new AdminTaskImpl();
		}
		return adminTaskImpl;
	}

	/**
	 * @param adminTaskImpl the adminTaskImpl to set
	 */
	public void setAdminTaskImpl(AdminTaskImpl adminTaskImpl) {
		this.adminTaskImpl = adminTaskImpl;
	}
	
	

}
