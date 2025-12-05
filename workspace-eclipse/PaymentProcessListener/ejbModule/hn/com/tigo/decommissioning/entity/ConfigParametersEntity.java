package hn.com.tigo.decommissioning.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import hn.com.tigo.decommissioning.dto.ConfigParametersDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * This class provides the entity for the ParameterDTO object, it contains
 * series of sql queries.
 *
 * @author Laurent G. Caceres
 * @version 1.0.0
 * @since 07/05/2024
 */
public class ConfigParametersEntity extends EntityBase<ConfigParametersDTO> {

	/** The core select. */
	private String _coreSelect;

	/**
	 * Instantiates a new parameters entity.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public ConfigParametersEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT * FROM CN_CONFIG_PARAMETERS WHERE ID_APPLICATION=? OR ID_APPLICATION='1000'";
	}

	/**
	 * Fill list.
	 *
	 * @param result the result
	 * @return the array list
	 * @throws PersistenceException the persistence exception
	 */
	@Override
	protected final ArrayList<ConfigParametersDTO> fillList(ResultSet result) throws PersistenceException {
		ConfigParametersDTO dto;
		ArrayList<ConfigParametersDTO> lista = new ArrayList<ConfigParametersDTO>();
		try {
			while (result.next()) {
				dto = new ConfigParametersDTO();
				dto.setIdApplication(result.getLong("ID_APPLICATION"));
				dto.setName(result.getString("NAME"));
				dto.setValue(result.getString("VALUE"));
				dto.setDescription(result.getString("DESCRIPTION"));
				dto.setCreatedDate(result.getDate("CREATED_DATE"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final HashMap<String, String> listAllParamByProcess(final long idProcess) throws PersistenceException {
		final HashMap<String, String> param = new HashMap<>();
		final List<ConfigParametersDTO> list = executeSelectStatement(_coreSelect, idProcess);
		for (ConfigParametersDTO parametersModel : list) {
			param.put(parametersModel.getName(), parametersModel.getValue());
		}
		return param;
	}
}
