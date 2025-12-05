package com.millicom.rm.web.beans.files.row;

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
import com.millicom.rm.entity.files.FileConfiguration;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;
import com.millicom.rm.web.util.FacesMessages;

/**
 * 
 * @author stefanini
 *
 */
@ManagedBean(name = "configureRowView")
@ViewScoped
public class ConfigureRowView extends ManagedBeanBase implements Serializable{

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The logger attribute
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ConfigureRowView.class);
	
	/**
	 * The SECTION_MANAGER_JOB_PARAMETER
	 */
	private static final String SECTION_CONFIGURE_ROWS = "sectionConfigureRows";
	
	/**
	 * The configureRowImpl
	 */
	private ConfigureRowImpl configureRowImpl; 
	
	/**
	 * 
	 */
	private static final String ATTRIBUTE_FILE_CONFIG = "fileConfig";
	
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
		return getConfigureRowImpl();
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_CONFIGURE_ROWS;
	}
	
	/**
	 * @param event
	 */
	public void initRowsFile(ActionEvent event){
		try {
			FileConfiguration fileConfiguration = (FileConfiguration) event.getComponent().getAttributes().get(ATTRIBUTE_FILE_CONFIG);
			getConfigureRowImpl().init(fileConfiguration);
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
		sections.put(SECTION_CONFIGURE_ROWS, new DataSection(EnumSectionType.TABLE,1));
		return sections;		
	}

	/**
	 * @return the configureRowImpl
	 */
	public ConfigureRowImpl getConfigureRowImpl() {
		if(configureRowImpl == null){
			configureRowImpl = new ConfigureRowImpl();
		}
		return configureRowImpl;
	}

	/**
	 * @param configureRowImpl the configureRowImpl to set
	 */
	public void setConfigureRowImpl(ConfigureRowImpl configureRowImpl) {
		this.configureRowImpl = configureRowImpl;
	}
}
