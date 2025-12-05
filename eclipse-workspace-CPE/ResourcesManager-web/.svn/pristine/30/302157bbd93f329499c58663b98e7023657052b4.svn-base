package com.millicom.rm.web.beans.business.labortype;

import java.io.Serializable;
import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;

/**
 * 
 * @author Stefanini
 *
 */
@SessionScoped
@ManagedBean(name = "adminLaborTypeView")
public class AdminLaborTypeView extends ManagedBeanBase implements Serializable{

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The SECTION_MANAGER_TASK_TYPE constant
	 */
	private static final String SECTION_MANAGER_LABOR_TYPE = "sectionAdminLaborTypes";
	
	/**
	 * The SECTION_MANAGER_PROVIDER form
	 */
	private static final String SECTION_LABOR_TYPE_FORM = "sectionLaborTypeForm";
	
	/**
	 * The adminTaskTypeImpl attribute
	 */
	private AdminLaborTypeImpl adminLaborTypeImpl; 
	
	/**
	 * The logger attribute
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(AdminLaborTypeView.class);

	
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
		return getAdminLaborTypeImpl();
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_MANAGER_LABOR_TYPE;
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_MANAGER_LABOR_TYPE, new DataSection(EnumSectionType.TABLE,1));
		sections.put(SECTION_LABOR_TYPE_FORM, new DataSection(EnumSectionType.FORM,1));
		return sections;		
	}

	
	public AdminLaborTypeImpl getAdminLaborTypeImpl() {
		
		if(adminLaborTypeImpl == null){
			adminLaborTypeImpl = new AdminLaborTypeImpl();
		}
		
		return adminLaborTypeImpl;
	}

	
	public void setAdminLaborTypeImpl(AdminLaborTypeImpl adminLaborTypeImpl) {
		this.adminLaborTypeImpl = adminLaborTypeImpl;
	}


}
