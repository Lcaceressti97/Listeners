package com.millicom.rm.api.util;

import java.util.Comparator;

import com.millicom.rm.api.dto.Export;

/**
 * ExportColumnOrder.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 20-sep-2016 12:38:32 2016
 */
public class ExportColumnOrder implements Comparator<Export>{

	/* (non-Javadoc)
	 * @see java.util.Comparator#compare(java.lang.Object, java.lang.Object)
	 */
	@Override
	public int compare(Export o1, Export o2) {
		if(o1.getColumnOrder() != null &&  o2.getColumnOrder()!= null){
			return o1.getColumnOrder().compareTo(o2.getColumnOrder());
		}else{
			return 0;
		}
	}
}
