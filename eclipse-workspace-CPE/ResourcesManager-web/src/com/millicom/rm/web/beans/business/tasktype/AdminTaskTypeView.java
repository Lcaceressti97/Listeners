package com.millicom.rm.web.beans.business.tasktype;

import java.io.Serializable;
import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.event.ActionEvent;

import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;
import com.millicom.rm.web.util.FacesMessages;

/**
 * 
 * @author Stefanini
 *
 */
@ManagedBean(name = "adminTaskTypeView")
@SessionScoped
public class AdminTaskTypeView extends ManagedBeanBase implements Serializable{

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The SECTION_MANAGER_TASK_TYPE constant
	 */
	private static final String SECTION_MANAGER_TASK_TYPE = "sectionAdminTaskTypes";
	
	/**
	 * The SECTION_MANAGER_PROVIDER form
	 */
	private static final String SECTION_TASK_TYPE_FORM = "sectionTaskTypeForm";
	
	/**
	 * The adminTaskTypeImpl attribute
	 */
	private AdminTaskTypeImpl adminTaskTypeImpl; 
	
	/**
	 * The logger attribute
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(AdminTaskTypeView.class);
	
	/**
	 * 
	 */
	private static final String ATTRIBUTE_TASK_TYPE = "taskType";
	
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
		return getAdminTaskTypeImpl();
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_MANAGER_TASK_TYPE;
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_MANAGER_TASK_TYPE, new DataSection(EnumSectionType.TABLE,1));
		sections.put(SECTION_TASK_TYPE_FORM, new DataSection(EnumSectionType.FORM,1));
		return sections;		
	}

	/**
	 * @return the adminTaskTypeImpl
	 */
	public AdminTaskTypeImpl getAdminTaskTypeImpl() {
		if(adminTaskTypeImpl == null){
			adminTaskTypeImpl = new AdminTaskTypeImpl();
		}
		return adminTaskTypeImpl;
	}

	/**
	 * @param adminTaskTypeImpl the adminTaskTypeImpl to set
	 */
	public void setAdminTaskTypeImpl(AdminTaskTypeImpl adminTaskTypeImpl) {
		this.adminTaskTypeImpl = adminTaskTypeImpl;
	}
	
	/**
	 * @param event
	 */
	public void initAssignSkill(ActionEvent event){
		try {
			TaskType taskType = (TaskType) event.getComponent().getAttributes().get(ATTRIBUTE_TASK_TYPE);
			adminTaskTypeImpl.initAssignSkill(taskType);
		} catch (BaseException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(e.getMessage(), e);
		}
	}
	
	/**
	 * Adds the material.
	 *
	 * @throws ValidationException the validation exception
	 */
	public void addMaterial() throws ValidationException {
		try {
			adminTaskTypeImpl.addMaterial();
		} catch (ValidationException e) {
			showMessageError(e);
		}
	}

}
