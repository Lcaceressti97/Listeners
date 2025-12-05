package hn.com.tigo.core.exo.invoice.entity;

import hn.com.tigo.core.exo.invoice.dto.LogAutoconsumoDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class LogAutoconsumoEntity extends EntityBase<LogAutoconsumoDTO> {
    private final String _coreInsert;
    private final String _coreSelect;

    public LogAutoconsumoEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreInsert = "INSERT INTO LOG_AUTOCONSUMO(ERROR,THREAD) VALUES (?,?)";
        _coreSelect = "SELECT * FROM LOG_AUTOCONSUMO";
    }

    @Override
    protected final ArrayList<LogAutoconsumoDTO> fillList(ResultSet result) throws PersistenceException {
        LogAutoconsumoDTO dto;
        ArrayList<LogAutoconsumoDTO> lista = new ArrayList<LogAutoconsumoDTO>();
        try {
            while (result.next()) {
                dto = new LogAutoconsumoDTO();
                dto.setId(result.getLong("ID"));                
                dto.setCreated(result.getDate("CREATED"));
                dto.setError(result.getString("ERROR"));
                dto.setThread(result.getString("THREAD"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    public void insertLogAutoconsumo(final String error,final String thread) throws PersistenceException {
        executeInsertStatement(_coreInsert,error,thread);
    }
}
