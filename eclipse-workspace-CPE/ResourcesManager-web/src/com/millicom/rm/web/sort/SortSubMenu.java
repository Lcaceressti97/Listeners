package com.millicom.rm.web.sort;

import java.util.Comparator;

import org.primefaces.model.menu.DefaultSubMenu;

/**
 * 
 * @author gquinones
 *
 */
public class SortSubMenu implements Comparator<DefaultSubMenu> {

	/* (non-Javadoc)
	 * @see java.util.Comparator#compare(java.lang.Object, java.lang.Object)
	 */
	@Override
	public int compare(DefaultSubMenu actionMenu1, DefaultSubMenu actionMenu2) {
		return actionMenu1.getLabel().compareTo(actionMenu2.getLabel());
	}
}