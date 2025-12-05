/**
 * 
 */
package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.EngineerHistoryCategory;
import com.millicom.rm.entity.business.NodeEventHistory;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author jddiaz
 *
 */

@Remote
public interface IEngineerHistoryCategoryRemote extends IManagerPersistence<EngineerHistoryCategory> {
	
	public List<EngineerHistoryCategory> getEngineerHistoryCategoryData() throws BasePersistenceException;

}
