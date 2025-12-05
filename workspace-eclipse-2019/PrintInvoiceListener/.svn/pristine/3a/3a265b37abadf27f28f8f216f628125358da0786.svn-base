
package hn.com.tigo.printInvoice.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.printInvoice.dto.InvoiceProcessPrintDTO;
import hn.com.tigo.printInvoice.dto.InvoiceProcessPrintListDTO;

import java.util.List;
import java.util.UUID;

/**
 * Class InvoiceProcessPrintEntity.
 * This class is linked to the INVOICE_PROCESS_PRINT db INVOICE_CONFIG table
 * @author Leonardo Vijil
 * @since 29/4/2021
 */

public class InvoiceProcessPrintEntity extends EntityBase<InvoiceProcessPrintListDTO> {

    private String _coreSelect;
    private String _coreInsert;
    private String _coreUpdate;

    public InvoiceProcessPrintEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT INVOICE_PROCESS_PRINT.ID,TYPE,INVOICE_PROCESS_PRINT.STATUS,IDPROCESS,GROUP_NAME,CLIENT,COUNT_FILE,BILLTYPE,INVOICE_PROCESS_PRINT.CREATED_BY,REPROCESS,REPORT, COMPANY_CATEGORY,ROUTEID,CASE TYPE WHEN 1 THEN (SELECT CYCLE FROM LISTENER_PROCESS_FILE WHERE ID=IDPROCESS) WHEN 2 THEN (SELECT CYCLE FROM LISTENER_PROCESS_FILE_EXO WHERE ID=IDPROCESS) WHEN 3 THEN (SELECT CYCLE FROM LISTENER_PROCESS_FILE_RESUME WHERE ID=IDPROCESS) END CYCLE FROM INVOICE_PROCESS_PRINT ";
        _coreInsert = "INSERT INTO INVOICE_PROCESS_PRINT (ID,TYPE,STATUS,IDPROCESS,BILLTYPE,CREATED_BY,REPROCESS,GROUP_NAME, ROUTEID, COMPANY_CATEGORY) VALUES (?,?,?,?,?,?,?,?,?,?)";
        _coreUpdate = "UPDATE INVOICE_PROCESS_PRINT SET STATUS = ?, COUNT_FILE = ?, REPORT=0 WHERE ID =? ";
    }
    
    @Override
    protected final ArrayList<InvoiceProcessPrintListDTO> fillList(ResultSet result) throws PersistenceException {
    	InvoiceProcessPrintListDTO dto;
        ArrayList<InvoiceProcessPrintListDTO> lista = new ArrayList<InvoiceProcessPrintListDTO>();
        try {
            while (result.next()) {
                dto = new InvoiceProcessPrintListDTO();
                dto.setId(result.getString("ID"));
                dto.setType_(result.getLong("TYPE"));
                dto.setStatus(result.getLong("STATUS"));
                dto.setIdProcess(result.getLong("IDPROCESS"));
                dto.setBillType(result.getString("BILLTYPE"));
                dto.setReprocess(result.getLong("REPROCESS"));
                dto.setGroupName(result.getString("GROUP_NAME"));
                dto.setClient(result.getString("CLIENT"));
                dto.setReport(result.getLong("REPORT"));
                dto.setRouteId(result.getString("ROUTEID"));
                dto.setAccountCategory(result.getString("COMPANY_CATEGORY"));
                dto.setCountFiles(result.getLong("COUNT_FILE"));
                dto.setCreatedBy(result.getString("CREATED_BY"));
                dto.setCycle(result.getString("CYCLE"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    //Methods: Used to obtain one or more ArrayLists from the InvoiceProcessPrintDTO table
    public final InvoiceProcessPrintListDTO selectInvoiceProcessPrintByStatus(final long status, final long type, final int routeId) throws PersistenceException {
        String sql = _coreSelect + " where status=? and TYPE=? AND ROUTEID IN (<ROUTE_ID>)";
        if(routeId==1) {
			sql = sql.replace("<ROUTE_ID>","'01'" );
		}else if (routeId==2){
			sql = sql.replace("<ROUTE_ID>","'02'" );
		}else if (routeId==3){
			sql = sql.replace("<ROUTE_ID>","'03'" );
		}else {
			sql = sql.replace("<ROUTE_ID>","'01','02','03'" );
		}
        List<InvoiceProcessPrintListDTO> tempDTO = executeSelectStatement(sql, status, type);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    public final InvoiceProcessPrintListDTO selectInvoiceProcessPrintByGroup(final long status) throws PersistenceException {
        String sql = _coreSelect + " where status=? and TYPE in (5,7)";
        List<InvoiceProcessPrintListDTO> tempDTO = executeSelectStatement(sql, status);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    public final List<InvoiceProcessPrintListDTO> selectListPrintInvoice(final int idProcess, final int status, final int type) throws PersistenceException {
        String sql = _coreSelect + " WHERE IDPROCESS=? AND STATUS=? AND TYPE=? ORDER BY ROUTEID,COMPANY_CATEGORY ASC";
        return executeSelectStatement(sql, idProcess,status,type);
    }

    public final List<InvoiceProcessPrintListDTO> getAllInvoiceProcessPrint() throws PersistenceException {
        return executeSelectStatement(_coreSelect);
    }
    
    public final void saveInvoiceProcessPrint(final InvoiceProcessPrintDTO dto) throws PersistenceException {
        executeInsertStatement(_coreInsert, UUID.randomUUID().toString(), dto.getTypeProcess(), dto.getStatus(), dto.getIdProcess(),dto.getBillType(),dto.getCreatedBy(),dto.getReProcess(),dto.getGroupName(),dto.getRouteId(), dto.getCompanyCategory());
    }
    
    public final void updateInvoiceProcessPrint(final long status, final String id, final long countFiles) throws PersistenceException {
        executeUpdateStatement(_coreUpdate, status, countFiles, id);
    }
}

