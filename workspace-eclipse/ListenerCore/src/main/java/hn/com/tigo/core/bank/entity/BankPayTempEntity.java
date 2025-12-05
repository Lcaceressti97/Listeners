package hn.com.tigo.core.bank.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.bank.dto.BankPayTempDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class BankPayTempEntity extends EntityBase<BankPayTempDTO> {
	
	private String _coreSelect;
	private String _coreInsert;
	private String _coreUpdate;
	private String _coreUpdateStatus;
	
	public BankPayTempEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "select * from BANK_PAY_TEMP where ID_BANK_WRITE = ? and status = ?";
		_coreInsert = "INSERT INTO BANK_PAY_TEMP (ID,ID_BANK_WRITE,TRAMA,TRAMA_CONSO, STATUS, COMMENT_PAY, PARAM_ID, DOCUMENT_NUMBER, SUBSCRIBERID, PARAM_AMOUNT, PAYMENT_ID, ERROR_BANK) VALUES (?,?,?,?,?,?,?,?,?,?,?,?) ";
		_coreUpdate = "UPDATE BANK_PAY_TEMP SET COMMENT_PAY = ?, PARAM_ID = ?, DOCUMENT_NUMBER = ?, SUBSCRIBERID ?, PARAM_AMOUNT = ?, PAYMENT_ID = ?, ERROR_BANK = ?, STATUS = ?  WHERE ID = ?";
		_coreUpdateStatus = "UPDATE BANK_PAY_TEMP SET STATUS = ?  WHERE ID = ?";
	}

	@Override
	protected final ArrayList<BankPayTempDTO> fillList(ResultSet result) throws PersistenceException {
		BankPayTempDTO dto;
		ArrayList<BankPayTempDTO> lista = new ArrayList<BankPayTempDTO>();
		try {
			while(result.next()){
				dto = new BankPayTempDTO();
				dto.setId(result.getString("ID"));
				dto.setIdBankWrite(result.getString("ID_BANK_WRITE"));
				dto.setTrama(result.getString("TRAMA"));
				dto.setTramaConso(result.getString("TRAMA_CONSO"));
				dto.setStatus(result.getInt("STATUS"));
				dto.setSubscriberId(result.getString("SUBSCRIBERID"));
				dto.setPaymentId(result.getString("PAYMENT_ID"));
				dto.setParamId(result.getString("PARAM_ID"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}
	
	public final List<BankPayTempDTO> selectBankPayTemp(final String id, final int status) throws PersistenceException {
		return executeSelectStatement(_coreSelect, id, status);
	}

	public final void insertBankPayTemp(final BankPayTempDTO dto) throws PersistenceException {
		executeInsertStatement(_coreInsert,dto.getId(),dto.getIdBankWrite(),dto.getTrama(),dto.getTramaConso(), dto.getStatus(),dto.getCommentPay(),dto.getParamId(),dto.getDocumentNumber(),dto.getSubscriberId(),dto.getParamAmount(),dto.getPaymentId(),dto.getErrorBank());
	}

	public final void updateBankPayTemp(final BankPayTempDTO dto) throws PersistenceException{
		executeUpdateStatement(_coreUpdate, dto.getCommentPay(), dto.getParamId(), dto.getDocumentNumber(), dto.getSubscriberId(), dto.getParamAmount(), dto.getPaymentId(), dto.getErrorBank(), dto.getStatus(), dto.getId());
	}
	
	public final void updateBankPayTempStatus(final BankPayTempDTO dto) throws PersistenceException{
		executeUpdateStatement(_coreUpdateStatus, dto.getStatus(), dto.getId());
	}
}
