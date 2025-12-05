package com.millicom.rm.web.beans.async.jobparam;

import java.io.Serializable;

import com.millicom.rm.entity.async.JobParameter;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * 
 * @author stefanini
 *
 */
public class JobParameterList extends ListDataModelEditable<JobParameter> implements Serializable {


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<JobParameter> getManagerPersistence() {
		return HandlerLookupEjb.getJobParameterManager();
	}

}
