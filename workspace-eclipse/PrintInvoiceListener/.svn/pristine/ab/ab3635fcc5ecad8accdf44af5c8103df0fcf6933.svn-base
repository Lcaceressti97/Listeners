package hn.com.tigo.printInvoice.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.printInvoice.dto.InvoiceProcessGroupDTO;

import java.util.List;
import java.util.UUID;

/**
 * Class InvoiceProcessPrintEntity.
 * This class is linked to the INVOICE_PROCESS_PRINT db INVOICE_CONFIG table
 * @author Leonardo Vijil
 * @since 29/4/2021
 */

public class InvoiceProcessGroupEntity extends EntityBase<InvoiceProcessGroupDTO> {

    private String _coreSelect;
    private String _coreInsert;
    private String _coreUpdate;

    public InvoiceProcessGroupEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT * FROM INVOICE_PROCESS_PRINT_GROUP ";
        _coreInsert = "INSERT INTO INVOICE_PROCESS_PRINT_GROUP (UUID,IDPROCESS,FILENAME_DTA,STATUS,ERROR) VALUES (?,?,?,?,?)";
        _coreUpdate = "UPDATE INVOICE_PROCESS_PRINT_GROUP SET STATUS = ?, COUNT_FILE = ? WHERE ID =? ";
    }
    
    @Override
    protected final ArrayList<InvoiceProcessGroupDTO> fillList(ResultSet result) throws PersistenceException {
    	InvoiceProcessGroupDTO dto;
        ArrayList<InvoiceProcessGroupDTO> lista = new ArrayList<InvoiceProcessGroupDTO>();
        try {
            while (result.next()) {
                dto = new InvoiceProcessGroupDTO();
                dto.setUuid(result.getString("UUID"));
                dto.setCreated(result.getDate("CREATED"));
                dto.setIdProcess(result.getString("IDPROCESS"));
                dto.setFileName(result.getString("FILENAME"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    public final void saveInvoiceProcessPrintGroup(final String idProcess, final String fileName,final long status, final String error) throws PersistenceException {
        executeInsertStatement(_coreInsert, UUID.randomUUID().toString(), idProcess,fileName,status,error);
    }
    
    public final void updateInvoiceProcessPrintGroup(final long status, final String id, final long countFiles) throws PersistenceException {
        executeUpdateStatement(_coreUpdate, status, countFiles, id);
    }
}

