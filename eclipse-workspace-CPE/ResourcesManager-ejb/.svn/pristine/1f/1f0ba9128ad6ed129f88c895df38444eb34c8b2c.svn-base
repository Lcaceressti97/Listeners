/**
 * 
 */
package com.millicom.rm.ejb.manager.business;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.EngineerHistoryCategory;
import com.millicom.rm.interfaces.manager.business.IEngineerHistoryCategoryRemote;
/**
 * @author jddiaz
 *
 */

@Stateless(mappedName = "ManagerEngineerHistoryCategoryBean")
public class ManagerEngineeHistoryCategoryBean extends ManagerPersistence<EngineerHistoryCategory>
implements IEngineerHistoryCategoryRemote{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	/**
	 * 
	 */
	
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	EntityManager em;
	
	public List<EngineerHistoryCategory> getEngineerHistoryCategoryData() {
		List<EngineerHistoryCategory> EngineerHC = em.createQuery("select e from EngineerHistoryCategory e order by e.id desc").getResultList();
		if (EngineerHC != null && !EngineerHC.isEmpty()) {
			return EngineerHC;
		} else {
			return new ArrayList<EngineerHistoryCategory>();
		}
		
	}
	
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}
	
	

}
