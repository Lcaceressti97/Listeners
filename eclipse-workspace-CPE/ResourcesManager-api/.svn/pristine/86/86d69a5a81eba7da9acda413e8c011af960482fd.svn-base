package com.millicom.rm.api.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

import com.millicom.rm.api.entity.EntityBase;

public class CollectionUtil {

	/**
	 * Obtiene una lista que contiene las <code>list.subList</code> que se aplicaron al <code>target</code> de acuerdo
	 * al tamaño fijado por <code>toSize</code>
	 * 
	 * @param target
	 * @param toSize
	 * @return
	 */
	@SuppressWarnings("rawtypes")
	public static List<List> toSubList(List target, int toSize) {
		List<List> t = new LinkedList<List>();

		if (target != null && target.size() > toSize) {

			int toIndex = toSize;

			for (int i = 0; i < target.size();) {
				t.add(target.subList(i, toIndex));

				i = toIndex;
				toIndex = (target.size() < (toIndex + toSize)) ? target.size() : (toIndex + toSize);
			}

		}
		else {
			t.add(target);
		}

		return t;
	}
	
	/**
	 * Safe alternative to addAll in java.util.Collection
	 * 
	 * Source: https://stackoverflow.com/questions/30739105/any-null-safe-alternative-to-arraylist-addall/30739224#30739224
	 * 
	 * @param list
	 * @param c
	 */
	public static <E> void addAllIfNotNull(List<E> list, Collection<? extends E> c) {
	    if (c != null)
	        list.addAll(c);
	}
	
	/**
	 * Add element to list if the element is not a null value
	 * 
	 * @param list
	 * @param c
	 */
	public static <E> void addIfNotNull(List<E> list, E c) {
	    if (c != null)
	        list.add(c);
	}
	
	/**
	 * Return list with ids of entities in param list
	 * 
	 * @param list
	 * @return
	 */
	public static <E extends EntityBase> List<Long> getIdsList(List<E> list){
		List<Long> result = new ArrayList<Long>();
		
		Iterator<E> i = list.iterator();
		while(i.hasNext()){
			result.add(i.next().getId());
		}
		
		return result;
	}

}
