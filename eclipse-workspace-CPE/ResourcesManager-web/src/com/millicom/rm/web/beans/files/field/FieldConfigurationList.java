package com.millicom.rm.web.beans.files.field;

import java.io.Serializable;

import com.millicom.rm.entity.files.FieldConfiguration;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * 
 * @author stefanini
 *
 */
public class FieldConfigurationList extends ListDataModelEditable<FieldConfiguration> implements Serializable {


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<FieldConfiguration> getManagerPersistence() {
		return HandlerLookupEjb.getFieldConfigurationManager();
	}

}
