package com.millicom.rm.web.beans.security.user;

import java.io.Serializable;
import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.event.ActionEvent;

import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;
import com.millicom.rm.web.util.FacesMessages;

/**
 * @author gquinones
 *
 */
@ManagedBean(name = "adminUserView")
@ViewScoped
public class AdminUserView extends ManagedBeanBase implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The logger attribute
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(AdminUserView.class);

	/**
	 * 
	 */
	private static final String SECTION_MANAGER_USER = "sectionAdminUsers";
	
	/**
	 * 
	 */
	private static final String ATTRIBUTE_USER = "user";
	
	/**
	 * 
	 */
	private AdminUserImpl adminUserImpl;
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#init()
	 */
	@Override
	@PostConstruct
	public void init(){
		super.init();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getImpl()
	 */
	@Override
	public BehaviorGlobal getImpl() {		
		return getAdminUserImpl();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_MANAGER_USER;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_MANAGER_USER, new DataSection(EnumSectionType.TABLE,1));
		return sections;		
	}
	
	/**
	 * @return
	 */
	public AdminUserImpl getAdminUserImpl() {
		if(adminUserImpl == null){
			adminUserImpl = new AdminUserImpl();
		}
		return adminUserImpl;
	}

	/**
	 * @param adminUserImpl
	 */
	public void setAdminUserImpl(AdminUserImpl adminUserImpl) {
		this.adminUserImpl = adminUserImpl;
	}
	
	/**
	 * @param event
	 */
	public void initAssignRole(ActionEvent event){
		try {
			User user = (User) event.getComponent().getAttributes().get(ATTRIBUTE_USER);
			adminUserImpl.initAssignRole(user);
		} catch (BaseException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(e.getMessage(), e);
		}
	}
	
	/**
	 * @param event
	 */
	public void initAssignPermission(ActionEvent event){
		try {
			User user = (User) event.getComponent().getAttributes().get(ATTRIBUTE_USER);
			adminUserImpl.initAssignPermission(user);
		} catch (BaseException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(e.getMessage(), e);
		}
	}
	
	/**
	 * @param event
	 */
	public void initGeneratePassword(ActionEvent event){
		try {
			User user = (User) event.getComponent().getAttributes().get(ATTRIBUTE_USER);
			adminUserImpl.initGeneratePassword(user);
		} catch (ValidationException eval) {
			showMessageError(eval);
		} catch (BaseException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(e.getMessage(), e);
		}
	}
	
	/**
	 * @param event
	 */
	public void assignRole(ActionEvent event){
		try {
			ResultMessage resultMessage = adminUserImpl.assignRole();
			showResultMessage(resultMessage, "assignRole");
		} catch (BaseException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(e.getMessage(), e);
		}
	}
	
	/**
	 * @param event
	 */
	public void assignPermission(ActionEvent event){
		try {
			ResultMessage resultMessage = adminUserImpl.assignPermission();
			showResultMessage(resultMessage, "assignRole");
		} catch (BaseException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(e.getMessage(), e);
		}
	}
	
	/**
	 * @param event
	 */
	public void confirmPassword(ActionEvent event){
		try {
			ResultMessage resultMessage = adminUserImpl.confirmPassword();
			showResultMessage(resultMessage, "confirmPassword");
		} catch (BaseException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(e.getMessage(), e);
		}
	}
}
