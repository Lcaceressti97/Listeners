package hn.com.tigo.core.exo.invoice.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.exo.invoice.dto.InvoiceDetailsDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class InvoiceDetailsEntity extends EntityBase<InvoiceDetailsDTO> {
	
	private String _coreSelect;
	private String _coreInsert;
	private String _coreUpdate;
	private String _coreDelete;

	public InvoiceDetailsEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT uuid,uuid_invoice,primaryidentity,billingcycleid,billingtype,custcode,custid,custtype,emailaddr,smsaddr,echangerate,invoiceid,billmedium,charge,prevbill,billcyclebegin,billcycleend FROM Invoice_details ";
		_coreInsert = "INSERT INTO Invoice_details (uuid_invoice,primaryidentity,billingcycleid,billingtype,custcode,custid,custtype,emailaddr,smsaddr,echangerate,invoiceid,billmedium,charge,prevbill,billcyclebegin,billcycleend) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";
		_coreUpdate = "UPDATE Invoice_details SET uuid_invoice = ?,primaryidentity = ?,billingcycleid = ?,billingtype = ?,custcode = ?,custid = ?,custtype = ?,emailaddr = ?,smsaddr = ?,echangerate = ?,invoiceid = ?,billmedium = ?,charge = ?,prevbill = ?,billcyclebegin = ?,billcycleend = ? WHERE uuid = ?";
		_coreDelete = "DELETE FROM Invoice_details WHERE uuid = ?";
	}

	@Override
	protected final ArrayList<InvoiceDetailsDTO> fillList(ResultSet result) throws PersistenceException {
		InvoiceDetailsDTO dto;
		ArrayList<InvoiceDetailsDTO> lista = new ArrayList<InvoiceDetailsDTO>();
		try {
			while(result.next()){
				dto = new InvoiceDetailsDTO();
				dto.setUuid(result.getString("uuid"));
				dto.setUuidInvoice(result.getString("uuid_invoice"));
				dto.setPrimaryidentity(result.getString("primaryidentity"));
				dto.setBillingcycleid(result.getString("billingcycleid"));
				dto.setBillingtype(result.getString("billingtype"));
				dto.setCustcode(result.getString("custcode"));
				dto.setCustid(result.getString("custid"));
				dto.setCusttype(result.getString("custtype"));
				dto.setEmailaddr(result.getString("emailaddr"));
				dto.setSmsaddr(result.getString("smsaddr"));
				dto.setEchangerate(result.getString("echangerate"));
				dto.setInvoiceid(result.getString("invoiceid"));
				dto.setBillmedium(result.getString("billmedium"));
				dto.setCharge(result.getString("charge"));
				dto.setPrevbill(result.getString("prevbill"));
				dto.setBillcyclebegin(result.getString("billcyclebegin"));
				dto.setBillcycleend(result.getString("billcycleend"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}

	public final List<InvoiceDetailsDTO> selectInvoice_details(final String uuid) throws PersistenceException {
		String sql = _coreSelect + " where uuid=?";
		return executeSelectStatement(sql, uuid);
	}

	public final InvoiceDetailsDTO selectByUuid(final String uuid) throws PersistenceException {
		String sql = _coreSelect + " where uuid=?";
		List<InvoiceDetailsDTO> tempDTO= executeSelectStatement(sql, uuid);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
	}

	public final List<InvoiceDetailsDTO> getAll() throws PersistenceException {
		return executeSelectStatement(_coreSelect);
	}

	public final void insertInvoice_details(final InvoiceDetailsDTO dto) throws PersistenceException {
		executeInsertStatement(_coreInsert,dto.getUuidInvoice(),dto.getPrimaryidentity(),dto.getBillingcycleid(),dto.getBillingtype(),dto.getCustcode(),dto.getCustid(),dto.getCusttype(),dto.getEmailaddr(),dto.getSmsaddr(),dto.getEchangerate(),dto.getInvoiceid(),dto.getBillmedium(),dto.getCharge(),dto.getPrevbill(),dto.getBillcyclebegin(),dto.getBillcycleend());
	}

	public final void updateInvoice_details(final InvoiceDetailsDTO dto) throws PersistenceException{
		executeUpdateStatement(_coreUpdate,dto.getUuidInvoice(),dto.getPrimaryidentity(),dto.getBillingcycleid(),dto.getBillingtype(),dto.getCustcode(),dto.getCustid(),dto.getCusttype(),dto.getEmailaddr(),dto.getSmsaddr(),dto.getEchangerate(),dto.getInvoiceid(),dto.getBillmedium(),dto.getCharge(),dto.getPrevbill(),dto.getBillcyclebegin(),dto.getBillcycleend(),dto.getUuid());
	}

	public final void deleteInvoice_details(final InvoiceDetailsDTO dto) throws PersistenceException {
		executeUpdateStatement(_coreDelete, dto.getUuid());
	}

}
