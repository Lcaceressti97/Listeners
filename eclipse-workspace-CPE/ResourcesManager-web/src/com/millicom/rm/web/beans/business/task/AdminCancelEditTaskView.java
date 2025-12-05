package com.millicom.rm.web.beans.business.task;

import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import org.primefaces.context.RequestContext;

import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;
import com.millicom.rm.web.util.FacesMessages;

@ManagedBean(name = "adminCancelEditTaskView")
@SessionScoped
public class AdminCancelEditTaskView extends ManagedBeanBase implements Serializable {
	
	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The SECTION_RESULTS constant
	 */
	private static final String SECTION_RESULTS = "sectionResultsTask";
	
	private AdminCancelEditTaskImpl adminCancelEditTaskImpl;
	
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
		return getAdminCancelEditTaskImpl();
	}
	
	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {		
		return SECTION_RESULTS;
	}
	
	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_RESULTS, new DataSection(EnumSectionType.TABLE,1,getAdminCancelEditTaskImpl().getTaskList()));
		
		return sections;
	}
	
	public void handleEventCancelTask() throws ValidationException {
		try {
			getAdminCancelEditTaskImpl().cancelTask();
			getAdminCancelEditTaskImpl().init();
			
			FacesMessages.printMessageBundle(null, KeyMessages.SUCCESS_CANCEL_TASK,
					FacesMessage.SEVERITY_INFO);
		} catch(ValidationException ve) {
			throw ve;
		} catch (BaseException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL,
					FacesMessage.SEVERITY_ERROR);
		}
		
		RequestContext requestContext = RequestContext.getCurrentInstance();
		requestContext.update(Arrays.asList("formAdminCancelEditTask"));
	}
	
	public void handleEventCancelDialog() {
		getAdminCancelEditTaskImpl().getTaskTarget().setCancellationReason(null);
	}
	
	/**
	 * @return the adminCancelEditTaskImpl
	 */
	public AdminCancelEditTaskImpl getAdminCancelEditTaskImpl() {
		if(adminCancelEditTaskImpl == null)
			adminCancelEditTaskImpl = new AdminCancelEditTaskImpl();
		
		return adminCancelEditTaskImpl;
	}

	/**
	 * @param adminCancelEditTaskImpl the adminCancelEditTaskImpl to set
	 */
	public void setAdminCancelEditTaskImpl(AdminCancelEditTaskImpl adminCancelEditTaskImpl) {
		this.adminCancelEditTaskImpl = adminCancelEditTaskImpl;
	}

}
