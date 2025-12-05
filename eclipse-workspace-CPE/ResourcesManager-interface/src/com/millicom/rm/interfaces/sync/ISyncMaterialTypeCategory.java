package com.millicom.rm.interfaces.sync;

import com.millicom.rm.api.enums.MaterialTypeCategory;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.SynchronizationException;

public interface ISyncMaterialTypeCategory {

	/**
	 * Creates material type category in Click if not exists
	 * 
	 * @param materialTypeCategory
	 * @throws SynchronizationException 
	 */
	public void create(MaterialTypeCategory materialTypeCategory) throws BasePersistenceException, SynchronizationException;
	
}
