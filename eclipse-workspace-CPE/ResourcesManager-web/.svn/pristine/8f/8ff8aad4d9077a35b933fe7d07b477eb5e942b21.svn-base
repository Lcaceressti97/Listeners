package com.millicom.rm.web.beans.business.closingreason;

import java.io.Serializable;

import com.millicom.rm.entity.business.ClosingReason;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * 
 * @author stefanini
 *
 */
public class ClosingReasonList extends ListDataModelEditable<ClosingReason>
		implements Serializable {

	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	@Override
	protected IManagerPersistence<ClosingReason> getManagerPersistence() {
		return HandlerLookupEjb.getClosingReasonManager();
	}
	
}
