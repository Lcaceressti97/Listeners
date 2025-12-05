package hn.com.tigo.core.da.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.da.dto.DACardInfoDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class DACardInfoEntity extends EntityBase<DACardInfoDTO> {

	private String _coreSelect;

	public DACardInfoEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT ID, NAME, NO_CARD, TYPE_CARD, MODALITY_CARD, YEAR, MONTH, ISSUING_BANK, PROCESSOR_BANK, GROUP_PAYMENT, CYCLE, CREATED, STATUS, ACCTCODE, SUBSCRIBER_ID FROM DA_CARD_INFO ";
	}

	@Override
	protected List<DACardInfoDTO> fillList(ResultSet resultSet) throws PersistenceException {
		DACardInfoDTO dto;
		ArrayList<DACardInfoDTO> lista = new ArrayList<DACardInfoDTO>();
		try {
			while (resultSet.next()) {
				dto = new DACardInfoDTO();
				dto.setId(resultSet.getString("ID"));
				dto.setName(resultSet.getString("NAME"));
				dto.setNoCard(resultSet.getString("NO_CARD"));
				dto.setTypeCard(resultSet.getString("TYPE_CARD"));
				dto.setModalityCard(resultSet.getString("MODALITY_CARD"));
				dto.setYear(resultSet.getLong("YEAR"));
				dto.setMonth(resultSet.getLong("MONTH"));
				dto.setIssuingBank(resultSet.getString("ISSUING_BANK"));
				dto.setProcessorBank(resultSet.getString("PROCESSOR_BANK"));
				dto.setGroupPayment(resultSet.getLong("GROUP_PAYMENT"));
				dto.setCycle(resultSet.getString("CYCLE"));
				dto.setCreated(resultSet.getDate("CREATED"));
				dto.setStatus(resultSet.getLong("STATUS"));
				dto.setAcctcode(resultSet.getString("ACCTCODE"));
				dto.setSubscriberId(resultSet.getString("SUBSCRIBER_ID"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final List<DACardInfoDTO> selectDACardInfo(final long status, final String cycle, final String processorBank)
			throws PersistenceException {
		String sql;
		if (cycle.equals("04")) {
			sql = _coreSelect + " WHERE STATUS = ? AND CYCLE IN (?, 94) AND PROCESSOR_BANK = ? ORDER BY ACCTCODE ASC ";
		} else {
			sql = _coreSelect + " WHERE STATUS = ? AND CYCLE = ? AND PROCESSOR_BANK = ? ORDER BY ACCTCODE ASC ";
		}
		return executeSelectStatement(sql, status, cycle, processorBank);
	}

	public final List<DACardInfoDTO> selectDACIReprocess(final long status, final String cycle,
			final String processorBank, final String acctCode, final String subscriberId) throws PersistenceException {
		String sql = _coreSelect
				+ " WHERE STATUS = ? AND CYCLE = ? AND PROCESSOR_BANK = ? AND ACCTCODE = ? AND SUBSCRIBER_ID = ? ORDER BY ACCTCODE ASC ";
		return executeSelectStatement(sql, status, cycle, processorBank, acctCode, subscriberId);
	}

}
