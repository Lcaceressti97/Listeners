package hn.com.tigo.core.bank.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.bank.dto.BanksDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class BanksEntity extends EntityBase<BanksDTO> {

	private String _coreSelect;
	private String _coreInsert;
	private String _coreUpdate;
	private String _coreDelete;
	
	public BanksEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT bankid,name FROM Banks ";
		_coreInsert = "INSERT INTO Banks (name) VALUES (?) ";
		_coreUpdate = "UPDATE Banks SET name = ? WHERE bankid = ?";
		_coreDelete = "DELETE FROM Banks WHERE bankid = ?";
	}

	@Override
	protected final ArrayList<BanksDTO> fillList(ResultSet result) throws PersistenceException {
		BanksDTO dto;
		ArrayList<BanksDTO> lista = new ArrayList<BanksDTO>();
		try {
			while(result.next()){
				dto = new BanksDTO();
				dto.setBankid(result.getLong("bankid"));
				dto.setName(result.getString("name"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}

	public final List<BanksDTO> selectBanks(final long bankid) throws PersistenceException {
		String sql = _coreSelect + " where bankid=?";
		return executeSelectStatement(sql, bankid);
	}

	public final BanksDTO selectByName(final String name) throws PersistenceException {
		String sql = _coreSelect + " where name=?";
		List<BanksDTO> tempDTO= executeSelectStatement(sql, name);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
	}

	public final List<BanksDTO> getAll() throws PersistenceException {
		return executeSelectStatement(_coreSelect);
	}

	public final void insertBanks(final BanksDTO dto) throws PersistenceException {
		executeInsertStatement(_coreInsert,dto.getName());
	}

	public final void updateBanks(final BanksDTO dto) throws PersistenceException{
		executeUpdateStatement(_coreUpdate,dto.getName(),dto.getBankid());
	}

	public final void deleteBanks(final BanksDTO dto) throws PersistenceException {
		executeUpdateStatement(_coreDelete, dto.getBankid());
	}

}
