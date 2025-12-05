package com.millicom.rm.interfaces.files;

import java.io.File;

import javax.ejb.Remote;

import com.millicom.rm.entity.files.FileConfiguration;
import com.millicom.rm.files.FileProcessingStatus;
import com.millicom.rm.files.loader.FileUpload;

/**
 * 
 * Procesar archivo de entrada
 * 
 * @author gquinones
 * 
 */
@Remote
public interface IFileUploadRemote {

	/**
	 * Toma el archivo indicado y lo carga segun la parametrizacion dada.
	 * 
	 * @param file
	 * @param FileConfiguration
	 * @return
	 */
	public FileProcessingStatus loadFile(File file, FileConfiguration fileConfiguration);
	
	/**
	 * @param fileUpload
	 * @param fileConfiguration
	 * @return
	 */
	public FileProcessingStatus loadFile(FileUpload fileUpload,  FileConfiguration fileConfiguration);
}
