package com.millicom.rm.ejb.manager.files;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.files.MappedFileClass;
import com.millicom.rm.interfaces.manager.files.IManagerMappedFileClassRemote;

/**
 * Contiene los metodos basicos para realizar las querys necesarias sobre la entidad configuracion campo
 * 
 * @author gquinones
 * 
 */
@Stateless(mappedName = "managerMappedFileClassBean")
public class ManagerMappedFileClassBean extends ManagerPersistence<MappedFileClass> implements
	IManagerMappedFileClassRemote {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager entityManager;

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return entityManager;
	}
}