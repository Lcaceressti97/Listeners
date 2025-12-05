package hn.com.tigo.core.da.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.da.dto.DAGroupNoCardDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class DAGroupNoCardEntity extends EntityBase<DAGroupNoCardDTO> {

	private String _coreSelect;

	public DAGroupNoCardEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT ACCTCODE, AMOUNT, TAX_AMOUNT FROM DA_GROUP_ACCTCODE WHERE ID_BANK_PROCESS = ? AND GROUP_PAYMENT = ? AND NO_CARD = ? ORDER BY ACCTCODE ASC ";
	}

	@Override
	protected List<DAGroupNoCardDTO> fillList(ResultSet resultSet) throws PersistenceException {
		DAGroupNoCardDTO dto;
		ArrayList<DAGroupNoCardDTO> lista = new ArrayList<DAGroupNoCardDTO>();
		try {
			while (resultSet.next()) {
				dto = new DAGroupNoCardDTO();
				dto.setAcctCode(resultSet.getString("ACCTCODE"));
				dto.setAmount(resultSet.getString("AMOUNT"));
				dto.setTaxAmount(resultSet.getString("TAX_AMOUNT"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final List<DAGroupNoCardDTO> selectGroupNoCard(final String idBankProcess, final long groupPayment, final String noCard)
			throws PersistenceException {
		String sql = _coreSelect;
		return executeSelectStatement(sql, idBankProcess, groupPayment, noCard);
	}

}
