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
import hn.com.tigo.printInvoice.dto.ListenerDistResumeXmlDTO;


public class ListenerDistPrintXmlEntity  extends EntityBase<ListenerDistResumeXmlDTO> {

    private String _coreSelect;
    private String _coreSelectByCuentaAndCycle;
    private String _coreSelectById;

    public ListenerDistPrintXmlEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT XML FROM LISTENER_DIST_FILE_RESUME WHERE ID=?";
        _coreSelectByCuentaAndCycle = "SELECT XML FROM LISTENER_DIST_FILE JOIN INVOICE_LIST ON(LISTENER_DIST_FILE.ID=IDPROCESS) WHERE ACCTCODE=? AND BILLINGCYCLEID=?";
        _coreSelectById = "SELECT XML FROM LISTENER_DIST_FILE_RESUME WHERE ID=?";
    }

    @Override
    protected final ArrayList<ListenerDistResumeXmlDTO> fillList(ResultSet result) throws PersistenceException {
    	ListenerDistResumeXmlDTO dto;
        ArrayList<ListenerDistResumeXmlDTO> lista = new ArrayList<ListenerDistResumeXmlDTO>();
        try {
            while (result.next()) {
                dto = new ListenerDistResumeXmlDTO();
                dto.setXml(result.getString("XML"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final ListenerDistResumeXmlDTO getListDistResumeXml(final long id) throws PersistenceException {
    	List<ListenerDistResumeXmlDTO> tempDTO= executeSelectStatement(_coreSelect, id);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    public final ListenerDistResumeXmlDTO getXmlByCuentaAndCycle(final String cuenta,final String cycle) throws PersistenceException {
    	List<ListenerDistResumeXmlDTO> tempDTO= executeSelectStatement(_coreSelectByCuentaAndCycle, cuenta,cycle);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    public final ListenerDistResumeXmlDTO getXmlByIdResume(final long id) throws PersistenceException {
    	List<ListenerDistResumeXmlDTO> tempDTO= executeSelectStatement(_coreSelectById,id);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }

}
