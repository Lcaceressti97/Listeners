package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.HistoricAssignment;
import com.millicom.rm.entity.business.Task;

/**
 * 
 * @author stefanini
 *
 */
@Remote
public interface IManagerHistoricAssignmentRemote {

	/**
	 * Gets the historical of assignments
	 * 
	 * @param taskTarget
	 * @return
	 * @throws BasePersistenceException 
	 */
	List<HistoricAssignment> getHistoricByTask(Task task) throws BasePersistenceException;

}
