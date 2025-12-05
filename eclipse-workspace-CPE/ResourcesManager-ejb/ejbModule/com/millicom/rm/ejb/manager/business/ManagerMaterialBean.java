package com.millicom.rm.ejb.manager.business;

import java.util.List;
import java.util.Map;

import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.apache.commons.lang.math.NumberUtils;

import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.enums.MaterialTypeCategory;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.exceptions.SynchronizationException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.ejb.sync.SyncMaterialType;
import com.millicom.rm.ejb.sync.SyncMaterialTypeCategory;
import com.millicom.rm.entity.business.Material;
import com.millicom.rm.interfaces.manager.business.IManagerMaterialRemote;
import com.millicom.rm.interfaces.sync.ISyncMaterialTypeCategory;
import com.millicom.rm.sync.util.SyncUtils;


@Stateless(mappedName = "managerMaterialBean")
public class ManagerMaterialBean extends ManagerPersistence<Material> implements IManagerMaterialRemote {
	
	private static final SyncMaterialTypeCategory SYNC_MATERIAL_TYPE_CATEGORY = new SyncMaterialTypeCategory();


	private static final SyncMaterialType SYNC_MATERIAL_TYPE = new SyncMaterialType();


	/**
	 * 
	 */
	private static final long serialVersionUID = -7958551552733510937L;


	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory
			.getLogger(ManagerMaterialBean.class);
	
	
	/**
	 * The em attribute
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager em;

	@Override
	protected EntityManager getEntityManager() {
		return em;
	}
	
	public Boolean existName(Material  material){
		
		Long count = (Long)em.createQuery("SELECT COUNT(material) "
				+ "FROM Material material "
				+ "WHERE UPPER(material.name) = UPPER(:NAME) "
				+ "AND material.status = :STATUS "
				+ "AND material.id <> :ID ")
		.setParameter("NAME", material.getName())
		.setParameter("STATUS", EnumStatus.ACTIVE)
		.setParameter("ID", material.getId() != null ? material.getId() : NumberUtils.LONG_MINUS_ONE)
		.getSingleResult();
		
		return count.compareTo(NumberUtils.LONG_ZERO) > 0;
	}
	
	public Boolean existCode(Material  material){
		
		Long count = (Long)em.createQuery("SELECT COUNT(material) "
				+ "FROM Material material "
				+ "WHERE UPPER(material.code) = UPPER(:CODE) "
				+ "AND material.status = :STATUS "
				+ "AND material.id <> :ID ")
		.setParameter("CODE", material.getCode())
		.setParameter("STATUS", EnumStatus.ACTIVE)
		.setParameter("ID", material.getId() != null ? material.getId() : NumberUtils.LONG_MINUS_ONE)
		.getSingleResult();
		
		return count.compareTo(NumberUtils.LONG_ZERO) > 0;
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerMaterialRemote#updateOldMaterialType()
	 */
	@SuppressWarnings("unchecked")
	public void updateOldMaterialType() throws BasePersistenceException{
		
		//Se buscan los materiales que existe en AR y que no se han sincronizado
		List<Material> listMaterial = 
				em.createQuery("SELECT m FROM Material m WHERE m.status = :STATUS and m.key IS NULL")
				.setParameter("STATUS", EnumStatus.ACTIVE)
				.getResultList();
		
		if(listMaterial == null || listMaterial.isEmpty()){
			//SE valida si existen datos para sincronizar, por el contrario se termina la ejecución
			return;
		}
		
		try {
			logger.debug("Found "+listMaterial.size()+" for sync in clic");
			
			Map<String, Long> materialsOnClic = SYNC_MATERIAL_TYPE.getData();		
			
			for (MaterialTypeCategory typeCategory : MaterialTypeCategory.values()) {
				SYNC_MATERIAL_TYPE_CATEGORY.create(typeCategory);
			}
			
			
			for (Material material : listMaterial) {
				
				logger.debug("Start sync "+material.getName());
				
				if(materialsOnClic.containsKey(material.getName())){
					material.setKey(materialsOnClic.get(material.getName()));
				} else {
					SYNC_MATERIAL_TYPE.create(material);					
				}
				
				super.update(material);
				
				logger.debug("End sync "+material.getName());
			}
			
			SYNC_MATERIAL_TYPE.update(getActiveCompleteList());
			
			em.flush();
			
		} catch (SynchronizationException e) {
			logger.error("Error synchronization, error invoking the operation create:", e);
			throw new BasePersistenceException(e.getMessage(), e);
		}
		
		
	}
	
	@Override
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public Material persist(Material entity) throws BasePersistenceException {
		
		ISyncMaterialTypeCategory syncMaterialTypeCategory = SYNC_MATERIAL_TYPE_CATEGORY;
		entity.setExternalRefID(SyncUtils.generateNewExternalRefId());
		
		
		try {
			syncMaterialTypeCategory.create(entity.getMaterialTypeCategory());
			SYNC_MATERIAL_TYPE.create(entity);
		} catch (SynchronizationException e) {
			logger.error("Error synchronization, error invoking la operation create:");
			throw new BasePersistenceException(e.getMessage(), e);
		}
		
		return super.persist(entity);
	}
	
	@Override
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public Material update(Material entity) throws BasePersistenceException {		
		return super.update(entity);
	}
	
	@Override
	@TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
	public List<Material> update(List<Material> entities) throws BasePersistenceException {
		return super.update(entities);
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.business.IManagerMaterialRemote#sincronizeUpdate(java.util.List)
	 */
	public void sincronizeUpdate(List<Material> entities)
			throws BasePersistenceException {
		try {
			SYNC_MATERIAL_TYPE.update(entities);
		} catch (SynchronizationException e) {
			logger.error("Error synchronization, error invoking the operation update:");
			throw new BasePersistenceException(e.getMessage(), e);
		}
	}
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#delete(java.util.List)
	 */
	@Override
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public void delete(List<Material> entities) throws BasePersistenceException {
		
		try{
			SYNC_MATERIAL_TYPE.delete(entities);
		} catch(SynchronizationException se){
			logger.error("Error synchronization, error invoking the operation delete:");
			throw new BasePersistenceException(se.getMessage(), se);
		}
		
		// entities have status INACTIVE
		super.markAsDisabled(entities);
	}
	


}
