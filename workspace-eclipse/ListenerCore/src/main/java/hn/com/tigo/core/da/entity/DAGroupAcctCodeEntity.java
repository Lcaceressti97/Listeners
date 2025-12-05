package hn.com.tigo.core.da.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.da.dto.DAFieldStringDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class DAGroupAcctCodeEntity extends EntityBase<DAFieldStringDTO> {

	private String _coreSelectAcctCode;
	private String _coreInsertGrpAcct;
	private String _coreUpdate;
	private String _coreSelectCount;
	private String _coreSelectNameCardInfo;
	private String _coreSelectCountVal;
	private String _coreSelectAmountVal;
	private String _coreDelete;
	private String _coreSumTotalGP;

	public DAGroupAcctCodeEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreSelectAcctCode = "SELECT ACCTCODE FROM DA_BANK_PROCESS_DETAIL_PAY WHERE ID_BANK_PROCESS = ? GROUP BY ACCTCODE ";

		_coreInsertGrpAcct = "INSERT INTO DA_GROUP_ACCTCODE (ID, ID_BANK_PROCESS, STATUS, ACCTCODE, NO_CARD, AMOUNT, GROUP_PAYMENT, TAX_AMOUNT) \r\n"
				+ "SELECT SYS_GUID() AS ID \r\n" + ",      ID_BANK_PROCESS \r\n" + ",      0 AS STATUS \r\n"
				+ ",      ACCTCODE \r\n" + ",      NO_CARD \r\n" + ",      ROUND(SUM(AMOUNT), 2) AS AMOUNT \r\n"
				+ ",      GROUP_PAYMENT \r\n" + ",      SUM(TAX_AMOUNT)AS TAX_AMOUNT \r\n"
				+ "FROM DA_BANK_PROCESS_DETAIL_PAY  \r\n" + "WHERE ACCTCODE = ?  \r\n" + "AND ID_BANK_PROCESS = ? \r\n"
				+ "GROUP BY ID_BANK_PROCESS, ACCTCODE, NO_CARD, GROUP_PAYMENT  ";

		_coreUpdate = "UPDATE DA_GROUP_ACCTCODE SET SUBSCRIBER_ID = (\r\n" + "SELECT SUBSCRIBER_ID  FROM (\r\n"
				+ "  SELECT SUBSCRIBER_ID \r\n" + "  FROM DA_BANK_PROCESS_DETAIL_PAY \r\n" + "  WHERE ACCTCODE = ? \r\n"
				+ "  AND ID_BANK_PROCESS = ? \r\n" + "  ORDER BY ACCTCODE ASC\r\n" + ") WHERE ROWNUM <= 1 ), \r\n"
				+ "INVOICE_ID = (\r\n" + "SELECT INVOICE_ID FROM (\r\n" + " SELECT INVOICE_ID \r\n"
				+ "  FROM DA_BANK_PROCESS_DETAIL_PAY \r\n" + "  WHERE ACCTCODE = ? \r\n"
				+ "  AND ID_BANK_PROCESS = ? \r\n" + "  ORDER BY ACCTCODE ASC\r\n" + ") \r\n"
				+ " WHERE ROWNUM <= 1) \r\n" + "WHERE  ACCTCODE = ?  \r\n" + "AND ID_BANK_PROCESS = ? \r\n" + "\r\n"
				+ " ";

		_coreSelectCount = "SELECT COUNT(*) AS ACCTCODE FROM DA_CARD_INFO ";
		_coreSelectNameCardInfo = "SELECT NAME AS ACCTCODE FROM DA_CARD_INFO WHERE NO_CARD = ? AND ACCTCODE = ? AND STATUS = ? AND GROUP_PAYMENT = ? AND PROCESSOR_BANK = ? ";
		_coreSelectCountVal = "SELECT COUNT(*) AS ACCTCODE FROM DA_BANK_PROCESS_DETAIL_PAY WHERE ID_BANK_PROCESS = ? AND STATUS = ? ";
		_coreSelectAmountVal = "SELECT SUM(AMOUNT) AS ACCTCODE FROM DA_BANK_PROCESS_DETAIL_PAY WHERE ID_BANK_PROCESS = ? AND STATUS = ? ";
		_coreDelete = "DELETE FROM DA_GROUP_ACCTCODE WHERE ID_BANK_PROCESS = ? ";
		_coreSumTotalGP = "SELECT ROUND(SUM(AMOUNT_FATHER), 2) AS ACCTCODE FROM DA_GROUP_PAYMENT WHERE ID_BANK_PROCESS = ? ";
	}

	@Override
	protected List<DAFieldStringDTO> fillList(ResultSet resultSet) throws PersistenceException {
		DAFieldStringDTO dto;
		ArrayList<DAFieldStringDTO> lista = new ArrayList<DAFieldStringDTO>();
		try {
			while (resultSet.next()) {
				dto = new DAFieldStringDTO();
				dto.setFieldString(resultSet.getString("ACCTCODE"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final List<DAFieldStringDTO> selectDAGroupAcc(final String idBankProcess) throws PersistenceException {
		return executeSelectStatement(_coreSelectAcctCode, idBankProcess);
	}

	public final void insertGroupAcct(final String acctCode, final String idBankProcess) throws PersistenceException {
		executeUpdateStatement(_coreInsertGrpAcct, acctCode, idBankProcess);
	}

	public final void updateGroupAcct(final String acctCode, final String idBankProcess) throws PersistenceException {
		executeUpdateStatement(_coreUpdate, acctCode, idBankProcess, acctCode, idBankProcess, acctCode, idBankProcess);
	}

	public final List<DAFieldStringDTO> countDACardInfo(final long status, final String cycle,
			final String processorBank) throws PersistenceException {
		String sql = _coreSelectCount + " WHERE STATUS = ? AND CYCLE = ? AND PROCESSOR_BANK = ? ORDER BY ACCTCODE ASC ";
		return executeSelectStatement(sql, status, cycle, processorBank);
	}

	public final DAFieldStringDTO selectNameCardInfo(final String noCard, final String acctCode, final long status,
			final long groupPayment, final String processorBank) throws PersistenceException {
		String sql = _coreSelectNameCardInfo;
		List<DAFieldStringDTO> tempDTO = executeSelectStatement(sql, noCard, acctCode, status, groupPayment,
				processorBank);
		return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
	}

	public final List<DAFieldStringDTO> countValidate(final String idBankProcess, final long status)
			throws PersistenceException {
		return executeSelectStatement(_coreSelectCountVal, idBankProcess, status);
	}

	public final List<DAFieldStringDTO> amountValidate(final String idBankProcess, final long status)
			throws PersistenceException {
		return executeSelectStatement(_coreSelectAmountVal, idBankProcess, status);
	}

	public final void deleteGroupAcc(final String reference) throws PersistenceException {
		executeUpdateStatement(_coreDelete, reference);
	}

	public final List<DAFieldStringDTO> sumTotalGPByBP(final String idBankProcess) throws PersistenceException {
		return executeSelectStatement(_coreSumTotalGP, idBankProcess);
	}

}
