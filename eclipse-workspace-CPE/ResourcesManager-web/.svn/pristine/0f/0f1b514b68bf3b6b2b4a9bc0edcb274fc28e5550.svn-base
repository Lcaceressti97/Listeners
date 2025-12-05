package com.millicom.rm.web.beans.files;


import java.io.Serializable;

import com.millicom.rm.entity.files.FileConfiguration;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * @author gquinones
 *
 */
public class FileConfigurationList extends ListDataModelEditable<FileConfiguration> implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<FileConfiguration> getManagerPersistence() {
		return HandlerLookupEjb.getFileConfigurationManager();
	}
}
