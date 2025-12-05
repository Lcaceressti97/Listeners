package hn.com.tigo.core.bank.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.bank.dto.BankFileWriteDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class BankFileWriteEntity extends EntityBase<BankFileWriteDTO> {

	private String _coreSelect;
	private String _coreInsert;
	private String _coreUpdate;
	private String _coreUpdateStatus;
	private String _coreDelete;
	
	public BankFileWriteEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT id,bank_file_id,created,status,base64,rows_complete, base64bank, base64final, filenamebank, cycleid, BASE64BANKCONSO FROM Bank_file_write ";
		_coreInsert = "INSERT INTO Bank_file_write (id,bank_file_id,created,status,base64,rows_complete, BASE64BANKCONSO, cycleid, FILENAMEPAY, UUIDINCLUEXCLU) VALUES (?,?,?,?,?,?,?,?,?,?) ";
		_coreUpdate = "UPDATE Bank_file_write SET status = ?, base64final = ?, error_file = ? WHERE id = ?";
		_coreUpdateStatus = "UPDATE Bank_file_write SET status = ? WHERE id = ?";
		_coreDelete = "DELETE FROM Bank_file_write WHERE id = ?";
	}

	@Override
	protected final ArrayList<BankFileWriteDTO> fillList(ResultSet result) throws PersistenceException {
		BankFileWriteDTO dto;
		ArrayList<BankFileWriteDTO> lista = new ArrayList<BankFileWriteDTO>();
		try {
			while(result.next()){
				dto = new BankFileWriteDTO();
				dto.setId(result.getString("id"));
				dto.setBankFileId(result.getString("bank_file_id"));
				dto.setCreated(result.getTimestamp("created"));
				dto.setStatus(result.getLong("status"));
				dto.setBase64(result.getString("base64"));
				dto.setRowsComplete(result.getLong("rows_complete"));
                dto.setBase64Bank(result.getString("base64bank"));
                dto.setBase64Final(result.getString("base64final"));
                dto.setFileNameBank(result.getString("filenamebank"));
                dto.setCycleId(result.getString("cycleid"));
                dto.setBase64BankConso(result.getString("BASE64BANKCONSO"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}

	public final List<BankFileWriteDTO> selectBankFileWrite(final long status) throws PersistenceException {
		String sql = _coreSelect + " where status = ?";
		return executeSelectStatement(sql, status);
	}

	public final BankFileWriteDTO selectById(final String id) throws PersistenceException {
		String sql = _coreSelect + " where cycleid=?";
		List<BankFileWriteDTO> tempDTO= executeSelectStatement(sql, id);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
	}

	public final List<BankFileWriteDTO> getAll() throws PersistenceException {
		return executeSelectStatement(_coreSelect);
	}

	public final void insertBankFileWrite(final BankFileWriteDTO dto) throws PersistenceException {
		executeInsertStatement(_coreInsert, dto.getId(),dto.getBankFileId(),dto.getCreated(),dto.getStatus(),dto.getBase64(),dto.getRowsComplete(), dto.getBase64BankConso(), dto.getCycleId(), dto.getFileNamePay(), dto.getUuidIncluExclu());
	}

	public final void updateBankFileWrite(final long status, final String base64Final, final String error, final String id) throws PersistenceException{
		executeUpdateStatement(_coreUpdate, status, base64Final, error, id);
	}
	
	public final void updateBankFileWriteStatus(final long status, final String id) throws PersistenceException{
		executeUpdateStatement(_coreUpdateStatus, status, id);
	}

	public final void deleteBank_file_write(final BankFileWriteDTO dto) throws PersistenceException {
		executeUpdateStatement(_coreDelete, dto.getId());
	}

}
