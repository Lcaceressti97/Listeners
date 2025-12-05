package hn.com.tigo.da.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.da.dto.DaBacAsDTO;
import hn.com.tigo.da.dto.DaCardInfoDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * Class DaCardInfoEntity. This class is linked to the DA_CARD_INFO db BANK
 * table
 * 
 * @author Laurent Caceres
 * @since 26/06/2023
 */
public class DaCardInfoEntity extends EntityBase<DaCardInfoDTO> {

	private String _coreSelect;

	public DaCardInfoEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT * FROM DA_CARD_INFO WHERE ACCTCODE = ?";

	}

	@Override
	protected final ArrayList<DaCardInfoDTO> fillList(ResultSet result) throws PersistenceException {
		DaCardInfoDTO dto;
		ArrayList<DaCardInfoDTO> list = new ArrayList<DaCardInfoDTO>();
		try {
			while (result.next()) {
				dto = new DaCardInfoDTO();
				dto.setId(result.getString("ID"));
				dto.setName(result.getString("NAME"));
				dto.setNoCard(result.getString("NO_CARD"));
				dto.setTypeCard(result.getString("TYPE_CARD"));
				dto.setModalityCard(result.getString("MODALITY_CARD"));
				dto.setYear(result.getString("YEAR"));
				dto.setMonth(result.getString("MONTH"));
				dto.setIssuingBank(result.getString("ISSUING_BANK"));
				dto.setProcessorBank(result.getString("PROCESSOR_BANK"));
				dto.setGropuPayment(result.getLong("GROUP_PAYMENT"));
				dto.setCycle(result.getString("CYCLE"));
				dto.setCreated(result.getDate("CREATED"));
				dto.setStatus(result.getLong("STATUS"));
				dto.setAcctcode(result.getString("ACCTCODE"));
				dto.setSubscriberId(result.getString("SUBSCRIBER_ID"));
				list.add(dto);
			}
			return list;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final List<DaCardInfoDTO> getCardInfoByAcctcode(final String acctcode) throws PersistenceException {
		return executeSelectStatement(_coreSelect, acctcode);
	}

}
