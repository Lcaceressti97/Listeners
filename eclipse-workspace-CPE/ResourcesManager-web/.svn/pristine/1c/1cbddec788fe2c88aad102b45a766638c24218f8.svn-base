package com.millicom.rm.web.sort;

import java.util.Comparator;

import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.entity.security.ActionMenu;

/**
 * 
 * @author gquinones
 *
 */
public class SortActionMenu implements Comparator<ActionMenu> {

	/* (non-Javadoc)
	 * @see java.util.Comparator#compare(java.lang.Object, java.lang.Object)
	 */
	@Override
	public int compare(ActionMenu actionMenu1, ActionMenu actionMenu2) {
		String nameMenu1 = MessagesProperties.getProperty(actionMenu1.getCodeMessage());
		String nameMenu2 = MessagesProperties.getProperty(actionMenu2.getCodeMessage());
		
		return nameMenu1.compareTo(nameMenu2);
	}
}