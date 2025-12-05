package com.millicom.rm.web.beans.files.upload;

import java.io.Serializable;
import java.util.HashMap;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.event.ActionEvent;

import org.primefaces.event.FileUploadEvent;

import com.millicom.rm.api.enums.EnumSectionType;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.DataSection;
import com.millicom.rm.web.common.ManagedBeanBase;
import com.millicom.rm.web.util.FacesMessages;

/**
 * 
 * @author stefanini
 *
 */
@ManagedBean(name = "fileUploadView")
@ViewScoped
public class FileUploadView extends ManagedBeanBase implements Serializable{
	
	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The logger attribute
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(FileUploadView.class);
	
	/**
	 * The SECTION_FILE_UPLOAD
	 */
	private static final String SECTION_FILE_UPLOAD = "sectionFileUpload";
	
	/**
	 * The fileUploadImpl
	 */
	private FileUploadImpl fileUploadImpl; 
	
	/**
	 * 
	 */
	private static final String ATTRIBUTE_BEAN_NAME = "currentManagedBean";

	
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
		return getFileUploadImpl();
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.ManagedBeanBase#getFirstActiveSection()
	 */
	@Override
	public String getFirstActiveSection() {
		return SECTION_FILE_UPLOAD;
	}
	
	/**
	 * @param event
	 */
	public void initFileUpload(ActionEvent event){
		try {
			String beanName = (String) event.getComponent().getAttributes().get(ATTRIBUTE_BEAN_NAME);
			getFileUploadImpl().init(beanName);
		} catch (BaseException e) {
			FacesMessages.printMessageBundle(null, KeyMessages.ERROR_GLOBAL, FacesMessage.SEVERITY_ERROR);
			logger.error(e.getMessage(), e);
		}
	}
	
	 /**
	 * @param event
	 */
	public void upload(FileUploadEvent event) {
		
		try{	
	        getFileUploadImpl().setFile(event.getFile());
	        getFileUploadImpl().validateSave();
	        ResultMessage resultMessage = getFileUploadImpl().save();	 
			showResultMessage(resultMessage, "upload");	               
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
		sections.put(SECTION_FILE_UPLOAD, new DataSection(EnumSectionType.FORM,1));
		return sections;		
	}

	/**
	 * @return the fileUploadImpl
	 */
	public FileUploadImpl getFileUploadImpl() {
		if(fileUploadImpl == null){
			fileUploadImpl = new FileUploadImpl();
		}
		return fileUploadImpl;
	}

	/**
	 * @param fileUploadImpl the fileUploadImpl to set
	 */
	public void setFileUploadImpl(FileUploadImpl fileUploadImpl) {
		this.fileUploadImpl = fileUploadImpl;
	}

	
}
