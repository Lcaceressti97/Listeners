package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.NodeEventHistory;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

@Remote
public interface IManagerNodeEventHistoryRemote extends IManagerPersistence<NodeEventHistory> {

	List<NodeEventHistory> getNodeEventHistoryListById(Long id) throws BasePersistenceException;
	
}
