package hn.com.tigo.core.exo.invoice.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.exo.invoice.dto.InvoiceDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class InvoiceEntity extends EntityBase<InvoiceDTO> {

	private String _coreSelect;
	private String _coreInsert;
	private String _coreUpdate;
	private String _coreDelete;
	
	public InvoiceEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT uuid,invoicebase64,idvoucher,idreference,idtransaction,rtnCompany,businessnameCompany,emailCompany,phonesCompany,address,numberdei,cai,dead_line,document_title,literal,literal_amount,company,subscribers_rows,status,created FROM Invoice ";
		_coreInsert = "INSERT INTO Invoice (invoicebase64,idvoucher,idreference,idtransaction,rtnCompany,businessnameCompany,emailCompany,phonesCompany,address,numberdei,cai,dead_line,document_title,literal,literal_amount,company,subscribers_rows,status,created) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";
		_coreUpdate = "UPDATE Invoice SET invoicebase64 = ?,idvoucher = ?,idreference = ?,idtransaction = ?,rtnCompany = ?,businessnameCompany = ?,emailCompany = ?,phonesCompany = ?,address = ?,numberdei = ?,cai = ?,dead_line = ?,document_title = ?,literal = ?,literal_amount = ?,company = ?,subscribers_rows = ?,status = ?,created = ? WHERE uuid = ?";
		_coreDelete = "DELETE FROM Invoice WHERE uuid = ?";
	}

	@Override
	protected final ArrayList<InvoiceDTO> fillList(ResultSet result) throws PersistenceException {
		InvoiceDTO dto;
		ArrayList<InvoiceDTO> lista = new ArrayList<InvoiceDTO>();
		try {
			while(result.next()){
				dto = new InvoiceDTO();
				dto.setUuid(result.getString("uuid"));
				dto.setInvoicebase64(result.getString("invoicebase64"));
				dto.setIdvoucher(result.getString("idvoucher"));
				dto.setIdreference(result.getString("idreference"));
				dto.setIdtransaction(result.getString("idtransaction"));
				dto.setRtnCompany(result.getString("rtnCompany"));
				dto.setBusinessnameCompany(result.getString("businessnameCompany"));
				dto.setEmailCompany(result.getString("emailCompany"));
				dto.setPhonesCompany(result.getString("phonesCompany"));
				dto.setAddress(result.getString("address"));
				dto.setNumberdei(result.getString("numberdei"));
				dto.setCai(result.getString("cai"));
				dto.setDeadLine(result.getString("dead_line"));
				dto.setDocumentTitle(result.getString("document_title"));
				dto.setLiteral(result.getString("literal"));
				dto.setLiteralAmount(result.getString("literal_amount"));
				dto.setCompany(result.getString("company"));
				dto.setSubscribersRows(result.getLong("subscribers_rows"));
				dto.setStatus(result.getLong("status"));
				dto.setCreated(result.getTimestamp("created"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}

	public final List<InvoiceDTO> selectInvoice(final String uuid) throws PersistenceException {
		String sql = _coreSelect + " where uuid=?";
		return executeSelectStatement(sql, uuid);
	}

	public final InvoiceDTO selectByUuid(final String uuid) throws PersistenceException {
		String sql = _coreSelect + " where uuid=?";
		List<InvoiceDTO> tempDTO= executeSelectStatement(sql, uuid);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
	}

	public final List<InvoiceDTO> getAll() throws PersistenceException {
		return executeSelectStatement(_coreSelect);
	}

	public final void insertInvoice(final InvoiceDTO dto) throws PersistenceException {
		executeInsertStatement(_coreInsert,dto.getInvoicebase64(),dto.getIdvoucher(),dto.getIdreference(),dto.getIdtransaction(),dto.getRtnCompany(),dto.getBusinessnameCompany(),dto.getEmailCompany(),dto.getPhonesCompany(),dto.getAddress(),dto.getNumberdei(),dto.getCai(),dto.getDeadLine(),dto.getDocumentTitle(),dto.getLiteral(),dto.getLiteralAmount(),dto.getCompany(),dto.getSubscribersRows(),dto.getStatus(),dto.getCreated());
	}

	public final void updateInvoice(final InvoiceDTO dto) throws PersistenceException{
		executeUpdateStatement(_coreUpdate,dto.getInvoicebase64(),dto.getIdvoucher(),dto.getIdreference(),dto.getIdtransaction(),dto.getRtnCompany(),dto.getBusinessnameCompany(),dto.getEmailCompany(),dto.getPhonesCompany(),dto.getAddress(),dto.getNumberdei(),dto.getCai(),dto.getDeadLine(),dto.getDocumentTitle(),dto.getLiteral(),dto.getLiteralAmount(),dto.getCompany(),dto.getSubscribersRows(),dto.getStatus(),dto.getCreated(),dto.getUuid());
	}

	public final void deleteInvoice(final InvoiceDTO dto) throws PersistenceException {
		executeUpdateStatement(_coreDelete, dto.getUuid());
	}

}
