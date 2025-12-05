package hn.com.tigo.printInvoice.entity;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.printInvoice.dto.InvoiceListResumeDTO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;



/**
 * this class is linked to the table INVOICE_LIST db INVOICE_CONFIG
 * Class InvoiceListResumeParamEntity.
 * 
 * @author Leonardo Vijil
 * @since 10/05/2021
 */

public class InvoiceListResumeParamEntity extends EntityBase<InvoiceListResumeDTO> {

    private final String _coreSelect;

    public InvoiceListResumeParamEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect="select * from INVOICE_LIST_RESUME where idprocess = ?";
    }

    @Override
    protected final ArrayList<InvoiceListResumeDTO> fillList(ResultSet result) throws PersistenceException {
        InvoiceListResumeDTO dto;
        ArrayList<InvoiceListResumeDTO> lista = new ArrayList<InvoiceListResumeDTO>();
        try {
            while (result.next()) {
                dto = new InvoiceListResumeDTO();
                dto.setUuid(result.getString("uuid"));
                dto.setBillingcycleid(result.getString("billingcycleid"));
                dto.setBillingtype(result.getString("billingtype"));
                dto.setCompany(result.getString("company"));
                dto.setCustcode(result.getString("custcode"));
                dto.setEmailaddr(result.getString("emailaddr"));
                dto.setExchangerate(result.getString("exchangerate"));
                dto.setIdprocess(result.getLong("idprocess"));
                dto.setSmsaddr(result.getString("smsaddr"));
                dto.setCreated(result.getDate("created"));
                dto.setPrimaryidentity(result.getString("primaryidentity"));
                dto.setBillCycleBegin(result.getString("billcyclebegin"));
                dto.setBillCyleEnd(result.getString("billcycleend"));
                dto.setName(result.getString("name"));
                dto.setAddress(result.getString("address"));
                dto.setAcctCode(result.getString("acctcode"));
                dto.setInvoiceDate(result.getString("invoicedate"));
                dto.setAccounts(result.getString("ACCOUNTS"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final InvoiceListResumeDTO getInvoiceListResume(final long idProcess) throws PersistenceException {
        List<InvoiceListResumeDTO> tempDTO = executeSelectStatement(_coreSelect, idProcess);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }

}
