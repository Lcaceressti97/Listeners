package com.millicom.rm.ejb.manager.files;

import java.util.ArrayList;
import java.util.Collections;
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
import com.millicom.rm.entity.files.FileConfiguration;
import com.millicom.rm.entity.files.MappedFileClass;
import com.millicom.rm.entity.files.RowConfiguration;
import com.millicom.rm.interfaces.manager.files.IManagerRowConfigurationRemote;

/**
 * Contiene los metodos basicos para realizar las querys necesarias sobre la entidad configuracion fila
 * 
 * @author gquinones
 * 
 */
@Stateless(mappedName = "managerRowConfigurationBean")
public class ManagerRowConfigurationBean extends ManagerPersistence<RowConfiguration> implements
		IManagerRowConfigurationRemote {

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
	private static RMLogger logger = RMLoggerFactory.getLogger(ManagerRowConfigurationBean.class);

	/* (non-Javadoc)
	 * @see com.millicom.rm.ejb.manager.ManagerPersistence#getEntityManager()
	 */
	@Override
	protected EntityManager getEntityManager() {
		return entityManager;
	}

	
	/* (non-Javadoc)
	 * @see com.millicom.rm.interfaces.manager.files.IManagerRowConfigurationRemote#existeRowConfiguration(com.millicom.rm.entity.files.RowConfiguration)
	 */
	public Boolean existRowConfiguration(RowConfiguration rowConfiguration) throws BasePersistenceException {
		StringBuilder query = new StringBuilder();
		query.append("SELECT rc.name ");
		query.append("FROM RowConfiguration rc ");
		query.append("WHERE rc.name = :NAME ");
		query.append("AND rc.fileConfiguration = :FILE_CONFIG_ID ");
		query.append("AND rc.status = :ACTIVE ");
		
		if (rowConfiguration.getId() != null) {
			query.append("AND rc.id <> :ROW_CONFIG_ID ");
		}

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("NAME", rowConfiguration.getName());
		params.put("FILE_CONFIG_ID", rowConfiguration.getFileConfiguration());
		params.put("ACTIVE", EnumStatus.ACTIVE);
		
		if (rowConfiguration.getId() != null) {
			params.put("ROW_CONFIG_ID", rowConfiguration.getId());
		}

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params) != null;
		} catch (BasePersistenceException e) {
			logger.error("Error getting the file configuration.", e);
			throw e;
		}
	}

	/**
	 * Retorna la lista de configuraciones de fila asociadas a la configuracion de archivo dada
	 * 
	 * @param FileConfiguration
	 * @return
	 */
	public List<RowConfiguration> getRowConfigurationList(FileConfiguration fileConfiguration) {
		StringBuilder query = new StringBuilder();
		query.append("SELECT rc ");
		query.append("FROM RowConfiguration rc ");
		query.append("WHERE rc.fileConfiguration = :FILE_CONFIGURATION ");
		query.append("AND rc.status = :ACTIVE ");
		query.append("ORDER BY rc.startRowNumber ASC ");

		Map<String, Object> params = new HashMap<String, Object>();
		params.put("FILE_CONFIGURATION", fileConfiguration);
		params.put("ACTIVE", EnumStatus.ACTIVE);

		try {
			return getList(EnumQueryType.QUERY_JPQL, query.toString(), params);
		} catch (BasePersistenceException e) {
			logger.error("Error getting the file configuration.", e);
		}
		return Collections.emptyList();
	}

	/**
	 * Este metodo verifica que no exista otro rango de fila inicio - fila fin almacenada en el sistema
	 * 
	 * @param filaInicio
	 * @param filaFin
	 * @param name
	 * @return boolean
	 */
	public Boolean existeRangoFilas(RowConfiguration rowConfig, FileConfiguration fileConfig,
			List<RowConfiguration> modified) {
		StringBuilder query = new StringBuilder();
		query.append("SELECT rc ");
		query.append("FROM RowConfiguration rc ");
		query.append("WHERE rc.status = :ACTIVE ");
		query.append("AND rc.fileConfiguration = :FILE_CONFIGURATION ");
		query.append("AND rc.finalRowNumber IS NOT NULL ");

		if (rowConfig.getId() != null) {
			query.append("AND rc <> :ROW_CONFIGURATION ");
		}

		if (modified != null && !modified.isEmpty()) {
			query.append("AND rc NOT IN ( :ROW_MODIFIED ) ");

		}

		query.append("AND (:START_ROW BETWEEN rc.startRowNumber ");
		query.append("AND rc.finalRowNumber ");

		if (rowConfig.getFinalRowNumber() != null) {
			query.append("OR :END_ROW BETWEEN rc.startRowNumber ");
			query.append(" AND rc.finalRowNumber ");
			query.append(" OR rc.startRowNumber BETWEEN :START_ROW AND :END_ROW ");
			query.append(" OR rc.finalRowNumber BETWEEN :START_ROW AND :END_ROW ");
		} else {
			query.append(" OR rc.startRowNumber = :START_ROW ");
			query.append(" OR rc.finalRowNumber = :START_ROW ");
		}

		query.append(" ) ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("ACTIVE", EnumStatus.ACTIVE);

		if (rowConfig.getId() != null) {
			params.put("ROW_CONFIGURATION", rowConfig);
		}

		if (modified != null && !modified.isEmpty()) {
			params.put("ROW_MODIFIED", modified);
		}

		params.put("FILE_CONFIGURATION", fileConfig);
		params.put("START_ROW", rowConfig.getStartRowNumber());

		if (rowConfig.getFinalRowNumber() != null) {
			params.put("END_ROW", rowConfig.getFinalRowNumber());
		}

		try {
			return getElement(EnumQueryType.QUERY_JPQL, query.toString(), params) != null;
		} catch (BasePersistenceException e) {
			logger.error("Error getting the count of range from start row - final row", e);
		}
		return false;
	}

	/**
	 * Metodo que retorna una lista con las clases objetivos asignadas a la configuracion de fila
	 * 
	 * @param ca
	 *            configuracion archivo
	 * @return
	 */
	public List<MappedFileClass> obtenerobjectiveClassAsignadas(FileConfiguration ca) {
		List<MappedFileClass> classesAssignedObjectives = new ArrayList<MappedFileClass>();

		StringBuilder query = new StringBuilder();
		query.append("SELECT DISTINCT(rc.mappedClass) ");
		query.append("FROM RowConfiguration rc ");
		query.append("WHERE rc.status = :ACTIVE ");

		if (ca != null) {
			query.append("AND rc.fileConfiguration = :FILE_CONFIGURATION ");
		}
		query.append("ORDER BY rc.mappedClass ");

		HashMap<String, Object> params = new HashMap<String, Object>();
		params.put("ACTIVE", EnumStatus.ACTIVE);

		if (ca != null) {
			params.put("FILE_CONFIGURATION", ca);
		}
		try {
			List<Object[]> resutl = super.resultList(EnumQueryType.QUERY_JPQL, query.toString(), params);

			for (int i = 0; i < resutl.size(); i++) {
				classesAssignedObjectives.add((MappedFileClass) (Object) resutl.get(i));
			}
			return classesAssignedObjectives;
		} catch (Exception e) {
			logger.error("Error getting the system objetives classes.", e);
			return Collections.emptyList();
		}
	}
}