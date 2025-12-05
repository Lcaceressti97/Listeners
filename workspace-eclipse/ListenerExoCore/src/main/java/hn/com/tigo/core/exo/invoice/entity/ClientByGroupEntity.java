package hn.com.tigo.core.exo.invoice.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import hn.com.tigo.core.exo.invoice.dto.ClientByGroupDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.util.List;

/**
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */

public class ClientByGroupEntity extends EntityBase<ClientByGroupDTO> {

    private String _coreSelectIdgc;
    private String _coreSelectClient;
    
    public ClientByGroupEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectIdgc = "SELECT * FROM CLIENT_BY_GROUP WHERE IDGC=?";
        _coreSelectClient = "SELECT * FROM CLIENT_BY_GROUP WHERE CLIENT=?";
    }

    @Override
    protected final ArrayList<ClientByGroupDTO> fillList(ResultSet result) throws PersistenceException {
        ClientByGroupDTO dto;
        ArrayList<ClientByGroupDTO> lista = new ArrayList<ClientByGroupDTO>();
        try {
            while (result.next()) {
                dto = new ClientByGroupDTO();
                dto.setIdgc(result.getLong("IDGC"));
                dto.setClient(result.getString("CLIENT"));
                dto.setSelected(result.getString("SELECTED"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final ClientByGroupDTO getClientByIdgc(final String idgc) throws PersistenceException {
        List<ClientByGroupDTO> tempDTO = executeSelectStatement(_coreSelectIdgc, idgc);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    public final List<ClientByGroupDTO> getClientByIdGcAll(final long idgc) throws PersistenceException {
        return executeSelectStatement(_coreSelectIdgc,idgc);
    }
    
    public final List<ClientByGroupDTO> getClientByClient(final String client) throws PersistenceException {
        return executeSelectStatement(_coreSelectClient,client);
    }
}
