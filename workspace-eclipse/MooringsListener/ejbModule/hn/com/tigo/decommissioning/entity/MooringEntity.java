package hn.com.tigo.decommissioning.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.decommissioning.dto.MooringDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * This class provides the entity for the MooringDTO object, it contains a
 * series of SQL queries.
 *
 * @author Laurent G. Caceres
 * @version 1.0.0
 * @since 20/02/2024
 */
public class MooringEntity extends EntityBase<MooringDTO> {

	/** The core select. */
	private String _coreSelect;
	private String _coreUpdateStatus;

	/**
	 * Instantiates a new Mooring Billing entity.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public MooringEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT * FROM CMD_MOORING WHERE ID_MOORING_BILLING = ?";
		_coreUpdateStatus = "UPDATE CMD_MOORING SET MOORING_STATUS = ? WHERE ID_MOORING_BILLING = ?";

	}

	/**
	 * Fill list.
	 *
	 * @param result the result
	 * @return the array list
	 * @throws PersistenceException the persistence exception
	 */
	@Override
	protected final ArrayList<MooringDTO> fillList(ResultSet result) throws PersistenceException {
		MooringDTO dto;
		ArrayList<MooringDTO> lista = new ArrayList<>();
		try {
			while (result.next()) {
				dto = new MooringDTO();
				dto.setId(result.getLong("ID"));
				dto.setIdMooringBilling(result.getLong("ID_MOORING_BILLING"));
				dto.setCustomerAccount(result.getString("CUSTOMER_ACCOUNT"));
				dto.setServiceAccount(result.getString("SERVICE_ACCOUNT"));
				dto.setBillingAccount(result.getString("BILLING_ACCOUNT"));
				dto.setSubscriberId(result.getString("SUBSCRIBER_ID"));
				dto.setUserName(result.getString("USER_NAME"));
				dto.setDateOfEntry(result.getDate("DATE_OF_ENTRY"));
				dto.setCheckInTime(result.getString("CHECK_IN_TIME"));
				dto.setUnmooringUser(result.getString("UNMOORING_USER"));
				dto.setUnmooringDate(result.getDate("UNMOORING_DATE"));
				dto.setMooringStatus(result.getLong("MOORING_STATUS"));
				dto.setCreate(result.getDate("CREATED"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final List<MooringDTO> getMooringsByIdMooringBilling(final long idMooringBilling) throws PersistenceException {
		return executeSelectStatement(_coreSelect, idMooringBilling);
	}

	public final void updateStatusMooring(final long status, final long idMooringBilling) throws PersistenceException {
		executeUpdateStatement(_coreUpdateStatus, status, idMooringBilling);
	}
}
