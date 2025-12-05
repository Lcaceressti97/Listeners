package com.millicom.rm.web.beans.system.params;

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
@ManagedBean(name = "adminSystemParameterView")
@ViewScoped
public class AdminSystemParameterView extends ManagedBeanBase implements Serializable{

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The SECTION_MANAGER_SYSTEM_PARAMETER
	 */
	private static final String SECTION_MANAGER_SYSTEM_PARAMETER = "sectionAdminSystemParameters";
	
	/**
	 * The adminSystemParameterImpl
	 */
	private AdminSystemParameterImpl adminSystemParameterImpl; 
	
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
		return getAdminSystemParameterImpl();
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_MANAGER_SYSTEM_PARAMETER;
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_MANAGER_SYSTEM_PARAMETER, new DataSection(EnumSectionType.TABLE,1,Arrays.asList(EnumPageActions.EDIT,EnumPageActions.SEARCH,EnumPageActions.CLEAR)));
		return sections;		
	}

	/**
	 * @return the adminSystemParameterImpl
	 */
	public AdminSystemParameterImpl getAdminSystemParameterImpl() {
		if(adminSystemParameterImpl == null){
			adminSystemParameterImpl = new AdminSystemParameterImpl();
		}
		return adminSystemParameterImpl;
	}

	/**
	 * @param adminSystemParameterImpl the adminSystemParameterImpl to set
	 */
	public void setAdminSystemParameterImpl(AdminSystemParameterImpl adminSystemParameterImpl) {
		this.adminSystemParameterImpl = adminSystemParameterImpl;
	}
	
	

}
