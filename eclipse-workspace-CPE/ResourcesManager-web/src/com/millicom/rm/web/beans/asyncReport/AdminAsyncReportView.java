package com.millicom.rm.web.beans.asyncReport;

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
 * AdminAsyncReportView.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 16-jun-2016 15:37:07 2016
 */
@ViewScoped
@ManagedBean(name = "adminAsyncReportView")
public class AdminAsyncReportView extends ManagedBeanBase implements Serializable {
	

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;
	

	/** Attribute that determine a Constant of SECTION_MANAGER_ASYNC_REPORT. */
	private static final String SECTION_MANAGER_ASYNC_REPORT= "sectionAdminAsyncReport";
	
	/** Attribute that determine adminTaskImpl. */
	private AdminAsyncReportImpl adminAsyncReportImpl;
	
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
		
		return getAdminAsyncReportImpl();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_MANAGER_ASYNC_REPORT;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_MANAGER_ASYNC_REPORT, new DataSection(EnumSectionType.TABLE,1,getAdminAsyncReportImpl().getAsyncReportList()));
		return sections;
	}

	
	/**
	 * Gets the admin async report impl.
	 *
	 * @return the admin async report impl
	 */
	public AdminAsyncReportImpl getAdminAsyncReportImpl() {
		if(adminAsyncReportImpl == null){
			adminAsyncReportImpl = new AdminAsyncReportImpl();
		}
		return adminAsyncReportImpl;
	}

	/**
	 * Sets the admin async report impl.
	 *
	 * @param adminAsyncReportImpl the new admin async report impl
	 */
	public void setAdminAsyncReportImpl(AdminAsyncReportImpl adminAsyncReportImpl) {
		this.adminAsyncReportImpl = adminAsyncReportImpl;
	}
}
