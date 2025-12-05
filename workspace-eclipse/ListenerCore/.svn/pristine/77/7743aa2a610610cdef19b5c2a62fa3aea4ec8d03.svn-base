package hn.com.tigo.core.da.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import hn.com.tigo.core.da.dto.DABankDeleteAccountDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class DABankDeleteAccountEntity extends EntityBase<DABankDeleteAccountDTO> {

	private String _coreSelect;
	private String _coreUpdate;

	public DABankDeleteAccountEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT ID, STATUS, CREATED, JSON FROM DA_BANK_DELETE_ACCOUNT WHERE STATUS = ? ";

		_coreUpdate = "UPDATE DA_BANK_DELETE_ACCOUNT SET STATUS = ? WHERE ID = ? ";
	}

	@Override
	protected List<DABankDeleteAccountDTO> fillList(ResultSet resultSet) throws PersistenceException {
		DABankDeleteAccountDTO dto;
		ArrayList<DABankDeleteAccountDTO> lista = new ArrayList<DABankDeleteAccountDTO>();
		try {
			while (resultSet.next()) {
				dto = new DABankDeleteAccountDTO();
				dto.setId(resultSet.getString("ID"));
				dto.setStatus(resultSet.getLong("STATUS"));
				dto.setJson(resultSet.getString("JSON"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final List<DABankDeleteAccountDTO> selectDABankDelAcct(final long status) throws PersistenceException {
		return executeSelectStatement(_coreSelect, status);
	}

	public final void updateDeleteAccount(final long newStatus, final String id) throws PersistenceException {
		String sql = null;
		if (newStatus == 1) {
			sql = _coreUpdate + "AND STATUS = 0 ";
		} else {
			sql = _coreUpdate + "AND STATUS IN (0, 1) ";
		}
		executeUpdateStatement(sql, newStatus, id);
	}
}
