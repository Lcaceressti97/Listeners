package hn.com.tigo.core.exo.invoice.entity;

import hn.com.tigo.core.exo.invoice.dto.ListenerProcessFileExoDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class ListenerProcessFileExoEntity extends EntityBase<ListenerProcessFileExoDTO> {
	private String _coreSelect;
	private String _coreSelectResume;
	private String _coreInsert;
	private String _coreUpdate;
	private String _coreUpdateResume;
	private String _coreUpdateNotify;
	public ListenerProcessFileExoEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT * FROM LISTENER_PROCESS_FILE_EXO WHERE STATUS = ? AND TRUNC(TO_DATE(PROCESS_DATE, 'dd-MM-yyyy')) <= TRUNC(TO_DATE(SYSDATE, 'dd-MM-yyyy')) AND ROWNUM = 1";
		_coreSelectResume = "SELECT * FROM LISTENER_PROCESS_FILE_EXO WHERE STATUS_RESUME = ? AND TRUNC(TO_DATE(PROCESS_DATE, 'dd-MM-yyyy')) <= TRUNC(TO_DATE(SYSDATE, 'dd-MM-yyyy')) AND ROWNUM = 1";
		_coreInsert = "INSERT INTO LISTENER_PROCESS_FILE_EXO (PATH, STATUS, PROCESS_DATE,CREATED_DATE,CYCLE, COMPANY, RECURRENT) VALUES (?,?,?,?,?,?,?) ";
		_coreUpdate = "UPDATE LISTENER_PROCESS_FILE_EXO SET DATE_INIT = ?, DATE_END = ?, STATUS = ?, COUNT_FILES = ? WHERE ID = ? ";
		_coreUpdateResume = "UPDATE LISTENER_PROCESS_FILE_EXO SET DATE_INIT = ?, DATE_END = ?, STATUS_RESUME = ?, COUNT_FILES = ? WHERE ID = ? ";
		_coreUpdateNotify = "UPDATE LISTENER_PROCESS_FILE_EXO SET STATUS = 8 WHERE ID = ? ";
	}

	@Override
	protected final ArrayList<ListenerProcessFileExoDTO> fillList(ResultSet result) throws PersistenceException {
		ListenerProcessFileExoDTO dto;
		ArrayList<ListenerProcessFileExoDTO> lista = new ArrayList<ListenerProcessFileExoDTO>();
		try {
			while(result.next()){
				dto = new ListenerProcessFileExoDTO();
				dto.setId(result.getLong("ID"));
				dto.setDateInit(result.getDate("DATE_INIT"));
				dto.setDateEnd(result.getDate("DATE_END"));
				dto.setPath(result.getString("PATH"));
				dto.setStatus(result.getLong("STATUS"));
				dto.setCreatedDate(result.getDate("CREATED_DATE"));
				dto.setProcessDate(result.getDate("PROCESS_DATE"));
				dto.setCycle(result.getString("CYCLE"));
				dto.setCompany(result.getString("COMPANY"));
				dto.setRecurrent(result.getLong("RECURRENT"));
				dto.setCountFiles(result.getLong("COUNT_FILES"));
				dto.setAutomaticProcess(result.getLong("AUTOMATIC_PROCESS"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}
	
	public final ListenerProcessFileExoDTO getListProcessFileById(final long id) throws PersistenceException {
		String sql = "SELECT * FROM LISTENER_PROCESS_FILE_EXO WHERE id = ?";
		List<ListenerProcessFileExoDTO> tempDTO= executeSelectStatement(sql, id);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
	}
	
	public final List<ListenerProcessFileExoDTO> getListProcessFile(final long status) throws PersistenceException {
		return executeSelectStatement(_coreSelect, status);
	}
	
	public final List<ListenerProcessFileExoDTO> getListProcessFileResume(final long status) throws PersistenceException {
		return executeSelectStatement(_coreSelectResume, status);
	}
	
	public final void saveProcess(final ListenerProcessFileExoDTO dto) throws PersistenceException {
		Calendar processDate = Calendar.getInstance();
		processDate.setTime(dto.getProcessDate());
		processDate.add(Calendar.MONTH, 1);
		executeInsertStatement(_coreInsert, dto.getPath(), dto.getStatus(), processDate.getTime(), Calendar.getInstance().getTime(), dto.getCycle(), dto.getCompany(), dto.getRecurrent());
	}

	public final void updateProcess(final ListenerProcessFileExoDTO dto) throws PersistenceException{
		executeUpdateStatement(_coreUpdate, dto.getDateInit(), dto.getDateEnd(), dto.getStatus(), dto.getCountFiles(), dto.getId());
	}
	
	public final void updateProcessResume(final ListenerProcessFileExoDTO dto) throws PersistenceException{
		executeUpdateStatement(_coreUpdateResume, dto.getDateInit(), dto.getDateEnd(), dto.getStatus(), dto.getCountFiles(), dto.getId());
	}
	
	public final void updateProcessNotify(final long id) throws PersistenceException{
		executeUpdateStatement(_coreUpdateNotify, id);
	}
	

}