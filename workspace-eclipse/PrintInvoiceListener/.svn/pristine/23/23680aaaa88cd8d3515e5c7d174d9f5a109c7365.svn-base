
package hn.com.tigo.printInvoice.entity;

import hn.com.tigo.core.invoice.dto.ListenerDistFileResumeParamDTO;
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
 * this class is linked to the table LISTENER_DIST_FILE_RESUME db INVOICE_CONFIG
 * Class ListenerDistFileResumeParamEntity.
 * 
 * @author Kerim Fortin
 * @since 25/11/2020
 */
public class ListenerDistFileResumeParamEntity extends EntityBase<ListenerDistFileResumeParamDTO>{
    private final String _coreSelect;
    private final String _coreSelectPrint;
    private final String _coreSelectPrintRe;
    private final String _coreSelectPrintGroup;
    private final String _coreSelectPrintGroupAndAcct;
    
    private final String _coreInsert;
    private final String _coreInsert2;
    private final String _coreUpdate;
    private final String _coreUpdateRe;
    
     public ListenerDistFileResumeParamEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectPrintGroup ="SELECT INVOICE_LIST_RESUME.UUID,LISTENER_DIST_FILE_RESUME.id,LISTENER_DIST_FILE_RESUME.id_process_file,file_name,LISTENER_DIST_FILE_RESUME.custcode,LISTENER_DIST_FILE_RESUME.acctcode,LISTENER_DIST_FILE_RESUME.primaryidentity, LISTENER_DIST_FILE_RESUME.ROUTE_ID, LISTENER_DIST_FILE_RESUME.ACCOUNT_INFO_1 FROM LISTENER_DIST_FILE_RESUME JOIN INVOICE_LIST_RESUME ON(LISTENER_DIST_FILE_RESUME.ID=INVOICE_LIST_RESUME.IDPROCESS) WHERE ID_PROCESS_FILE = ? AND STATUS = 1 AND LISTENER_DIST_FILE_RESUME.acctcode=? AND ROUTE_ID =?";
        _coreSelectPrintGroupAndAcct ="SELECT INVOICE_LIST_RESUME.UUID,LISTENER_DIST_FILE_RESUME.id,LISTENER_DIST_FILE_RESUME.id_process_file,file_name,LISTENER_DIST_FILE_RESUME.custcode,LISTENER_DIST_FILE_RESUME.acctcode,LISTENER_DIST_FILE_RESUME.primaryidentity, LISTENER_DIST_FILE_RESUME.ROUTE_ID, LISTENER_DIST_FILE_RESUME.ACCOUNT_INFO_1 FROM LISTENER_DIST_FILE_RESUME JOIN INVOICE_LIST_RESUME ON(LISTENER_DIST_FILE_RESUME.ID=INVOICE_LIST_RESUME.IDPROCESS) WHERE ID_PROCESS_FILE = ? AND STATUS = 1 AND LISTENER_DIST_FILE_RESUME.acctcode=? AND LISTENER_DIST_FILE_RESUME.ACCOUNT_INFO_3 = ? AND ROUTE_ID=?";
        _coreSelectPrint="SELECT * FROM (SELECT row_number() OVER (ORDER BY NAME ASC) line_number,NAME,INVOICE_LIST_RESUME.UUID,LISTENER_DIST_FILE_RESUME.id,LISTENER_DIST_FILE_RESUME.id_process_file,file_name,LISTENER_DIST_FILE_RESUME.custcode,LISTENER_DIST_FILE_RESUME.acctcode,LISTENER_DIST_FILE_RESUME.primaryidentity, LISTENER_DIST_FILE_RESUME.ROUTE_ID, LISTENER_DIST_FILE_RESUME.ACCOUNT_INFO_1 FROM LISTENER_DIST_FILE_RESUME  JOIN INVOICE_LIST_RESUME ON(LISTENER_DIST_FILE_RESUME.ID=INVOICE_LIST_RESUME.IDPROCESS) WHERE ID_PROCESS_FILE = ? AND STATUS = 1 AND NOTIFY_PRINT=0 AND ROUTE_ID IN (<ROUTE_ID>))";
        _coreSelectPrintRe="SELECT * FROM (SELECT row_number() OVER (ORDER BY NAME ASC) line_number,NAME,INVOICE_LIST_RESUME.UUID,LISTENER_DIST_FILE_RESUME.id,LISTENER_DIST_FILE_RESUME.id_process_file,file_name,LISTENER_DIST_FILE_RESUME.custcode,LISTENER_DIST_FILE_RESUME.acctcode,LISTENER_DIST_FILE_RESUME.primaryidentity, LISTENER_DIST_FILE_RESUME.ROUTE_ID, LISTENER_DIST_FILE_RESUME.ACCOUNT_INFO_1 FROM LISTENER_DIST_FILE_RESUME  JOIN INVOICE_LIST_RESUME ON(LISTENER_DIST_FILE_RESUME.ID=INVOICE_LIST_RESUME.IDPROCESS) WHERE ID_PROCESS_FILE = ? AND STATUS = 1 AND NOTIFY_PRINT_RE=0 AND ROUTE_ID IN (<ROUTE_ID>))";
        
