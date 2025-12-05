/**
 * 
 */
package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.Assignment;
import com.millicom.rm.entity.business.AssignmentEngineer;
import com.millicom.rm.entity.business.Engineer;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author stefanini
 *
 */
@Remote
public interface IManagerAssignmentEngineerRemote extends
		IManagerPersistence<AssignmentEngineer> {

	/**
	 * Gets the assignments of the engineers
	 * 
	 * @param engineersId
	 * @return
	 * @throws BasePersistenceException 
	 */
	List<Assignment> getAssignmentsByEngineer(List<Long> engineersId) throws BasePersistenceException;

	/**
	 * Gets the assignments of the engineer
	 * 
	 * @param engineerId
	 * @return
	 * @throws BasePersistenceException 
	 */
	List<Assignment> getAssignmentsByEngineer(Long engineerId) throws BasePersistenceException;

	/**
	 * Gets the assignments of the engineers
	 * 
	 * @param target
	 * @return
	 * @throws BasePersistenceException 
	 */
	List<Assignment> getAssignmentsByEngineers(List<Engineer> engineers) throws BasePersistenceException;

}
