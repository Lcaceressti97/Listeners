package hn.com.tigo.decommissioning.entity;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.decommissioning.dto.PaymentsNavegaDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * This class provides the entity for the PaymentsNavegaDTO object, it contains
 * a series of SQL queries.
 *
 * @author Laurent G. Caceres
 * @version 1.0.0
 * @since 06/05/2024
 */
public class PaymentsNavegaEntity extends EntityBase<PaymentsNavegaDTO> {

	/** The core select. */
	private String _coreSelect;
	private String _coreUpdateStatus;

	/**
	 * Instantiates a new billing entity.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public PaymentsNavegaEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT * FROM CN_NAVEGA_PAYMENTS WHERE TRANSACTION_STS = 'P'";
		_coreUpdateStatus = "UPDATE CN_NAVEGA_PAYMENTS SET TRANSACTION_STS = ?, RECEIPT_NUMBER = ?  WHERE ID = ?";

	}

	/**
	 * Fill list.
	 *
	 * @param result the result
	 * @return the array list
	 * @throws PersistenceException the persistence exception
	 */
	@Override
	protected final ArrayList<PaymentsNavegaDTO> fillList(ResultSet result) throws PersistenceException {
		PaymentsNavegaDTO dto;
		ArrayList<PaymentsNavegaDTO> lista = new ArrayList<>();
		try {
			while (result.next()) {
				dto = new PaymentsNavegaDTO();
				dto.setId(result.getLong("ID"));
				dto.setNavegaCode(result.getString("NAVEGA_CODE"));
				dto.setProductCode(result.getInt("PRODUCT_CODE"));
				dto.setCurrency(result.getString("CURRENCY"));
				dto.setPaymentAmount(result.getDouble("PAYMENT_AMOUNT"));
				dto.setBank(result.getString("BANK"));
				dto.setBankAuthorization(result.getLong("BANK_AUTHORIZATION"));
				dto.setExchangeRate(result.getDouble("EXCHANGE_RATE"));
				dto.setPaymentDate(result.getDate("PAYMENT_DATE"));
				dto.setIdOrganization(result.getInt("ID_ORGANIZATION"));
				dto.setEbsAccount(result.getString("EBS_ACCOUNT"));
				dto.setTransactionSts(result.getString("TRANSACTION_STS"));
				dto.setOuName(result.getString("OU_NAME"));
				dto.setSynchron(result.getString("SYNCHROM"));
				dto.setRecMethod(result.getString("REC_METHOD"));
				dto.setReceiptDate(result.getDate("RECEIP_DATE"));
				dto.setGlDate(result.getDate("GL_DATE"));
				dto.setRecNumber(result.getString("REC_NUMBER"));
				dto.setRecAmount(result.getInt("REC_AMOUNT"));
				dto.setCustAcctNum(result.getString("CUST_ACCT_NUM"));
				dto.setComments(result.getString("COMMENTS"));
				dto.setAttributeCat(result.getString("ATTRIBUTE_CAT"));
				dto.setAttribute1(result.getString("ATTRIBUTE_1"));
				dto.setAttribute2(result.getString("ATTRIBUTE_2"));
				dto.setAttribute3(result.getString("ATTRIBUTE_3"));
				dto.setReceiptNumber(result.getBigDecimal("RECEIPT_NUMBER"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final List<PaymentsNavegaDTO> getPayments() throws PersistenceException {
		return executeSelectStatement(_coreSelect);
	}

	public final void updateStatusPayment(final String status, final BigDecimal receiptNumber, final long id)
			throws PersistenceException {
		executeUpdateStatement(_coreUpdateStatus, status, receiptNumber, id);
	}
}
