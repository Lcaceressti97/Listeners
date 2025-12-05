//Generado by RacaTools_v4 27/5/2020 11:48:02
package hn.com.tigo.core.bank.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.bank.dto.ConfigCyclesDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;


public class ConfigCyclesEntity extends EntityBase<ConfigCyclesDTO> {
	
	private String _coreSelect;
	
	public ConfigCyclesEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT cyclecbs,bu,cyclebac,cycleas400 FROM Config_cycles ";
	}

	@Override
	protected final ArrayList<ConfigCyclesDTO> fillList(ResultSet result) throws PersistenceException {
		ConfigCyclesDTO dto;
		ArrayList<ConfigCyclesDTO> lista = new ArrayList<ConfigCyclesDTO>();
		try {
			while(result.next()){
				dto = new ConfigCyclesDTO();
				dto.setCyclecbs(result.getString("cyclecbs"));
				dto.setBu(result.getString("bu"));
				dto.setCyclebac(result.getString("cyclebac"));
				dto.setCycleas400(result.getString("cycleas400"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}

	public final ConfigCyclesDTO selectByCyclecbs(final String cyclecbs) throws PersistenceException {
		String sql = _coreSelect + " where cyclecbs=?";
		List<ConfigCyclesDTO> tempDTO= executeSelectStatement(sql, cyclecbs);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
	}

}
