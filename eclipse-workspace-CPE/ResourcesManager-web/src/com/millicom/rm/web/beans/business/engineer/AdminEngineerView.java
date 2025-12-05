package com.millicom.rm.web.beans.business.engineer;

import java.io.Serializable;
import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;

/**
 * 
 * @author mcepeda
 *
 */
@ManagedBean(name = "adminEngineerView")
@SessionScoped
public class AdminEngineerView extends ManagedBeanBase implements Serializable {

    /**
     * The serialVersionUID
     */
    private static final long serialVersionUID = 1L;

    /**
     * The SECTION_MANAGER_ENGINEER constant
     */
    private static final String SECTION_MANAGER_ENGINEER = "sectionAdminEngineers";

    /**
     * The SECTION_MANAGER_ENGINEER constant
     */
    private static final String SECTION_ENGINEER_FORM = "sectionEngineerForm";

    /**
     * The adminEngineerImpl attribute
     */
    private AdminEngineerImpl adminEngineerImpl;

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
	return getAdminEngineerImpl();
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
     */
    @Override
    public String getFirstActiveSection() {
	return SECTION_MANAGER_ENGINEER;
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
     */
    @Override
    public HashMap<String, DataSection> getDefinedFormSections() {
	HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
	sections.put(SECTION_MANAGER_ENGINEER, new DataSection(EnumSectionType.TABLE, 1));
	sections.put(SECTION_ENGINEER_FORM, new DataSection(EnumSectionType.FORM, 1));
	return sections;
    }

    /**
     * @return the adminEngineerImpl
     */
    public AdminEngineerImpl getAdminEngineerImpl() {
	if (adminEngineerImpl == null) {
	    adminEngineerImpl = new AdminEngineerImpl();
	}
	return adminEngineerImpl;
    }

    /**
     * @param adminEngineerImpl
     *            the adminEngineerImpl to set
     */
    public void setAdminEngineerImpl(AdminEngineerImpl adminEngineerImpl) {
	this.adminEngineerImpl = adminEngineerImpl;
    }

    /**
     * 
     */
    public void nextStep() {
	try {
	    adminEngineerImpl.nextStep();
	} catch (ValidationException e) {
	    showMessageError(e);
	}
    }

    public void saveEngineerHistory() {
	try {
	    adminEngineerImpl.saveEngineerHistory();
	} catch (ValidationException e) {
	    showMessageError(e);
	}
    }
}
