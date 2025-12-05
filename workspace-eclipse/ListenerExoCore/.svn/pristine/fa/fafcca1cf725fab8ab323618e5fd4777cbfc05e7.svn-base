/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.core.exo.invoice.entity;

import hn.com.tigo.core.exo.invoice.dto.ConfigFileStatusDTO;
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
public class ConfigFileStatusEntity extends EntityBase<ConfigFileStatusDTO> {
    private String _coreSelect;
    private String _coreUpdate;

    public ConfigFileStatusEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT * FROM CONFIG_FILES_STATUS_EXONERADOS WHERE ID=? AND STATUS = ? AND FILES IN(<THREADS>)";
        _coreUpdate = "UPDATE CONFIG_FILES_STATUS_EXONERADOS SET STATUS = ? WHERE ID = ? AND FILES = ? ";
    }

    @Override
    protected final ArrayList<ConfigFileStatusDTO> fillList(ResultSet result) throws PersistenceException {
        ConfigFileStatusDTO dto;
        ArrayList<ConfigFileStatusDTO> lista = new ArrayList<ConfigFileStatusDTO>();
        try {
            while (result.next()) {
                dto = new ConfigFileStatusDTO();
                dto.setId(result.getLong("ID"));
                dto.setFiles(result.getString("FILES"));
                dto.setStatus(result.getLong("STATUS"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    public final ConfigFileStatusDTO getValidThread(final long id, final long status, final String thread) throws PersistenceException {
    	String sql = _coreSelect;
		sql = sql.replace("<THREADS>", "'" + thread + "'");
        List<ConfigFileStatusDTO> tempDTO = executeSelectStatement(sql, id, status);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    public final List<ConfigFileStatusDTO> getValidAllThread(final long id, final long status) throws PersistenceException {
    	String sql = _coreSelect;
		sql = sql.replace("<THREADS>", "'0','1','2','3','4','5','6','7','8','9'");
        return executeSelectStatement(sql, id, status);
    }

    public final void updateConfigFileStatus(final long status, final long id, final String thread) throws PersistenceException{
		executeUpdateStatement(_coreUpdate, status, id, thread);
	}
}
