package com.millicom.rm.web.beans.audit.log;

import java.io.Serializable;
import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.event.ActionEvent;

import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.entity.audit.LogAudit;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;

/**
 * 
 * @author Stefanini
 *
 */
@ManagedBean(name = "adminLogAuditView")
@SessionScoped
public class AdminLogAuditView  extends ManagedBeanBase implements Serializable{

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The SECTION_MANAGER_TASK constant
	 */
	private static final String SECTION_LOG_AUDIT = "sectionLogAudit";
		
	/**
	 * 
	 */
	private static final String ATTRIBUTE_LOG_AUDIT= "logAudit";
	
	/**
	 * 
	 */
	private AdminLogAuditImpl adminLogAuditImpl;
	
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
		return getAdminLogAuditImpl();
	}
	
	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {		
		return SECTION_LOG_AUDIT;
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_LOG_AUDIT, new DataSection(EnumSectionType.TABLE,1));
		return sections;
	}
	
	/**
	 * @param event
	 */
	public void viewDetail(ActionEvent event){
		LogAudit wsAudit = (LogAudit) event.getComponent().getAttributes().get(ATTRIBUTE_LOG_AUDIT);
		adminLogAuditImpl.viewDetail(wsAudit);
	}

	/**
	 * @return the adminLogAuditImpl
	 */
	public AdminLogAuditImpl getAdminLogAuditImpl() {
		if(adminLogAuditImpl == null){
			adminLogAuditImpl = new AdminLogAuditImpl();
		}
		return adminLogAuditImpl;
	}

	/**
	 * @param adminLogAuditImpl the adminLogAuditImpl to set
	 */
	public void setAdminLogAuditImpl(AdminLogAuditImpl adminLogAuditImpl) {
		this.adminLogAuditImpl = adminLogAuditImpl;
	}
}
