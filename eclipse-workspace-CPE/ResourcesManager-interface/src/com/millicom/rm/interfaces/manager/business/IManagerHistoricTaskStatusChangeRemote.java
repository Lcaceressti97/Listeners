package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.HistoricTaskStatusChange;
import com.millicom.rm.entity.business.Task;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * 
 * @author stefanini
 *
 */
@Remote
public interface IManagerHistoricTaskStatusChangeRemote extends IManagerPersistence<HistoricTaskStatusChange>{

	/**
	 * Gets a task status historic of the task
	 * @param taskTarget
	 * @return
	 * @throws BasePersistenceException 
	 */
	List<HistoricTaskStatusChange> getHistoricByTask(Task taskTarget) throws BasePersistenceException;

}
