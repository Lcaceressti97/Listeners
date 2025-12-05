package hn.com.tigo.core.invoice.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.invoice.dto.CallCategoryDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class CallCategoryEntity extends EntityBase<CallCategoryDTO> {

    private String _coreSelect;
    
    public CallCategoryEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT * FROM CALL_CATEGORY WHERE TYPE=?";
    }

    @Override
    protected final ArrayList<CallCategoryDTO> fillList(ResultSet result) throws PersistenceException {
    	CallCategoryDTO dto;
        ArrayList<CallCategoryDTO> lista = new ArrayList<CallCategoryDTO>();
        try {
            while (result.next()) {
                dto = new CallCategoryDTO();
                dto.setCode(result.getString("CODE"));
                dto.setCategory(result.getString("CATEGORY"));
                dto.setType(result.getString("TYPE"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final CallCategoryDTO getCategory(final String category) throws PersistenceException {
        List<CallCategoryDTO> tempDTO = executeSelectStatement(_coreSelect, category);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
}
