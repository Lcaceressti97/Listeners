package hn.com.tigo.core.bank.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.bank.dto.ConfigBankOutpuDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class ConfigBankOutpuEntity extends EntityBase<ConfigBankOutpuDTO> {

	private String _coreSelect;
	private String _coreInsert;
	private String _coreUpdate;
	private String _coreDelete;
	
	public ConfigBankOutpuEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT bankid,param_name,param_pos,status FROM Config_bank_outpu ";
		_coreInsert = "INSERT INTO Config_bank_outpu (param_name,param_pos,status) VALUES (?,?,?) ";
		_coreUpdate = "UPDATE Config_bank_outpu SET param_name = ?,param_pos = ?,status = ? WHERE bankid = ?";
		_coreDelete = "DELETE FROM Config_bank_outpu WHERE bankid = ?";
	}

	@Override
	protected final ArrayList<ConfigBankOutpuDTO> fillList(ResultSet result) throws PersistenceException {
		ConfigBankOutpuDTO dto;
		ArrayList<ConfigBankOutpuDTO> lista = new ArrayList<ConfigBankOutpuDTO>();
		try {
			while(result.next()){
				dto = new ConfigBankOutpuDTO();
				dto.setBankid(result.getLong("bankid"));
				dto.setParamName(result.getString("param_name"));
				dto.setParamPos(result.getLong("param_pos"));
				dto.setStatus(result.getString("status"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}

	public final List<ConfigBankOutpuDTO> selectConfig_bank_outpu(final long bankid) throws PersistenceException {
		String sql = _coreSelect + " where bankid=?";
		return executeSelectStatement(sql, bankid);
	}

	public final ConfigBankOutpuDTO selectByBankid(final long bankid) throws PersistenceException {
		String sql = _coreSelect + " where bankid=?";
		List<ConfigBankOutpuDTO> tempDTO= executeSelectStatement(sql, bankid);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
	}

	public final List<ConfigBankOutpuDTO> getAll() throws PersistenceException {
		return executeSelectStatement(_coreSelect);
	}

	public final void insertConfig_bank_outpu(final ConfigBankOutpuDTO dto) throws PersistenceException {
		executeInsertStatement(_coreInsert,dto.getParamName(),dto.getParamPos(),dto.getStatus());
	}

	public final void updateConfig_bank_outpu(final ConfigBankOutpuDTO dto) throws PersistenceException{
		executeUpdateStatement(_coreUpdate,dto.getParamName(),dto.getParamPos(),dto.getStatus(),dto.getBankid());
	}

	public final void deleteConfig_bank_outpu(final ConfigBankOutpuDTO dto) throws PersistenceException {
		executeUpdateStatement(_coreDelete, dto.getBankid());
	}

}
