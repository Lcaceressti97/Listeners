package hn.com.tigo.printInvoice.entity;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.printInvoice.dto.InvoiceProcessPrintListDTO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the table INVOICE_PROCESS_PRINT db INVOICE_CONFIG Class
 * InvoicePrintEntity.
 *
 * @author Kerim Fortin
 * @since 08/05/2021
 */
public class InvoicePrintListEntity extends EntityBase<InvoiceProcessPrintListDTO> {

    private String _coreSelect;
    private String _coreSelect2;
    private String _coreSelectResumenByNormal;
    private String _coreSelectNormalByResumen;
    private String _coreSelectExoByResumen;


    public InvoicePrintListEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT INVOICE_PROCESS_PRINT.ID,TYPE,INVOICE_PROCESS_PRINT.STATUS,IDPROCESS,BILLTYPE,INVOICE_PROCESS_PRINT.CREATED_BY,REPROCESS,REPORT, COMPANY_CATEGORY,ROUTEID,CASE TYPE WHEN 1 THEN (SELECT CYCLE FROM LISTENER_PROCESS_FILE WHERE ID=IDPROCESS) WHEN 2 THEN (SELECT CYCLE FROM LISTENER_PROCESS_FILE_EXO WHERE ID=IDPROCESS) WHEN 3 THEN (SELECT CYCLE FROM LISTENER_PROCESS_FILE_RESUME WHERE ID=IDPROCESS) END CYCLE FROM INVOICE_PROCESS_PRINT ";
        _coreSelect2="SELECT INVOICE_PROCESS_PRINT.ID,TYPE,INVOICE_PROCESS_PRINT.STATUS,INVOICE_PROCESS_PRINT.IDPROCESS,BILLTYPE,INVOICE_PROCESS_PRINT.CREATED_BY,REPROCESS,REPORT, COMPANY_CATEGORY,ROUTEID,LISTENER_PROCESS_FILE.CYCLE\r\n" + 
        		"FROM INVOICE_PROCESS_PRINT JOIN LISTENER_PROCESS_FILE ON(INVOICE_PROCESS_PRINT.IDPROCESS=LISTENER_PROCESS_FILE.ID) WHERE TYPE=1 AND CYCLE=? AND ROUTEID=? AND INVOICE_PROCESS_PRINT.STATUS=0 AND REPROCESS=0";
        _coreSelectResumenByNormal="SELECT INVOICE_PROCESS_PRINT.ID,TYPE,INVOICE_PROCESS_PRINT.STATUS,INVOICE_PROCESS_PRINT.IDPROCESS,BILLTYPE,INVOICE_PROCESS_PRINT.CREATED_BY,REPROCESS,REPORT, COMPANY_CATEGORY,ROUTEID,LISTENER_PROCESS_FILE_RESUME.CYCLE\r\n" + 
        		"FROM INVOICE_PROCESS_PRINT JOIN LISTENER_PROCESS_FILE_RESUME ON(INVOICE_PROCESS_PRINT.IDPROCESS=LISTENER_PROCESS_FILE_RESUME.ID) WHERE TYPE=3 AND CYCLE=? AND ROUTEID=? AND REPROCESS=0";
        _coreSelectNormalByResumen="SELECT INVOICE_PROCESS_PRINT.ID,TYPE,INVOICE_PROCESS_PRINT.STATUS,INVOICE_PROCESS_PRINT.IDPROCESS,BILLTYPE,INVOICE_PROCESS_PRINT.CREATED_BY,REPROCESS,REPORT, COMPANY_CATEGORY,ROUTEID,LISTENER_PROCESS_FILE.CYCLE\r\n" + 
        		"FROM INVOICE_PROCESS_PRINT JOIN LISTENER_PROCESS_FILE ON(INVOICE_PROCESS_PRINT.IDPROCESS=LISTENER_PROCESS_FILE.ID) WHERE TYPE=1 AND CYCLE=? AND ROUTEID=? AND REPROCESS=0";
        _coreSelectExoByResumen="SELECT INVOICE_PROCESS_PRINT.ID,TYPE,INVOICE_PROCESS_PRINT.STATUS,INVOICE_PROCESS_PRINT.IDPROCESS,BILLTYPE,INVOICE_PROCESS_PRINT.CREATED_BY,REPROCESS,REPORT, COMPANY_CATEGORY,ROUTEID,LISTENER_PROCESS_FILE_EXO.CYCLE\r\n" + 
        		"FROM INVOICE_PROCESS_PRINT JOIN LISTENER_PROCESS_FILE_EXO ON(INVOICE_PROCESS_PRINT.IDPROCESS=LISTENER_PROCESS_FILE_EXO.ID) WHERE TYPE=2 AND CYCLE=? AND ROUTEID=? AND REPROCESS=0";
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
                dto.setCreatedBy(result.getString("CREATED_BY"));
                dto.setReprocess(result.getLong("REPROCESS"));
                dto.setReport(result.getLong("REPORT"));
                dto.setCycle(result.getString("CYCLE"));
                dto.setAccountCategory(result.getString("COMPANY_CATEGORY"));
                dto.setRouteId(result.getString("ROUTEID"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final InvoiceProcessPrintListDTO getListPrint() throws PersistenceException {
    	List<InvoiceProcessPrintListDTO> tempDTO = executeSelectStatement(_coreSelect+" WHERE TYPE IN(1,2,3) AND INVOICE_PROCESS_PRINT.STATUS=1 AND REPORT=0 AND ROWNUM=1");
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    public final List<InvoiceProcessPrintListDTO> getListPrintNormalByCycle(String cycle,String routeId) throws PersistenceException {
    	return executeSelectStatement(_coreSelect2,cycle,routeId);
    }
    
    public final InvoiceProcessPrintListDTO getCicloResumenByNormal(String cycle,String routeId) throws PersistenceException {
    	List<InvoiceProcessPrintListDTO> tempDTO = executeSelectStatement(_coreSelectResumenByNormal,cycle,routeId);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    public final InvoiceProcessPrintListDTO getCicloNormalByResumen(String cycle,String routeId,final boolean isExo) throws PersistenceException {
    	String sql=_coreSelectNormalByResumen;
    	if(isExo) {
    		sql=_coreSelectExoByResumen;
    	}
    	List<InvoiceProcessPrintListDTO> tempDTO = executeSelectStatement(sql,cycle,routeId);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
}
