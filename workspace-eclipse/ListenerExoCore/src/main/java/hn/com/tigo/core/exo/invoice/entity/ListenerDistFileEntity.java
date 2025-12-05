package hn.com.tigo.core.exo.invoice.entity;

import hn.com.tigo.core.exo.invoice.dto.ListenerDistFileDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ListenerDistFileEntity extends EntityBase<ListenerDistFileDTO> {
	private String _coreSelect;
	private String _coreSelectResume;
	private String _coreSelectNotify;
	private String _coreInsert;
	private String _coreUpdate;
	private String _coreUpdateNotify;

	public ListenerDistFileEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT * FROM LISTENER_DIST_FILE WHERE ID_PROCESS_FILE = ? AND ID_DIST in (<ID_DIST>) AND STATUS = 0 AND TRUNC(TO_DATE(PROCESS_DATE, 'dd-MM-yyyy')) <= TRUNC(TO_DATE(SYSDATE, 'dd-MM-yyyy')) AND ROWNUM < 501";
		_coreSelectResume = "SELECT * FROM LISTENER_DIST_FILE WHERE ID_PROCESS_FILE = ? AND ID_DIST in (<ID_DIST>) AND STATUS = 0 AND RESUME = 1 AND TRUNC(TO_DATE(PROCESS_DATE, 'dd-MM-yyyy')) <= TRUNC(TO_DATE(SYSDATE, 'dd-MM-yyyy')) AND ROWNUM < 501";
		_coreSelectNotify = "SELECT * FROM LISTENER_DIST_FILE WHERE ID_PROCESS_FILE = ? AND NOTIFY_STATUS = 0 AND STATUS = 1 AND ROWNUM < 1001";
		_coreInsert = "INSERT INTO LISTENER_DIST_FILE (ID_PROCESS_FILE,ID_DIST,DATE_INIT,DATE_END,FILE_NAME,ERROR,PROCESS_DATE,CREATED_DATE, STATUS, XML, CUSTCODE, INVOICEID, PRIMARYIDENTITY, UNIFIED) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";
		_coreUpdate = "UPDATE LISTENER_DIST_FILE SET DATE_INIT = ?, DATE_END = ?, STATUS = ?, ERROR = ?, SUBTOTAL = ?, TOTAL = ?, NOTIFY_JSON = ? WHERE ID = ? ";
		_coreUpdateNotify = "UPDATE LISTENER_DIST_FILE SET NOTIFY_STATUS = 1 WHERE ID = ? ";
	}

	@Override
	protected final ArrayList<ListenerDistFileDTO> fillList(ResultSet result) throws PersistenceException {
		ListenerDistFileDTO dto;
		ArrayList<ListenerDistFileDTO> lista = new ArrayList<ListenerDistFileDTO>();
		try {
			while(result.next()){
				dto = new ListenerDistFileDTO();
				dto.setId(result.getLong("ID"));
				dto.setIdProcessFile(result.getLong("ID_PROCESS_FILE"));
				dto.setIdDist(result.getLong("ID_DIST"));
				dto.setDateInit(result.getDate("DATE_INIT"));
				dto.setDateEnd(result.getDate("DATE_END"));
				dto.setFileName(result.getString("FILE_NAME"));
				dto.setStatus(result.getLong("STATUS"));
				dto.setError(result.getString("ERROR"));
				dto.setCreatedDate(result.getDate("CREATED_DATE"));
				dto.setProcessDate(result.getDate("PROCESS_DATE"));
				dto.setXml(result.getString("XML"));
				dto.setSubTotal(result.getString("SUBTOTAL"));
				dto.setTotal(result.getString("TOTAL"));
				dto.setNotifyStatus(result.getLong("NOTIFY_STATUS"));
				dto.setNotifyJson(result.getString("NOTIFY_JSON"));
				dto.setUnified(result.getLong("UNIFIED"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}
	
	public final List<ListenerDistFileDTO> getListDistFile(final long idDist, final int thread) throws PersistenceException {
		String sql = _coreSelect;
		if(thread==0) {
			sql = sql.replace("<ID_DIST>", "1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20");
			return executeSelectStatement(sql, idDist);
		}else {
			sql = sql.replace("<ID_DIST>", String.valueOf(thread));
			return executeSelectStatement(sql, idDist);
		}
		
	}
	
	public final List<ListenerDistFileDTO> getListDistFileResume(final long idDist, final int thread) throws PersistenceException {
		String sql = _coreSelectResume;
		if(thread==0) {
			sql = sql.replace("<ID_DIST>", "1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20");
			return executeSelectStatement(sql, idDist);
		}else {
			sql = sql.replace("<ID_DIST>", String.valueOf(thread));
			return executeSelectStatement(sql, idDist);
		}
		
	}
	
	public final List<ListenerDistFileDTO> getListDistFileNotify(final long idProcess) throws PersistenceException {
		return executeSelectStatement(_coreSelectNotify, idProcess);
	}

	public final void updateDistNotify(final long id) throws PersistenceException{
		executeUpdateStatement(_coreUpdateNotify, id);
	}
	
	public final void saveDist(final ListenerDistFileDTO dto) throws PersistenceException {
		executeInsertStatement(_coreInsert,dto.getIdProcessFile(), dto.getIdDist(), dto.getDateInit(), dto.getDateEnd(), dto.getFileName(), dto.getError(), dto.getProcessDate(), dto.getCreatedDate(), dto.getStatus(), dto.getXml(), dto.getCustCode(), dto.getInvoiceId(), dto.getPrimaryIdentity(),dto.getUnified());
	}
	
	public final void updateDist(final ListenerDistFileDTO dto, final String subTotal, final String total) throws PersistenceException{
		executeUpdateStatement(_coreUpdate, dto.getDateInit(), dto.getDateEnd(), dto.getStatus(), dto.getError(), subTotal, total, dto.getNotifyJson(), dto.getId());
	}
}