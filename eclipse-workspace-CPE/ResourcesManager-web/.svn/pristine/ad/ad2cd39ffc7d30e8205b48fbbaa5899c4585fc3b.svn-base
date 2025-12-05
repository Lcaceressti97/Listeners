package com.millicom.rm.web.beans.async.jobgroup;


import java.io.Serializable;

import com.millicom.rm.entity.async.JobGroup;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * @author gquinones
 *
 */
public class JobGroupList extends ListDataModelEditable<JobGroup> implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<JobGroup> getManagerPersistence() {
		return HandlerLookupEjb.getJobGroupManager();
	}
}
