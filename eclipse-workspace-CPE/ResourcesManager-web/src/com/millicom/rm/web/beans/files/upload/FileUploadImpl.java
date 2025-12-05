package com.millicom.rm.web.beans.files.upload;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Logger;

import org.primefaces.model.UploadedFile;

import com.millicom.rm.api.enums.EnumAttachmentType;
import com.millicom.rm.api.enums.EnumErrorType;
import com.millicom.rm.api.enums.EnumFileProcessingStatus;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.ValidationException;
import com.millicom.rm.api.lang.KeyMessages;
import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.api.util.FileUtil;
import com.millicom.rm.api.validations.DetailError;
import com.millicom.rm.api.validations.ResultMessage;
import com.millicom.rm.entity.files.FileConfiguration;
import com.millicom.rm.files.ErrorFileGenerator;
import com.millicom.rm.files.FileProcessingStatus;
import com.millicom.rm.files.MappedFileClassBase;
import com.millicom.rm.files.loader.FileUpload;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.web.common.BehaviorClear;
import com.millicom.rm.web.common.BehaviorGlobal;
import com.millicom.rm.web.common.BehaviorImport;
import com.millicom.rm.web.common.BehaviorSave;
import com.millicom.rm.web.common.ManagedBeanBase;
import com.millicom.rm.web.util.FacesUtil;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;

public class FileUploadImpl implements BehaviorGlobal, BehaviorClear, BehaviorSave, Serializable {

	/**
	 * Define el numero de archivos que se permiten cargar por pantalla
	 */
	private Integer numberFilesAllowed = 1;

	/**
	 * Variable que indica si se debe habilitar el boton para descargar los
	 * errores
	 */
	private Boolean enableDownloadFileErrors;

	/**
	 * Referencia al archivo que contiene los errores de estructura del archivo
	 */
	private File errorsFile;

	/**
	 * 
	 */
	private static final String ID_FIELD_FILE = "formFileUpload:fileUpload";

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private BehaviorImport beanImport;

	/**
	 * 
	 */
	private List<MappedFileClassBase> loadedData;

	/**
	 * 
	 */
	private FileUpload fileUpload;
	
	/**
	 * 
	 */
	private UploadedFile file;
	
	
	private static final RMLogger LOGGER = RMLoggerFactory.getLogger(FileUploadImpl.class);

