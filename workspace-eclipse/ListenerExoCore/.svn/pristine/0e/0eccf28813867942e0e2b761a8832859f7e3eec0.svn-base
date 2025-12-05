/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.core.exo.invoice.entity;

import hn.com.tigo.core.exo.invoice.dto.GroupsDTO;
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
public class GroupsEntity extends EntityBase<GroupsDTO> {
    private String _coreSelectGrupCug;
    private String _coreSelectBillingAccount;
    private String _coreSelectBillingAndCug;

    public GroupsEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelectGrupCug = "SELECT * FROM GROUPS WHERE GRUPO_CUG=?";
        _coreSelectBillingAccount = "SELECT * FROM GROUPS "; // MUCHOS 
        _coreSelectBillingAndCug = "SELECT * FROM GROUPS WHERE GRUPO_CUG=? AND BILLINGACCOUNT=? AND STATUS = 1";
    }

    @Override
    protected final ArrayList<GroupsDTO> fillList(ResultSet result) throws PersistenceException {
        GroupsDTO dto;
        ArrayList<GroupsDTO> lista = new ArrayList<GroupsDTO>();
        try {
            while (result.next()) {
                dto = new GroupsDTO();
                dto.setId(result.getLong("ID"));
                dto.setGroupCug(result.getString("GRUPO_CUG"));
                dto.setGroupName(result.getString("GRUPO_NAME"));
                dto.setIdasSet(result.getString("IDASSET"));
                dto.setIdCostumer(result.getString("IDCUSTOMER"));
                dto.setServiceAccount(result.getString("SERVICEACCOUNT"));
                dto.setIdServiceAccount(result.getString("IDSERVICEACCOUNT"));
                dto.setBillingAccount(result.getString("BILLINGACCOUNT"));
                dto.setIdBillingAccount(result.getString("IDBILLINGACCOUNT"));
                dto.setCircleCategory(result.getString("CIRCLECATEGORY"));
                dto.setCreateDate(result.getDate("CREATEDATE"));
                dto.setStatus(result.getString("STATUS"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    // UNO 
    public final GroupsDTO getGroupsByGrupCug(final String grupCug) throws PersistenceException {
        List<GroupsDTO> tempDTO = executeSelectStatement(_coreSelectGrupCug, grupCug);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    // MUCHOS
    public final List<GroupsDTO> getGroupAccountByBillingAccount(final String billingAccount) throws PersistenceException {
        return executeSelectStatement(_coreSelectBillingAccount);
    }
    // UNO
    public final GroupsDTO getGroupAccountByBillingAndCug(final String grupCug, final String billingAccount) throws PersistenceException {
        List<GroupsDTO> tempDTO = executeSelectStatement(_coreSelectBillingAndCug, grupCug, billingAccount);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
}
