package hn.com.tigo.da.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;

import hn.com.tigo.da.dto.DaBankIncluAndExcluDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.util.UUID;

/**
 * Class DaBankIncluAndExcluEntity. This class is linked to the
 * DA_BANK_INCLU_AND_EXCLU db BANK table
 * 
 * @author Laurent Caceres
 * @since 20/06/2023
 */
public class DaBankIncluAndExcluEntity extends EntityBase<DaBankIncluAndExcluDTO> {

	private String _coreInsert;

	public DaBankIncluAndExcluEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);

		_coreInsert = "INSERT INTO DA_BANK_INCLU_AND_EXCLU (ID,NUMPLA,TYPE_TRAN,ANEXO,NO_CARD,CARD_ISSUE_DATE,EXP_DATE,STATUS,CYCLE,CREATED,FILE_NAME) VALUES (?,?,?,?,?,?,?,?,?,?,?)";

	}

	@Override
	protected final ArrayList<DaBankIncluAndExcluDTO> fillList(ResultSet r) throws PersistenceException {
		DaBankIncluAndExcluDTO dto;
		ArrayList<DaBankIncluAndExcluDTO> lista = new ArrayList<DaBankIncluAndExcluDTO>();
		try {
			while (r.next()) {
				dto = new DaBankIncluAndExcluDTO();
				dto.setId(r.getString("ID"));
				dto.setNumpla(r.getString("NUMPLA"));
				dto.setTypeTran(r.getString("TYPE_TRAN"));
				dto.setAnexo(r.getString("ANEXO"));
				dto.setNoCard(r.getString("NO_CARD"));
				dto.setCardIssueDate(r.getString("CARD_ISSUE_DATE"));
				dto.setExpDate(r.getString("EXP_DATE"));
				dto.setStatus(r.getLong("STATUS"));
				dto.setCycle(r.getString("CYCLE"));
				dto.setCreated(r.getDate("CREATED"));
				dto.setFileName(r.getString("FILE_NAME"));

				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final void saveDaBankIncluAndExclu(final String typeTran, final String anexo, final String noCard,
			final String expDate, final String cycle, final Date created) throws PersistenceException {
		executeInsertStatement(_coreInsert, UUID.randomUUID().toString(), null, typeTran, anexo, noCard, null, expDate,
				0, cycle, created, null);
	}

}
