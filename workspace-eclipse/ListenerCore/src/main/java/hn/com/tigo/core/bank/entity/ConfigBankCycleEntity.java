package hn.com.tigo.core.bank.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.bank.dto.ConfigBankCycleDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class ConfigBankCycleEntity extends EntityBase<ConfigBankCycleDTO> {

	private String _coreSelect;
	private String _coreInsert;
	private String _coreUpdate;
	private String _coreDelete;
	
	public ConfigBankCycleEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT ciclo,billcycletype,day_init,day_end,bu FROM Config_bank_cycle ";
		_coreInsert = "INSERT INTO Config_bank_cycle (billcycletype,day_init,day_end,bu) VALUES (?,?,?,?) ";
		_coreUpdate = "UPDATE Config_bank_cycle SET billcycletype = ?,day_init = ?,day_end = ?,bu = ? WHERE ciclo = ?";
		_coreDelete = "DELETE FROM Config_bank_cycle WHERE ciclo = ?";
	}

	@Override
	protected final ArrayList<ConfigBankCycleDTO> fillList(ResultSet result) throws PersistenceException {
		ConfigBankCycleDTO dto;
		ArrayList<ConfigBankCycleDTO> lista = new ArrayList<ConfigBankCycleDTO>();
		try {
			while(result.next()){
				dto = new ConfigBankCycleDTO();
				dto.setCiclo(result.getString("ciclo"));
				dto.setBillcycletype(result.getLong("billcycletype"));
				dto.setDayInit(result.getLong("day_init"));
				dto.setDayEnd(result.getLong("day_end"));
				dto.setBu(result.getString("bu"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}

	public final List<ConfigBankCycleDTO> selectConfig_bank_cycle(final String ciclo) throws PersistenceException {
		String sql = _coreSelect + " where ciclo=?";
		return executeSelectStatement(sql, ciclo);
	}

	public final ConfigBankCycleDTO selectByCiclo(final String ciclo) throws PersistenceException {
		String sql = _coreSelect + " where ciclo=?";
		List<ConfigBankCycleDTO> tempDTO= executeSelectStatement(sql, ciclo);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
	}

	public final List<ConfigBankCycleDTO> getAll() throws PersistenceException {
		return executeSelectStatement(_coreSelect);
	}

	public final void insertConfig_bank_cycle(final ConfigBankCycleDTO dto) throws PersistenceException {
		executeInsertStatement(_coreInsert,dto.getBillcycletype(),dto.getDayInit(),dto.getDayEnd(),dto.getBu());
	}

	public final void updateConfig_bank_cycle(final ConfigBankCycleDTO dto) throws PersistenceException{
		executeUpdateStatement(_coreUpdate,dto.getBillcycletype(),dto.getDayInit(),dto.getDayEnd(),dto.getBu(),dto.getCiclo());
	}

	public final void deleteConfig_bank_cycle(final ConfigBankCycleDTO dto) throws PersistenceException {
		executeUpdateStatement(_coreDelete, dto.getCiclo());
	}

}
