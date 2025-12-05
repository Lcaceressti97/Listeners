package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.NodeEventCause;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

@Remote
public interface IManagerCauseRemote extends IManagerPersistence<NodeEventCause> {

	List<NodeEventCause> getNodeEventCauseList() throws BasePersistenceException;
	
}
