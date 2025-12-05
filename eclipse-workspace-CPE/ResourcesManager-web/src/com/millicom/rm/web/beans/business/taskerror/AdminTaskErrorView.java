package com.millicom.rm.web.beans.business.taskerror;

import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.event.ActionEvent;

import com.millicom.rm.api.enums.EnumPageActions;
import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.entity.business.TaskError;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;

/**
 * 
 * @author stefanini
 *
 */
@ManagedBean(name = "adminTaskErrorView")
@ViewScoped
public class AdminTaskErrorView extends ManagedBeanBase implements Serializable{

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The SECTION_MANAGER_SYSTEM_PARAMETER
	 */
	private static final String SECTION_MANAGER_TASK_ERROR= "sectionTaskError";
	
	/**
	 * The adminTaskErrorImpl
	 */
	private AdminTaskErrorImpl adminTaskErrorImpl; 
	
	/**
	 * 
	 */
	private static final String ATTRIBUTE_TASK_ERROR= "taskError";
	
	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#init()
	 */
	@Override
	@PostConstruct
	public void init(){
		super.init();
	}
	
	/**
	 * @param event
	 */
	public void viewDetail(ActionEvent event){
		TaskError taskError = (TaskError) event.getComponent().getAttributes().get(ATTRIBUTE_TASK_ERROR);
		adminTaskErrorImpl.viewDetail(taskError);
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getImpl()
	 */
	@Override
	public BehaviorGlobal getImpl() {
		return getAdminTaskErrorImpl();
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_MANAGER_TASK_ERROR;
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_MANAGER_TASK_ERROR, new DataSection(EnumSectionType.TABLE,1,Arrays.asList(EnumPageActions.EDIT,EnumPageActions.SEARCH,EnumPageActions.CLEAR)));
		return sections;		
	}

	/**
	 * @return the adminTaskErrorImpl
	 */
	public AdminTaskErrorImpl getAdminTaskErrorImpl() {
		if(adminTaskErrorImpl == null){
			adminTaskErrorImpl = new AdminTaskErrorImpl();
		}
		return adminTaskErrorImpl;
	}

	/**
	 * @param adminTaskErrorImpl the adminTaskErrorImpl to set
	 */
	public void setAdminTaskErrorImpl(AdminTaskErrorImpl adminTaskErrorImpl) {
		this.adminTaskErrorImpl = adminTaskErrorImpl;
	}
}
