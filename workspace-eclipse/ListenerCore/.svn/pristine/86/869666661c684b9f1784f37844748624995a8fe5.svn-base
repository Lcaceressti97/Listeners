package hn.com.tigo.core.da.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.da.dto.DAGroupPaymentDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class DAGroupPaymentEntity extends EntityBase<DAGroupPaymentDTO> {

	private String _coreInsert1;
	private String _coreInsert0;
	private String _coreUpdateAcc;
	private String _coreSelect;
	private String _coreDelete;

	public DAGroupPaymentEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreInsert1 = "INSERT INTO DA_GROUP_PAYMENT (ID, ACCT_FATHER, STATUS, AMOUNT_FATHER, TAX_AMOUNT_FATHER, GROUP_PAYMENT, NO_CARD, ID_BANK_PROCESS, SUBSCRIBER_ID, INVOICE_ID) \r\n"
				+ "SELECT ID, ACCT_FATHER, STATUS, AMOUNT_FATHER, TAX_AMOUNT_FATHER, GROUP_PAYMENT, NO_CARD, ID_BANK_PROCESS, SUBSCRIBER_ID, INVOICE_ID FROM ( \r\n"
				+ "  SELECT SYS_GUID() AS ID, \r\n" + "         ACCTCODE AS ACCT_FATHER, \r\n"
				+ "         0 AS STATUS, \r\n" + "         AMOUNT AS AMOUNT_FATHER, \r\n"
				+ "         TAX_AMOUNT AS TAX_AMOUNT_FATHER, \r\n" + "         GROUP_PAYMENT, \r\n"
				+ "         NO_CARD, \r\n" + "         ID_BANK_PROCESS, \r\n" + "         SUBSCRIBER_ID, \r\n"
				+ "         INVOICE_ID \r\n" + "  FROM DA_GROUP_ACCTCODE  \r\n" + "  WHERE   ID_BANK_PROCESS = ?  \r\n"
				+ "  AND GROUP_PAYMENT = ? \r\n" + "  AND NO_CARD = ? \r\n" + "  ORDER BY ACCTCODE ASC \r\n"
				+ "    ) \r\n" + "WHERE ROWNUM <= 1 ";

		_coreInsert0 = "INSERT INTO DA_GROUP_PAYMENT (ID, ACCT_FATHER, STATUS, AMOUNT_FATHER, TAX_AMOUNT_FATHER, GROUP_PAYMENT, NO_CARD, ID_BANK_PROCESS, SUBSCRIBER_ID, INVOICE_ID) \r\n"
				+ "  SELECT SYS_GUID() AS ID, \r\n" + "         ACCTCODE AS ACCT_FATHER, \r\n"
				+ "         0 AS STATUS, \r\n" + "         AMOUNT AS AMOUNT_FATHER, \r\n"
				+ "         TAX_AMOUNT AS TAX_AMOUNT_FATHER, \r\n" + "         GROUP_PAYMENT, \r\n"
				+ "         NO_CARD, \r\n" + "         ID_BANK_PROCESS, \r\n" + "         SUBSCRIBER_ID, \r\n"
				+ "         INVOICE_ID \r\n" + "  FROM DA_GROUP_ACCTCODE  \r\n" + "  WHERE   ID_BANK_PROCESS = ?  \r\n"
				+ "  AND GROUP_PAYMENT = ?  ";

		_coreUpdateAcc = "UPDATE DA_GROUP_PAYMENT SET ACCT_SONS = ?, AMOUNT_FATHER = ?, AMOUNT_SONS = ?, TAX_AMOUNT_SONS = ? WHERE GROUP_PAYMENT = ?  AND NO_CARD = ? AND ID_BANK_PROCESS = ? ";

		_coreSelect = "SELECT ID, CREATED, ACCT_FATHER, ACCT_SONS, STATUS, AMOUNT_FATHER, AMOUNT_SONS, TAX_AMOUNT_FATHER, TAX_AMOUNT_SONS, GROUP_PAYMENT, NO_CARD, ID_BANK_PROCESS, SUBSCRIBER_ID, INVOICE_ID FROM DA_GROUP_PAYMENT ";
		
		_coreDelete = "DELETE FROM DA_GROUP_PAYMENT WHERE ID_BANK_PROCESS = ? ";
	}

	@Override
	protected List<DAGroupPaymentDTO> fillList(ResultSet resultSet) throws PersistenceException {
		DAGroupPaymentDTO dto;
		ArrayList<DAGroupPaymentDTO> lista = new ArrayList<DAGroupPaymentDTO>();
		try {
			while (resultSet.next()) {
				dto = new DAGroupPaymentDTO();
				dto.setId(resultSet.getString("ID"));
				dto.setCreated(resultSet.getDate("CREATED"));
				dto.setAcctFather(resultSet.getString("ACCT_FATHER"));
				dto.setAcctSons(resultSet.getString("ACCT_SONS"));
				dto.setStatus(resultSet.getLong("STATUS"));
				dto.setAmountFather(resultSet.getString("AMOUNT_FATHER"));
				dto.setAmountSons(resultSet.getString("AMOUNT_SONS"));
				dto.setTaxAmountFather(resultSet.getString("TAX_AMOUNT_FATHER"));
				dto.setTaxAmountSons(resultSet.getString("TAX_AMOUNT_SONS"));
				dto.setGroupPayment(resultSet.getLong("GROUP_PAYMENT"));
				dto.setNoCard(resultSet.getString("NO_CARD"));
				dto.setIdBankProcess(resultSet.getString("ID_BANK_PROCESS"));
				dto.setSubscriberId(resultSet.getString("SUBSCRIBER_ID"));
				dto.setInvoiceId(resultSet.getString("INVOICE_ID"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final void insertGroupPayment1(final String idBankProcess, final long groupPayment, final String noCard)
			throws PersistenceException {
		executeUpdateStatement(_coreInsert1, idBankProcess, groupPayment, noCard);
	}

	public final void insertGroupPayment0(final String idBankProcess, final long groupPayment)
			throws PersistenceException {
		executeUpdateStatement(_coreInsert0, idBankProcess, groupPayment);
	}

	public final void updateGroupPayAcc(final String acctCodeSons, final String amountSons, final String taxAmountSons,
			final long groupPayment, final String noCard, final String idBankProcess) throws PersistenceException {
		executeUpdateStatement(_coreUpdateAcc, acctCodeSons, amountSons, amountSons, taxAmountSons, groupPayment, noCard,
				idBankProcess);
	}

	public final List<DAGroupPaymentDTO> selectDAGroupPayment(final String idBankProcess, final long status)
			throws PersistenceException {
		String sql = _coreSelect + " WHERE ID_BANK_PROCESS = ? AND STATUS = ? ORDER BY ACCT_FATHER ASC";
		return executeSelectStatement(sql, idBankProcess, status);
	}

	public final List<DAGroupPaymentDTO> selectDAAcctSons(final String acctFather, final long status,
			final String idBankProcess) throws PersistenceException {
		String sql = _coreSelect + " WHERE ACCT_FATHER = ? AND STATUS = ? AND ID_BANK_PROCESS = ? ";
		return executeSelectStatement(sql, acctFather, status, idBankProcess);
	}
	
	public final void deleteGroupP(final String reference) throws PersistenceException {
		executeUpdateStatement(_coreDelete, reference);
	}

}
