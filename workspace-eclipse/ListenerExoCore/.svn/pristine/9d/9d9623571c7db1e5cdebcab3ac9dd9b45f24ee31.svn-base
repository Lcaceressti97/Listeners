package hn.com.tigo.core.exo.invoice.entity;

import hn.com.tigo.core.exo.invoice.dto.InvoiceList;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * this class is linked to the table INVOICE_LIST db INVOICE_CONFIG
 * Class InvoiceListParamEntity.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */

public class InvoiceListResumeParamEntity extends EntityBase<InvoiceList> {

    private final String _coreSelectNoFactura;
    private final String _coreSelectVoucher;
    private final String _coreSelectUuid;
    private final String _coreSelectSubscriber;
    private final String _coreSelectAcctCode;
    private final String _coreSelectCustCode;
    private final String _coreSelectCustCodeDate;
    private final String _coreSelectAcctCodeDate;
    private final String _coreSelectCustId;
    private final String _coreSelectCustCodeAndBillCycle;
    private final String _coreSelectAcctCodeAndBillCycle;
    private final String _coreSelectCustIdAndBillCycle;
    
    public InvoiceListResumeParamEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectUuid = "SELECT UUID,BILLINGCYCLEID,BILLINGTYPE,NAME_COMPANY,CUSTCODE,EMAILADDR,EXCHANGERATE,IDPROCESS,SMSADDR,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,PRIMARYIDENTITY,BILLCYCLEBEGIN,BILLCYCLEEND,NAME,ADDRESS,ACCTCODE,INVOICEDATE FROM INVOICE_LIST_RESUME JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE UUID = ?";
        _coreSelectVoucher = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST_RESUME JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE idvoucherservice = ?";
        _coreSelectNoFactura = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST_RESUME JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE invoiceno = ?";
        _coreSelectSubscriber = "SELECT UUID,BILLINGCYCLEID,BILLINGTYPE,NAME_COMPANY,CUSTCODE,EMAILADDR,EXCHANGERATE,IDPROCESS,SMSADDR,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,PRIMARYIDENTITY,BILLCYCLEBEGIN,BILLCYCLEEND,NAME,ADDRESS,ACCTCODE,INVOICEDATE FROM INVOICE_LIST_RESUME JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE PRIMARYIDENTITY = ?";
        _coreSelectAcctCode = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST_RESUME JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE acctcode = ? AND CREATED BETWEEN ? AND ? ORDER BY CREATED DESC";
        _coreSelectCustCodeDate = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST_RESUME JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE custCode = ? AND CREATED BETWEEN ? AND ? ORDER BY CREATED DESC";
        _coreSelectAcctCodeDate = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST_RESUME JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE acctcode = ? AND CREATED BETWEEN ? AND ? ORDER BY CREATED DESC";
       _coreSelectCustCode = "SELECT UUID,BILLINGCYCLEID,BILLINGTYPE,NAME_COMPANY,CUSTCODE,EMAILADDR,EXCHANGERATE,IDPROCESS,SMSADDR,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,PRIMARYIDENTITY,BILLCYCLEBEGIN,BILLCYCLEEND,NAME,ADDRESS,ACCTCODE,INVOICEDATE FROM INVOICE_LIST_RESUME JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE CUSTCODE = ? AND ROWNUM < 7 ORDER BY CREATED DESC";
        _coreSelectCustId = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST_RESUME JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE CUSTID = ? AND ROWNUM < 7 ORDER BY CREATED DESC";
        _coreSelectCustCodeAndBillCycle = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST_RESUME JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE CUSTCODE = ? AND BILLINGCYCLEID = ? AND ROWNUM < 7 ORDER BY CREATED DESC";
        _coreSelectAcctCodeAndBillCycle = "SELECT UUID,BILLINGCYCLEID,BILLINGTYPE,NAME_COMPANY,CUSTCODE,EMAILADDR,EXCHANGERATE,IDPROCESS,SMSADDR,TO_CHAR(CREATED, 'DD/MM/YYYY FMHH:MI:SS AM') AS CREATED,PRIMARYIDENTITY,BILLCYCLEBEGIN,BILLCYCLEEND,NAME,ADDRESS,ACCTCODE,INVOICEDATE FROM INVOICE_LIST_RESUME JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE acctcode = ? AND BILLINGCYCLEID = ? AND ROWNUM < 2 ORDER BY CREATED DESC";
        _coreSelectCustIdAndBillCycle = "SELECT uuid,billingcycleid,billingtype,name_company,custcode,custid,custtype,emailaddr,exchangerate,idprocess,smsaddr,invoiceid,billmedium,change,TO_CHAR(created, 'DD/MM/YYYY FMHH:MI:SS AM') AS created,primaryidentity,prevbalance,billcyclebegin,billcycleend,name,address,subtotal,acctcode,invoicedate,invoiceno,idvoucherservice,cai,items,tax FROM INVOICE_LIST_RESUME JOIN INVOICE_COMPANIES ON(COMPANY=ID) WHERE CUSTID = ? AND BILLINGCYCLEID = ? AND ROWNUM < 7 ORDER BY CREATED DESC";   
    }

    @Override
    protected final ArrayList<InvoiceList> fillList(ResultSet result) throws PersistenceException {
        InvoiceList dto;
        ArrayList<InvoiceList> lista = new ArrayList<InvoiceList>();
        try {
            while (result.next()) {
                dto = new InvoiceList();
                dto.setUuid(result.getString("UUID"));
                dto.setBillingcycleid(result.getString("BILLINGCYCLEID"));
                dto.setBillingtype(result.getString("BILLINGTYPE"));
                dto.setCompany(result.getString("NAME_COMPANY"));
                dto.setCustcode(result.getString("CUSTCODE"));
                dto.setEmailaddr(result.getString("EMAILADDR"));
                dto.setExchangerate(result.getString("EXCHANGERATE"));
                dto.setIdprocess(result.getLong("IDPROCESS"));
                dto.setSmsaddr(result.getString("SMSADDR"));
                dto.setCreatedString(result.getString("CREATED"));
                dto.setPrimaryidentity(result.getString("PRIMARYIDENTITY"));
                dto.setBillCycleBegin(result.getString("BILLCYCLEBEGIN"));
                dto.setBillCyleEnd(result.getString("BILLCYCLEEND"));
                dto.setName(result.getString("NAME"));
                dto.setAddress(result.getString("ADDRESS"));
                dto.setAcctCode(result.getString("ACCTCODE"));
                dto.setInvoiceDate(result.getString("INVOICEDATE"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final List<InvoiceList> getInvoiceNoFactura(final String id) throws PersistenceException {
        return executeSelectStatement(_coreSelectNoFactura, id);
    }
    
    public final List<InvoiceList> getInvoiceUuid(final String id) throws PersistenceException {
        return executeSelectStatement(_coreSelectUuid, id);
    }
    
     public final List<InvoiceList> getInvoiceVoucher(final String id) throws PersistenceException {
        return executeSelectStatement(_coreSelectVoucher, id);
    }
    
    public final List<InvoiceList> getInvoiceSubscriber(final String subscriber, final String current) throws PersistenceException {
        String sql = _coreSelectSubscriber;
        if ("1".equals(current)) {
            sql = sql + " AND ROWNUM < 2 ORDER BY CREATED DESC";
        } else {
            sql = sql + " AND ROWNUM < 7 ORDER BY CREATED DESC";
        }
        return executeSelectStatement(sql, subscriber);
    }
    
    public final List<InvoiceList> getInvoiceMsisdn(final String subscriber) throws PersistenceException {
        String sql = _coreSelectSubscriber;
        sql = sql + " AND ROWNUM < 2 ORDER BY CREATED DESC";
        return executeSelectStatement(sql, subscriber);
    }
    
    public final List<InvoiceList> getInvoiceAcctCode(final String acctCode, final Date dateInit, final Date dateEnd) throws PersistenceException {
        return executeSelectStatement(_coreSelectAcctCode, acctCode, dateInit, dateEnd);
    }
    
    public final List<InvoiceList> getInvoiceCustCodeDate(final String custCode, final Date dateInit, final Date dateEnd) throws PersistenceException {
        return executeSelectStatement(_coreSelectCustCodeDate, custCode, dateInit, dateEnd);
    }

    public final List<InvoiceList> getInvoiceAcctCodeDate(final String integrationId, final Date dateInit, final Date dateEnd) throws PersistenceException {
        return executeSelectStatement(_coreSelectAcctCodeDate, integrationId, dateInit, dateEnd);
    }
            
    public final List<InvoiceList> getInvoiceCustCode(final String custCode) throws PersistenceException {
        return executeSelectStatement(_coreSelectCustCode, custCode);
    }

    public final List<InvoiceList> getInvoiceCustId(final String custId) throws PersistenceException {
        return executeSelectStatement(_coreSelectCustId, custId);
    }

    public final List<InvoiceList> getInvoiceCustCodeAndBillCycle(final String custCode, final String billCycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectCustCodeAndBillCycle, custCode, billCycle);
    }
            
    public final InvoiceList getInvoiceAcctCodeAndBillCycleResume(final String acctCode, final String billCycle) throws PersistenceException {
    	String sql = _coreSelectAcctCodeAndBillCycle;
        List<InvoiceList> tempDTO = executeSelectStatement(sql, acctCode, billCycle);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }

    public final List<InvoiceList> getInvoiceCustIdAndBillCycle(final String custId, final String billCycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectCustIdAndBillCycle, custId, billCycle);
    }
}
