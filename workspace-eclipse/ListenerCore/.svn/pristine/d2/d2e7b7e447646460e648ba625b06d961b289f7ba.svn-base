package hn.com.tigo.core.da.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.da.dto.DANoCardGroupPayDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class DANoCardGroupPayEntity extends EntityBase<DANoCardGroupPayDTO> {

	private String _coreSelectNoCard;

	public DANoCardGroupPayEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreSelectNoCard = "SELECT NO_CARD FROM DA_BANK_PROCESS_DETAIL_PAY WHERE ID_BANK_PROCESS = ? AND GROUP_PAYMENT = ? GROUP BY NO_CARD ";
	}
	
	@Override
	protected List<DANoCardGroupPayDTO> fillList(ResultSet resultSet) throws PersistenceException {
		DANoCardGroupPayDTO dto;
		ArrayList<DANoCardGroupPayDTO> lista = new ArrayList<DANoCardGroupPayDTO>();
		try {
			while (resultSet.next()) {
				dto = new DANoCardGroupPayDTO();
				dto.setNoCard(resultSet.getString("NO_CARD"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final List<DANoCardGroupPayDTO> selectDANoCard(final String idBankProcess, final String groupPayment)
			throws PersistenceException {
		String sql = _coreSelectNoCard;
		return executeSelectStatement(sql, idBankProcess, groupPayment);
	}
}
