package com.millicom.rm.files;

import java.io.Serializable;

import javax.persistence.Transient;

/**
 * Clase para definir la informacion minima que debe tener una clase que sirva como clase objetivo para una
 * configuracion de fila en archivos
 * 
 * @author gquinones
 * 
 */
public abstract class MappedFileClassBase implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Contiene el numero de la fila donde se encuetra la informacion del registro en un archivo
	 * 
	 */
	@Transient
	private Integer rowNumber;

	/**
	 * Devuelve el numero de la fila donde se encuetra la informacion del registro en un archivo
	 * 
	 * @return
	 */
	public Integer getRowNumber() {
		return rowNumber;
	}

	/**
	 * 
	 * @param recordRowNumberInFile
	 */
	public void setRowNumber(Integer rowNumber) {
		this.rowNumber = rowNumber;
	}
}
