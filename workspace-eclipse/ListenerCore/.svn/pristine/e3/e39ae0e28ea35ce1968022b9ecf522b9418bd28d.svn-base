package hn.com.tigo.core.bank.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.bank.dto.ConfigBankInputDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class ConfigBankInputEntity extends EntityBase<ConfigBankInputDTO> {

	private String _coreSelect;
	private String _coreInsert;
	private String _coreUpdate;
	private String _coreDelete;
	
	public ConfigBankInputEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT bank_id,param_name,param_pos,status FROM Config_bank_input ";
		_coreInsert = "INSERT INTO Config_bank_input (param_name,param_pos,status) VALUES (?,?,?) ";
		_coreUpdate = "UPDATE Config_bank_input SET param_name = ?,param_pos = ?,status = ? WHERE bank_id = ?";
		_coreDelete = "DELETE FROM Config_bank_input WHERE bank_id = ?";
	}

	@Override
	protected final ArrayList<ConfigBankInputDTO> fillList(ResultSet result) throws PersistenceException {
		ConfigBankInputDTO dto;
		ArrayList<ConfigBankInputDTO> lista = new ArrayList<ConfigBankInputDTO>();
		try {
			while(result.next()){
				dto = new ConfigBankInputDTO();
				dto.setBankId(result.getLong("bank_id"));
				dto.setParamName(result.getString("param_name"));
				dto.setParamPos(result.getLong("param_pos"));
				dto.setStatus(result.getLong("status"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}

	public final List<ConfigBankInputDTO> selectConfig_bank_input(final long bank_id) throws PersistenceException {
		String sql = _coreSelect + " where bank_id=?";
		return executeSelectStatement(sql, bank_id);
	}

	public final ConfigBankInputDTO selectByBank_id(final long bank_id) throws PersistenceException {
		String sql = _coreSelect + " where bank_id=?";
		List<ConfigBankInputDTO> tempDTO= executeSelectStatement(sql, bank_id);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
	}

	public final List<ConfigBankInputDTO> getAll() throws PersistenceException {
		return executeSelectStatement(_coreSelect);
	}

	public final void insertConfig_bank_input(final ConfigBankInputDTO dto) throws PersistenceException {
		executeInsertStatement(_coreInsert,dto.getParamName(),dto.getParamPos(),dto.getStatus());
	}

	public final void updateConfig_bank_input(final ConfigBankInputDTO dto) throws PersistenceException{
		executeUpdateStatement(_coreUpdate,dto.getParamName(),dto.getParamPos(),dto.getStatus(),dto.getBankId());
	}

	public final void deleteConfig_bank_input(final ConfigBankInputDTO dto) throws PersistenceException {
		executeUpdateStatement(_coreDelete, dto.getBankId());
	}

}
