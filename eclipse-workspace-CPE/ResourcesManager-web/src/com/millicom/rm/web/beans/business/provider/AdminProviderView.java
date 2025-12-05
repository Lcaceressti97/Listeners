package com.millicom.rm.web.beans.business.provider;

import java.io.Serializable;
import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;

/**
 * 
 * @author stefanini
 *
 */
@ManagedBean(name = "adminProviderView")
@SessionScoped
public class AdminProviderView extends ManagedBeanBase implements Serializable{

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The SECTION_MANAGER_PROVIDER constant
	 */
	private static final String SECTION_MANAGER_PROVIDER = "sectionAdminProviders";
	
	/**
	 * The SECTION_MANAGER_PROVIDER form
	 */
	private static final String SECTION_PROVIDER_FORM = "sectionProviderForm";
	
	/**
	 * The adminProviderImpl attribute
	 */
	private AdminProviderImpl adminProviderImpl;
	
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
		return getAdminProviderImpl();
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_MANAGER_PROVIDER;
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_MANAGER_PROVIDER, new DataSection(EnumSectionType.TABLE,1, getAdminProviderImpl().getProviderList()));
		sections.put(SECTION_PROVIDER_FORM, new DataSection(EnumSectionType.FORM,1));
		return sections;
	}

	/**
	 * @return the adminProviderImpl
	 */
	public AdminProviderImpl getAdminProviderImpl() {
		if(adminProviderImpl == null){
			adminProviderImpl = new AdminProviderImpl();
		}
		return adminProviderImpl;
	}

	/**
	 * @param adminProviderImpl the adminProviderImpl to set
	 */
	public void setAdminProviderImpl(AdminProviderImpl adminProviderImpl) {
		this.adminProviderImpl = adminProviderImpl;
	}
	
	

}
