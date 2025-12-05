package hn.com.tigo.core.bank.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.bank.dto.BankFileIncluExcluDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;


public class BankFileIncluExcluEntity extends EntityBase<BankFileIncluExcluDTO> {

	private String _coreSelect;
	private String _coreInsert;
	private String _coreUpdate;
	private String _coreDelete;
	    
	public BankFileIncluExcluEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT id,created,filename,filebase64 FROM Bank_file_inclu_exclu ";
		_coreInsert = "INSERT INTO Bank_file_inclu_exclu (id,created,filename,filebase64) VALUES (?,?,?,?) ";
		_coreUpdate = "UPDATE Bank_file_inclu_exclu SET created = ?,filename = ?,filebase64 = ? WHERE id = ?";
		_coreDelete = "DELETE FROM Bank_file_inclu_exclu WHERE id = ?";
	}

	@Override
	protected final ArrayList<BankFileIncluExcluDTO> fillList(ResultSet result) throws PersistenceException {
		BankFileIncluExcluDTO dto;
		ArrayList<BankFileIncluExcluDTO> lista = new ArrayList<BankFileIncluExcluDTO>();
		try {
			while(result.next()){
				dto = new BankFileIncluExcluDTO();
				dto.setId(result.getString("id"));
				dto.setCreated(result.getTimestamp("created"));
				dto.setFilename(result.getString("filename"));
				dto.setFilebase64(result.getString("filebase64"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}

	public final List<BankFileIncluExcluDTO> selectBank_file_inclu_exclu(final String id) throws PersistenceException {
		String sql = _coreSelect + " where id=?";
		return executeSelectStatement(sql, id);
	}

	public final BankFileIncluExcluDTO selectById(final String id) throws PersistenceException {
		String sql = _coreSelect + " where id=?";
		List<BankFileIncluExcluDTO> tempDTO= executeSelectStatement(sql, id);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
	}

	public final List<BankFileIncluExcluDTO> getAll() throws PersistenceException {
		return executeSelectStatement(_coreSelect);
	}

	public final void insertBankFileIncluExclu(final BankFileIncluExcluDTO dto) throws PersistenceException {
		executeInsertStatement(_coreInsert,dto.getId(),dto.getCreated(),dto.getFilename(),dto.getFilebase64());
	}

	public final void updateBank_file_inclu_exclu(final BankFileIncluExcluDTO dto) throws PersistenceException{
		executeUpdateStatement(_coreUpdate,dto.getCreated(),dto.getFilename(),dto.getFilebase64(),dto.getId());
	}

	public final void deleteBank_file_inclu_exclu(final BankFileIncluExcluDTO dto) throws PersistenceException {
		executeUpdateStatement(_coreDelete, dto.getId());
	}

}