        _coreSelect = "SELECT XML,LISTENER_DIST_FILE_RESUME.id,LISTENER_DIST_FILE_RESUME.id_process_file,file_name,LISTENER_DIST_FILE_RESUME.custcode,LISTENER_DIST_FILE_RESUME.acctcode,LISTENER_DIST_FILE_RESUME.primaryidentity FROM LISTENER_DIST_FILE_RESUME JOIN INVOICE_LIST_RESUME ON(LISTENER_DIST_FILE_RESUME.ID=INVOICE_LIST_RESUME.IDPROCESS) WHERE UUID=?";
        _coreInsert = "INSERT INTO LISTENER_DIST_FILE_RESUME (ID_PROCESS_FILE,ID_DIST,DATE_INIT,DATE_END,FILE_NAME,ERROR,STATUS,XML,CUSTCODE,ACCTCODE,PRIMARYIDENTITY) VALUES (?,?,?,?,?,?,?,?,?,?,?) ";
        _coreInsert2 = "INSERT INTO LISTENER_DIST_FILE_RESUME (ID_PROCESS_FILE,ID_DIST,STATUS,FILE_NAME,XML,CUSTCODE,ACCTCODE,PRIMARYIDENTITY) VALUES (?,?,0,?,?,?,?,?) ";
        _coreUpdate = "UPDATE LISTENER_DIST_FILE_RESUME SET NOTIFY_PRINT = ?, ERROR_PRINT = ?, FILE_NAME_DTA = ? WHERE ID = ? ";
        _coreUpdateRe = "UPDATE LISTENER_DIST_FILE_RESUME SET NOTIFY_PRINT_RE = ?, ERROR_PRINT_RE = ?, FILE_NAME_DTA_RE = ? WHERE ID = ? ";
        
    }
     
    @Override
    protected final ArrayList<ListenerDistFileResumeParamDTO> fillList(ResultSet result) throws PersistenceException {
        ListenerDistFileResumeParamDTO dto;
        ArrayList<ListenerDistFileResumeParamDTO> lista = new ArrayList<>();
        try {
            while (result.next()) {
                dto = new ListenerDistFileResumeParamDTO();
                dto.setId(result.getLong("ID"));
                dto.setIdProcessFile(result.getLong("ID_PROCESS_FILE"));
                dto.setFileName(result.getString("FILE_NAME"));
                dto.setCustCod(result.getString("CUSTCODE"));                
                dto.setAcctCode(result.getString("ACCTCODE"));
                dto.setSuscriptor(result.getString("PRIMARYIDENTITY"));
                dto.setUuid(result.getString("UUID"));
                dto.setRouteId(result.getString("ROUTE_ID"));
                dto.setAccountInfo1(result.getString("ACCOUNT_INFO_1"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    public final ListenerDistFileResumeParamDTO getDistFileResumeByIdTransaction(final String idTransa) throws PersistenceException {
        List<ListenerDistFileResumeParamDTO> tempDTO = executeSelectStatement(_coreSelect, idTransa);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    public final List<ListenerDistFileResumeParamDTO> getDistFileResumePrintByAcct(final long idDist, final int thread, final String acctCode, final String routeId) throws PersistenceException {
    	//String sql = _coreSelectPrintGroup;
		//sql = sql.replace("<ROUTE_ID>","'01','02','03'" );
    	return executeSelectStatement(_coreSelectPrintGroup, idDist, acctCode,routeId);
    }
    
    public final List<ListenerDistFileResumeParamDTO> getDistFileResumePrintByAcctAndGrupo(final long idDist, final int thread, final String acctCode, final String groupName, final String routeId) throws PersistenceException {
    	//String sql = _coreSelectPrintGroupAndAcct;
		//sql = sql.replace("<ROUTE_ID>","'01','02','03'" );
    	return executeSelectStatement(_coreSelectPrintGroupAndAcct, idDist, acctCode, groupName,routeId);
    }

    public final List<ListenerDistFileResumeParamDTO> getDistFileResumePrint(final long idDist, final int thread, final long reProcess) throws PersistenceException {
    	String sql = "";
    	if(reProcess == 0) {
    		sql = _coreSelectPrint;
    	}else {
    		sql = _coreSelectPrintRe;
    	}
    	if(thread==1) {
			sql = sql.replace("<ROUTE_ID>","'01'" );
		}else if (thread==2){
			sql = sql.replace("<ROUTE_ID>","'02'" );
		}else if (thread==3){
			sql = sql.replace("<ROUTE_ID>","'03'" );
		}else {
			sql = sql.replace("<ROUTE_ID>","'01','02','03'" );
		}
    	return executeSelectStatement(sql, idDist);
    }
    
    public final void saveDistResume(final ListenerDistFileResumeParamDTO dto) throws PersistenceException {
            executeInsertStatement(_coreInsert,dto.getIdProcessFile(), dto.getIdDist(), dto.getDateInit(), dto.getDateEnd(), dto.getFileName(), dto.getError(), dto.getStatus(), dto.getXml(),dto.getCustCod(),dto.getAcctCode(),dto.getSuscriptor());
    }

    public final void saveDistResume2(final long id,
    		final long thread, final String fileName,final String xml,final String custCode,final String acctCode,final String Subs) throws PersistenceException {
        executeInsertStatement(_coreInsert2,id, thread,fileName, xml, custCode, acctCode, Subs);
    }
    
    public final void updateDistResume(final InvoiceProcessPrintListDTO dto, final long reProcess, final String fileName) throws PersistenceException{
    	String sql = "";
    	if(reProcess == 0) {
    		sql = _coreUpdate;
    	}else {
    		sql = _coreUpdateRe;
    	}
        executeUpdateStatement(sql, dto.getStatus(), dto.getError(), fileName, dto.getId());
    }
}
