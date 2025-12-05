package hn.com.tigo.queue.entity;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.queue.dto.ImeiControlFileDTO;

/**
 * Class ImeiControlFileEntity. This class is linked to the BL_IMEI_CONTROL_FILE
 * db ASDCMMSSI table
 * 
 * @author Laurent G. Caceres
 * @since 11/08/2023
 */

public class ImeiControlFileEntity extends EntityBase<ImeiControlFileDTO> {

	private String _coreInsert;
	private String _coreUpdate;
	private String _coreExistsPhone;

	public ImeiControlFileEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);

		_coreInsert = "INSERT INTO BL_IMEI_CONTROL_FILE (TRANSACTION_ID,PHONE,IMEI,IMSI,STATUS,CREATED_DATE) VALUES (?,?,?,?,?,?)";
		_coreUpdate = "UPDATE BL_IMEI_CONTROL_FILE SET STATUS = ? WHERE PHONE =? ";
		_coreExistsPhone = "SELECT COUNT(*) FROM BL_IMEI_CONTROL_FILE WHERE PHONE = ? AND STATUS = 1";
	}

	@Override
	protected List<ImeiControlFileDTO> fillList(ResultSet resultSet) throws PersistenceException {
		ImeiControlFileDTO dto;
		ArrayList<ImeiControlFileDTO> lista = new ArrayList<ImeiControlFileDTO>();
		try {
			while (resultSet.next()) {
				dto = new ImeiControlFileDTO();
				dto.setId(resultSet.getLong("ID"));
				dto.setTransactionId(resultSet.getString("TRANSACTION_ID"));
				dto.setPhone(resultSet.getString("PHONE"));
				dto.setImei(resultSet.getString("IMEI"));
				dto.setMsisdn(resultSet.getString("IMSI"));
				dto.setStatus(resultSet.getLong("STATUS"));
				dto.setCreated(resultSet.getDate("CREATED_DATE"));

				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final void saveImeiControlFile(final String transactionId, final String phone, final String imei,
			final String imsi, final long status, final Date created) throws PersistenceException {
		executeInsertStatement(_coreInsert, transactionId, phone, imei, imsi, status, created);
	}

	public final void updateStatus(final long status, final String msisdn) throws PersistenceException {
		executeUpdateStatement(_coreUpdate, status, msisdn);
	}

	public boolean checkExistsPhone(String phone) throws PersistenceException {
		try {
			PreparedStatement statement = getConnection().prepareStatement(_coreExistsPhone);
			statement.setString(1, phone);

			ResultSet resultSet = statement.executeQuery();
			if (resultSet.next()) {
				int count = resultSet.getInt(1);
				return count > 0;
			}

			return false;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

}
