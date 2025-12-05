package hn.com.tigo.bsim.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.bsim.dto.SimcardModelDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * Class SimcardModelEntity. This class is linked to the SIMCARD_MODEL db
 * ASDCMMSSI table
 * 
 * @author Laurent G. Caceres
 * @since 15/01/2025
 */

public class SimcardModelEntity extends EntityBase<SimcardModelDTO> {

	private String _coreSelect;

	public SimcardModelEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);

		_coreSelect = "SELECT * FROM SIMCARD_MODEL WHERE ID = ?";
	}

	@Override
	protected List<SimcardModelDTO> fillList(ResultSet resultSet) throws PersistenceException {
		SimcardModelDTO dto;
		ArrayList<SimcardModelDTO> lista = new ArrayList<>();
		try {
			while (resultSet.next()) {
				dto = new SimcardModelDTO();
				dto.setId(resultSet.getLong("ID"));
				dto.setSimModel(resultSet.getString("SIM_MODEL"));
				dto.setModelDescription(resultSet.getString("MODEL_DESCRIPTION"));
				dto.setStatus(resultSet.getLong("STATUS"));
				dto.setCreatedDate(resultSet.getDate("CREATED_DATE"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final SimcardModelDTO getSimcardModelById(final long id) throws PersistenceException {
		List<SimcardModelDTO> resultList = executeSelectStatement(_coreSelect, id);
		if (resultList != null && !resultList.isEmpty()) {
			return resultList.get(0);
		}
		return null;
	}
}
