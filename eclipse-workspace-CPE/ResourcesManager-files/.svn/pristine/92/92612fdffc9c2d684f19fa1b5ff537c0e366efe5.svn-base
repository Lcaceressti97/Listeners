package com.millicom.rm.files;

import java.util.Comparator;

import com.millicom.rm.entity.files.FieldConfiguration;

/**
 * Clase para ordenar una lista de FieldConfigurationr por el orden de procesamiento de forma ascendente
 * 
 * @author gquinones
 * 
 */
public class FieldConfigurationOrder implements Comparator<FieldConfiguration> {

	/*
	 * (non-Javadoc)
	 * @see java.util.Comparator#compare(java.lang.Object, java.lang.Object)
	 */
	public int compare(FieldConfiguration o1, FieldConfiguration o2) {
		if (o1.getProcessingOrder() == null) {
			return 1;
		}
		if (o2.getProcessingOrder() == null) {
			return -1;
		} else {
			return o1.getProcessingOrder().compareTo(o2.getProcessingOrder());
		}
	}
}
