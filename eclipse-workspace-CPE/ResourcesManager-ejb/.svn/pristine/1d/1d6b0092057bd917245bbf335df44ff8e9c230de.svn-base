package com.millicom.rm.ejb.files;

import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.ejb.Stateless;

import com.millicom.rm.api.enums.EnumFileProcessingStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.api.util.FileUtil;
import com.millicom.rm.entity.files.FieldConfiguration;
import com.millicom.rm.entity.files.FileConfiguration;
import com.millicom.rm.entity.files.RowConfiguration;
import com.millicom.rm.files.DataFileOrder;
import com.millicom.rm.files.ErrorFileGenerator;
import com.millicom.rm.files.FileProcessingStatus;
import com.millicom.rm.files.MappedFileClassBase;
import com.millicom.rm.files.exceptions.FileProcessingException;
import com.millicom.rm.files.loader.FileUpload;
import com.millicom.rm.files.loader.LoaderFile;
import com.millicom.rm.files.loader.LoaderFileFactory;
import com.millicom.rm.interfaces.files.IFileUploadRemote;
import com.millicom.rm.interfaces.manager.files.IManagerFieldConfigurationRemote;
import com.millicom.rm.interfaces.manager.files.IManagerRowConfigurationRemote;

/**
 * EJB que soporta la logica definida en el CU6101 - Procesar archivo de entrada
 * 
 * @author gquinones
 * 
 */
@Stateless(mappedName = "fileUploadBean")
public class FileUploadBean implements IFileUploadRemote {

	
	/**
	 * 
	 */
	@EJB
	private IManagerRowConfigurationRemote managerRowConfiguration;

	/**
	 * 
	 */
	@EJB
	private IManagerFieldConfigurationRemote managerFieldConfiguration;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(FileUploadBean.class);
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.files.IFileUploadRemote#loadFile(java.lang.String, java.lang.String, byte[], com.millicom.rm.entity.files.FileConfiguration)
	 */
	public FileProcessingStatus loadFile(FileUpload fileUpload,  FileConfiguration fileConfiguration){
		
		String temporalFolder = FileUtil.getInstance().getTemporalFolder();
		
		// Creates the temporal file
		File temporalFile = null;
		
		String fileName = FileUtil.getInstance().getFileName(fileUpload.getFileName()) + "_"+ new Date().getTime() +"."+ fileUpload.getExtension();

		try {
			temporalFile = FileUtil.getInstance().getOrCreateFile(temporalFolder, fileName);
		} catch (IOException e1) {
			logger.error("Error getting or building the temporal file: " + fileName, e1);		
			return null;
		}	
		FileUtil.getInstance().writeBytesIntoFile(fileUpload.getContents(), temporalFile);
		return  loadFile(temporalFile, fileConfiguration);
		
	}

	/*
	 * (non-Javadoc)
	 * @see com.millicom.core.ejb.interfaces.local.IInputFileProcessorLocal#cargarArchivo(java.io.File,
	 * com.millicom.core.entity.files.FileConfiguration)
	 */
	public FileProcessingStatus loadFile(File file, FileConfiguration fileConfiguration) {
		// create the error file generator component
		ErrorFileGenerator errorFile = new ErrorFileGenerator(fileConfiguration.getName());

		// gets the load processor by file configuration
		LoaderFile flp = LoaderFileFactory.getInstance().getLoadProcessor(
				fileConfiguration.getFileFormat(), errorFile);

		try {
			List<RowConfiguration> rowsConfiguration = managerRowConfiguration
					.getRowConfigurationList(fileConfiguration);

			Map<RowConfiguration, List<FieldConfiguration>> rowFieldConf;
			
			rowFieldConf = managerFieldConfiguration
						.getMapFileConfiguration(rowsConfiguration);

			// gets the file objects
			List<MappedFileClassBase> obj = flp.validateAndLoadData(file, rowFieldConf, rowsConfiguration);

			// order the data by row number
			Collections.sort(obj, new DataFileOrder());

			// return the loaded objects loaded
			return new FileProcessingStatus(EnumFileProcessingStatus.LOADED, obj, file);

		} catch (FileProcessingException eepa) {
			logger.error("Error loading the file with the configuration " + fileConfiguration.getName(), eepa);
			// gets the errors file
			File errorsFile = eepa.getErrorFileGenerator().generateFile();
			// return with the errors file
			return new FileProcessingStatus(EnumFileProcessingStatus.PROCESSED_WITH_ERRORS, errorsFile);		
			
		} catch (BasePersistenceException e) {
			logger.error("Error loading the file with the configuration " + fileConfiguration.getName(), e);
			return new FileProcessingStatus(EnumFileProcessingStatus.PROCESSED_WITH_ERRORS);	
			
		}
	}
}
