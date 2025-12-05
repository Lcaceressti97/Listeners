package hn.com.tigo.core.exo.invoice.entity;

import hn.com.tigo.core.exo.invoice.dto.InvoiceListB64;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the table INVOICE_LIST db INVOICE_CONFIG
 * Class InvoiceListB64B64Entity.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */

public class InvoiceListB64Entity extends EntityBase<InvoiceListB64> {

    private final String _coreSelect;
    private final String _coreSelectByUUID;
    private final String _coreSelectByNo;

    public InvoiceListB64Entity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT invoicebase64 FROM INVOICE_LIST WHERE PRIMARYIDENTITY = ? and BILLINGCYCLEID = ?";
        _coreSelectByUUID = "SELECT invoicebase64 FROM INVOICE_LIST WHERE UUID = ?";
        _coreSelectByNo = "SELECT invoicebase64 FROM INVOICE_LIST WHERE idvoucherservice = ?";
    }

    @Override
    protected final ArrayList<InvoiceListB64> fillList(ResultSet result) throws PersistenceException {
        InvoiceListB64 dto;
        ArrayList<InvoiceListB64> lista = new ArrayList<InvoiceListB64>();
        try {
            while (result.next()) {
                dto = new InvoiceListB64();
                dto.setInvoicebase64(result.getString("invoicebase64"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final List<InvoiceListB64> getInvoice(final String subscriber, final String cycle) throws PersistenceException {
        return executeSelectStatement(_coreSelect, subscriber, cycle);
    }

    public final List<InvoiceListB64> getInvoiceB64(final String uuid) throws PersistenceException {
        return executeSelectStatement(_coreSelectByUUID, uuid);
    }
    
    public final List<InvoiceListB64> getInvoiceB64ByNo(final String id) throws PersistenceException {
        return executeSelectStatement(_coreSelectByNo, id);
    }

}
