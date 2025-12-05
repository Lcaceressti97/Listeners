package hn.com.tigo.core.exo.invoice.entity;

import hn.com.tigo.core.exo.invoice.dto.InvoiceLogProcessDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class InvoiceLogProcessEntity extends EntityBase<InvoiceLogProcessDTO> {
    private String _coreInsert;
    
    public InvoiceLogProcessEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
		_coreInsert = "INSERT INTO LOG_INVOICE_PROCESS (id_invoice, status, message, path, XML) VALUES (?,?,?,?,?) ";
    }
    
     @Override
    protected final ArrayList<InvoiceLogProcessDTO> fillList(ResultSet result) throws PersistenceException {
        InvoiceLogProcessDTO dto;
        ArrayList<InvoiceLogProcessDTO> lista = new ArrayList<InvoiceLogProcessDTO>();
        try {
            while (result.next()) {
                dto = new InvoiceLogProcessDTO();
                dto.setId(result.getLong("id"));
                dto.setId_invoice(result.getString("id_invoice"));
                dto.setCreated(result.getDate("created"));                
                dto.setStatus(result.getString("status"));
                dto.setMessage(result.getString("message"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
     public final void saveLog(final InvoiceLogProcessDTO dto) throws PersistenceException {
 		executeInsertStatement(_coreInsert, dto.getId_invoice(), dto.getStatus(), dto.getMessage(), dto.getPath(),dto.getXML());
 	}
}
