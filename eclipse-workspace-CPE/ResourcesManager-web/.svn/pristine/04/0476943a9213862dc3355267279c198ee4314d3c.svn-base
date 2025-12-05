package com.millicom.rm.web.beans.async.jobgroup;

import java.io.Serializable;
import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.event.ActionEvent;

import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.JobExecutionException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.entity.async.JobGroup;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;
import com.millicom.rm.web.util.FacesMessages;

/**
 * @author gquinones
 *
 */
@SessionScoped
@ManagedBean(name = "jobSchedulingView")
public class JobSchedulingView extends ManagedBeanBase implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The logger attribute
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(JobSchedulingView.class);

	/**
	 * 
	 */
	private static final String SECTION_JOB_SCHEDULING = "sectionJobGroup";
	
	/**
	 * 
	 */
	private static final String SECTION_JOB_SCHEDULING_CREATE = "sectionJobGroupForm";
	
	/**
	 * 
	 */
	private static final String ATTRIBUTE_JOB_GROUP = "jobGroup";
	
	/**
	 * 
	 */
	private JobSchedulingImpl jobSchedulingImpl;
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#init()
	 */
	@PostConstruct
	public void init(){
		super.init();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getImpl()
	 */
	@Override
	public BehaviorGlobal getImpl() {		
		return getJobSchedulingImpl();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_JOB_SCHEDULING;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_JOB_SCHEDULING, new DataSection(EnumSectionType.TABLE,1));
		sections.put(SECTION_JOB_SCHEDULING_CREATE, new DataSection(EnumSectionType.FORM,1));
		return sections;		
	}
	
	/**
	 * @return
	 */
	public JobSchedulingImpl getJobSchedulingImpl() {
		if(jobSchedulingImpl == null){
			jobSchedulingImpl = new JobSchedulingImpl();
		}
		return jobSchedulingImpl;
	}

	/**
	 * @param jobSchedulingImpl
	 */
	public void setJobSchedulingImpl(JobSchedulingImpl jobSchedulingImpl) {
		this.jobSchedulingImpl = jobSchedulingImpl;
	}
	
	/**
	 * @param event
	 */
	public void initAssignJob(ActionEvent event){
		try {
			JobGroup jobGroup = (JobGroup) event.getComponent().getAttributes().get(ATTRIBUTE_JOB_GROUP);
			jobSchedulingImpl.initAssignJob(jobGroup);
		} catch (BaseException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(e.getMessage(), e);
		}
	}
	
	/**
	 * @param event
	 */
	public void assignJob(ActionEvent event){
		try {
			ResultMessage resultMessage = jobSchedulingImpl.assignJob();
			showResultMessage(resultMessage, "assignJob");
		} catch (BaseException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(e.getMessage(), e);
		}
	}
	
	/**
	 * @param event
	 */
	public void initStartOrSuspend(ActionEvent event){
		JobGroup jobGroup = (JobGroup) event.getComponent().getAttributes().get(ATTRIBUTE_JOB_GROUP);
		jobSchedulingImpl.setJobGroup(jobGroup);
	}
	
	/**
	 * @param event
	 */
	public void start(ActionEvent event){
		try {
			ResultMessage resultMessage = jobSchedulingImpl.start(jobSchedulingImpl.getJobGroup());
			showResultMessage(resultMessage, "start");
		} catch (JobExecutionException e) {
			FacesMessages.printMessageBundle(null, e.getMessage(), FacesMessage.SEVERITY_ERROR, jobSchedulingImpl.getJobGroup().getName());
			logger.error(e.getMessage(), e);	
		} catch (Exception e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(e.getMessage(), e);
		}
	}
	
	/**
	 * @param event
	 */
	public void suspend(ActionEvent event){
		try {
			ResultMessage resultMessage = jobSchedulingImpl.suspend(jobSchedulingImpl.getJobGroup());
			showResultMessage(resultMessage, "suspend");
		} catch (JobExecutionException e) {
			FacesMessages.printMessageBundle(null, e.getMessage(), FacesMessage.SEVERITY_ERROR, jobSchedulingImpl.getJobGroup().getName());
			logger.error(e.getMessage(), e);	
		} catch (Exception e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(e.getMessage(), e);
		}
	}
}
