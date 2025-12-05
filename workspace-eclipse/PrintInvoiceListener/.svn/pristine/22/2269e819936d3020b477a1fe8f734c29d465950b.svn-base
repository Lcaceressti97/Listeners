package hn.com.tigo.printInvoice.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.printInvoice.dto.ListenerDistPrintDTO;


public class ListenerDistPrintResumeEntity  extends EntityBase<ListenerDistPrintDTO> {

    private String _coreSelect;
    private String _coreSelectAnexos;

    public ListenerDistPrintResumeEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT * FROM (SELECT row_number() OVER (ORDER BY NAME ASC) line_number,LISTENER_DIST_FILE_RESUME.ID,UUID,LISTENER_DIST_FILE_RESUME.ACCTCODE,NAME,ACCOUNT_INFO_1,ADDRESS,ACCOUNT_INFO_3,FILE_NAME_DTA AS FILENAME,GET_ACCOUNTS(ACCOUNTS,BILLINGCYCLEID,?) AS ACCOUNTS FROM LISTENER_DIST_FILE_RESUME JOIN INVOICE_LIST_RESUME ON(LISTENER_DIST_FILE_RESUME.ID=INVOICE_LIST_RESUME.IDPROCESS) WHERE ID_PROCESS_FILE=? AND STATUS=1 AND NOTIFY_PRINT=? AND ROUTE_ID IN(<ROUTE_ID>))";
        _coreSelectAnexos = "SELECT * FROM (SELECT row_number() OVER (ORDER BY NAME ASC) line_number,LISTENER_DIST_FILE_RESUME.ID,UUID,LISTENER_DIST_FILE_RESUME.ACCTCODE,NAME,ACCOUNT_INFO_1,ADDRESS,ACCOUNT_INFO_3,FILE_NAME_DTA AS FILENAME,ACCOUNTS FROM LISTENER_DIST_FILE_RESUME  JOIN INVOICE_LIST_RESUME ON(LISTENER_DIST_FILE_RESUME.ID=INVOICE_LIST_RESUME.IDPROCESS) ";
    }

    @Override
    protected final ArrayList<ListenerDistPrintDTO> fillList(ResultSet result) throws PersistenceException {
    	ListenerDistPrintDTO dto;
        ArrayList<ListenerDistPrintDTO> lista = new ArrayList<ListenerDistPrintDTO>();
        try {
            while (result.next()) {
                dto = new ListenerDistPrintDTO();
                dto.setId(result.getLong("ID"));
                dto.setUuid(result.getString("UUID"));
                dto.setAcctCode(result.getString("ACCTCODE"));
                dto.setName(result.getString("NAME"));
                dto.setGroup(result.getString("ACCOUNT_INFO_1"));
                dto.setAcctInfo3(result.getString("ACCOUNT_INFO_3"));
                dto.setAddress(result.getString("ADDRESS"));
                dto.setFileName(result.getString("FILENAME"));
                dto.setAccounts(result.getString("ACCOUNTS"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final List<ListenerDistPrintDTO> getListDistResumePrintFile(final long idProcess, final String thread,final long reProcess, final int type,final int processAccounts) throws PersistenceException {
    	String sql = "";
    	if(reProcess == 0) {
    		sql = _coreSelect;
    	}else {
    		sql = _coreSelect;
    	}
    	if("1".equalsIgnoreCase(thread) || "01".equalsIgnoreCase(thread)) {
			sql = sql.replace("<ROUTE_ID>","'01'" );
		}else if ("2".equalsIgnoreCase(thread) || "02".equalsIgnoreCase(thread)){
			sql = sql.replace("<ROUTE_ID>","'02'" );
		}else if ("3".equalsIgnoreCase(thread) || "03".equalsIgnoreCase(thread)){
			sql = sql.replace("<ROUTE_ID>","'03'" );
		}else {
			sql = sql.replace("<ROUTE_ID>","'01','02','03'" );
		}
    	return executeSelectStatement(sql,processAccounts,idProcess,type);
    }
    
    public final List<ListenerDistPrintDTO> getListDistResumeAnexos(final long idProcess, final String localidad) throws PersistenceException {
        return executeSelectStatement(_coreSelectAnexos+"WHERE ID_PROCESS_FILE=? AND NOTIFY_PRINT=1 AND ROUTE_ID=? AND FILE_NAME_DTA IS NOT NULL)",idProcess,localidad);
    }

}
