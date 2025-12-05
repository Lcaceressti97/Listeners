package com.millicom.rm.files.loader;

import com.millicom.rm.api.enums.EnumFileFormat;
import com.millicom.rm.files.ErrorFileGenerator;

/**
 * Factory loader file
 * 
 * @author gquinones
 * 
 */
public final class LoaderFileFactory {

	/**
	 * Unica instancia de la fabrica
	 */
	private final static LoaderFileFactory instance = new LoaderFileFactory();

	/**
	 * Se deja el constructor privado para la implementacion del Singleton
	 */
	private LoaderFileFactory() {
	}

	/**
	 * Retorna la unica instancia de la fabrica
	 * 
	 * @return
	 */
	public static LoaderFileFactory getInstance() {
		return instance;
	}

	/**
	 * 
	 * @param format
	 * @param errorFile
	 * @return
	 */
	public LoaderFile getLoadProcessor(EnumFileFormat format, ErrorFileGenerator errorFile) {
		switch (format) {
			case SEPARATOR_DELIMITED:
				return new LoaderDelimitedFile(errorFile);
			case EXCEL:
				return new LoaderExcelFile(errorFile);
			case CSV:
				return new LoaderDelimitedFile(errorFile);	
			default:
				return null;
		}
	}
}