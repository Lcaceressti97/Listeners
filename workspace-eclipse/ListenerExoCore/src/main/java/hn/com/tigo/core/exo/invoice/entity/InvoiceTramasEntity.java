package hn.com.tigo.core.exo.invoice.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.exo.invoice.dto.InvoiceTramasDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class InvoiceTramasEntity extends EntityBase<InvoiceTramasDTO> {

	private String _coreSelect;
	private String _coreInsert;
	private String _coreUpdate;
	private String _coreDelete;
	
	public InvoiceTramasEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT uuid,uuid_invoice,file_name,json_xml,xml,responsevoucherservices FROM Invoice_tramas ";
		_coreInsert = "INSERT INTO Invoice_tramas (uuid_invoice,file_name,json_xml,xml,responsevoucherservices) VALUES (?,?,?,?,?) ";
		_coreUpdate = "UPDATE Invoice_tramas SET uuid_invoice = ?,file_name = ?,json_xml = ?,xml = ?,responsevoucherservices = ? WHERE uuid = ?";
		_coreDelete = "DELETE FROM Invoice_tramas WHERE uuid = ?";
	}

	@Override
	protected final ArrayList<InvoiceTramasDTO> fillList(ResultSet result) throws PersistenceException {
		InvoiceTramasDTO dto;
		ArrayList<InvoiceTramasDTO> lista = new ArrayList<InvoiceTramasDTO>();
		try {
			while(result.next()){
				dto = new InvoiceTramasDTO();
				dto.setUuid(result.getString("uuid"));
				dto.setUuidInvoice(result.getString("uuid_invoice"));
				dto.setFileName(result.getString("file_name"));
				dto.setJsonXml(result.getString("json_xml"));
				dto.setXml(result.getString("xml"));
				dto.setResponsevoucherservices(result.getString("responsevoucherservices"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}

	public final List<InvoiceTramasDTO> selectInvoice_tramas(final String uuid) throws PersistenceException {
		String sql = _coreSelect + " where uuid=?";
		return executeSelectStatement(sql, uuid);
	}

	public final InvoiceTramasDTO selectByUuid(final String uuid) throws PersistenceException {
		String sql = _coreSelect + " where uuid=?";
		List<InvoiceTramasDTO> tempDTO= executeSelectStatement(sql, uuid);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
	}

	public final List<InvoiceTramasDTO> getAll() throws PersistenceException {
		return executeSelectStatement(_coreSelect);
	}

	public final void insertInvoice_tramas(final InvoiceTramasDTO dto) throws PersistenceException {
		executeInsertStatement(_coreInsert,dto.getUuidInvoice(),dto.getFileName(),dto.getJsonXml(),dto.getXml(),dto.getResponsevoucherservices());
	}

	public final void updateInvoice_tramas(final InvoiceTramasDTO dto) throws PersistenceException{
		executeUpdateStatement(_coreUpdate,dto.getUuidInvoice(),dto.getFileName(),dto.getJsonXml(),dto.getXml(),dto.getResponsevoucherservices(),dto.getUuid());
	}

	public final void deleteInvoice_tramas(final InvoiceTramasDTO dto) throws PersistenceException {
		executeUpdateStatement(_coreDelete, dto.getUuid());
	}

}
