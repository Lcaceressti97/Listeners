package com.millicom.rm.web.beans.business.taskerror;

import java.io.Serializable;

import com.millicom.rm.entity.business.TaskError;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * 
 * @author stefanini
 *
 */
public class TaskErrorList extends ListDataModelEditable<TaskError> implements Serializable {


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<TaskError> getManagerPersistence() {
		return HandlerLookupEjb.getTaskErrorManager();
	}

}
