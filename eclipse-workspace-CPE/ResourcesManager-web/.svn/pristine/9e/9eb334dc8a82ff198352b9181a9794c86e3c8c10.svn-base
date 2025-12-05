package com.millicom.rm.web.beans.audit.ws;

import java.io.Serializable;
import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.event.ActionEvent;

import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.entity.audit.WSAudit;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;

/**
 * 
 * @author Stefanini
 *
 */
@ManagedBean(name = "adminWSAuditView")
@SessionScoped
public class AdminWSAuditView  extends ManagedBeanBase implements Serializable{

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The SECTION_MANAGER_TASK constant
	 */
	private static final String SECTION_WS_AUDIT = "sectionWSAudit";
		
	/**
	 * 
	 */
	private static final String ATTRIBUTE_WS_AUDIT= "wsAudit";
	
	/**
	 * 
	 */
	private AdminWSAuditImpl adminWSAuditImpl;
	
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
		return getAdminWSAuditImpl();
	}
	
	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {		
		return SECTION_WS_AUDIT;
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_WS_AUDIT, new DataSection(EnumSectionType.TABLE,1));
		return sections;
	}
	
	/**
	 * @param event
	 */
	public void viewDetail(ActionEvent event){
		WSAudit wsAudit = (WSAudit) event.getComponent().getAttributes().get(ATTRIBUTE_WS_AUDIT);
		adminWSAuditImpl.viewDetail(wsAudit);
	}

	/**
	 * @return the adminWSAuditImpl
	 */
	public AdminWSAuditImpl getAdminWSAuditImpl() {
		if(adminWSAuditImpl == null){
			adminWSAuditImpl = new AdminWSAuditImpl();
		}
		return adminWSAuditImpl;
	}

	/**
	 * @param adminWSAuditImpl the adminWSAuditImpl to set
	 */
	public void setAdminWSAuditImpl(AdminWSAuditImpl adminWSAuditImpl) {
		this.adminWSAuditImpl = adminWSAuditImpl;
	}
}
