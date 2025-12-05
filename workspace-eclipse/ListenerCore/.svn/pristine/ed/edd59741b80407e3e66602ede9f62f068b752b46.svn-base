package hn.com.tigo.core.invoice.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.invoice.dto.InvoiceConfigCycleDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * Invoice Config Cycle Entity.
 *
 * @author Laurent G. Cáceres <mailto:laurent.caceres@baas.hn />
 * @version 1.0.0
 * @see
 * @since 12-09-2022
 */
public class InvoiceConfigCycleEntity extends EntityBase<InvoiceConfigCycleDTO>{
	
	private String _coreSelect;

	public InvoiceConfigCycleEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT * FROM INVOICE_CONFIG_CYCLE WHERE  CYCLE=? ";
	}

	@Override
	protected final ArrayList<InvoiceConfigCycleDTO> fillList(ResultSet result) throws PersistenceException {
		InvoiceConfigCycleDTO dto;
		ArrayList<InvoiceConfigCycleDTO> lista = new ArrayList<InvoiceConfigCycleDTO>();
		try {
			while (result.next()) {
				dto = new InvoiceConfigCycleDTO();
				dto.setId(result.getLong("ID"));
				dto.setCycle(result.getString("CYCLE"));
				dto.setStatus(result.getLong("STATUS"));
				dto.setDescription(result.getString("DESCRIPTION"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final InvoiceConfigCycleDTO getConfigByCycle(final String cycle) throws PersistenceException {
		List<InvoiceConfigCycleDTO> tempDTO = executeSelectStatement(_coreSelect, cycle);
		return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
	}


}
