package hn.com.tigo.core.bank.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.bank.dto.PendingFtpFileDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class PendingFtpFileEntity extends EntityBase<PendingFtpFileDTO> {

	private String _coreSelect;
	private String _coreInsert;
	private String _coreUpdate;
	private String _coreDelete;
	
	public PendingFtpFileEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT uuid,filename,path,status,created FROM Pending_ftp_file where status = 0 ";
		_coreInsert = "INSERT INTO Pending_ftp_file (filename,path,status,created) VALUES (?,?,?,?) ";
		_coreUpdate = "UPDATE Pending_ftp_file SET status = ?, error_file = ? WHERE uuid = ?";
		_coreDelete = "DELETE FROM Pending_ftp_file WHERE uuid = ?";
	}

	@Override
	protected final ArrayList<PendingFtpFileDTO> fillList(ResultSet result) throws PersistenceException {
		PendingFtpFileDTO dto;
		ArrayList<PendingFtpFileDTO> lista = new ArrayList<PendingFtpFileDTO>();
		try {
			while(result.next()){
				dto = new PendingFtpFileDTO();
				dto.setUuid(result.getString("uuid"));
				dto.setFilename(result.getString("filename"));
				dto.setPath(result.getString("path"));
				dto.setStatus(result.getLong("status"));
				dto.setCreated(result.getTimestamp("created"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}

	public final List<PendingFtpFileDTO> selectPending_ftp_file(final String uuid) throws PersistenceException {
		String sql = _coreSelect + " where uuid=?";
		return executeSelectStatement(sql, uuid);
	}

	public final PendingFtpFileDTO selectByUuid(final String uuid) throws PersistenceException {
		String sql = _coreSelect + " where uuid=?";
		List<PendingFtpFileDTO> tempDTO= executeSelectStatement(sql, uuid);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
	}

	public final List<PendingFtpFileDTO> getAll() throws PersistenceException {
		return executeSelectStatement(_coreSelect);
	}

	public final void insertPending_ftp_file(final PendingFtpFileDTO dto) throws PersistenceException {
		executeInsertStatement(_coreInsert,dto.getFilename(),dto.getPath(),dto.getStatus(),dto.getCreated());
	}

	public final void updatePendingFtpFile(final long status, final String error, final String uuid) throws PersistenceException{
		executeUpdateStatement(_coreUpdate,status, error, uuid);
	}

	public final void deletePending_ftp_file(final PendingFtpFileDTO dto) throws PersistenceException {
		executeUpdateStatement(_coreDelete, dto.getUuid());
	}

}