	/**
	 * @param beanName
	 * @throws BaseException
	 */
	public void init(String beanName) throws BaseException {

		ManagedBeanBase managedBean = (ManagedBeanBase) FacesUtil.getBean(ManagedBeanBase.class, beanName);

		if (!(managedBean.getImpl() instanceof BehaviorImport)) {
			throw new BaseException("The class " + managedBean.getImpl().getClass().getName()
					+ " not implements the interface " + BehaviorImport.class.getName());
		}

		beanImport = (BehaviorImport) managedBean.getImpl();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSave#save()
	 */
	@Override
	public ResultMessage save() throws ValidationException, BaseException {
		
		// Se revisa si la lista de detalles no esta vacia
		if (loadedData != null && !loadedData.isEmpty()) {

			String fileName = fileUpload.getFileName();
			beanImport.importFile(loadedData);

			init();

			return new ResultMessage(KeyMessages.INFO_FILE_UPLOAD_PERSIST, fileName);
		}
		
		return null;
	}
	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSave#validateSave()
	 */
	@Override
	public void validateSave() throws ValidationException {
		
		this.fileUpload = getFileUpload();

		enableDownloadFileErrors = false;

		// Se validan requeridos
		List<DetailError> detailError = validateRequired();

		// Si hay errores se lanza la excepcion
		if (!detailError.isEmpty()) {
			clear();
			throw new ValidationException(detailError);
		}

		FileConfiguration fileConfiguration = null;
		try {
			fileConfiguration = HandlerLookupEjb.getFileConfigurationManager().getFileConfiguration(
					beanImport.getFileConfiguration());
		} catch (BasePersistenceException e) {
			LOGGER.debug("Error file upload, config not found", e);
			DetailError de = new DetailError();
			de.setCustomCodeError(KeyMessages.ERROR_FILE_UPLOAD_CONFIG_NOT_FOUND);
			de.setErrorType(EnumErrorType.CUSTOM);
			cleanLoadedFiles();
			throw new ValidationException(de);
		}
		
		this.fileUpload.setExtension(fileConfiguration.getFileFormat().getExtension());

		FileProcessingStatus processingStatus = HandlerLookupEjb.getFileUpload()
				.loadFile(fileUpload, fileConfiguration);

		// Si se encontraron errores se obtiene el archivo
		errorsFile = processingStatus.getErrorsFile();

		// Se revisa el estado de la carga
		if (EnumFileProcessingStatus.LOADED.equals(processingStatus.getStatus())) {
			
			loadedData = processingStatus.getLoadedData();

			// Se realizan las validaciones de negocio
			try {

				beanImport.validateImport(loadedData);			

			} catch (ValidationException e) {
				
				ValidationException excepcionValidacion = e.getCause() != null ? (ValidationException) e.getCause() : e;

				ErrorFileGenerator errorFileGenerator = new ErrorFileGenerator(beanImport.getFileConfiguration());

				// Se recorren todos los detalle de error y se agregan
				// al archivo
				if(excepcionValidacion != null && excepcionValidacion.getListErrors() != null){
					for (DetailError de : excepcionValidacion.getListErrors()) {
						errorFileGenerator.addError(de.getCustomCodeError(), de.getParamsCodeError());
					}

					// Se genera el archivo de error
					errorsFile = errorFileGenerator.generateFile();
					DetailError de = new DetailError();
					de.setCustomCodeError(KeyMessages.ERROR_FILE_UPLOAD_WITH_ERRORS);
					de.setErrorType(EnumErrorType.CUSTOM);
					clear();
					enableDownloadFileErrors = true;
					throw new ValidationException(de);		
				}
				
											
			}
		} else if (EnumFileProcessingStatus.PROCESSED_WITH_ERRORS.equals(processingStatus.getStatus())) {
			DetailError de = new DetailError();
			de.setCustomCodeError(KeyMessages.ERROR_FILE_UPLOAD_INVALID_STRUCTURE);
			de.setErrorType(EnumErrorType.CUSTOM);
			cleanLoadedFiles();
			enableDownloadFileErrors = true;
			throw new ValidationException(de);
		}
	}

	/**
	 * @return
	 */
	private List<DetailError> validateRequired() {
		List<DetailError> errors = new ArrayList<DetailError>();

		// Se verifica el archivo
		if (fileUpload == null || fileUpload.getContents() == null) {
			DetailError detailError = new DetailError();
			detailError.setErrorType(EnumErrorType.REQUIRED_FIELD);
			detailError.setIdFieldError(ID_FIELD_FILE);
			errors.add(detailError);
		}

		return errors;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorSave#preConfirmationSave()
	 */
	@Override
	public String preConfirmationSave() {

		StringBuilder messageConfirmation = new StringBuilder();

		if (fileUpload != null) {
			String message = MessagesProperties.getProperty(KeyMessages.INFO_CONFIRM_CREATE_USER,
					fileUpload.getFileName());
			messageConfirmation.append("<p>");
			messageConfirmation.append(message);
			messageConfirmation.append("</p>");
		}

		return messageConfirmation.toString();

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorClear#clear()
	 */
	@Override
	public void clear(){
		numberFilesAllowed = 1;
		enableDownloadFileErrors = false;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#init()
	 */
	@Override
	public void init() throws BaseException {
		cleanLoadedFiles();
		enableDownloadFileErrors = false;

	}

	/**
	 * 
	 */
	public void cleanLoadedFiles() {
		numberFilesAllowed = 1;
		fileUpload = null;
		enableDownloadFileErrors = false;
	}
	
	/**
	 * @return
	 */
	private FileUpload getFileUpload(){
		FileUpload fileUpload = new FileUpload();
		
		fileUpload.setContents(file.getContents());
		fileUpload.setContentType(file.getContentType());
		fileUpload.setFileName(file.getFileName());
		fileUpload.setSize(file.getSize());
		
		return fileUpload;
	}


	/*
	 * (non-Javadoc)
	 * 
	 * @see com.millicom.rm.web.common.BehaviorGlobal#cancel()
	 */
	@Override
	public void cancel() throws BaseException {
		init();
	}
	
	/**
     * @return
     */
    public UploadedFile getFile() {
        return file;
    }
 
    /**
     * @param file
     */
    public void setFile(UploadedFile file) {
        this.file = file;
    }

	/**
	 * @return
	 */
	public Integer getNumberFilesAllowed() {
		return numberFilesAllowed;
	}

	/**
	 * @param numberFilesAllowed
	 */
	public void setNumberFilesAllowed(Integer numberFilesAllowed) {
		this.numberFilesAllowed = numberFilesAllowed;
	}

	/**
	 * @return
	 */
	public Boolean getEnableDownloadFileErrors() {
		return enableDownloadFileErrors;
	}

	/**
	 * @param enableDownloadFileErrors
	 */
	public void setEnableDownloadFileErrors(Boolean enableDownloadFileErrors) {
		this.enableDownloadFileErrors = enableDownloadFileErrors;
	}

	/**
	 * @return
	 */
	public File getErrorsFile() {
		return errorsFile;
	}

	/**
	 * @param errorsFile
	 */
	public void setErrorsFile(File errorsFile) {
		this.errorsFile = errorsFile;
	}
	
	/**
	 * 
	 */
	public void generateFileErrors(){
		FileUtil.getInstance().downloadFile(errorsFile, "detailErrorsFile_"+new Date().getTime(), EnumAttachmentType.TXT, FacesUtil.getResponse());
    }
	
	/**
	 * @param fileUpload
	 */
	public void setFileUpload(FileUpload fileUpload) {
		this.fileUpload = fileUpload;
	}

	
	public BehaviorImport getBeanImport() {
		return beanImport;
	}

	
	public void setBeanImport(BehaviorImport beanImport) {
		this.beanImport = beanImport;
	}

	

	
	
	
}
