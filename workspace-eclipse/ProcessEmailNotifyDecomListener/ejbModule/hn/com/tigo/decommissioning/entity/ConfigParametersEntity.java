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
 * This class provides the entity for the ConfigParametersDTO object, it
 * contains series of sql queries.
 *
 * @author Laurent G. Caceres
 * @version 1.0.0
 * @since 08/02/2024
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
		_coreSelect = "SELECT * FROM MEA_CONFIG_PARAMETERS WHERE ID_APPLICATION=? OR ID_APPLICATION='2600'";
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
				dto.setId(result.getLong("ID"));
				dto.setIdApplication(result.getLong("ID_APPLICATION"));
				dto.setParameterType(result.getString("PARAMETER_TYPE"));
				dto.setParameterName(result.getString("PARAMETER_NAME"));
				dto.setParameterDescription(result.getString("PARAMETER_DESCRIPTION"));
				dto.setParameterValue(result.getString("PARAMETER_VALUE"));
				dto.setStateCode(result.getLong("STATE_CODE"));
				dto.setCreated(result.getDate("CREATED"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final HashMap<String, String> listAllParamByIdApplication(final long idApplication)
			throws PersistenceException {
		final HashMap<String, String> param = new HashMap<>();
		final List<ConfigParametersDTO> list = executeSelectStatement(_coreSelect, idApplication);
		for (ConfigParametersDTO parametersModel : list) {
			param.put(parametersModel.getParameterName(), parametersModel.getParameterValue());
		}
		return param;
	}

}
