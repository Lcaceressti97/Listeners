package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;
import javax.persistence.EntityManager;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.Engineer;
import com.millicom.rm.entity.business.EngineerHistory;
import com.millicom.rm.entity.security.User;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

@Remote
public interface IEngineerHistoryRemote  extends IManagerPersistence<EngineerHistory>  {
	
	public EngineerHistory insertEngineerHistory(EngineerHistory eHistory) throws BasePersistenceException;
	public void updateEngineerHistory(EngineerHistory engineerHistory) throws BasePersistenceException;
	public void deleteEngineerHistory(EngineerHistory selectedEngineerHistory) throws BasePersistenceException;
	public List<EngineerHistory> getEnginnerHistoryData(Engineer engineer) throws BasePersistenceException;
	public User getUser(String username);

}
