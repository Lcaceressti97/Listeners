package com.millicom.rm.web.beans.business.skill;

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
 * 
 * @author stefanini
 *
 */
@ManagedBean(name = "adminSkillView")
@ViewScoped
public class AdminSkillView extends ManagedBeanBase implements Serializable {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The adminSkillImpl
	 */
	private AdminSkillImpl adminSkillImpl;

	/**
	 * The SECTION_MANAGER_TASK_TYPE_CATEGORY constant
	 */
	private static final String SECTION_MANAGER_SKILL = "sectionAdminSkills";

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
		return getAdminSkillImpl();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_MANAGER_SKILL;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_MANAGER_SKILL, new DataSection(
				EnumSectionType.TABLE, 1));
		return sections;
	}

	/**
	 * @return the adminSkillImpl
	 */
	public AdminSkillImpl getAdminSkillImpl() {
		if (adminSkillImpl == null) {
			adminSkillImpl = new AdminSkillImpl();
		}
		return adminSkillImpl;
	}

	/**
	 * @param adminSkillImpl
	 *            the adminSkillImpl to set
	 */
	public void setAdminSkillImpl(AdminSkillImpl adminSkillImpl) {
		this.adminSkillImpl = adminSkillImpl;
	}
}
