package com.millicom.rm.web.beans.async.jobbatch;


import java.io.Serializable;

import com.millicom.rm.entity.async.JobBatch;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * @author gquinones
 *
 */
public class JobBatchList extends ListDataModelEditable<JobBatch> implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<JobBatch> getManagerPersistence() {
		return HandlerLookupEjb.getJobBatchManager();
	}
}
