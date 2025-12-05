package com.millicom.rm.web.beans.business.laborReport;

import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;

/**
 * AdminLaborReportView.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 08-sep-2016 16:25:55 2016
 */
@ViewScoped
@ManagedBean(name = "adminLaborReportView")
public class AdminLaborReportView extends ManagedBeanBase {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine a Constant of SECTION_MANAGER_LABOR_REPORT. */
	private static final String SECTION_MANAGER_LABOR_REPORT = "sectionAdminLaborReport";

	/** Attribute that determine adminLaborReportImpl. */
	private AdminLaborReportImpl adminLaborReportImpl;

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
		return getAdminLaborReportImpl();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_MANAGER_LABOR_REPORT;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_MANAGER_LABOR_REPORT, new DataSection(EnumSectionType.TABLE, 1));
		return sections;
	}

	/**
	 * Gets the admin labor report impl.
	 *
	 * @return the admin labor report impl
	 */
	public AdminLaborReportImpl getAdminLaborReportImpl() {
		if (adminLaborReportImpl == null) {
			adminLaborReportImpl = new AdminLaborReportImpl();
		}
		return adminLaborReportImpl;
	}

	/**
	 * Sets the admin labor report impl.
	 *
	 * @param adminLaborReportImpl the new admin labor report impl
	 */
	public void setAdminLaborReportImpl(AdminLaborReportImpl adminLaborReportImpl) {
		this.adminLaborReportImpl = adminLaborReportImpl;
	}
}
