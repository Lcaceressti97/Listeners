package com.millicom.rm.web.beans.business.calendar;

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
@ManagedBean(name = "adminCalendarView")
@SessionScoped
public class AdminCalendarView extends ManagedBeanBase implements Serializable{

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The SECTION_MANAGER_CALENDAR constant
	 */
	private static final String SECTION_MANAGER_CALENDAR = "sectionAdminCalendars";
	
	/**
	 * The SECTION_CALENDAR_FORM form
	 */
	private static final String SECTION_CALENDAR_FORM = "sectionCalendarForm";

	/**
	 * The adminCalendarImpl
	 */
	private AdminCalendarImpl adminCalendarImpl;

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
		return getAdminCalendarImpl();
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_MANAGER_CALENDAR;
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_MANAGER_CALENDAR, new DataSection(EnumSectionType.TABLE,1));
		sections.put(SECTION_CALENDAR_FORM, new DataSection(EnumSectionType.FORM,1));
		return sections;
	}
	
	/**
	 * 
	 */
	public void addInterval(){		
		try {
			adminCalendarImpl.addInterval();
		} catch (ValidationException e) {
			showMessageError(e);
		}
	}

	/**
	 * @return the adminCalendarImpl
	 */
	public AdminCalendarImpl getAdminCalendarImpl() {
		if(adminCalendarImpl == null){
			adminCalendarImpl = new AdminCalendarImpl();
		}
		return adminCalendarImpl;
	}

	/**
	 * @param adminCalendarImpl the adminCalendarImpl to set
	 */
	public void setAdminCalendarImpl(AdminCalendarImpl adminCalendarImpl) {
		this.adminCalendarImpl = adminCalendarImpl;
	}
	
	
	
	

}
