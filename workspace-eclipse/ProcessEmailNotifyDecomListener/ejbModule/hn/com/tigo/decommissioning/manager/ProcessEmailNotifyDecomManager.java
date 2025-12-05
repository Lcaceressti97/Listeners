package hn.com.tigo.decommissioning.manager;

import java.util.HashMap;
import java.util.List;

import javax.sql.DataSource;

import hn.com.tigo.decommissioning.dto.LogsDTO;
import hn.com.tigo.decommissioning.entity.ConfigParametersEntity;
import hn.com.tigo.decommissioning.entity.LogsEntity;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class ProcessEmailNotifyDecomManager extends SessionBase {

	public ProcessEmailNotifyDecomManager(final DataSource dataSource) throws PersistenceException {
		super(dataSource);
	}

	public List<LogsDTO> getLogs(String tableName, String currentDate) throws PersistenceException {
		LogsEntity entity = null;
		try {
			entity = new LogsEntity(this, tableName, currentDate);
			List<LogsDTO> response = entity.getLogs();
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public HashMap<String, String> listAllParamByIdApplication(final long idApplication) throws PersistenceException {
		ConfigParametersEntity entity = null;
		try {
			entity = new ConfigParametersEntity(this);
			HashMap<String, String> response = entity.listAllParamByIdApplication(idApplication);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
}
