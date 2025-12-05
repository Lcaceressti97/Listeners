package com.millicom.rm.web.beans.audit.config;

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
@ManagedBean(name = "adminConfigAuditView")
@ViewScoped
public class AdminConfigAuditView extends ManagedBeanBase implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private static final String SECTION_CONFIG_AUDIT = "sectionConfigAudit";
	
	/**
	 * 
	 */
	private AdminConfigAuditImpl adminConfigAuditImpl;
	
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
		return getAdminConfigAuditImpl();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_CONFIG_AUDIT;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_CONFIG_AUDIT, new DataSection(EnumSectionType.TABLE,1));
		return sections;		
	}
	
	/**
	 * @return
	 */
	public AdminConfigAuditImpl getAdminConfigAuditImpl() {
		if(adminConfigAuditImpl == null){
			adminConfigAuditImpl = new AdminConfigAuditImpl();
		}
		return adminConfigAuditImpl;
	}

	/**
	 * @param adminConfigAuditImpl
	 */
	public void setAdminConfigAuditImpl(AdminConfigAuditImpl adminConfigAuditImpl) {
		this.adminConfigAuditImpl = adminConfigAuditImpl;
	}
}
