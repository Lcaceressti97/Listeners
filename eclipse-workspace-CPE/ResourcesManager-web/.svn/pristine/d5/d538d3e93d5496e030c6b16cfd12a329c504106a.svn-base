package com.millicom.rm.web.beans.async.jobbatch;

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
 * @author gquinones
 *
 */
@ManagedBean(name = "adminJobBatchView")
@ViewScoped
public class AdminJobBatchView extends ManagedBeanBase implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private static final String SECTION_MANAGER_JOB_BATCH = "sectionJobBatch";
	
	/**
	 * 
	 */
	private AdminJobBatchImpl adminJobBatchImpl;
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#init()
	 */
	@PostConstruct
	@Override
	public void init(){
		super.init();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getImpl()
	 */
	@Override
	public BehaviorGlobal getImpl() {		
		return getAdminJobBatchImpl();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_MANAGER_JOB_BATCH;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_MANAGER_JOB_BATCH, new DataSection(EnumSectionType.TABLE,1,
				Arrays.asList(EnumPageActions.DELETE, EnumPageActions.CLEAR, EnumPageActions.SEARCH)));
		return sections;		
	}
	
	/**
	 * @return
	 */
	public AdminJobBatchImpl getAdminJobBatchImpl() {
		if(adminJobBatchImpl == null){
			adminJobBatchImpl = new AdminJobBatchImpl();
		}
		return adminJobBatchImpl;
	}

	/**
	 * @param adminJobImpl
	 */
	public void setAdminJobBatchImpl(AdminJobBatchImpl adminJobBatchImpl) {
		this.adminJobBatchImpl = adminJobBatchImpl;
	}
}
