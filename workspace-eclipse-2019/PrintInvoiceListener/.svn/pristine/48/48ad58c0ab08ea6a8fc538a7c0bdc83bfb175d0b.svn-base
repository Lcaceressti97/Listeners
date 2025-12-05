package hn.com.tigo.printInvoice.entity;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.printInvoice.dto.NotifyPrintInvoiceDTO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NotifyPrintInvoiceEntity extends EntityBase<NotifyPrintInvoiceDTO> {
	private String _coreSelect;
	private String _coreUpdate;

	public NotifyPrintInvoiceEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT * FROM NOTIFY_PRINT_INVOICE WHERE STATUS=?";
		_coreUpdate = "UPDATE NOTIFY_PRINT_INVOICE SET STATUS=?,EMAILS=?,ERROR=?,SEND_DATE=SYSDATE WHERE IDPROCESS=?";
	}

	@Override
	protected final ArrayList<NotifyPrintInvoiceDTO> fillList(ResultSet result) throws PersistenceException {
		NotifyPrintInvoiceDTO dto;
		ArrayList<NotifyPrintInvoiceDTO> lista = new ArrayList<NotifyPrintInvoiceDTO>();
		try {
			while(result.next()){
				dto = new NotifyPrintInvoiceDTO();
				dto.setStatus(result.getInt("STATUS"));
				dto.setIdProcess(result.getInt("IDPROCESS"));
				dto.setType(result.getInt("TYPE"));
				dto.setUuid(result.getString("UUID"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}
	
	public NotifyPrintInvoiceDTO getNotify(final int Status) throws PersistenceException {
		 List<NotifyPrintInvoiceDTO> tempDTO = executeSelectStatement(_coreSelect, Status);
	     return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
	}
	
	public void updateNotify(final int status,final String emails, final String error,final int idProcess) throws PersistenceException {
		 executeUpdateStatement(_coreUpdate, status,emails,error,idProcess);
	}
}