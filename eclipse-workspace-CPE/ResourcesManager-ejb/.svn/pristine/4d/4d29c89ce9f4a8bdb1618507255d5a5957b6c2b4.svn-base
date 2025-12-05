package com.millicom.rm.ejb.manager.files;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
import com.millicom.rm.entity.files.FieldConfiguration;
import com.millicom.rm.entity.files.RowConfiguration;
import com.millicom.rm.interfaces.manager.files.IManagerFieldConfigurationRemote;

/**
 * Contiene los metodos basicos para realizar las querys necesarias sobre la entidad configuracion campo
 * 
 * @author gquinones
 * 
 */
@Stateless(mappedName = "managerFieldConfigurationBean")
public class ManagerFieldConfigurationBean extends ManagerPersistence<FieldConfiguration> implements
		IManagerFieldConfigurationRemote {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	@PersistenceContext(unitName = "RESOURCES_MANAGER")
	private EntityManager entityManager;

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerFieldConfigurationBean.class);

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return entityManager;
	}
	
	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.files.IManagerFieldConfigurationRemote#existsFieldConfiguration(com.millicom.rm.entity.files.FieldConfiguration)
	 */
	public Boolean existFieldConfiguration(FieldConfiguration fieldConfiguration) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();
		query.append("SELECT fieldConfiguration ");
		query.append("FROM FieldConfiguration fieldConfiguration ");
		query.append("WHERE fieldConfiguration.name = :NAME ");
		query.append("AND fieldConfiguration.rowConfiguration = :ROW_CONFIG_ID ");
		query.append("AND fieldConfiguration.status = :ACTIVE ");
		
		if (fieldConfiguration.getId() != null) {
			query.append("AND fieldConfiguration.id <> :FIELD_CONFIG_ID ");
		}

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("NAME", fieldConfiguration.getName());
		params.put("ROW_CONFIG_ID", fieldConfiguration.getRowConfiguration());
		params.put("ACTIVE", EnumStatus.ACTIVE);
		
		if (fieldConfiguration.getId() != null) {
			params.put("FIELD_CONFIG_ID", fieldConfiguration.getId());
		}

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params) != null;
		} catch (BasePersistenceException e) {
			logger.error("Error getting the field configuration.", e);
			throw e;
		}
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.files.IManagerFieldConfigurationRemote#getFieldConfigurationList(com.millicom.rm.entity.files.RowConfiguration)
	 */
	public List<FieldConfiguration> getFieldConfigurationList(RowConfiguration rowConfig) throws BasePersistenceException{
		StringBuilder query = new StringBuilder();
		query.append("SELECT fieldConfiguration ");
		query.append("FROM FieldConfiguration fieldConfiguration ");
		query.append("WHERE fieldConfiguration.rowConfiguration = :ROW_CONFIGURATION ");
		query.append("AND fieldConfiguration.status = :ACTIVE ");
		query.append("ORDER BY fieldConfiguration.processingOrder ASC ");

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("ROW_CONFIGURATION", rowConfig);
		params.put("ACTIVE", EnumStatus.ACTIVE);

		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
		} catch (BasePersistenceException e) {
			logger.error("Error getting the field configuration.", e);
			throw e;
		}
	}

	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.files.IManagerFieldConfigurationRemote#getAttributesAssigned(com.millicom.rm.entity.files.RowConfiguration)
	 */
	public List<Object> getAttributesAssigned(RowConfiguration rowConfig) throws BasePersistenceException {

		List<Object> attributesAssigned = new ArrayList<Object>();
		StringBuilder query = new StringBuilder();
		query.append("SELECT DISTINCT(fieldConfiguration.mappedAttribute) ");
		query.append("FROM FieldConfiguration fieldConfiguration ");
		query.append("WHERE fieldConfiguration.status = :STATUS ");
		query.append("AND fieldConfiguration.mappedAttribute IS NOT NULL ");
		
		if (rowConfig != null && rowConfig.getVersion() != null) {
			query.append("AND fieldConfiguration.rowConfiguration.id = :ROW_CONFIGURATION_ID ");
		}
		
		query.append("ORDER BY fieldConfiguration.mappedAttribute ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("STATUS", EnumStatus.ACTIVE);
		
		if (rowConfig != null && rowConfig.getVersion() != null) {
			params.put("ROW_CONFIGURATION_ID", rowConfig.getId());
		}
		
		try {
			List<Object[]> result = super.resultList(EnumQueryType.QUERY_JPQL, query.toString(), params);
			for (int i = 0; i < result.size(); i++) {
				attributesAssigned.add(result.get(i));
			}
			return attributesAssigned;
		} catch (BasePersistenceException e) {
			
			String impl = rowConfig != null ? rowConfig.getMappedFileClass().getImplClass() : null;
			
			logger.error("Error getting the fields of mapped class."+impl, e);
			throw e;
		}
	}

	/**
	 * Este metodo actualiza el orden de procesamiento de las configuraciones de campo al eliminar una configuracion que
	 * sea diferente de la ultima
	 * 
	 * @param fieldConfig
	 *            configuracion campo
	 * @throws ExcepcionPersistencia
	 */
	public void updateProcessingOrder(FieldConfiguration fieldConfig) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();
		query.append("UPDATE fieldConfiguration FieldConfiguration ");
		query.append("SET fieldConfiguration.processingOrder = fieldConfiguration.processingOrder - 1 ");
		query.append("WHERE fieldConfiguration.processingOrder > :PROCESSING_ORDER ");
		query.append("AND fieldConfiguration.status = :ACTIVE ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("PROCESSING_ORDER", fieldConfig.getProcessingOrder());
		params.put("ACTIVE", EnumStatus.ACTIVE);
		executeMassiveQuery(EnumQueryType.QUERY_JPQL, query.toString(), params);
	}

	
	/**
	 * @param rowConfig
	 * @param fieldConfig
	 * @return
	 * @throws BasePersistenceException 
	 */
	public Boolean existsPositionRange(RowConfiguration rowConfig, FieldConfiguration fieldConfig) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();
		query.append("SELECT fieldConfiguration ");
		query.append("FROM FieldConfiguration fieldConfiguration ");
		query.append("WHERE fieldConfiguration.status = :ACTIVE ");

		if (fieldConfig.getId() != null) {
			query.append("AND fieldConfiguration <> :FIELD_CONFIGURATION ");
		}

		if (rowConfig != null && rowConfig.getId() != null) {
			query.append("AND fieldConfiguration.rowConfiguration = :ROW_CONFIGURATION ");
		}

		query.append("AND (:START_POSITION BETWEEN fieldConfiguration.startPosition ");
		query.append("AND fieldConfiguration.endPosition ");
		query.append("OR :END_POSITION BETWEEN fieldConfiguration.startPosition ");
		query.append(" AND fieldConfiguration.endPosition ");
		query.append(" OR fieldConfiguration.startPosition BETWEEN :POSICION_INICIAL AND :END_POSITION ");
		query.append(" OR fieldConfiguration.endPosition BETWEEN :POSICION_INICIAL AND :END_POSITION ");
		query.append(" ) ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("ACTIVE", EnumStatus.ACTIVE);

		if (fieldConfig.getId() != null) {
			params.put("FIELD_CONFIGURATION", fieldConfig);
		}

		if (rowConfig != null && rowConfig.getId() != null) {
			params.put("ROW_CONFIGURATION", rowConfig);
		}

		params.put("START_POSITION", fieldConfig.getStartPosition());
		params.put("END_POSITION", fieldConfig.getEndPosition());

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params) != null;
		} catch (BasePersistenceException e) {
			logger.error("Error getting the count of range from start row - final row", e);
			throw e;
		}
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * com.millicom.core.ejb.interfaces.local.IManagerFieldConfigurationLocal#getMapFileConfiguration(java.util.List)
	 */
	public Map<RowConfiguration, List<FieldConfiguration>> getMapFileConfiguration(
			List<RowConfiguration> rowsConfiguration) throws BasePersistenceException{
		Map<RowConfiguration, List<FieldConfiguration>> fileConfiguration = new HashMap<RowConfiguration, List<FieldConfiguration>>();

		for (RowConfiguration row : rowsConfiguration) {
			List<FieldConfiguration> fieldsConfiguration = getFieldConfigurationList(row);
			fileConfiguration.put(row, fieldsConfiguration);
		}
		return fileConfiguration;
	}
}