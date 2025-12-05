package hn.com.tigo.core.bank.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.bank.dto.BankFileProcessDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;


public class BankFileProcessEntity extends EntityBase<BankFileProcessDTO> {

	private String _coreSelect;
	private String _coreInsert;
	private String _coreUpdate;
	private String _coreDelete;
	
	public BankFileProcessEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT id,bankid,billing_cycle_id,datetime,sequence,created,file_name,rows_file,amount,status,filenameconso FROM Bank_file_process ";
		_coreInsert = "INSERT INTO Bank_file_process (id, bankid,billing_cycle_id,datetime,sequence,file_name,rows_file,amount,status,filenameconso) VALUES (?,?,?,?,?,?,?,?,?,?) ";
		_coreUpdate = "UPDATE Bank_file_process SET rows_file = ?,amount = ? WHERE id = ?";
		_coreDelete = "DELETE FROM Bank_file_process WHERE id = ?";
	}

	@Override
	protected final ArrayList<BankFileProcessDTO> fillList(ResultSet result) throws PersistenceException {
		BankFileProcessDTO dto;
		ArrayList<BankFileProcessDTO> lista = new ArrayList<BankFileProcessDTO>();
		try {
			while(result.next()){
				dto = new BankFileProcessDTO();
				dto.setId(result.getString("id"));
				dto.setBankid(result.getLong("bankid"));
				dto.setBillingCycleId(result.getString("billing_cycle_id"));
				dto.setDatetime(result.getTimestamp("datetime"));
				dto.setSequence(result.getString("sequence"));
				dto.setCreated(result.getTimestamp("created"));
				dto.setFile_name(result.getString("file_name"));
				dto.setRowsFile(result.getLong("rows_file"));
				dto.setAmount(result.getString("amount"));
				dto.setStatus(result.getLong("status"));
				dto.setFileNameConso(result.getString("filenameconso"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}

	public final List<BankFileProcessDTO> selectBank_file_process(final String id) throws PersistenceException {
		String sql = _coreSelect + " where id=?";
		return executeSelectStatement(sql, id);
	}

	public final BankFileProcessDTO selectById(final String id) throws PersistenceException {
		String sql = _coreSelect + " where id=?";
		List<BankFileProcessDTO> tempDTO= executeSelectStatement(sql, id);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
	}

	public final List<BankFileProcessDTO> getAll() throws PersistenceException {
		return executeSelectStatement(_coreSelect);
	}

	public final void insertBankFileProcess(final BankFileProcessDTO dto) throws PersistenceException {
		executeInsertStatement(_coreInsert,dto.getId(),dto.getBankid(),dto.getBillingCycleId(),dto.getDatetime(),dto.getSequence(),dto.getFile_name(),dto.getRowsFile(),dto.getAmount(),dto.getStatus(),dto.getFileNameConso());
	}

	public final void updateBankFileProcess(final BankFileProcessDTO dto) throws PersistenceException{
		executeUpdateStatement(_coreUpdate,dto.getRowsFile(),dto.getAmount(),dto.getId());
	}

	public final void deleteBank_file_process(final BankFileProcessDTO dto) throws PersistenceException {
		executeUpdateStatement(_coreDelete, dto.getId());
	}

}
