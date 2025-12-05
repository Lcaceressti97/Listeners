package com.millicom.rm.ejb.manager.files;

import java.util.HashMap;
import java.util.Map;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import com.millicom.rm.api.enums.EnumQueryType;
import com.millicom.rm.api.enums.EnumStatus;
import com.millicom.rm.api.exceptions.BasePersistenceException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;
import com.millicom.rm.ejb.manager.ManagerPersistence;
import com.millicom.rm.entity.files.FileConfiguration;
import com.millicom.rm.interfaces.manager.files.IManagerFileConfigurationRemote;

/**
 * Contiene los metodos basicos para realizar las querys necesarias sobre la entidad archivo de configuracion
 * 
 * @author gquinones
 * 
 */
@Stateless(mappedName = "managerFileConfigurationBean")
public class ManagerFileConfigurationBean extends ManagerPersistence<FileConfiguration> implements
		IManagerFileConfigurationRemote {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerFileConfigurationBean.class);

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
	
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.files.IManagerFileConfigurationRemote#existFileConfig(com.millicom.rm.entity.files.FileConfiguration)
	 */
	@Override
	public Boolean existFileConfig(FileConfiguration fileConfig) throws BasePersistenceException{
		
		StringBuilder query = new StringBuilder();
		query.append("SELECT fc ");
		query.append("FROM FileConfiguration fc ");
		query.append("WHERE fc.status = :STATUS ");
		query.append("AND fc.name = :NAME ");
		
		if (fileConfig.getId() != null) {
			query.append("AND fc.id <> :FILE_CONFIG_ID ");
		}
		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		params.put("NAME", fileConfig.getName());
		
		if (fileConfig.getId() != null) {
			params.put("FILE_CONFIG_ID", fileConfig.getId());
		}

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params) != null;
			
		} catch (BasePersistenceException e) {
			logger.error("Error getting the file configuration "+fileConfig.getName(), e);
			throw e;
		}		
	}
	
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.files.IManagerFileConfigurationRemote#getFileConfiguration(java.lang.String, com.millicom.rm.entity.enums.EnumFileFormat)
	 */
	public FileConfiguration getFileConfiguration(String fileName) throws BasePersistenceException{
		StringBuilder query = new StringBuilder();
		query.append("SELECT fc ");
		query.append("FROM FileConfiguration fc ");
		query.append("WHERE fc.name = :FILENAME ");
		query.append("AND fc.status = :STATUS ");

		
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("FILENAME", fileName);
		params.put("STATUS", EnumStatus.ACTIVE);
		
		
		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params);
		} catch (BasePersistenceException e) {
			logger.error("Error getting the file configuration "+fileName, e);
			throw e;
		}
	}
}