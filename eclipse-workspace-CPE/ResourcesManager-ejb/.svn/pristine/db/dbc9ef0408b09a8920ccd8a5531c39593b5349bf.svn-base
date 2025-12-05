/**
 * 
 */
package com.millicom.rm.ejb.manager.business;

import java.util.HashMap;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.business.Provisioning;
import com.millicom.rm.interfaces.manager.business.IManagerProvisioningRemote;

/**
 * @author stefanini
 *
 */
@Stateless(mappedName="managerProvisioningBean")
public class ManagerProvisioningBean extends ManagerPersistence<Provisioning> implements IManagerProvisioningRemote{
	/**
	 * The serialVersionUID attribute
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerProvisioningBean.class);

	/**
	 * The em attribute
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.millicom.rm.api.persistence.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return em;
	}
	
	@Override
	public List<Provisioning> getProvisioningListByWarehouseMaterial(Long id) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();

		query.append("SELECT p ");
		query.append("FROM Provisioning p, WarehouseMaterial wh ");
		//query.append("LEFT JOIN WarehouseMaterial wm ON p.id = wm.id ");
		query.append("WHERE wh.id = p.WarehouseMaterial.id ");
		query.append("AND p.WarehouseMaterial.id = :MATERIAL_ID ");
//		query.append("AND WM.status = :STATUS ");
		// TODO Order by

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("MATERIAL_ID", id);
//		params.put("STATUS", EnumStatus.ACTIVE);
		
		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
		} catch (BasePersistenceException ex) {
			logger.error("Error getting the provisioning list with warehouse material id "+id, ex);
			throw ex;
		}
	}
}
