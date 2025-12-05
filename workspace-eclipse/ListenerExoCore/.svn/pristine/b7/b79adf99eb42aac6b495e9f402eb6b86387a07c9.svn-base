package hn.com.tigo.core.exo.invoice.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.exo.invoice.dto.ChargeCodeAutoConsumoDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class ChargeCodeAutoConsumoEntity extends EntityBase<ChargeCodeAutoConsumoDTO> {

	private String _coreSelect;
    
	public ChargeCodeAutoConsumoEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT charge_code,item_name FROM Charge_code_autoconsumo WHERE item_name = ? ";
	}

	@Override
	protected final ArrayList<ChargeCodeAutoConsumoDTO> fillList(ResultSet result) throws PersistenceException {
		ChargeCodeAutoConsumoDTO dto;
		ArrayList<ChargeCodeAutoConsumoDTO> lista = new ArrayList<ChargeCodeAutoConsumoDTO>();
		try {
			while(result.next()){
				dto = new ChargeCodeAutoConsumoDTO();
				dto.setChargeCode(result.getString("charge_code"));
				dto.setItemName(result.getString("item_name"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}

	public final ChargeCodeAutoConsumoDTO selectByItemName(final String itemName) throws PersistenceException {
		List<ChargeCodeAutoConsumoDTO> tempDTO= executeSelectStatement(_coreSelect, itemName);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
	}

}
