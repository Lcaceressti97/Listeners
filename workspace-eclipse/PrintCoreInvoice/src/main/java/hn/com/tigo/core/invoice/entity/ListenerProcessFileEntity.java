package hn.com.tigo.core.invoice.entity;

import hn.com.tigo.core.invoice.dto.ListenerProcessFileDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class ListenerProcessFileEntity extends EntityBase<ListenerProcessFileDTO> {
	private String _coreSelect;
	private String _coreSelectById;
	private String _coreSelectByCycle;
	private String _coreSelectByIdExo;
	private String _coreSelectResume;
	private String _coreInsert;
	private String _coreUpdate;
	private String _coreUpdateResume;
	private String _coreUpdateNotify;
	private String _coreSelectByCycleExo;
	public ListenerProcessFileEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT * FROM LISTENER_PROCESS_FILE WHERE STATUS = ? AND TRUNC(TO_DATE(PROCESS_DATE, 'dd-MM-yyyy')) <= TRUNC(TO_DATE(SYSDATE, 'dd-MM-yyyy')) AND ROWNUM = 1";
		_coreSelectById = "SELECT * FROM LISTENER_PROCESS_FILE WHERE STATUS >= 4 AND ID = ? ";
		_coreSelectByCycle = "SELECT * FROM LISTENER_PROCESS_FILE WHERE STATUS >= 4 AND CYCLE = ? AND AUTOMATIC_PROCESS = 0 ";
		_coreSelectByIdExo = "SELECT * FROM LISTENER_PROCESS_FILE_EXO WHERE STATUS >= 4 AND STATUS<>100 AND ID = ? ";
		_coreSelectByCycleExo = "SELECT * FROM LISTENER_PROCESS_FILE_EXO WHERE STATUS >= 4 AND STATUS<>100 AND CYCLE = ? ";
		_coreSelectResume = "SELECT * FROM LISTENER_PROCESS_FILE WHERE STATUS_RESUME = ? AND TRUNC(TO_DATE(PROCESS_DATE, 'dd-MM-yyyy')) <= TRUNC(TO_DATE(SYSDATE, 'dd-MM-yyyy')) AND ROWNUM = 1";
		_coreInsert = "INSERT INTO LISTENER_PROCESS_FILE (PATH, STATUS, PROCESS_DATE,CREATED_DATE,CYCLE, COMPANY, RECURRENT) VALUES (?,?,?,?,?,?,?) ";
		_coreUpdate = "UPDATE LISTENER_PROCESS_FILE SET STATUS = ? WHERE ID = ? ";
		_coreUpdateResume = "UPDATE LISTENER_PROCESS_FILE SET DATE_INIT = ?, DATE_END = ?, STATUS_RESUME = ?, COUNT_FILES = ? WHERE ID = ? ";
		_coreUpdateNotify = "UPDATE LISTENER_PROCESS_FILE SET STATUS = 6 WHERE ID = ? ";
	}

	@Override
	protected final ArrayList<ListenerProcessFileDTO> fillList(ResultSet result) throws PersistenceException {
		ListenerProcessFileDTO dto;
		ArrayList<ListenerProcessFileDTO> lista = new ArrayList<ListenerProcessFileDTO>();
		try {
			while(result.next()){
				dto = new ListenerProcessFileDTO();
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
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}
	
	public final ListenerProcessFileDTO getListProcessFileById(final long id, final Boolean exo) throws PersistenceException {
		String sql;
		if(exo) {
			sql = _coreSelectByIdExo;
		}else {
			sql = _coreSelectById;
		}
		List<ListenerProcessFileDTO> tempDTO = executeSelectStatement(sql, id);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
	}
	
	public final ListenerProcessFileDTO getListProcessFileByCycle(final String cycle,final boolean isExo) throws PersistenceException {
		String sql=_coreSelectByCycle;
		if(isExo) {
			sql=_coreSelectByCycleExo;
		}
		List<ListenerProcessFileDTO> tempDTO = executeSelectStatement(sql, cycle);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
	}
	
	public final List<ListenerProcessFileDTO> getListProcessFile(final long status) throws PersistenceException {
		return executeSelectStatement(_coreSelect, status);
	}
	
	public final List<ListenerProcessFileDTO> getListProcessFileResume(final long status) throws PersistenceException {
		return executeSelectStatement(_coreSelectResume, status);
	}
	
	public final void saveProcess(final ListenerProcessFileDTO dto) throws PersistenceException {
		Calendar processDate = Calendar.getInstance();
		processDate.setTime(dto.getProcessDate());
		processDate.add(Calendar.MONTH, 1);
		executeInsertStatement(_coreInsert, dto.getPath(), dto.getStatus(), processDate.getTime(), Calendar.getInstance().getTime(), dto.getCycle(), dto.getCompany(), dto.getRecurrent());
	}

	public final void updateProcess(final long status, final long id) throws PersistenceException{
		executeUpdateStatement(_coreUpdate, status, id);
	}
	
	public final void updateProcessResume(final ListenerProcessFileDTO dto) throws PersistenceException{
		executeUpdateStatement(_coreUpdateResume, dto.getDateInit(), dto.getDateEnd(), dto.getStatus(), dto.getCountFiles(), dto.getId());
	}
	
	public final void updateProcessNotify(final long id) throws PersistenceException{
		executeUpdateStatement(_coreUpdateNotify, id);
	}
	

}