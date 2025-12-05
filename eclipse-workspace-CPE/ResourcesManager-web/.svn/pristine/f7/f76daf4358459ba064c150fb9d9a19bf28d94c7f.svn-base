package com.millicom.rm.web.beans.files.field;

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
import com.millicom.rm.entity.files.RowConfiguration;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;
import com.millicom.rm.web.util.FacesMessages;

/**
 * 
 * @author stefanini
 *
 */
@ManagedBean(name = "configureFieldView")
@ViewScoped
public class ConfigureFieldView extends ManagedBeanBase implements Serializable{

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The logger attribute
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ConfigureFieldView.class);
	
	/**
	 * The SECTION_CONFIGURE_FIELDS
	 */
	private static final String SECTION_CONFIGURE_FIELDS = "sectionConfigureFields";
	
	/**
	 * The configureFieldImpl
	 */
	private ConfigureFieldImpl configureFieldImpl; 
	
	/**
	 * 
	 */
	private static final String ATTRIBUTE_ROW_CONFIG = "rowConfig";
	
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
		return getConfigureFieldImpl();
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_CONFIGURE_FIELDS;
	}
	
	/**
	 * @param event
	 */
	public void initFieldsFile(ActionEvent event){
		try {
			RowConfiguration rowConfiguration = (RowConfiguration) event.getComponent().getAttributes().get(ATTRIBUTE_ROW_CONFIG);
			getConfigureFieldImpl().init(rowConfiguration);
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
		sections.put(SECTION_CONFIGURE_FIELDS, new DataSection(EnumSectionType.TABLE,1));
		return sections;		
	}

	/**
	 * @return the configureFieldImpl
	 */
	public ConfigureFieldImpl getConfigureFieldImpl() {
		if(configureFieldImpl == null){
			configureFieldImpl = new ConfigureFieldImpl();
		}
		return configureFieldImpl;
	}

	/**
	 * @param configureFieldImpl the configureFieldImpl to set
	 */
	public void setConfigureFieldImpl(ConfigureFieldImpl configureFieldImpl) {
		this.configureFieldImpl = configureFieldImpl;
	}
	
	

}
