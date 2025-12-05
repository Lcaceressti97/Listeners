package hn.com.tigo.core.invoice.entity;

import hn.com.tigo.core.invoice.dto.OceProcessDetailDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OceProcessDetailEntity extends EntityBase<OceProcessDetailDTO> {

    private final String _coreSelect;
    private final String _coreUpdate;

    public OceProcessDetailEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT ID,ID_OCE_PROCESS,CREATED,STATUS,ACCTCODE,PRIMARYIDENTITY,ACCOUNT_INFO1 FROM OCE_PROCESS_DETAIL WHERE ID_OCE_PROCESS=? and STATUS = ?";
        _coreUpdate = "UPDATE OCE_PROCESS_DETAIL SET STATUS=?,ERROR=?,ACCTCODE=? WHERE ID=?";
    }

    @Override
    protected List<OceProcessDetailDTO> fillList(ResultSet rs) throws PersistenceException {
        OceProcessDetailDTO dto;
        ArrayList<OceProcessDetailDTO> lista = new ArrayList<OceProcessDetailDTO>();
        dto = new OceProcessDetailDTO();
        try {
            while (rs.next()) {
                dto = new OceProcessDetailDTO();
                dto.setId(rs.getLong("ID"));
                dto.setIdOcepProcess(rs.getString("ID_OCE_PROCESS"));
                dto.setCreated(rs.getDate("CREATED"));
                dto.setStatus(rs.getLong("STATUS"));
                dto.setAcctCode(rs.getString("ACCTCODE"));
                dto.setPrimaryIdentity(rs.getString("PRIMARYIDENTITY"));
                dto.setAccountInfo1(rs.getString("ACCOUNT_INFO1"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    public final List<OceProcessDetailDTO> getDetailOceByIdProcess(final String idProcess, final long status) throws PersistenceException {
        return executeSelectStatement(_coreSelect,idProcess, status);
    }
    
    public final void updateDetailOceProcess(final long status,final String error, final String acctCode,final long id) throws PersistenceException {
        executeInsertStatement(_coreUpdate,status,error,acctCode,id);
    }
}
