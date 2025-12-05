package com.millicom.rm.web.beans.business.reportMaterials;

import java.io.Serializable;
import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;

@ManagedBean(name = "adminReportMaterialsView")
@ViewScoped
public class AdminReportMaterialsView extends ManagedBeanBase implements Serializable{
	
	
	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The SECTION_MANAGER_TASK constant
	 */
	private static final String SECTION_MANAGER_REPORT_MATERIALS = "sectionAdminReportMaterials";
	
	/**
	 * The SECTION_MANAGER_TASK constant
	 */
	private static final String SECTION_FORM_REPORT_MATERIALS = "sectionGetReportMaterials";
	
	private AdminReportMaterialsImpl adminReportMaterialsImpl;
	
	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#init()
	 */
	@Override
	@PostConstruct
	public void init(){
		super.init();
	}
	
	
	@Override
	public BehaviorGlobal getImpl() {
		return getAdminReportMaterialsImpl();
	}
	
	@Override
	public String getFirstActiveSection() {
		return SECTION_MANAGER_REPORT_MATERIALS;
	}
	
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_MANAGER_REPORT_MATERIALS, new DataSection(EnumSectionType.TABLE,1,getAdminReportMaterialsImpl().getReportMaterialsList()));
		sections.put(SECTION_FORM_REPORT_MATERIALS, new DataSection(EnumSectionType.FORM,1));
		return sections;
	}
	
	
	public AdminReportMaterialsImpl getAdminReportMaterialsImpl() {
		if(adminReportMaterialsImpl == null){
			adminReportMaterialsImpl = new AdminReportMaterialsImpl();
		}
		return adminReportMaterialsImpl;
	}
	
	
	public void setAdminReportMaterialsImpl(AdminReportMaterialsImpl adminReportMaterialsImpl) {
		this.adminReportMaterialsImpl = adminReportMaterialsImpl;
	}
	
	
}