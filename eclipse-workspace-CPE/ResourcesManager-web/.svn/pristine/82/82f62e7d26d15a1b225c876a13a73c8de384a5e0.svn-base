/*
 * Classname: AdminShippingContractorView.java
 * @version 1/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.web.beans.business.shippingContractor;

import java.util.Arrays;
import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

import org.primefaces.context.RequestContext;

import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;

/**
 * The Class AdminShippingContractorView.
 */
@ViewScoped
@ManagedBean(name = "adminShippingContractorView")
public class AdminShippingContractorView extends ManagedBeanBase {
	
	/**
	 * The admin shipping contractor impl.
	 */
	private AdminShippingContractorImpl adminShippingContractorImpl;
	
	/**
	 * The Constant SECTION.
	 */
	private static final String SECTION = "sectionShipping";
	
	/**
	 * The is accept.
	 */
	private Boolean isAccept;

	/**
	 * The Constant serialVersionUID.
	 */
	private static final long serialVersionUID = 5885443213817133762L;
	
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


	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getImpl()
	 */
	@Override
	public BehaviorGlobal getImpl() {
		return getAdminShippingContractorImpl();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION, new DataSection(
				EnumSectionType.TABLE, 1));
		return sections;
	}
	
	/**
	 * Handle event accept.
	 */
	public void handleEventAccept() {
		isAccept = Boolean.TRUE;
	}

	/**
	 * Handle event reject.
	 */
	public void handleEventReject() {
		isAccept = Boolean.FALSE;
	}
	
	/**
	 * Handle event.
	 */
	public void handleEvent(){
		
		if(Boolean.TRUE.equals(isAccept)){
			getAdminShippingContractorImpl().accept();
		} else {
			getAdminShippingContractorImpl().reject();
		}
		
		RequestContext requestContext = RequestContext.getCurrentInstance();
		requestContext.update(Arrays.asList("formAdminMaterial"));
	}
	
	/**
	 * Gets the admin shipping contractor impl.
	 *
	 * @return the admin shipping contractor impl
	 */
	public AdminShippingContractorImpl getAdminShippingContractorImpl() {
		
		if(adminShippingContractorImpl == null){
			adminShippingContractorImpl = new AdminShippingContractorImpl();
		}
		
		return adminShippingContractorImpl;
	}

	
	/**
	 * Sets the admin shipping contractor impl.
	 *
	 * @param adminShippingContractorImpl
	 *            the new admin shipping contractor impl
	 */
	public void setAdminShippingContractorImpl(AdminShippingContractorImpl adminShippingContractorImpl) {
		this.adminShippingContractorImpl = adminShippingContractorImpl;
	}
	

	/**
	 * Gets the checks if is accept.
	 *
	 * @return the checks if is accept
	 */
	public Boolean getIsAccept() {
		return isAccept;
	}


	
	/**
	 * Sets the checks if is accept.
	 *
	 * @param isAccept
	 *            the new checks if is accept
	 */
	public void setIsAccept(Boolean isAccept) {
		this.isAccept = isAccept;
	}
	
	

}
