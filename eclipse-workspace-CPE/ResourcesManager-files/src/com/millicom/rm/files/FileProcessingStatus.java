package com.millicom.rm.files;

import java.io.File;
import java.io.Serializable;
import java.util.List;

import org.apache.commons.lang.builder.ReflectionToStringBuilder;
import org.apache.commons.lang.builder.ToStringStyle;

import com.millicom.rm.api.enums.EnumFileProcessingStatus;

/**
 * Class to store the data on the response of an upload / file generation
 * 
 * @author gquinones
 * 
 */
public class FileProcessingStatus implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Contains the reference to the file errors
	 */
	private File errorsFile;
	
	/**
	 * 
	 */
	private File processedFile;

	/**
	 * 
	 */
	private EnumFileProcessingStatus status;

	/**
	 * 
	 */
	private List<MappedFileClassBase> loadedData;

	/**
	 * 
	 */
	public FileProcessingStatus() {
	}

	/**
	 * @param status
	 */
	public FileProcessingStatus(EnumFileProcessingStatus status) {
		this.status = status;
	}

	/**
	 * @param status
	 * @param loadedData
	 */
	public FileProcessingStatus(EnumFileProcessingStatus status, List<MappedFileClassBase> loadedData) {
		this.status = status;
		this.loadedData = loadedData;
	}
	
	/**
	 * @param status
	 * @param loadedData
	 * @param processedFile
	 */
	public FileProcessingStatus(EnumFileProcessingStatus status, List<MappedFileClassBase> loadedData, File processedFile) {
		this.status = status;
		this.loadedData = loadedData;
		this.processedFile = processedFile;
	}

	/**
	 * @param status
	 * @param errorsFile
	 */
	public FileProcessingStatus(EnumFileProcessingStatus status, File errorsFile) {
		this.errorsFile = errorsFile;
		this.status = status;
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
	 * @return
	 */
	public EnumFileProcessingStatus getStatus() {
		return status;
	}

	/**
	 * @param status
	 */
	public void setStatus(EnumFileProcessingStatus status) {
		this.status = status;
	}

	/**
	 * @return
	 */
	public List<MappedFileClassBase> getLoadedData() {
		return loadedData;
	}

	/**
	 * @param loadedData
	 */
	public void setLoadedData(List<MappedFileClassBase> loadedData) {
		this.loadedData = loadedData;
	}
	
	/**
	 * @return
	 */
	public File getProcessedFile() {
		return processedFile;
	}
	
	/**
	 * @param processedFile
	 */
	public void setProcessedFile(File processedFile) {
		this.processedFile = processedFile;
	}

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return ReflectionToStringBuilder.toString(this, ToStringStyle.SHORT_PREFIX_STYLE, false);
	}
}