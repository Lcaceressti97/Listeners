package com.millicom.rm.web.beans.business.material;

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
@ManagedBean(name = "adminMaterialView")
@ViewScoped
public class AdminMaterialView extends ManagedBeanBase implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 378951405803324372L;

	private static final String SECTION_MANAGER_CLOSING_REASON = "sectionAdminMaterial";
	
	private AdminMaterialImpl adminMaterialImpl;
	
	
	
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


	@Override
	public BehaviorGlobal getImpl() {
		return getAdminMaterialImpl();
	}

	@Override
	public String getFirstActiveSection() {
		return SECTION_MANAGER_CLOSING_REASON;
	}

	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_MANAGER_CLOSING_REASON, new DataSection(
				EnumSectionType.TABLE, 1));
		
		return sections;
	}


	
	public AdminMaterialImpl getAdminMaterialImpl() {
		
		if(adminMaterialImpl == null){
			adminMaterialImpl = new AdminMaterialImpl();
		}
		
		return adminMaterialImpl;
	}


	
	public void setAdminMaterialImpl(AdminMaterialImpl adminMaterialImpl) {
		this.adminMaterialImpl = adminMaterialImpl;
	}
	
	

}
