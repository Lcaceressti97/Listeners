/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.core.exo.invoice.entity;

import hn.com.tigo.core.exo.invoice.dto.GroupAccountDTO;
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
 * @author htc
 */
public class GroupAccounEntity extends EntityBase<GroupAccountDTO> {
    private String _coreSelectAcctClient;
    private String _coreSelectGroupClient;

    public GroupAccounEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectAcctClient = "SELECT * FROM GROUP_ACCOUNT WHERE ACCTCLIENT=?";
        _coreSelectGroupClient = "SELECT * FROM GROUP_ACCOUNT WHERE GROUPCLIENT=? and SELECTED = 1";
    }

    @Override
    protected final ArrayList<GroupAccountDTO> fillList(ResultSet result) throws PersistenceException {
        GroupAccountDTO dto;
        ArrayList<GroupAccountDTO> lista = new ArrayList<GroupAccountDTO>();
        try {
            while (result.next()) {
                dto = new GroupAccountDTO();
                dto.setIdgc(result.getLong("IDGC"));
                dto.setAcctClient(result.getLong("ACCTCLIENT"));
                dto.setGroupClient(result.getLong("GROUPCLIENT"));
                dto.setSelected(result.getLong("SELECTED"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    public final List<GroupAccountDTO> getGroupAccountByAcctClient(final String acctClient) throws PersistenceException {
        return executeSelectStatement(_coreSelectAcctClient,acctClient);
    }
    
    public final List<GroupAccountDTO> getGroupAccountByGroupClient(final long groupClient) throws PersistenceException {
        return executeSelectStatement(_coreSelectGroupClient,groupClient);
    }
}
