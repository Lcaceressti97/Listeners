package com.millicom.rm.web.beans.business.location;

import java.io.Serializable;

import com.millicom.rm.entity.business.Location;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * 
 * @author stefanini
 *
 */
public class LocationList  extends ListDataModelEditable<Location> implements Serializable{

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	/*
	 * (non-Javadoc)
	 * @see com.millicom.rm.web.common.DataModel#getManagerPersistence()
	 */
	@Override
	protected IManagerPersistence<Location> getManagerPersistence() {
		return HandlerLookupEjb.getLocationManager();
	}

}
