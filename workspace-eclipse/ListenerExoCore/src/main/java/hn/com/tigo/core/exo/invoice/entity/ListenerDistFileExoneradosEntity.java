package hn.com.tigo.core.exo.invoice.entity;

import hn.com.tigo.core.exo.invoice.dto.ListenerDistFileExoneradosDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class ListenerDistFileExoneradosEntity extends EntityBase<ListenerDistFileExoneradosDTO> {
	private String _coreSelect;
	private String _coreSelectAll;
	private String _coreSelectNotNull;
	private String _coreSelectResume;
	private String _coreSelectNotify;
	private String _coreInsert;
	private String _coreUpdate;
	private String _coreUpdateDei;
	private String _coreUpdateNotify;
	private boolean xmlConsult = true;

	public ListenerDistFileExoneradosEntity(final SessionBase sessionBase)throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT * FROM LISTENER_DIST_FILE_EXONERADOS WHERE ID_PROCESS_FILE = ? AND ID_DIST in (<ID_DIST>) AND STATUS = 0 AND IDREFERENCE IS NULL AND TRUNC(TO_DATE(PROCESS_DATE, 'dd-MM-yyyy')) <= TRUNC(TO_DATE(SYSDATE, 'dd-MM-yyyy')) AND ROWNUM < 501";
		_coreSelectAll = "SELECT * FROM LISTENER_DIST_FILE_EXONERADOS WHERE ID_PROCESS_FILE = ? AND ID_DIST in (<ID_DIST>) AND STATUS = 0 AND TRUNC(TO_DATE(PROCESS_DATE, 'dd-MM-yyyy')) <= TRUNC(TO_DATE(SYSDATE, 'dd-MM-yyyy')) AND ROWNUM < 501";
		_coreSelectResume = "SELECT * FROM LISTENER_DIST_FILE_EXONERADOS WHERE ID_PROCESS_FILE = ? AND ID_DIST in (<ID_DIST>) AND STATUS = 0 AND RESUME = 1 AND TRUNC(TO_DATE(PROCESS_DATE, 'dd-MM-yyyy')) <= TRUNC(TO_DATE(SYSDATE, 'dd-MM-yyyy')) AND ROWNUM < 501";
		_coreSelectNotNull = "SELECT * FROM LISTENER_DIST_FILE_EXONERADOS WHERE ID_PROCESS_FILE = ? AND ID_DIST in (<ID_DIST>) AND STATUS = 0 AND IDREFERENCE IS NOT NULL AND TRUNC(TO_DATE(PROCESS_DATE, 'dd-MM-yyyy')) <= TRUNC(TO_DATE(SYSDATE, 'dd-MM-yyyy')) AND ROWNUM < 501";
		_coreSelectNotify = "SELECT * FROM LISTENER_DIST_FILE_EXONERADOS WHERE ID_PROCESS_FILE = ? AND ID_DIST in (<ID_DIST>) AND NOTIFY_STATUS = 0 AND STATUS = 1 AND ROWNUM < 1001";
		_coreInsert = "INSERT INTO LISTENER_DIST_FILE_EXONERADOS (ID_PROCESS_FILE,ID_DIST,DATE_INIT,DATE_END,FILE_NAME,ERROR,PROCESS_DATE,CREATED_DATE, STATUS, XML, CUSTCODE, INVOICEID, PRIMARYIDENTITY, UNIFIED, ROUTE_ID, ACCOUNT_CATEGORY, ACCOUNT_INFO_1, ACCOUNT_INFO_2, ACCOUNT_INFO_3, ACCOUNT_INFO_4, ACCOUNT_INFO_5, SUBS_COUNT) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ";
		_coreUpdate = "UPDATE LISTENER_DIST_FILE_EXONERADOS SET DATE_INIT = ?, DATE_END = ?, STATUS = ?, ERROR = ?, SUBTOTAL = ?, TOTAL = ?, NOTIFY_JSON = ?, IDREFERENCE = ?, DATEADD = ?, TAX = ?, DATECBS = ? WHERE ID = ? ";
		_coreUpdateDei = "UPDATE LISTENER_DIST_FILE_EXONERADOS SET DATE_INIT = ?, DATE_END = ?, STATUS = ?, ERROR = ?, NOTIFY_JSON = ? WHERE ID = ? ";
		_coreUpdateNotify = "UPDATE LISTENER_DIST_FILE_EXONERADOS SET NOTIFY_STATUS = ? WHERE ID = ? ";
	}

	@Override
	protected final ArrayList<ListenerDistFileExoneradosDTO> fillList(ResultSet result) throws PersistenceException {
		ListenerDistFileExoneradosDTO dto;
		ArrayList<ListenerDistFileExoneradosDTO> lista = new ArrayList<ListenerDistFileExoneradosDTO>();
		try {
			while(result.next()){
				dto = new ListenerDistFileExoneradosDTO();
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
				if(xmlConsult) {
					dto.setXml(result.getString("XML"));
				}
				dto.setSubTotal(result.getString("SUBTOTAL"));
				dto.setTotal(result.getString("TOTAL"));
				dto.setNotifyStatus(result.getLong("NOTIFY_STATUS"));
				dto.setNotifyJson(result.getString("NOTIFY_JSON"));
				dto.setUnified(result.getLong("UNIFIED"));
				dto.setNotifyPrint(result.getLong("NOTIFY_PRINT"));
				dto.setIdReference(result.getString("IDREFERENCE"));
				dto.setTax(result.getString("TAX"));
				dto.setDateAdd(result.getDate("DATEADD"));
				dto.setTax(result.getString("tax"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL,e);
		}
	}
	
	public final List<ListenerDistFileExoneradosDTO> getListDistFile(final long idDist, final int thread) throws PersistenceException {
		String sql = _coreSelect;
		if(thread==0) {
			sql = sql.replace("<ID_DIST>", "1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20");
			return executeSelectStatement(sql, idDist);
		}else {
			sql = sql.replace("<ID_DIST>", String.valueOf(thread));
			return executeSelectStatement(sql, idDist);
		}
		
	}
	
	public final List<ListenerDistFileExoneradosDTO> getListDistFileAll(final long idDist, final int thread) throws PersistenceException {
		String sql = _coreSelectAll;
		if(thread==0) {
			sql = sql.replace("<ID_DIST>", "1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20");
			return executeSelectStatement(sql, idDist);
		}else {
			sql = sql.replace("<ID_DIST>", String.valueOf(thread));
			return executeSelectStatement(sql, idDist);
		}
		
	}
	
	public final List<ListenerDistFileExoneradosDTO> getListDistFilNotNull(final long idDist, final int thread) throws PersistenceException {
		String sql = _coreSelectNotNull;
		if(thread==0) {
			sql = sql.replace("<ID_DIST>", "1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20");
			return executeSelectStatement(sql, idDist);
		}else {
			sql = sql.replace("<ID_DIST>", String.valueOf(thread));
			return executeSelectStatement(sql, idDist);
		}
		
	}
	
	public final List<ListenerDistFileExoneradosDTO> getListDistFileResume(final long idDist, final int thread) throws PersistenceException {
		String sql = _coreSelectResume;
		if(thread==0) {
			sql = sql.replace("<ID_DIST>", "1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20");
			return executeSelectStatement(sql, idDist);
		}else {
			sql = sql.replace("<ID_DIST>", String.valueOf(thread));
			return executeSelectStatement(sql, idDist);
		}
		
	}
	
	public final List<ListenerDistFileExoneradosDTO> getListDistFileNotify(final long idProcess, final int thread) throws PersistenceException {
		xmlConsult = false;
		String sql = _coreSelectNotify;
		if(thread==0) {
			sql = sql.replace("<ID_DIST>", "1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20");
			return executeSelectStatement(sql, idProcess);
		}else {
			sql = sql.replace("<ID_DIST>", String.valueOf(thread));
			return executeSelectStatement(sql, idProcess);
		}
	}

	public final void updateDistNotify(final long id, final int status) throws PersistenceException{
		executeUpdateStatement(_coreUpdateNotify, status, id);
	}
	
	public final void saveDist(final ListenerDistFileExoneradosDTO dto) throws PersistenceException {
		executeInsertStatement(_coreInsert,dto.getIdProcessFile(), dto.getIdDist(), dto.getDateInit(), dto.getDateEnd(), dto.getFileName(), dto.getError(), dto.getProcessDate(), 
				Calendar.getInstance().getTime(), dto.getStatus(), dto.getXml(), dto.getCustCode(), dto.getInvoiceId(), dto.getPrimaryIdentity(),dto.getUnified(), dto.getRouteId(), 
				dto.getAccountCategory(), dto.getAccountInfo1(), dto.getAccountInfo2(), dto.getAccountInfo3(), dto.getAccountInfo4(), dto.getAccountInfo5(),
				dto.getSubsCount());
	}
	
	public final void updateDist(final ListenerDistFileExoneradosDTO dto, final String subTotal, final String total, final String tax, final Date dateCbs) throws PersistenceException{
		executeUpdateStatement(_coreUpdate, dto.getDateInit(), dto.getDateEnd(), dto.getStatus(), dto.getError(), subTotal, total, dto.getNotifyJson(), dto.getIdReference(), dto.getDateAdd(), tax, dateCbs, dto.getId());
	}
	
	public final void updateDistDei(final ListenerDistFileExoneradosDTO dto) throws PersistenceException{
		executeUpdateStatement(_coreUpdateDei, dto.getDateInit(), dto.getDateEnd(), dto.getStatus(), dto.getError(), dto.getNotifyJson(), dto.getId());
	}
}