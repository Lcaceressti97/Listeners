package com.millicom.rm.web.beans.files;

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
 * @author gquinones
 *
 */
@ManagedBean(name = "configureFileView")
@ViewScoped
public class ConfigureFileView extends ManagedBeanBase implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private static final String SECTION_CONFIGURE_FILE = "sectionConfigureFile";
	
	/**
	 * 
	 */
	private ConfigureFileImpl configureFileImpl;
	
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
		return getConfigureFileImpl();
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_CONFIGURE_FILE;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getDefinedFormSections()
	 */
	@Override
	public HashMap<String, DataSection> getDefinedFormSections() {
		HashMap<String, DataSection> sections = new HashMap<String, DataSection>();
		sections.put(SECTION_CONFIGURE_FILE, new DataSection(EnumSectionType.TABLE,1));
		return sections;		
	}
	
	/**
	 * @return
	 */
	public ConfigureFileImpl getConfigureFileImpl() {
		if(configureFileImpl == null){
			configureFileImpl = new ConfigureFileImpl();
		}
		return configureFileImpl;
	}

	/**
	 * @param configureFileImpl
	 */
	public void setConfigureFileImpl(ConfigureFileImpl configureFileImpl) {
		this.configureFileImpl = configureFileImpl;
	}
}
