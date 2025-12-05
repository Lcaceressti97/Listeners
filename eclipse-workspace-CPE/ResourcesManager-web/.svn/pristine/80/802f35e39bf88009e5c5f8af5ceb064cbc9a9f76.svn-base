/**
 * 
 */
package com.millicom.rm.web.beans.business.engineer.history;

import java.util.List;

import com.millicom.rm.entity.business.EngineerHistory;
import com.millicom.rm.entity.business.EngineerHistoryCategory;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.interfaces.manager.business.IEngineerHistoryRemote;
import com.millicom.rm.web.common.ListDataModelEditable;
/**
 * @author jddiaz
 *
 */
public class EngineerHistoryCategoryList extends ListDataModelEditable<EngineerHistoryCategory> {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public EngineerHistoryCategoryList() {
		super();
		super.setShowNewRow(false);
	}
	
	@Override
	protected IManagerPersistence<EngineerHistoryCategory> getManagerPersistence() {
		return HandlerLookupEjb.getEngineerHistoryCategoryManagerBean();
	}

}
