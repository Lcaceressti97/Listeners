package com.millicom.rm.web.beans.security.user;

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
@ManagedBean(name = "changePasswordView")
@ViewScoped
public class ChangePasswordView extends ManagedBeanBase implements Serializable{

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The changePasswordImpl attribute
	 */
	private ChangePasswordImpl changePasswordImpl;
	
	
	private final static String SECTION_CHANGE_CONT="sectionChangePassword";
	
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
		return getChangePasswordImpl();
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_CHANGE_CONT;
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_CHANGE_CONT, new DataSection(EnumSectionType.FORM,1, Arrays.asList(EnumPageActions.SAVE)));
		return sections;
	}

	/**
	 * @return the changePasswordImpl
	 */
	public ChangePasswordImpl getChangePasswordImpl() {
		if(changePasswordImpl == null){
			changePasswordImpl = new ChangePasswordImpl();
		}
		return changePasswordImpl;
	}

	/**
	 * @param changePasswordImpl the changePasswordImpl to set
	 */
	public void setChangePasswordImpl(ChangePasswordImpl changePasswordImpl) {
		this.changePasswordImpl = changePasswordImpl;
	}
}
