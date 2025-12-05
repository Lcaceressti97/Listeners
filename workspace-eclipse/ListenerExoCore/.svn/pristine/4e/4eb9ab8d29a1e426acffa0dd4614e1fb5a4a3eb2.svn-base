package hn.com.tigo.core.exo.invoice.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.exo.invoice.dto.LogInvoiceProcessDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class LogInvoiceProcessEntity extends EntityBase<LogInvoiceProcessDTO> {
	
	private String _coreSelect;
	private String _coreInsert;
	private String _coreUpdate;
	private String _coreDelete;
	
	public LogInvoiceProcessEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT id,id_invoice,created,status,message FROM Log_invoice_process ";
		_coreInsert = "INSERT INTO Log_invoice_process (id_invoice,created,status,message,path) VALUES (?,?,?,?,?) ";
		_coreUpdate = "UPDATE Log_invoice_process SET id_invoice = ?,created = ?,status = ?,message = ? WHERE id = ?";
		_coreDelete = "DELETE FROM Log_invoice_process WHERE id = ?";
	}

	@Override
	protected final ArrayList<LogInvoiceProcessDTO> fillList(ResultSet result) throws PersistenceException {
		LogInvoiceProcessDTO dto;
		ArrayList<LogInvoiceProcessDTO> lista = new ArrayList<LogInvoiceProcessDTO>();
		try {
			while(result.next()){
				dto = new LogInvoiceProcessDTO();
				dto.setId(result.getString("id"));
				dto.setIdInvoice(result.getString("id_invoice"));
				dto.setCreated(result.getTimestamp("created"));
				dto.setStatus(result.getString("status"));
				dto.setMessage(result.getString("message"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}

	public final List<LogInvoiceProcessDTO> selectLogInvoiceProcess(final String id) throws PersistenceException {
		String sql = _coreSelect + " where id=?";
		return executeSelectStatement(sql, id);
	}

	public final LogInvoiceProcessDTO selectById(final String id) throws PersistenceException {
		String sql = _coreSelect + " where id=?";
		List<LogInvoiceProcessDTO> tempDTO= executeSelectStatement(sql, id);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
	}

	public final List<LogInvoiceProcessDTO> getAll() throws PersistenceException {
		return executeSelectStatement(_coreSelect);
	}

	public final void insertLogInvoiceProcess(final LogInvoiceProcessDTO dto) throws PersistenceException {
		executeInsertStatement(_coreInsert,dto.getIdInvoice(),dto.getCreated(),dto.getStatus(),dto.getMessage(),dto.getPath());
	}

	public final void updateLogInvoiceProcess(final LogInvoiceProcessDTO dto) throws PersistenceException{
		executeUpdateStatement(_coreUpdate,dto.getIdInvoice(),dto.getCreated(),dto.getStatus(),dto.getMessage(),dto.getId());
	}

	public final void deleteLogInvoiceProcess(final LogInvoiceProcessDTO dto) throws PersistenceException {
		executeUpdateStatement(_coreDelete, dto.getId());
	}

}
