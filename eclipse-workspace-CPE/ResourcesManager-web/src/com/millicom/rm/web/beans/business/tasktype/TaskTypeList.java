package com.millicom.rm.web.beans.business.tasktype;

import java.io.Serializable;

import com.millicom.rm.entity.business.TaskType;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * 
 * @author stefanini
 *
 */
public class TaskTypeList extends ListDataModelEditable<TaskType> implements
		Serializable {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<TaskType> getManagerPersistence() {
		return HandlerLookupEjb.getTaskTypeManager();
	}
	
}
