package hn.com.tigo.decommissioning.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.decommissioning.dto.MooringBillingDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * This class provides the entity for the MooringBillingDTO object, it contains
 * a series of SQL queries.
 *
 * @author Laurent G. Caceres
 * @version 1.0.0
 * @since 16/02/2024
 */
public class MooringBillingEntity extends EntityBase<MooringBillingDTO> {

	/** The core select. */
	private String _coreSelect;
	private String _coreUpdateStatus;

	/**
	 * Instantiates a new Mooring Billing entity.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public MooringBillingEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT * FROM CMD_MOORING_BILLING WHERE CMD_STATUS = 'A' AND ADD_MONTHS(TRUNC(CREATE_DATE), MONTHS_OF_PERMANENCE) < TRUNC(SYSDATE)";
		_coreUpdateStatus = "UPDATE CMD_MOORING_BILLING SET CMD_STATUS = ? WHERE ID = ?";

	}

	/**
	 * Fill list.
	 *
	 * @param result the result
	 * @return the array list
	 * @throws PersistenceException the persistence exception
	 */
	@Override
	protected final ArrayList<MooringBillingDTO> fillList(ResultSet result) throws PersistenceException {
		MooringBillingDTO dto;
		ArrayList<MooringBillingDTO> lista = new ArrayList<>();
		try {
			while (result.next()) {
				dto = new MooringBillingDTO();
				dto.setId(result.getLong("ID"));
				dto.setCorrelativeCmd(result.getLong("CORRELATIVE_CMD"));
				dto.setCorrelativeMooringCmd(result.getLong("CORRELATIVE_MOORING_CMD"));
				dto.setSubscriberId(result.getString("SUBSCRIBER_ID"));
				dto.setMonthsOfPermanence(result.getInt("MONTHS_OF_PERMANENCE"));
				dto.setCmdStatus(result.getString("CMD_STATUS"));
				dto.setUserName(result.getString("USER_NAME"));
				dto.setSupervisorUser(result.getString("SUPERVISOR_USER"));
				dto.setUserMooring(result.getString("USER_MOORING"));
				dto.setUserCancelled(result.getString("USER_CANCELLED"));
				dto.setDateOfAdmission(result.getDate("DATE_OF_ADMISSION"));
				dto.setDueDate(result.getDate("DUE_DATE"));
				dto.setInvoiceLocation(result.getLong("INVOICE_LOCATION"));
				dto.setInvoiceSubLocity(result.getLong("INVOICE_SUBLOCITY"));
				dto.setInvoiceType(result.getString("INVOICE_TYPE"));
				dto.setInvoiceReading(result.getString("INVOICE_READING"));
				dto.setInvoiceNumber(result.getLong("INVOICE_NUMBER"));
				dto.setInventoryType(result.getString("INVENTORY_TYPE"));
				dto.setInventoryModel(result.getString("INVENTORY_MODEL"));
				dto.setTeamSeries(result.getString("TEAM_SERIES"));
				dto.setPhoneCost(result.getDouble("PHONE_COST"));
				dto.setPhoneDiscount(result.getDouble("PHONE_DISCOUNT"));
				dto.setMooring(result.getLong("MOORING"));
				dto.setPromotion(result.getString("PROMOTION"));
				dto.setTransactionId(result.getString("TRANSACTION_ID"));
				dto.setCustomerAccount(result.getString("CUSTOMER_ACCOUNT"));
				dto.setServiceAccount(result.getString("SERVICE_ACCOUNT"));
				dto.setBillingAccount(result.getString("BILLING_ACCOUNT"));
				dto.setObservations(result.getString("OBSERVATIONS"));
				dto.setCreateDate(result.getDate("CREATE_DATE"));
				dto.setVac(result.getDouble("VAC"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final List<MooringBillingDTO> getExpiredMoorings() throws PersistenceException {
		return executeSelectStatement(_coreSelect);
	}

	public final void updateStatusInvoice(final String status, final long id) throws PersistenceException {
		executeUpdateStatement(_coreUpdateStatus, status, id);
	}
}
