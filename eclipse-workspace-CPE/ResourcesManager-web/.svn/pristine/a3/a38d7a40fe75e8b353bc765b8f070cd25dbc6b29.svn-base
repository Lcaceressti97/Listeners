package com.millicom.rm.web.beans.business.material;

import java.io.Serializable;

import com.millicom.rm.entity.business.Material;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;


public class MaterialList extends ListDataModelEditable<Material> implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4949562427665033731L;

	@Override
	protected IManagerPersistence<Material> getManagerPersistence() {
		return HandlerLookupEjb.getMaterialManager();
	}

}
