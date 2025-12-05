package hn.com.tigo.processemail.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.processemail.dto.ReportDtaDTO;

public class ReportDtaEntity extends EntityBase<ReportDtaDTO>{
	   private final String _coreSelect;
	   private final String _coreSelectExo;
	    
	    public ReportDtaEntity(final SessionBase sessionBase) throws PersistenceException {
	        super(sessionBase);
	        _coreSelect="SELECT account_bill.IDENTIFY,  listener_dist_file.primaryidentity, INVOICE_LIST.name, account_bill.billmedium, listener_dist_file.NOTIFY_PRINT, listener_dist_file.ERROR_PRINT, listener_dist_file.FILE_NAME_DTA FROM listener_dist_file INNER JOIN invoice_list ON listener_dist_file.id = invoice_list.idprocess INNER JOIN account_bill ON invoice_list.acctcode= integrationid WHERE id_process_file = ? AND status = 1 ";
	        _coreSelectExo="SELECT account_bill.IDENTIFY,  listener_dist_file_exonerados.primaryidentity, INVOICE_LIST.name, account_bill.billmedium, listener_dist_file_exonerados.NOTIFY_PRINT, listener_dist_file_exonerados.ERROR_PRINT, listener_dist_file_exonerados.FILE_NAME_DTA FROM listener_dist_file_exonerados INNER JOIN invoice_list ON listener_dist_file_exonerados.id = invoice_list.idprocess INNER JOIN account_bill ON invoice_list.acctcode= integrationid WHERE id_process_file = ? AND status = 1";
	    }
	    
	    @Override
	    protected List<ReportDtaDTO> fillList(ResultSet result) throws PersistenceException {
	    	ReportDtaDTO dto;
	        ArrayList<ReportDtaDTO> lista = new ArrayList<>();
	        try {
	            while (result.next()) {
	                dto = new ReportDtaDTO();
	                dto.setIdentify(result.getString("IDENTIFY"));
	                dto.setPrimaryIdentity(result.getString("PRIMARYIDENTITY"));
	                dto.setName(result.getString("NAME"));
	                dto.setBillmedium(result.getString("BILLMEDIUM"));
	                dto.setNotifyPrint(result.getString("NOTIFY_PRINT"));
	                dto.setErrorPrint(result.getString("ERROR_PRINT"));
	                dto.setFileNameDta(result.getString("FILE_NAME_DTA"));
	                lista.add(dto);
	            }
	            return lista;
	        } catch (SQLException e) {
	            throw new PersistenceException(PersistenceError.SQL, e);
	        }

	    }
	    
	    public final List<ReportDtaDTO> selectProcessReportDTA(final long idProcess, final boolean isExo) throws PersistenceException {
	        
	    	 if(isExo) {
	         	return executeSelectStatement(_coreSelectExo, idProcess);
	         }else {
	         	return executeSelectStatement(_coreSelect, idProcess);
	         }
	    }
}
