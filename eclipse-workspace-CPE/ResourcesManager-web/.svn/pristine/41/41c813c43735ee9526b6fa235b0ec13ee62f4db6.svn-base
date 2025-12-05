/**
 * 
 */
package com.millicom.rm.web.beans.business.closingreason;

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
 * @author stefanini
 *
 */
@ManagedBean(name = "adminClosingReasonView")
@ViewScoped
public class AdminClosingReasonView extends ManagedBeanBase implements
		Serializable {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The SECTION_MANAGER_CLOSING_REASON constant
	 */
	private static final String SECTION_MANAGER_CLOSING_REASON = "sectionAdminClosingReasons";

	/**
	 * The adminClosingReasonImpl attribute
	 */
	private AdminClosingReasonImpl adminClosingReasonImpl;

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.ManagedBeanBase#init()
	 */
	@Override
	@PostConstruct
	public void init() {
		super.init();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getImpl()
	 */
	@Override
	public BehaviorGlobal getImpl() {
		return getAdminClosingReasonImpl();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_MANAGER_CLOSING_REASON;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_MANAGER_CLOSING_REASON, new DataSection(
				EnumSectionType.TABLE, 1));
		return sections;
	}

	/**
	 * @return the adminClosingReasonImpl
	 */
	public AdminClosingReasonImpl getAdminClosingReasonImpl() {
		if(adminClosingReasonImpl == null){
			adminClosingReasonImpl = new AdminClosingReasonImpl();
		}
		return adminClosingReasonImpl;
	}

	/**
	 * @param adminClosingReasonImpl
	 *            the adminClosingReasonImpl to set
	 */
	public void setAdminClosingReasonImpl(
			AdminClosingReasonImpl adminClosingReasonImpl) {
		this.adminClosingReasonImpl = adminClosingReasonImpl;
	}

}
