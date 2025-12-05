package com.millicom.rm.web.beans.export;

import java.io.Serializable;
import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.event.ActionEvent;

import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;
import com.millicom.rm.web.util.FacesMessages;

/**
 * @author gquinones
 *
 */
@ManagedBean(name = "exportDataModelView")
@ViewScoped
public class ExportDataModelView extends ManagedBeanBase implements Serializable{
	
	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The logger attribute
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ExportDataModelView.class);
	
	/**
	 * The SECTION_FILE_UPLOAD
	 */
	private static final String SECTION_EXPORT_DATA_MODEL = "sectionExportDataModel";
	
	/**
	 * The exportDataModelImpl
	 */
	private ExportDataModelImpl exportDataModelImpl; 
	
	/**
	 * 
	 */
	private static final String ATTRIBUTE_BEAN_NAME = "currentManagedBean";
	
	/**
	 * The ATTRIBUTE_CURRENT_SECTION
	 */
	private static final String ATTRIBUTE_CURRENT_SECTION = "currentSection";
	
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
		return getExportDataModelImpl();
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_EXPORT_DATA_MODEL;
	}
	
	/**
	 * @param event
	 */
	public void initExport(ActionEvent event){
		try {
			String beanName = (String) event.getComponent().getAttributes().get(ATTRIBUTE_BEAN_NAME);
			String currentSection = (String) event.getComponent().getAttributes().get(ATTRIBUTE_CURRENT_SECTION);
			getExportDataModelImpl().init(beanName, currentSection);
		} catch (BaseException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(e.getMessage(), e);
		}
	}
	
	/**
	 * @param event
	 */
	public void export(){
		try {
			getExportDataModelImpl().export();
		} catch (ValidationException eval) {
			showMessageError(eval);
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
		sections.put(SECTION_EXPORT_DATA_MODEL, new DataSection(EnumSectionType.FORM,1));
		return sections;		
	}

	/**
	 * @return the exportDataModelImpl
	 */
	public ExportDataModelImpl getExportDataModelImpl() {
		if(exportDataModelImpl == null){
			exportDataModelImpl = new ExportDataModelImpl();
		}
		return exportDataModelImpl;
	}

	/**
	 * @param exportDataModelImpl the exportDataModelImpl to set
	 */
	public void setExportDataModelImpl(ExportDataModelImpl exportDataModelImpl) {
		this.exportDataModelImpl = exportDataModelImpl;
	}
}
