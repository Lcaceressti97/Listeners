package com.millicom.rm.web.beans.files.row;

import java.io.Serializable;

import com.millicom.rm.entity.files.RowConfiguration;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * 
 * @author stefanini
 *
 */
public class RowConfigurationList extends ListDataModelEditable<RowConfiguration> implements Serializable {


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<RowConfiguration> getManagerPersistence() {
		return HandlerLookupEjb.getRowConfigurationManager();
	}

}
