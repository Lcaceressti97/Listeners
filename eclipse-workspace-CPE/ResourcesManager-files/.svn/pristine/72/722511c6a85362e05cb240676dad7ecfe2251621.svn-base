package com.millicom.rm.files.exceptions;

import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.files.ErrorFileGenerator;

/**
 * Exception to be thrown by the component class file processing to indicate that an error occurred in the process
 * 
 * @author ascubides<ascubides@stefanini.com>
 * 
 */
public class FileProcessingException extends BaseException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	private ErrorFileGenerator errorFileGenerator;

	/**
	 * @param mensajeValidacion
	 */
	public FileProcessingException(String mensajeValidacion) {
		super(mensajeValidacion);
	}

	/**
	 * @param mensajeValidacion
	 * @param ErrorFileGenerator
	 */
	public FileProcessingException(String mensajeValidacion, ErrorFileGenerator errorFileGenerator) {
		super(mensajeValidacion);
		this.errorFileGenerator = errorFileGenerator;
	}

	/**
	 * @param ErrorFileGenerator
	 */
	public FileProcessingException(ErrorFileGenerator errorFileGenerator) {
		super("Se generaron errores cargando el archivo");
		this.errorFileGenerator = errorFileGenerator;
	}

	/**
	 * @return
	 */
	public ErrorFileGenerator getErrorFileGenerator() {
		return errorFileGenerator;
	}
}
