/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.core.exo.invoice.entity;

import hn.com.tigo.core.exo.invoice.dto.LogProcessAutoconsumoDTO;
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
public class LogProcessAutoconsumoEntity extends EntityBase<LogProcessAutoconsumoDTO>{
    private final String _coreSelect;
    private final String _coreInsert;
    private final String _coreUpdate;

    public LogProcessAutoconsumoEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT * FROM LOG_PROCESS_AUTOCONSUMO WHERE ENTRY_DATE=?";
        _coreInsert = "INSERT INTO LOG_PROCESS_AUTOCONSUMO(ENTRY_DATE,REGISTROS) VALUES(?,?)";
        _coreUpdate = "UPDATE LOG_PROCESS_AUTOCONSUMO SET REGISTROS=?, UPDATED=sysdate WHERE ENTRY_DATE=?";
    }

    @Override
    protected final ArrayList<LogProcessAutoconsumoDTO> fillList(ResultSet result) throws PersistenceException {
        LogProcessAutoconsumoDTO dto;
        ArrayList<LogProcessAutoconsumoDTO> lista = new ArrayList<LogProcessAutoconsumoDTO>();
        try {
            while (result.next()) {
                dto = new LogProcessAutoconsumoDTO();
                dto.setEntryDate(result.getString("ENTRY_DATE"));                
                dto.setCreated(result.getDate("CREATED"));
                dto.setUpdated(result.getDate("UPDATED"));
                dto.setRegistros(result.getLong("REGISTROS"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    public void insertLogProcess(final String entryDate,final long registros) throws PersistenceException {
        executeInsertStatement(_coreInsert,entryDate,registros);
    }
    
    public void updateLogProcess(final String entryDate,final long registros) throws PersistenceException {
        executeUpdateStatement(_coreUpdate,registros,entryDate);
    }
    
    public final List<LogProcessAutoconsumoDTO> filesInLog(final String entryDate) throws PersistenceException {
		return executeSelectStatement(_coreSelect, entryDate);
    }
}
