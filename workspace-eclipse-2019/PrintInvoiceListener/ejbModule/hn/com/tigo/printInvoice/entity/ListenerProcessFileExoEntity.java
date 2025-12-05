package hn.com.tigo.printInvoice.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.printInvoice.dto.InvoiceList;
import hn.com.tigo.printInvoice.dto.ListenerDistFileDTO;
import hn.com.tigo.printInvoice.dto.ListenerProcessFileExoDTO;

/**
 * this class is linked to the table LISTENER_PROCESS_FILE_EXO db INVOICE_CONFIG
 * Class ListenerProcessFileExoEntity.
 *
 * @author Laurent G. Caceres
 * @version 1.0.0
 * @see
 * @since 07-24-202
 */
public class ListenerProcessFileExoEntity extends EntityBase<ListenerProcessFileExoDTO> {

	private String _coreSelect;

	public ListenerProcessFileExoEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT CYCLE FROM LISTENER_PROCESS_FILE_EXO WHERE ID=?";
	}

	@Override
	protected final ArrayList<ListenerProcessFileExoDTO> fillList(ResultSet result) throws PersistenceException {
		ListenerProcessFileExoDTO dto;
		ArrayList<ListenerProcessFileExoDTO> lista = new ArrayList<ListenerProcessFileExoDTO>();
		try {
			while (result.next()) {
				dto = new ListenerProcessFileExoDTO();
				dto.setCycle(result.getString("CYCLE"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final ListenerProcessFileExoDTO getCycle(final long idProcess) throws PersistenceException {
		List<ListenerProcessFileExoDTO> tempDTO = executeSelectStatement(_coreSelect, idProcess);
		return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
	}

}
