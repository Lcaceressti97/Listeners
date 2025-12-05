package com.millicom.rm.web.beans.business.tasktypecategory;

import java.io.Serializable;

import com.millicom.rm.entity.business.TaskTypeCategory;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * 
 * @author stefanini
 *
 */
public class TaskTypeCategoryList extends
		ListDataModelEditable<TaskTypeCategory> implements Serializable {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<TaskTypeCategory> getManagerPersistence() {
		return HandlerLookupEjb.getTaskTypeCategoryManager();
	}
}
