package com.millicom.rm.web.beans.async.jobparam;

import java.io.Serializable;
import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.event.ActionEvent;

import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.entity.async.JobBatch;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;
import com.millicom.rm.web.util.FacesMessages;

/**
 * 
 * @author stefanini
 *
 */
@ManagedBean(name = "adminJobParameterView")
@ViewScoped
public class AdminJobParameterView extends ManagedBeanBase implements Serializable{

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The logger attribute
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(AdminJobParameterView.class);
	
	/**
	 * The SECTION_MANAGER_JOB_PARAMETER
	 */
	private static final String SECTION_MANAGER_JOB_PARAMETER = "sectionAdminJobParameters";
	
	/**
	 * The adminJobParameterImpl
	 */
	private AdminJobParameterImpl adminJobParameterImpl; 
	
	/**
	 * 
	 */
	private static final String ATTRIBUTE_JOB_BATCH = "jobBatch";
	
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
		return getAdminJobParameterImpl();
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_MANAGER_JOB_PARAMETER;
	}
	
	/**
	 * @param event
	 */
	public void initJobParams(ActionEvent event){
		try {
			JobBatch jobBatch = (JobBatch) event.getComponent().getAttributes().get(ATTRIBUTE_JOB_BATCH);
			getAdminJobParameterImpl().init(jobBatch);
		} catch (BaseException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(e.getMessage(), e);
		}
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_MANAGER_JOB_PARAMETER, new DataSection(EnumSectionType.TABLE,1));
		return sections;		
	}

	/**
	 * @return the adminJobParameterImpl
	 */
	public AdminJobParameterImpl getAdminJobParameterImpl() {
		if(adminJobParameterImpl == null){
			adminJobParameterImpl = new AdminJobParameterImpl();
		}
		return adminJobParameterImpl;
	}

	/**
	 * @param adminJobParameterImpl the adminJobParameterImpl to set
	 */
	public void setAdminJobParameterImpl(AdminJobParameterImpl adminJobParameterImpl) {
		this.adminJobParameterImpl = adminJobParameterImpl;
	}
	
	

}
