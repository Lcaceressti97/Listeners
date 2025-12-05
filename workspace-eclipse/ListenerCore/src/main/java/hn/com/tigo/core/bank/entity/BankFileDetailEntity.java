package hn.com.tigo.core.bank.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.bank.dto.BankFileDetailDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class BankFileDetailEntity extends EntityBase<BankFileDetailDTO> {
	
	private String _coreSelect;
	private String _coreInsert;
	private String _coreUpdate;
	private String _coreDelete;
	
	public BankFileDetailEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT id,bank_file_id,created,trama,type, filename FROM Bank_file_detail ";
		_coreInsert = "INSERT INTO Bank_file_detail (id, bank_file_id,trama,type, filename) VALUES (?,?,?,?,?) ";
		_coreUpdate = "UPDATE Bank_file_detail SET bank_file_id = ?,created = ?,trama = ?,type = ? WHERE id = ?";
		_coreDelete = "DELETE FROM Bank_file_detail WHERE id = ?";
	}

	@Override
	protected final ArrayList<BankFileDetailDTO> fillList(ResultSet result) throws PersistenceException {
		BankFileDetailDTO dto;
		ArrayList<BankFileDetailDTO> lista = new ArrayList<BankFileDetailDTO>();
		try {
			while(result.next()){
				dto = new BankFileDetailDTO();
				dto.setId(result.getString("id"));
				dto.setBankFileId(result.getString("bank_file_id"));
				dto.setCreated(result.getTimestamp("created"));
				dto.setTrama(result.getString("trama"));
				dto.setType(result.getLong("type"));
				dto.setFileName(result.getString("filename"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}

	public final List<BankFileDetailDTO> selectBank_file_detail(final String id) throws PersistenceException {
		String sql = _coreSelect + " where id=?";
		return executeSelectStatement(sql, id);
	}

	public final BankFileDetailDTO selectById(final String id) throws PersistenceException {
		String sql = _coreSelect + " where id=?";
		List<BankFileDetailDTO> tempDTO= executeSelectStatement(sql, id);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
	}

	public final List<BankFileDetailDTO> getAll() throws PersistenceException {
		return executeSelectStatement(_coreSelect);
	}

	public final void insertBankFileDetail(final BankFileDetailDTO dto) throws PersistenceException {
		executeInsertStatement(_coreInsert,dto.getId(), dto.getBankFileId(),dto.getTrama(),dto.getType(), dto.getFileName());
	}

	public final void updateBank_file_detail(final BankFileDetailDTO dto) throws PersistenceException{
		executeUpdateStatement(_coreUpdate,dto.getBankFileId(),dto.getCreated(),dto.getTrama(),dto.getType(),dto.getId());
	}

	public final void deleteBank_file_detail(final BankFileDetailDTO dto) throws PersistenceException {
		executeUpdateStatement(_coreDelete, dto.getId());
	}

}
