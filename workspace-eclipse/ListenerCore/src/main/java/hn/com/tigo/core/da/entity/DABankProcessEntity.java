package hn.com.tigo.core.da.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.da.dto.DABankProcessDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class DABankProcessEntity extends EntityBase<DABankProcessDTO> {

	private String _coreSelect;
	private String _coreUpdate;
	private String _coreInsert;

	private String _coreUpdateBP;

	public DABankProcessEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT ID, BANK_ID, CYCLE, SEQUENCE, AMOUNT, COUNT_CLIENT, STATUS, CREATED, DATE_INIT, DATE_END, UUID_PENDING, BASE64, FILE_NAME_DA, FILE_NAME_BANK, UUID_INCLU_EXCLU, USER_, ERROR, BASE64_BANK, REPROCESS FROM DA_BANK_PROCESS ";

		_coreUpdate = "UPDATE DA_BANK_PROCESS SET STATUS = ? WHERE STATUS = ? AND ID = ? ";

		_coreInsert = "INSERT INTO DA_BANK_PROCESS (ID, BANK_ID, CYCLE, SEQUENCE, AMOUNT, COUNT_CLIENT, STATUS, DATE_INIT, DATE_END, BASE64, FILE_NAME_DA, FILE_NAME_BANK, UUID_INCLU_EXCLU, BASE64_BANK, UUID_PENDING) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";

		_coreUpdateBP = "UPDATE DA_BANK_PROCESS SET SEQUENCE = ?, AMOUNT = ?, COUNT_CLIENT = ?, STATUS = ?, DATE_INIT = ?, DATE_END = ?, BASE64 = ?, FILE_NAME_DA = ?, FILE_NAME_BANK = ?, UUID_INCLU_EXCLU = ? WHERE STATUS = 1 AND ID = ? ";

	}

	@Override
	protected List<DABankProcessDTO> fillList(ResultSet resultSet) throws PersistenceException {
		DABankProcessDTO dto;
		ArrayList<DABankProcessDTO> lista = new ArrayList<DABankProcessDTO>();
		try {
			while (resultSet.next()) {
				dto = new DABankProcessDTO();
				dto.setId(resultSet.getString("ID"));
				dto.setBankid(resultSet.getLong("BANK_ID"));
				dto.setCycle(resultSet.getLong("CYCLE"));
				dto.setSequence(resultSet.getString("SEQUENCE"));
				dto.setAmount(resultSet.getString("AMOUNT"));
				dto.setCountClient(resultSet.getLong("COUNT_CLIENT"));
				dto.setStatus(resultSet.getLong("STATUS"));
				dto.setCreated(resultSet.getDate("CREATED"));
				dto.setDateInit(resultSet.getDate("DATE_INIT"));
				dto.setDateEnd(resultSet.getDate("DATE_END"));
				dto.setUuidPending(resultSet.getString("UUID_PENDING"));
				dto.setBase64(resultSet.getString("BASE64"));
				dto.setFileNameDA(resultSet.getString("FILE_NAME_DA"));
				dto.setFileNameBank(resultSet.getString("FILE_NAME_BANK"));
				dto.setUuidInlcluExclu(resultSet.getString("UUID_INCLU_EXCLU"));
				dto.setUser(resultSet.getString("USER_"));
				dto.setError(resultSet.getString("ERROR"));
				dto.setBase64Bank(resultSet.getString("BASE64_BANK"));
				dto.setReprocess(resultSet.getString("REPROCESS"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final List<DABankProcessDTO> selectDABankProcess(final long status) throws PersistenceException {
		String sql = _coreSelect + " WHERE STATUS = ? ";
		return executeSelectStatement(sql, status);
	}

	public final void updateStatusBankProcess(final long statusNew, final long statusOld, final String id)
			throws PersistenceException {
		executeUpdateStatement(_coreUpdate, statusNew, statusOld, id);
	}

	public final void insertBankProcess(final DABankProcessDTO dto) throws PersistenceException {
		executeUpdateStatement(_coreInsert, dto.getId(), dto.getBankid(), dto.getCycle(), dto.getSequence(),
				dto.getAmount(), dto.getCountClient(), dto.getStatus(), dto.getDateInit(), dto.getDateEnd(),
				dto.getBase64(), dto.getFileNameDA(), dto.getFileNameBank(), dto.getUuidInlcluExclu(),
				dto.getBase64Bank(), dto.getUuidPending());
	}

	public final void updateBankProcess(final DABankProcessDTO dto) throws PersistenceException {
		executeUpdateStatement(_coreUpdateBP, dto.getSequence(), dto.getAmount(), dto.getCountClient(), dto.getStatus(),
				dto.getDateInit(), dto.getDateEnd(), dto.getBase64(), dto.getFileNameDA(), dto.getFileNameBank(),
				dto.getUuidInlcluExclu(), dto.getId());
	}

	public final List<DABankProcessDTO> selectDABase64Bank(final long status) throws PersistenceException {
		String sql = _coreSelect + " WHERE STATUS = ? AND BASE64 IS NOT NULL AND BASE64_BANK IS NOT NULL";
		return executeSelectStatement(sql, status);
	}
}
