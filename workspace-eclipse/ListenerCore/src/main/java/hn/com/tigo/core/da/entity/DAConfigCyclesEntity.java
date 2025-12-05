package hn.com.tigo.core.da.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.da.dto.DAConfigCyclesDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class DAConfigCyclesEntity extends EntityBase<DAConfigCyclesDTO> {

	private String _coreSelect;

	public DAConfigCyclesEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		
		_coreSelect = "SELECT CYCLE_CBS, BU, CYCLE_BAC, CYCLE_AS FROM DA_CONFIG_CYCLES ";
	}
	
	@Override
	protected List<DAConfigCyclesDTO> fillList(ResultSet resultSet) throws PersistenceException {
		DAConfigCyclesDTO dto;
		ArrayList<DAConfigCyclesDTO> lista = new ArrayList<DAConfigCyclesDTO>();
		try {
			while (resultSet.next()) {
				dto = new DAConfigCyclesDTO();
				dto.setCycleCbs(resultSet.getString("CYCLE_CBS"));
				dto.setBu(resultSet.getString("BU"));
				dto.setCycleBac(resultSet.getString("CYCLE_BAC"));
				dto.setCycleAs(resultSet.getString("CYCLE_AS"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}
	
	public final List<DAConfigCyclesDTO> selectDAConfCycles(final String cyclecBS)
			throws PersistenceException {
		String sql = _coreSelect + " WHERE CYCLE_CBS = ? ";
		return executeSelectStatement(sql, cyclecBS);
	}

}
