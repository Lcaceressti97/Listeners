package com.millicom.rm.web.beans.audit.ws;

import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

import com.millicom.rm.api.enums.EnumPageActions;
import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;

/**
 * 
 * @author stefanini
 *
 */
@ManagedBean(name = "adminWSAuditMasterView")
@ViewScoped
public class AdminWSAuditMasterView extends ManagedBeanBase implements Serializable{

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The SECTION_WS_AUDIT_MASTER
	 */
	private static final String SECTION_WS_AUDIT_MASTER = "sectionWSAuditMaster";
	
	/**
	 * The adminWSAuditMasterImpl
	 */
	private AdminWSAuditMasterImpl adminWSAuditMasterImpl; 
	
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
		return getAdminWSAuditMasterImpl();
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_WS_AUDIT_MASTER;
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_WS_AUDIT_MASTER, new DataSection(EnumSectionType.TABLE,1,Arrays.asList(EnumPageActions.EDIT,EnumPageActions.SEARCH,EnumPageActions.CLEAR)));
		return sections;		
	}

	/**
	 * @return the adminWSAuditMasterImpl
	 */
	public AdminWSAuditMasterImpl getAdminWSAuditMasterImpl() {
		if(adminWSAuditMasterImpl == null){
			adminWSAuditMasterImpl = new AdminWSAuditMasterImpl();
		}
		return adminWSAuditMasterImpl;
	}

	/**
	 * @param adminWSAuditMasterImpl the adminWSAuditMasterImpl to set
	 */
	public void setAdminWSAuditMasterImpl(AdminWSAuditMasterImpl adminWSAuditMasterImpl) {
		this.adminWSAuditMasterImpl = adminWSAuditMasterImpl;
	}
	
}
