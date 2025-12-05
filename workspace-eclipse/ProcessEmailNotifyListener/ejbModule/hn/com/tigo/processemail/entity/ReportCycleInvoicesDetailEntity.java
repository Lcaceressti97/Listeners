
package hn.com.tigo.processemail.entity;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.processemail.dto.ReportInvoiceDTO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Kerim Fortin
 */
public class ReportCycleInvoicesDetailEntity extends EntityBase<ReportInvoiceDTO>{
    private final String _coreSelect;
    private final String _coreSelectExo;
    
    public ReportCycleInvoicesDetailEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase); 
        _coreSelectExo="select invoice_list.INVOICENO,invoice_list.INVOICEID,listener_dist_file_exonerados.primaryidentity, invoice_list.acctcode, invoice_list.idvoucherservice,invoice_list.CHANGE,invoice_list.BILLINGCYCLEID,invoice_list.BILLINGTYPE,invoice_list.CUSTTYPE,ACCOUNT_CATEGORY from listener_dist_file_exonerados inner join invoice_list on listener_dist_file_exonerados.id = invoice_list.idprocess where listener_dist_file_exonerados.id_process_file = '<IDPROCESS>' and listener_dist_file_exonerados.status = 1";
        _coreSelect="select invoice_list.INVOICENO,invoice_list.INVOICEID,listener_dist_file.primaryidentity, invoice_list.acctcode, invoice_list.idvoucherservice,invoice_list.CHANGE,invoice_list.BILLINGCYCLEID,invoice_list.BILLINGTYPE,invoice_list.CUSTTYPE,ACCOUNT_CATEGORY from listener_dist_file inner join invoice_list on listener_dist_file.id = invoice_list.idprocess where listener_dist_file.id_process_file = '<IDPROCESS>' and listener_dist_file.status = 1";
    }
    
    @Override
    protected List<ReportInvoiceDTO> fillList(ResultSet result) throws PersistenceException {
    	ReportInvoiceDTO dto;
        ArrayList<ReportInvoiceDTO> lista = new ArrayList<>();
        try {
            while (result.next()) {
                dto = new ReportInvoiceDTO();
                dto.setInvoiceNo(result.getString("INVOICENO"));
                dto.setInvoiceId(result.getString("INVOICEID"));
                dto.setPrimaryidentity(result.getString("primaryidentity"));
            	dto.setAcctcode(result.getString("acctcode"));
                dto.setIdvoucherservice(result.getString("idvoucherservice"));
                dto.setCharge(result.getString("CHANGE"));
                dto.setBilllingCycledId(result.getString("BILLINGCYCLEID"));
                dto.setBilllingType(result.getString("BILLINGTYPE"));
                dto.setCustType(result.getString("CUSTTYPE"));
                dto.setCompany(result.getString("ACCOUNT_CATEGORY"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }
    
    public final List<ReportInvoiceDTO> selectCycleInvoiceDetail(final String idProcess,final boolean isExo) throws PersistenceException {
        if(isExo) {
        	return executeSelectStatement(_coreSelectExo.replace("<IDPROCESS>", idProcess));
        }else {
        	return executeSelectStatement(_coreSelect.replace("<IDPROCESS>", idProcess));
        }
    	
    }
    
}
