package hn.com.tigo.queue.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.queue.dto.GenerationReportInvDTO;

public class GenerationReportInvEntity extends EntityBase<GenerationReportInvDTO> {

	private String _coreSelect;
	private String _coreUpdateStatus;

	public GenerationReportInvEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT * FROM MEA_GENERATION_REPORT_INV WHERE STATUS = 0";
		_coreUpdateStatus = "UPDATE MEA_GENERATION_REPORT_INV SET STATUS = ? WHERE ID =? ";

	}

	@Override
	protected final ArrayList<GenerationReportInvDTO> fillList(ResultSet result) throws PersistenceException {
		GenerationReportInvDTO dto;
		ArrayList<GenerationReportInvDTO> lista = new ArrayList<GenerationReportInvDTO>();
		try {
			while (result.next()) {
				dto = new GenerationReportInvDTO();
				dto.setId(result.getLong("ID"));
				dto.setFileName(result.getString("FILE_NAME"));
				dto.setDescription(result.getString("DESCRIPTION"));
				dto.setReportInv(result.getString("REPORT_INV"));
				dto.setStatus(result.getLong("STATUS"));
				dto.setCreated(result.getDate("CREATED"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final List<GenerationReportInvDTO> getReportInvByStatus() throws PersistenceException {
		return executeSelectStatement(_coreSelect);
	}

	public final void updateStatus(final long status, final long id) throws PersistenceException {
		executeUpdateStatement(_coreUpdateStatus, status, id);
	}
}
