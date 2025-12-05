package hn.com.tigo.core.invoice.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.invoice.dto.DeptoMuniDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class DeptoMuniEntity extends EntityBase<DeptoMuniDTO>  {
	private String _coreSelect;
	
	public DeptoMuniEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT (SELECT CODIGO FROM DEPARTAMENTOS WHERE NOMBRE=?) AS DEPTO,(SELECT COD_MUNI FROM MUNICIPIOS WHERE NOMBRE=?) AS MUNI FROM DUAL";
    }
	
	@Override
    protected final ArrayList<DeptoMuniDTO> fillList(ResultSet result) throws PersistenceException {
		DeptoMuniDTO dto;
        ArrayList<DeptoMuniDTO> lista = new ArrayList<DeptoMuniDTO>();
        try {
            while (result.next()) {
                dto = new DeptoMuniDTO();
                dto.setDepto(result.getString("DEPTO"));
                dto.setMuni(result.getString("MUNI"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
	
	public final DeptoMuniDTO getDeptoMuni(final String nombreDepto,final String nombreMuni) throws PersistenceException {
        List<DeptoMuniDTO> tempDTO = executeSelectStatement(_coreSelect, nombreDepto,nombreMuni);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }

}
