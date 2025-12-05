
package hn.com.tigo.core.exo.invoice.entity;

import hn.com.tigo.core.exo.invoice.dto.ListenerProcessFileResumeDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the table LISTENER_PROCESS_FILE_RESUME db INVOICE_CONFIG
 * Class ListenerProcessFileResumeEntity.
 * 
 * @author Kerim Fortin
 * @since 25/11/2020
 */

public class ListenerProcessFileResumeEntity extends EntityBase<ListenerProcessFileResumeDTO>{
    private final String _coreSelectResumeListener;    
    private final String _coreUpdateResumeListener;
    private final String _coreUpdateCountResumeListener;
    private final String _coreInsertResume;
    private final String _coreSelectResumeListenerUnified;   

    public ListenerProcessFileResumeEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectResumeListener= "SELECT * FROM LISTENER_PROCESS_FILE_RESUME WHERE STATUS = ? AND TRUNC(TO_DATE(PROCESS_DATE, 'dd-MM-yyyy')) <= TRUNC(TO_DATE(SYSDATE, 'dd-MM-yyyy')) AND ROWNUM = 1";
        _coreUpdateResumeListener = "UPDATE LISTENER_PROCESS_FILE_RESUME SET STATUS=? WHERE ID=?";
        _coreUpdateCountResumeListener = "UPDATE LISTENER_PROCESS_FILE_RESUME SET STATUS=?,COUNT_FILES=? WHERE ID=?";
        _coreInsertResume= "INSERT INTO LISTENER_PROCESS_FILE_RESUME(PATH,CYCLE,COMPANY,COUNT_FILES,CREATED_DATE) VALUES(?,?,?,?,SYSDATE)";
        _coreSelectResumeListenerUnified= "SELECT * FROM LISTENER_PROCESS_FILE_RESUME WHERE CYCLE = ? AND PROCESS_RESUME = 0 AND TRUNC(TO_DATE(PROCESS_DATE, 'dd-MM-yyyy')) <= TRUNC(TO_DATE(SYSDATE, 'dd-MM-yyyy')) AND ROWNUM = 1";
    }
    
    @Override
    protected List<ListenerProcessFileResumeDTO> fillList(ResultSet rs) throws PersistenceException {
        ListenerProcessFileResumeDTO dto;
        ArrayList<ListenerProcessFileResumeDTO> lista = new ArrayList<ListenerProcessFileResumeDTO>();
        dto = new ListenerProcessFileResumeDTO();
        try {
            while (rs.next()) {
                dto = new ListenerProcessFileResumeDTO();
                dto.setId(rs.getLong("ID"));
                dto.setPath(rs.getString("PATH"));
                dto.setStatus(rs.getLong("STATUS"));
                dto.setCreatedDate(rs.getDate("CREATED_DATE"));
                dto.setProcessDate(rs.getDate("PROCESS_DATE"));
                dto.setCycle(rs.getString("CYCLE"));
                dto.setCompany(rs.getString("COMPANY"));
                dto.setRecurrent(rs.getLong("RECURRENT"));
                dto.setCountFiles(rs.getLong("COUNT_FILES"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }
    

    public final List<ListenerProcessFileResumeDTO> getAllListenerProcessFileResume(final long status) throws PersistenceException {
        return executeSelectStatement(_coreSelectResumeListener,status);
    }
    
    public final ListenerProcessFileResumeDTO getListenerProcessFileResume(final long status) throws PersistenceException {
        String sql = _coreSelectResumeListener;
        List<ListenerProcessFileResumeDTO> tempDTO= executeSelectStatement(sql, status);
        return tempDTO.isEmpty()?null:tempDTO.iterator().next();
    }
    
    public final void updateListenerProcessFileResume(final long status, final long id) throws PersistenceException {
        executeUpdateStatement(_coreUpdateResumeListener, status, id);
    }
    
    public final void updateStatusListenerProcessFileResumeCount(final long status,final long count, final long id) throws PersistenceException {
        executeUpdateStatement(_coreUpdateCountResumeListener, status,count, id);
    }
    
    public final void insertNewCicloResume(ListenerProcessFileResumeDTO dto)throws PersistenceException {
        executeInsertStatement(_coreInsertResume, dto.getPath(), dto.getCycle(),dto.getCompany(),dto.getCountFiles());
    }
    
    public final ListenerProcessFileResumeDTO getListenerProcessFileResumeUnified(final String cycle) throws PersistenceException {
        String sql = _coreSelectResumeListenerUnified;
        List<ListenerProcessFileResumeDTO> tempDTO= executeSelectStatement(sql, cycle);
        return tempDTO.isEmpty()?null:tempDTO.iterator().next();
    }
}

