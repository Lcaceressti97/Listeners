package com.millicom.rm.files;

import java.util.Comparator;

/**
 * Clase que servira para ordenar los datos que se cargan de un archivo por su numero de fila
 * 
 * @author gquinones
 * 
 */
public class DataFileOrder implements Comparator<MappedFileClassBase> {

	/*
	 * (non-Javadoc)
	 * @see java.util.Comparator#compare(java.lang.Object, java.lang.Object)
	 */
	public int compare(MappedFileClassBase cbda1, MappedFileClassBase cbda2) {
		return cbda1.getRowNumber().compareTo(cbda2.getRowNumber());
	}
}
