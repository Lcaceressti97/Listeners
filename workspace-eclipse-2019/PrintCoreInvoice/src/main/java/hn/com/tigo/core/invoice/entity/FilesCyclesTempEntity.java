/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.core.invoice.entity;

import hn.com.tigo.core.invoice.dto.FilesCyclesTempDTO;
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
public class FilesCyclesTempEntity extends EntityBase<FilesCyclesTempDTO>{
    private final String _coreInsert;

    public FilesCyclesTempEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreInsert = "INSERT INTO FILES_CYCLES_TEMP(PATH,CYCLE,THREAD) VALUES(?,?,?)";
    }

    @Override
    protected List<FilesCyclesTempDTO> fillList(ResultSet rs) throws PersistenceException {
        FilesCyclesTempDTO dto;
        ArrayList<FilesCyclesTempDTO> lista = new ArrayList<FilesCyclesTempDTO>();
        dto = new FilesCyclesTempDTO();
        try {
            while (rs.next()) {
                dto = new FilesCyclesTempDTO();
                dto.setPath(rs.getString("PATH"));
                dto.setCycle(rs.getString("CYCLE"));
                dto.setThread(rs.getString("THREAD"));
                dto.setCreated(rs.getDate("CREATED"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }

    }

    public final List<FilesCyclesTempDTO> insertCyclesTemp(final String path,final String cycle,final String thread) throws PersistenceException {
        return executeSelectStatement(_coreInsert,path,cycle,thread);
    }
}
