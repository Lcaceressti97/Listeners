package com.millicom.rm.web.beans.security.role;

import java.io.Serializable;
import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.event.ActionEvent;

import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.entity.security.Role;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;
import com.millicom.rm.web.util.FacesMessages;

/**
 * @author gquinones
 *
 */
@ManagedBean(name = "adminRoleView")
@ViewScoped
public class AdminRoleView extends ManagedBeanBase implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The logger attribute
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(AdminRoleView.class);

	/**
	 * 
	 */
	private static final String SECTION_MANAGER_ROLE = "sectionAdminRoles";
	
	/**
	 * 
	 */
	private static final String ATTRIBUTE_ROLE = "role";
	
	/**
	 * 
	 */
	private AdminRoleImpl adminRoleImpl;
	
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
		return getAdminRoleImpl();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_MANAGER_ROLE;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_MANAGER_ROLE, new DataSection(EnumSectionType.TABLE,1));
		return sections;		
	}
	
	/**
	 * @return
	 */
	public AdminRoleImpl getAdminRoleImpl() {
		if(adminRoleImpl == null){
			adminRoleImpl = new AdminRoleImpl();
		}
		return adminRoleImpl;
	}

	/**
	 * @param adminRoleImpl
	 */
	public void setAdminRoleImpl(AdminRoleImpl adminRoleImpl) {
		this.adminRoleImpl = adminRoleImpl;
	}
	
	/**
	 * @param event
	 */
	public void initAssignMenu(ActionEvent event){
		try {
			Role role = (Role) event.getComponent().getAttributes().get(ATTRIBUTE_ROLE);
			adminRoleImpl.initAssignMenu(role);
		} catch (BaseException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(e.getMessage(), e);
		}
	}
	
	/**
	 * @param event
	 */
	public void assignMenu(ActionEvent event){
		try {
			ResultMessage resultMessage = adminRoleImpl.assignMenu();
			showResultMessage(resultMessage, "assignMenu");
		} catch (BaseException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(e.getMessage(), e);
		}
	}
}
