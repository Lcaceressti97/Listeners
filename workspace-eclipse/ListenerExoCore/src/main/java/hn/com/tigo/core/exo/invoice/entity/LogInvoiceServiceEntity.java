package hn.com.tigo.core.exo.invoice.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.exo.invoice.dto.LogInvoiceServiceDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class LogInvoiceServiceEntity extends EntityBase<LogInvoiceServiceDTO> {
	
	private String _coreSelect;
	private String _coreInsert;
	private String _coreUpdate;
	private String _coreDelete;
	
	public LogInvoiceServiceEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT id,id_invoice,created,request,response,status FROM Log_invoice_service ";
		_coreInsert = "INSERT INTO Log_invoice_service (id_invoice,created,request,response,status) VALUES (?,?,?,?,?) ";
		_coreUpdate = "UPDATE Log_invoice_service SET id_invoice = ?,created = ?,request = ?,response = ?,status = ? WHERE id = ?";
		_coreDelete = "DELETE FROM Log_invoice_service WHERE id = ?";
	}

	@Override
	protected final ArrayList<LogInvoiceServiceDTO> fillList(ResultSet result) throws PersistenceException {
		LogInvoiceServiceDTO dto;
		ArrayList<LogInvoiceServiceDTO> lista = new ArrayList<LogInvoiceServiceDTO>();
		try {
			while(result.next()){
				dto = new LogInvoiceServiceDTO();
				dto.setId(result.getString("id"));
				dto.setIdInvoice(result.getString("id_invoice"));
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

	public final List<LogInvoiceServiceDTO> selectLog_invoice_service(final String id) throws PersistenceException {
		String sql = _coreSelect + " where id=?";
		return executeSelectStatement(sql, id);
	}

	public final LogInvoiceServiceDTO selectById(final String id) throws PersistenceException {
		String sql = _coreSelect + " where id=?";
		List<LogInvoiceServiceDTO> tempDTO= executeSelectStatement(sql, id);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
	}

	public final List<LogInvoiceServiceDTO> getAll() throws PersistenceException {
		return executeSelectStatement(_coreSelect);
	}

	public final void insertLog_invoice_service(final LogInvoiceServiceDTO dto) throws PersistenceException {
		executeInsertStatement(_coreInsert,dto.getIdInvoice(),dto.getCreated(),dto.getRequest(),dto.getResponse(),dto.getStatus());
	}

	public final void updateLog_invoice_service(final LogInvoiceServiceDTO dto) throws PersistenceException{
		executeUpdateStatement(_coreUpdate,dto.getIdInvoice(),dto.getCreated(),dto.getRequest(),dto.getResponse(),dto.getStatus(),dto.getId());
	}

	public final void deleteLog_invoice_service(final LogInvoiceServiceDTO dto) throws PersistenceException {
		executeUpdateStatement(_coreDelete, dto.getId());
	}

}
