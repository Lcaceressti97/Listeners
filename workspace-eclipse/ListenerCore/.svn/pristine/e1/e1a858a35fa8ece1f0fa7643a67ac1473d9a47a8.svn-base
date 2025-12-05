package hn.com.tigo.core.da.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.da.dto.DABankIncluExcluDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class DABankIncluExcluEntity extends EntityBase<DABankIncluExcluDTO> {

	private String _coreSelect;
	private String _coreUpdate;

	public DABankIncluExcluEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT DISTINCT TYPE_TRAN, ANEXO, NO_CARD, STATUS, EXP_DATE, CYCLE, FILE_NAME FROM DA_BANK_INCLU_AND_EXCLU ";

		_coreUpdate = "UPDATE DA_BANK_INCLU_AND_EXCLU SET STATUS = ?, FILE_NAME = ? ";
	}

	@Override
	protected List<DABankIncluExcluDTO> fillList(ResultSet resultSet) throws PersistenceException {
		DABankIncluExcluDTO dto;
		ArrayList<DABankIncluExcluDTO> lista = new ArrayList<DABankIncluExcluDTO>();
		try {
			while (resultSet.next()) {
				dto = new DABankIncluExcluDTO();
				dto.setTypeTran(resultSet.getString("TYPE_TRAN"));
				dto.setAnexo(resultSet.getString("ANEXO"));
				dto.setNoCard(resultSet.getString("NO_CARD"));
				dto.setStatus(resultSet.getLong("STATUS"));
				dto.setExpDate(resultSet.getString("EXP_DATE"));
				dto.setCycle(resultSet.getString("CYCLE"));
				dto.setFileName(resultSet.getString("FILE_NAME"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final List<DABankIncluExcluDTO> selectDABankIncluExclu(final long status, final String cycle)
			throws PersistenceException {
		
		String sql;
		if (cycle.equals("04")) {
			sql = _coreSelect + " WHERE STATUS = ? AND CYCLE IN (?, 94)  ORDER BY TYPE_TRAN DESC ";
		} else {
			sql = _coreSelect + " WHERE STATUS = ? AND CYCLE = ?  ORDER BY TYPE_TRAN DESC ";
		}
		
		return executeSelectStatement(sql, status, cycle);
	}

	public final void updateIncluExclu(final long newStatus, final String fileName, final long oldStatus,
			final String cycle) throws PersistenceException {
		
		String sql;
		if (cycle.equals("04")) {
			sql = _coreUpdate + " WHERE STATUS = ? AND CYCLE IN (?, 94) ";
		} else {
			sql = _coreUpdate + " WHERE STATUS = ? AND CYCLE = ? ";
		}
		executeUpdateStatement(sql, newStatus, fileName, oldStatus, cycle);
	}

}
