package com.millicom.rm.api.enums;
/**
 * Enumeration to list the status of the file processing
 * 
 * @author gquinones
 *
 */
public enum EnumFileProcessingStatus{
	
	LOADED("enum.estadoProcesamientoArchivo.cargado"),
	GENERATED("enum.estadoProcesamientoArchivo.generado"),
	PROCESSED_WITH_ERRORS("enum.estadoProcesamientoArchivo.procesadoConErrores"),
	FAILED_COPYNG_LOCATION("enum.estadoProcesamientoArchivo.falloCopiando"),
	FAILED_GETTING_FILE_IN_LOCATION("enum.estadoProcesamientoArchivo.falloObteniendo");
	
	/**
	 * 
	 */
	private String message;
	
	/**
	 * @param message
	 */
	EnumFileProcessingStatus(String message) {
		this.message = message;
	}

	/* (non-Javadoc)
	 * @see com.millicom.core.enums.EnumBase#getMessage()
	 */
	public String getMessage() {
		return message;
	}

}
