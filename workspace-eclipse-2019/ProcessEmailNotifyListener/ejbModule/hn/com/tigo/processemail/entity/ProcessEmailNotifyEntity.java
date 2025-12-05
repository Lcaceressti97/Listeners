
package hn.com.tigo.processemail.entity;

import hn.com.tigo.processemail.dto.ProcessEmailNotifyDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Maria Fernanda
 */
public class ProcessEmailNotifyEntity extends EntityBase<ProcessEmailNotifyDTO>{
    private final String _coreSelect;
    private final String _coreUpdate;
    private final String _coreInsert;
    
    public ProcessEmailNotifyEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect="SELECT CREATED,EMAIL,BASE64,STATUS, UUID,ID, CYCLE,TYPE,TYPE_INVOICE FROM PROCESS_EMAIL_NOTIFY WHERE STATUS=?";
        _coreUpdate="UPDATE PROCESS_EMAIL_NOTIFY SET STATUS = ?, BASE64 = ?, ERROR=? WHERE UUID = ?";
        _coreInsert = "INSERT INTO PROCESS_EMAIL_NOTIFY (EMAIL,BASE64,STATUS, ID) VALUES (?,?,?,?)";
    }
    
    @Override
    protected List<ProcessEmailNotifyDTO> fillList(ResultSet result) throws PersistenceException {
        ProcessEmailNotifyDTO dto;
        ArrayList<ProcessEmailNotifyDTO> lista = new ArrayList<>();
        try {
            while (result.next()) {
                dto = new ProcessEmailNotifyDTO();
                dto.setUuid(result.getString("UUID"));
                dto.setCreated(result.getDate("CREATED"));
                dto.setEmail(result.getString("EMAIL"));
                dto.setBase64(result.getClob("BASE64"));
                dto.setStatus(result.getInt("STATUS"));
                dto.setCycle(result.getString("CYCLE"));
                dto.setId(result.getString("ID"));
                dto.setType_(result.getInt("TYPE"));
                dto.setTypeInvoice(result.getInt("TYPE_INVOICE"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }
    
    public final List<ProcessEmailNotifyDTO> selectProcessEmailNotifyByStatus(final int status) throws PersistenceException {
        return executeSelectStatement(_coreSelect, status);
    }
    
    public final void updateProcessEmailNotify(final int status, final String base64, final String uuid, final String error) throws PersistenceException {
        executeUpdateStatement(_coreUpdate, status, base64,error, uuid);
    }
    
    public final void insertProcessEmailNotify(final ProcessEmailNotifyDTO data) throws PersistenceException {
        executeUpdateStatement(_coreInsert, data.getEmail(), data.getBase64(), data.getStatus(),data.getId());
    }
}
