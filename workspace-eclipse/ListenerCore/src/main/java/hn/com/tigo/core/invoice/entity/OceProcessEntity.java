package hn.com.tigo.core.invoice.entity;

import hn.com.tigo.core.invoice.dto.OceProcessDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class OceProcessEntity extends EntityBase<OceProcessDTO> {

    private final String _coreSelect;
    private final String _coreUpdateProcess;


    public OceProcessEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT ID,CREATED,DATE_INIT,DATE_END,STATUS,FILE_NAME,NUM_REGISTER,USER_REGISTER FROM OCE_PROCESS WHERE STATUS=?";
        _coreUpdateProcess = "UPDATE OCE_PROCESS SET DATE_END=?,STATUS=? WHERE ID =?";
    }

    @Override
    protected List<OceProcessDTO> fillList(ResultSet rs) throws PersistenceException {
        OceProcessDTO dto;
        ArrayList<OceProcessDTO> lista = new ArrayList<OceProcessDTO>();
        dto = new OceProcessDTO();
        try {
            while (rs.next()) {
                dto = new OceProcessDTO();
                dto.setId(rs.getString("ID"));
                dto.setCreated(rs.getDate("CREATED"));
                dto.setDateInit(rs.getDate("DATE_INIT"));
                dto.setDateEnd(rs.getDate("DATE_END"));
                dto.setStatus(rs.getLong("STATUS"));
                dto.setFileName(rs.getString("FILE_NAME"));
                dto.setNumRegister(rs.getLong("NUM_REGISTER"));
                dto.setUserRegister(rs.getString("USER_REGISTER"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }

    public final List<OceProcessDTO> getProcessByStatusOce(final long status) throws PersistenceException {
        return executeSelectStatement(_coreSelect,status);
    }
    
    
    public void updateProcessOce(final Date dateEnd, final long status, final String id) throws PersistenceException {
        executeUpdateStatement(_coreUpdateProcess,dateEnd,status,id);
    }
}
