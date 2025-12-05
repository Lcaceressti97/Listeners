package hn.com.tigo.bsim.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.bsim.dto.SimcardControlDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * Class SimcardControlEntity. This class is linked to the SIMCARD_CONTROL db
 * ASDCMMSSI table
 * 
 * @author Laurent G. Caceres
 * @since 28/11/2023
 */

public class SimcardControlEntity extends EntityBase<SimcardControlDTO> {

	private String _coreSelectByStatus;
	private String _coreUpdateStatus;

	public SimcardControlEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);

		_coreSelectByStatus = "SELECT * FROM SIMCARD_CONTROL WHERE STATUS = 0";
		_coreUpdateStatus = "UPDATE SIMCARD_CONTROL SET STATUS = ?, ID_SIMCARD_PADRE = ? WHERE ID =? ";
	}

	@Override
	protected List<SimcardControlDTO> fillList(ResultSet resultSet) throws PersistenceException {
		SimcardControlDTO dto;
		ArrayList<SimcardControlDTO> lista = new ArrayList<>();
		try {
			while (resultSet.next()) {
				dto = new SimcardControlDTO();
				dto.setId(resultSet.getLong("ID"));
				dto.setNameFile(resultSet.getString("NAME_FILE"));
				dto.setSimcardFile(resultSet.getString("SIMCARD_FILE"));
				dto.setStatus(resultSet.getLong("STATUS"));
				dto.setCreated(resultSet.getDate("CREATED"));
				dto.setIdSimcardPadre(resultSet.getLong("ID_SIMCARD_PADRE"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final List<SimcardControlDTO> getSimcardControlByStatus() throws PersistenceException {
		return executeSelectStatement(_coreSelectByStatus);
	}

	public final void updateStatus(final long status, final long idSimcardPadre, final long id)
			throws PersistenceException {
		executeUpdateStatement(_coreUpdateStatus, status, idSimcardPadre, id);
	}
}
