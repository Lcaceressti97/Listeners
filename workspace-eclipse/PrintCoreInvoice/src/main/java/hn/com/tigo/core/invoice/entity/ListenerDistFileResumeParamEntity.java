
package hn.com.tigo.core.invoice.entity;

import hn.com.tigo.core.invoice.dto.ListenerDistFileResumeParamDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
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
    private final String _coreInsert;
    private final String _coreInsert2;
    private final String _coreUpdate;
    
     public ListenerDistFileResumeParamEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT * FROM LISTENER_DIST_FILE_RESUME WHERE ID_PROCESS_FILE = ? AND ID_DIST = 1 AND STATUS = 0 AND TRUNC(TO_DATE(CREATED_DATE, 'dd-MM-yyyy')) <= TRUNC(TO_DATE(SYSDATE, 'dd-MM-yyyy')) AND ROWNUM < 501";
        _coreInsert = "INSERT INTO LISTENER_DIST_FILE_RESUME (ID_PROCESS_FILE,ID_DIST,DATE_INIT,DATE_END,FILE_NAME,ERROR,STATUS,XML,CUSTCODE,ACCTCODE,PRIMARYIDENTITY) VALUES (?,?,?,?,?,?,?,?,?,?,?) ";
        _coreInsert2 = "INSERT INTO LISTENER_DIST_FILE_RESUME (ID_PROCESS_FILE,ID_DIST,STATUS,FILE_NAME,XML,CUSTCODE,ACCTCODE,PRIMARYIDENTITY,PROCESS_RESUME) VALUES (?,?,0,?,?,?,?,?,1) ";
        _coreUpdate = "UPDATE LISTENER_DIST_FILE_RESUME SET DATE_INIT = ?, DATE_END = ?, STATUS = ?, ERROR = ?,NOTIFY_JSON=? WHERE ID = ? ";
        
    }
     
    @Override
    protected final ArrayList<ListenerDistFileResumeParamDTO> fillList(ResultSet result) throws PersistenceException {
        ListenerDistFileResumeParamDTO dto;
        ArrayList<ListenerDistFileResumeParamDTO> lista = new ArrayList<>();
        try {
            while (result.next()) {
                dto = new ListenerDistFileResumeParamDTO();
                dto.setId(result.getLong("id"));
                dto.setIdProcessFile(result.getLong("id_process_file"));
                dto.setIdDist(result.getLong("id_dist"));
                dto.setDateInit(result.getDate("date_init"));
                dto.setDateEnd(result.getDate("date_end"));
                dto.setFileName(result.getString("file_name"));
                dto.setStatus(result.getLong("status"));
                dto.setError(result.getString("error"));
                dto.setCreateDate(result.getDate("created_date"));
                dto.setCustCod(result.getString("custcode"));                
                dto.setAcctCode(result.getString("acctcode"));
                dto.setSuscriptor(result.getString("primaryidentity"));
                dto.setXml(result.getString("xml"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    public final List<ListenerDistFileResumeParamDTO> distResumeByIdProcess(final long idProcess) throws PersistenceException {
        return executeSelectStatement(_coreSelect,idProcess);
    }
    
    public final List<ListenerDistFileResumeParamDTO> distResumePrintByIdProcess(final long idProcess, final int thread) throws PersistenceException {
        return executeSelectStatement(_coreSelect,idProcess);
    }

    public final void saveDistResume(final ListenerDistFileResumeParamDTO dto) throws PersistenceException {
            executeInsertStatement(_coreInsert,dto.getIdProcessFile(), dto.getIdDist(), dto.getDateInit(), dto.getDateEnd(), dto.getFileName(), dto.getError(), dto.getStatus(), dto.getXml(),dto.getCustCod(),dto.getAcctCode(),dto.getSuscriptor());
    }

    public final void saveDistResume2(final long id,
    		final long thread, final String fileName,final String xml,final String custCode,final String acctCode,final String Subs) throws PersistenceException {
        executeInsertStatement(_coreInsert2,id, thread,fileName, xml, custCode, acctCode, Subs);
    }
    
    public final void updateDistResume(final ListenerDistFileResumeParamDTO dto) throws PersistenceException{
            executeUpdateStatement(_coreUpdate, dto.getDateInit(), dto.getDateEnd(), dto.getStatus(), dto.getError(), dto.getNotifyJson(), dto.getId());
    }
}
