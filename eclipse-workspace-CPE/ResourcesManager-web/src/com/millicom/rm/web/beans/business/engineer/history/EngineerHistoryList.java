/**
 * 
 */
package com.millicom.rm.web.beans.business.engineer.history;

import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.entity.business.EngineerHistory;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.interfaces.manager.IManagerPersistence;
import com.millicom.rm.web.common.ListDataModelEditable;

/**
 * @author jddiaz
 *
 */
public class EngineerHistoryList extends ListDataModelEditable<EngineerHistory> {

    private static RMLogger logger = RMLoggerFactory.getLogger(EngineerHistoryList.class);

    public EngineerHistoryList() {
    }

    private static final long serialVersionUID = 1L;

    @Override
    protected IManagerPersistence<EngineerHistory> getManagerPersistence() {
	return HandlerLookupEjb.getEngineerHistoryManageBean();
    }

}
