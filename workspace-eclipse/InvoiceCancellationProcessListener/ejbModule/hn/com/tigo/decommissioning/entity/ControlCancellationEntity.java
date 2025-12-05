package hn.com.tigo.decommissioning.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import hn.com.tigo.decommissioning.dto.ControlCancellationDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * Class ControlCancellationEntity. This class is linked to the
 * MEA_CONTROL_CANCELLATIONS db ASDCMMSSI table
 * 
 * @author Laurent G. Caceres
 * @since 29/01/2024
 */

public class ControlCancellationEntity extends EntityBase<ControlCancellationDTO> {

	private String _coreInsert;

	public ControlCancellationEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);

		_coreInsert = "INSERT INTO MEA_CONTROL_CANCELLATIONS (ID_PREFECTURE,TYPE_CANCELLATION,DESCRIPTION,USER_CREATE,CREATED) VALUES (?,?,?,?,?)";

	}

	protected List<ControlCancellationDTO> fillList(ResultSet resultSet) throws PersistenceException {
		ControlCancellationDTO dto;
		ArrayList<ControlCancellationDTO> lista = new ArrayList<ControlCancellationDTO>();
		try {
			while (resultSet.next()) {
				dto = new ControlCancellationDTO();
				dto.setId(resultSet.getLong("ID"));
				dto.setIdPrefecture(resultSet.getLong("ID_PREFECTURE"));
				dto.setTypeCancellation(resultSet.getLong("TYPE_CANCELLATION"));
				dto.setDescription(resultSet.getString("DESCRIPTION"));
				dto.setUserCreate(resultSet.getString("USER_CREATE"));
				dto.setCreated(resultSet.getDate("CREATED"));

				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final void saveControlCancellation(final long idPrefecture, final long typeCancellation,
			final String description, final String userCreate, final Date created)
			throws PersistenceException {
		executeInsertStatement(_coreInsert, idPrefecture, typeCancellation, description, userCreate, created);
	}

}
