package hn.com.tigo.decommissioning.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import hn.com.tigo.decommissioning.dto.LogsDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class LogsEntity extends EntityBase<LogsDTO> {

	/** The core select. */
	private String _coreSelect;

	/**
	 * Instantiates a new parameters entity.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public LogsEntity(final SessionBase sessionBase, String tableName, String currentDate) throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT * FROM " + tableName + " WHERE TO_DATE(created, 'DD/MM/YY') = TO_DATE('" + currentDate
				+ "', 'DD/MM/YY')";

	}

	/**
	 * Fill list.
	 *
	 * @param result the result
	 * @return the array list
	 * @throws PersistenceException the persistence exception
	 */
	@Override
	protected final ArrayList<LogsDTO> fillList(ResultSet result) throws PersistenceException {
		LogsDTO dto;
		ArrayList<LogsDTO> lista = new ArrayList<LogsDTO>();
		try {
			while (result.next()) {
				dto = new LogsDTO();
				dto.setId(result.getLong("ID"));
				dto.setCreated(formatDate(result.getDate("CREATED")));
				dto.setTypeError(result.getLong("TYPE_ERROR"));
				dto.setMessage(result.getString("MESSAGE"));
				dto.setReference(result.getLong("REFERENCE"));
				dto.setSrt(result.getString("SRT"));
				dto.setUrl(result.getString("URL"));

				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	private String formatDate(Date date) {
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		return sdf.format(date);
	}

	public final List<LogsDTO> getLogs() throws PersistenceException {
		return executeSelectStatement(_coreSelect);
	}

}
