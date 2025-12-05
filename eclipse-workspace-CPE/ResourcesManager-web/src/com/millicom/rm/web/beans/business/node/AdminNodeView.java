package com.millicom.rm.web.beans.business.node;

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
@ManagedBean(name = "adminNodeView")
@SessionScoped
public class AdminNodeView extends ManagedBeanBase implements Serializable{

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The adminNodeImpl
	 */
	private AdminNodeImpl adminNodeImpl;
	

	/**
	 * The SECTION_MANAGER_NODE constant
	 */
	private static final String SECTION_MANAGER_NODE = "sectionAdminNodes";
	
	/**
	 * The SECTION_MANAGER_PROVIDER form
	 */
	private static final String SECTION_NODE_FORM = "sectionNodeForm";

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
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getImpl()
	 */
	@Override
	public BehaviorGlobal getImpl() {
		return getAdminNodeImpl();
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_MANAGER_NODE;
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_MANAGER_NODE, new DataSection(
				EnumSectionType.TABLE, 1));
		sections.put(SECTION_NODE_FORM, new DataSection(EnumSectionType.FORM,1));
		return sections;
	}

	/**
	 * @return the adminNodeImpl
	 */
	public AdminNodeImpl getAdminNodeImpl() {
		if(adminNodeImpl == null){
			adminNodeImpl = new AdminNodeImpl();
		}
		
		return adminNodeImpl;
	}

	/**
	 * @param adminNodeImpl the adminNodeImpl to set
	 */
	public void setAdminNodeImpl(AdminNodeImpl adminNodeImpl) {
		this.adminNodeImpl = adminNodeImpl;
	}
	
	

}
