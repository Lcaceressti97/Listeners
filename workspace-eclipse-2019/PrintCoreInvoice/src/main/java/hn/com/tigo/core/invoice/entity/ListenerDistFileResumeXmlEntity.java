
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
public class ListenerDistFileResumeXmlEntity extends EntityBase<ListenerDistFileResumeParamDTO>{
    private final String _coreSelect;
    
     public ListenerDistFileResumeXmlEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT id,INVOICE_LIST_RESUME.primaryidentity,xml FROM LISTENER_DIST_FILE_RESUME JOIN INVOICE_LIST_RESUME ON(ID=IDPROCESS) WHERE INVOICE_LIST_RESUME.UUID = ?";
    }
     
    @Override
    protected final ArrayList<ListenerDistFileResumeParamDTO> fillList(ResultSet result) throws PersistenceException {
        ListenerDistFileResumeParamDTO dto;
        ArrayList<ListenerDistFileResumeParamDTO> lista = new ArrayList<>();
        try {
            while (result.next()) {
                dto = new ListenerDistFileResumeParamDTO();
                dto.setId(result.getLong("id"));
                dto.setSuscriptor(result.getString("primaryidentity"));
                dto.setXml(result.getString("xml"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    public final ListenerDistFileResumeParamDTO distResumeXmlByUuid(final String uuid) throws PersistenceException {
    	List<ListenerDistFileResumeParamDTO> tempDTO = executeSelectStatement(_coreSelect, uuid);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
}
