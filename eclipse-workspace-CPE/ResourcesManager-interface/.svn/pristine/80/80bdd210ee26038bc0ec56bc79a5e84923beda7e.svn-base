/**
 * 
 */
package com.millicom.rm.interfaces.manager.business;

import java.util.List;

import javax.ejb.Remote;

import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.entity.business.EngineerSkill;
import com.millicom.rm.interfaces.manager.IManagerPersistence;

/**
 * @author stefanini
 *
 */
@Remote
public interface IManagerEngineerSkillRemote extends
		IManagerPersistence<EngineerSkill> {
	
	/**
	 * Gets the engineer's skills according to engineer id
	 * @param id
	 * @return {@link List}
	 */
	public List<EngineerSkill> getEngineerSkillByEngineerId(Long id) throws BasePersistenceException;

	/**
	 * Deletes all engineers skills according to the engineer id
	 * @param id
	 */
	public void deleteEngineerSkillByEngineerId(Long id); 

}
