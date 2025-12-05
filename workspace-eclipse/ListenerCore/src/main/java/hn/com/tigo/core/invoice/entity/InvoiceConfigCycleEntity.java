package hn.com.tigo.core.invoice.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.invoice.dto.InvoiceConfigCycleDTO;
import hn.com.tigo.core.invoice.dto.InvoiceList;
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
	private String _coreUpdate;
	private String _coreUpdateUnified;
	private String _coreSelectAll;
	private String _coreUpdateStatus;
	private String _selectEventLonginusCycle;
	
	public InvoiceConfigCycleEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT * FROM INVOICE_CONFIG_CYCLE WHERE  CYCLE=? ";
		_coreUpdate = "UPDATE INVOICE_CONFIG_CYCLE set ACTIVE_STATUS_ACCOUNT = ? WHERE CYCLE = ? ";
		_coreUpdateUnified = "UPDATE INVOICE_CONFIG_CYCLE set ACTIVE_STATUS_ACCOUNT_UNIFED = ? WHERE CYCLE = ? ";
		_coreSelectAll = "SELECT * FROM INVOICE_CONFIG_CYCLE ";
		_coreUpdateStatus = "UPDATE INVOICE_CONFIG_CYCLE set STATUS = ? WHERE CYCLE = ? ";
		_selectEventLonginusCycle = "SELECT * FROM INVOICE_CONFIG_CYCLE WHERE CYCLE = ? ";
		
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
				dto.setActive_status_account(result.getInt("ACTIVE_STATUS_ACCOUNT"));
				dto.setActive_status_account_unifed(result.getInt("ACTIVE_STATUS_ACCOUNT_UNIFED"));
				dto.setNotify_event_management(result.getString("NOTIFY_EVENT_MANAGEMENT"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final void updatStatusCycle(final String status, final String cycle) throws PersistenceException {
	       
        executeUpdateStatement(_coreUpdate, status, cycle);
    }
	
	public final void updatStatusCycleUnified(final String status, final String cycle) throws PersistenceException {
	       
        executeUpdateStatement(_coreUpdateUnified, status, cycle);
    }
	
	public final InvoiceConfigCycleDTO getConfigByCycle(final String cycle) throws PersistenceException {
		List<InvoiceConfigCycleDTO> tempDTO = executeSelectStatement(_coreSelect, cycle);
		return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
	}

	public final void updateStatus(final String cycle, final String status) throws PersistenceException {
		executeUpdateStatement(_coreUpdateStatus, status, cycle);
	}
	
	public final List<InvoiceConfigCycleDTO> getConfigCycle() throws PersistenceException {
        return executeSelectStatement(_coreSelectAll);
    }
	
	public final String getConfigLonginus(final String cycle) throws PersistenceException {
		List<InvoiceConfigCycleDTO> tempDTO = executeSelectStatement(_selectEventLonginusCycle, cycle);
		//String miau = tempDTO.get(0).getNotify_event_management();
		return tempDTO.get(0).getNotify_event_management();
	}
	
}
