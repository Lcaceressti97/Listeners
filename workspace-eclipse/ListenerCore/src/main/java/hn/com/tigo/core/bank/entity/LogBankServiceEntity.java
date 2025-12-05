package hn.com.tigo.core.bank.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.bank.dto.LogBankServiceDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class LogBankServiceEntity extends EntityBase<LogBankServiceDTO> {

	private String _coreSelect;
	private String _coreInsert;
	private String _coreUpdate;
	private String _coreDelete;
	
	public LogBankServiceEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT id,created,request,response,status FROM Log_bank_service ";
		_coreInsert = "INSERT INTO Log_bank_service (created,request,response,status) VALUES (?,?,?,?) ";
		_coreUpdate = "UPDATE Log_bank_service SET created = ?,request = ?,response = ?,status = ? WHERE id = ?";
		_coreDelete = "DELETE FROM Log_bank_service WHERE id = ?";
	}

	@Override
	protected final ArrayList<LogBankServiceDTO> fillList(ResultSet result) throws PersistenceException {
		LogBankServiceDTO dto;
		ArrayList<LogBankServiceDTO> lista = new ArrayList<LogBankServiceDTO>();
		try {
			while(result.next()){
				dto = new LogBankServiceDTO();
				dto.setId(result.getString("id"));
				dto.setCreated(result.getTimestamp("created"));
				dto.setRequest(result.getString("request"));
				dto.setResponse(result.getString("response"));
				dto.setStatus(result.getLong("status"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}

	public final List<LogBankServiceDTO> selectLog_bank_service(final String id) throws PersistenceException {
		String sql = _coreSelect + " where id=?";
		return executeSelectStatement(sql, id);
	}

	public final LogBankServiceDTO selectById(final String id) throws PersistenceException {
		String sql = _coreSelect + " where id=?";
		List<LogBankServiceDTO> tempDTO= executeSelectStatement(sql, id);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
	}

	public final List<LogBankServiceDTO> getAll() throws PersistenceException {
		return executeSelectStatement(_coreSelect);
	}

	public final void insertLog_bank_service(final LogBankServiceDTO dto) throws PersistenceException {
		executeInsertStatement(_coreInsert,dto.getCreated(),dto.getRequest(),dto.getResponse(),dto.getStatus());
	}

	public final void updateLog_bank_service(final LogBankServiceDTO dto) throws PersistenceException{
		executeUpdateStatement(_coreUpdate,dto.getCreated(),dto.getRequest(),dto.getResponse(),dto.getStatus(),dto.getId());
	}

	public final void deleteLog_bank_service(final LogBankServiceDTO dto) throws PersistenceException {
		executeUpdateStatement(_coreDelete, dto.getId());
	}

}
