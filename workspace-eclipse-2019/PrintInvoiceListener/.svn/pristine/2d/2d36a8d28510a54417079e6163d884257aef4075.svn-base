package hn.com.tigo.printInvoice.entity;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.printInvoice.dto.ListenerDistFileDTO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * this class is linked to the table LISTENER_DIST_FILE db INVOICE_CONFIG Class
 * ListenerDistFileEntity.
 *
 * @author Kerim Fortin
 * @since 26/6/2020
 */
public class ListenerDistFileEntity extends EntityBase<ListenerDistFileDTO> {

    private String _coreSelect;
    private String _coreSelectRe;
    private String _coreSelectCustType;
    private String _coreSelectExoCustType;
    private String _coreSelectReCustType;
    private String _coreSelectExoReCustType;
    private String _coreSelectExo;
    private String _coreSelectReExo;
    private String _coreSelectCoorp;
    private String _coreSelectCoorpRe;
    private String _coreSelectCoorp2;
    private String _coreSelectCoorpRe2;
    private String _coreInsert;
    private String _coreUpdate;
    private String _coreUpdateCanceled;
    private String _coreUpdateRe;
    private String _coreUpdateExo;
    private String _coreUpdateReExo;
    private String _coreUpdateStatus;
    private String _coreUpAllDistStatus;
    private String __coreUpdateNormalNotify;
    private String __coreUpdateExoNotify;
    private String _coreSelectCoorp2Exo;

    public ListenerDistFileEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreUpAllDistStatus="CALL SP_SET_NO_PRINTING(?,?,?,?,?,?,?)";
        __coreUpdateNormalNotify="UPDATE INVOICE_NOTIFY_STATUS SET STATUS_PRINT=?, ERROR_PRINT=? WHERE ID=?";
        __coreUpdateExoNotify="UPDATE INVOICE_NOTIFY_STATUS_EXO SET STATUS_PRINT=?, ERROR_PRINT=? WHERE ID=?";
        _coreSelect = "SELECT row_number() OVER (ORDER BY NAME ASC) line_number,LISTENER_DIST_FILE.ID_PROCESS_FILE,LISTENER_DIST_FILE.PRIMARYIDENTITY,PAG_NUM,LISTENER_DIST_FILE.STATUS,LISTENER_DIST_FILE.ID,INVOICE_LIST.ACCTCODE, INVOICE_LIST.NAME,INVOICE_LIST.UUID,LISTENER_DIST_FILE.ROUTE_ID,LISTENER_DIST_FILE.NOTIFY_PRINT,LISTENER_DIST_FILE.ACCOUNT_CATEGORY,LISTENER_DIST_FILE.DEPARTAMENTO,LISTENER_DIST_FILE.MUNICIPIO,INVOICE_LIST.ADDRESS, LISTENER_DIST_FILE.ACCOUNT_INFO_5 FROM LISTENER_DIST_FILE JOIN INVOICE_LIST ON(LISTENER_DIST_FILE.ID=INVOICE_LIST.IDPROCESS) "
        	+ "WHERE LISTENER_DIST_FILE.ID_PROCESS_FILE = ? AND INVOICE_LIST.BILLINGCYCLEID = <CYCLE> AND LISTENER_DIST_FILE.STATUS = 1 AND LISTENER_DIST_FILE.NOTIFY_PRINT=0 AND LISTENER_DIST_FILE.ROUTE_ID IN (<ROUTE_ID>) AND LISTENER_DIST_FILE.ACCOUNT_CATEGORY = ?";
       
        _coreSelectCoorp = "SELECT * FROM (SELECT row_number() OVER (ORDER BY NAME ASC) line_number,LISTENER_DIST_FILE.ID_PROCESS_FILE,LISTENER_DIST_FILE.PRIMARYIDENTITY,PAG_NUM,LISTENER_DIST_FILE.STATUS,LISTENER_DIST_FILE.ID,INVOICE_LIST.ACCTCODE, INVOICE_LIST.NAME,INVOICE_LIST.UUID,LISTENER_DIST_FILE.ROUTE_ID,LISTENER_DIST_FILE.NOTIFY_PRINT,LISTENER_DIST_FILE.ACCOUNT_CATEGORY,DEPARTAMENTO,MUNICIPIO,INVOICE_LIST.ADDRESS, LISTENER_DIST_FILE.ACCOUNT_INFO_5 FROM LISTENER_DIST_FILE JOIN INVOICE_LIST ON(LISTENER_DIST_FILE.ID=INVOICE_LIST.IDPROCESS)  "
        	+ "WHERE ID_DIST in (<ID_DIST>) AND LISTENER_DIST_FILE.STATUS = 1 AND ROUTE_ID IN (<ROUTE_ID>) ";
        
        
        _coreSelectRe = "SELECT row_number() OVER (ORDER BY NAME ASC) line_number,LISTENER_DIST_FILE.ID_PROCESS_FILE,LISTENER_DIST_FILE.PRIMARYIDENTITY,PAG_NUM_RE AS PAG_NUM,LISTENER_DIST_FILE.STATUS,LISTENER_DIST_FILE.ID,INVOICE_LIST.ACCTCODE, INVOICE_LIST.NAME,INVOICE_LIST.UUID,LISTENER_DIST_FILE.ROUTE_ID,LISTENER_DIST_FILE.NOTIFY_PRINT,LISTENER_DIST_FILE.ACCOUNT_CATEGORY,LISTENER_DIST_FILE.DEPARTAMENTO,LISTENER_DIST_FILE.MUNICIPIO,INVOICE_LIST.ADDRESS, LISTENER_DIST_FILE.ACCOUNT_INFO_5 FROM LISTENER_DIST_FILE JOIN INVOICE_LIST ON(LISTENER_DIST_FILE.ID=INVOICE_LIST.IDPROCESS)  "
        	+ "WHERE LISTENER_DIST_FILE.ID_PROCESS_FILE = ? AND INVOICE_LIST.BILLINGCYCLEID = <CYCLE> AND LISTENER_DIST_FILE.STATUS = 1 AND LISTENER_DIST_FILE.NOTIFY_PRINT_RE=0 AND LISTENER_DIST_FILE.ROUTE_ID IN (<ROUTE_ID>) AND LISTENER_DIST_FILE.ACCOUNT_CATEGORY = ?";
        _coreSelectCoorpRe = "SELECT * FROM (SELECT row_number() OVER (ORDER BY NAME ASC) line_number,LISTENER_DIST_FILE.ID_PROCESS_FILE,PAG_NUM_RE AS PAG_NUM,LISTENER_DIST_FILE.STATUS,LISTENER_DIST_FILE.ID,INVOICE_LIST.ACCTCODE, INVOICE_LIST.NAME,INVOICE_LIST.UUID,LISTENER_DIST_FILE.ROUTE_ID,LISTENER_DIST_FILE.NOTIFY_PRINT,LISTENER_DIST_FILE.ACCOUNT_CATEGORY,LISTENER_DIST_FILE.DEPARTAMENTO,LISTENER_DIST_FILE.MUNICIPIO,INVOICE_LIST.ADDRESS, LISTENER_DIST_FILE.ACCOUNT_INFO_5 FROM LISTENER_DIST_FILE JOIN INVOICE_LIST ON(LISTENER_DIST_FILE.ID=INVOICE_LIST.IDPROCESS)  "
            	+ "WHERE ID_DIST in (<ID_DIST>) AND LISTENER_DIST_FILE.STATUS = 1 AND NOTIFY_PRINT_RE=0 AND ROUTE_ID IN (<ROUTE_ID>)  ";
        
        // LLEVA EL XML
        _coreSelectCoorp2 = "SELECT LISTENER_DIST_FILE.ID_PROCESS_FILE,LISTENER_DIST_FILE.PRIMARYIDENTITY,PAG_NUM,LISTENER_DIST_FILE.STATUS,LISTENER_DIST_FILE.ID,INVOICE_LIST.ACCTCODE, INVOICE_LIST.NAME,INVOICE_LIST.UUID,LISTENER_DIST_FILE.ROUTE_ID,LISTENER_DIST_FILE.NOTIFY_PRINT,LISTENER_DIST_FILE.ACCOUNT_CATEGORY,LISTENER_DIST_FILE.DEPARTAMENTO,LISTENER_DIST_FILE.MUNICIPIO,INVOICE_LIST.ADDRESS,LISTENER_DIST_FILE.XML, LISTENER_DIST_FILE.ACCOUNT_INFO_5 FROM LISTENER_DIST_FILE JOIN INVOICE_LIST ON(LISTENER_DIST_FILE.ID=INVOICE_LIST.IDPROCESS)  "
            	+ "WHERE LISTENER_DIST_FILE.STATUS = 1 AND INVOICE_LIST.ACCTCODE=? AND INVOICE_LIST.BILLINGCYCLEID=? ";
        
        // LLEVA EL XML
        _coreSelectCoorpRe2 = "SELECT LISTENER_DIST_FILE.ID_PROCESS_FILE,LISTENER_DIST_FILE.PRIMARYIDENTITY,PAG_NUM_RE AS PAG_NUM,LISTENER_DIST_FILE.STATUS,LISTENER_DIST_FILE.ID,INVOICE_LIST.ACCTCODE, INVOICE_LIST.NAME,INVOICE_LIST.UUID,LISTENER_DIST_FILE.ROUTE_ID,LISTENER_DIST_FILE.NOTIFY_PRINT,LISTENER_DIST_FILE.ACCOUNT_CATEGORY,LISTENER_DIST_FILE.DEPARTAMENTO,LISTENER_DIST_FILE.MUNICIPIO,INVOICE_LIST.ADDRESS, LISTENER_DIST_FILE.ACCOUNT_INFO_5  FROM LISTENER_DIST_FILE JOIN INVOICE_LIST ON(LISTENER_DIST_FILE.ID=INVOICE_LIST.IDPROCESS)  "
            	+ "WHERE LISTENER_DIST_FILE.STATUS = 1 AND INVOICE_LIST.ACCTCODE=? AND INVOICE_LIST.BILLINGCYCLEID=? ";
        
        // LLEVA EL XML
        _coreSelectCoorp2Exo = "SELECT LISTENER_DIST_FILE_EXONERADOS.ID_PROCESS_FILE,LISTENER_DIST_FILE_EXONERADOS.PRIMARYIDENTITY,PAG_NUM,LISTENER_DIST_FILE_EXONERADOS.STATUS,LISTENER_DIST_FILE_EXONERADOS.ID,INVOICE_LIST.ACCTCODE, INVOICE_LIST.NAME,INVOICE_LIST.UUID,LISTENER_DIST_FILE_EXONERADOS.ROUTE_ID,LISTENER_DIST_FILE_EXONERADOS.NOTIFY_PRINT,LISTENER_DIST_FILE_EXONERADOS.ACCOUNT_CATEGORY,LISTENER_DIST_FILE_EXONERADOS.DEPARTAMENTO,LISTENER_DIST_FILE_EXONERADOS.MUNICIPIO,INVOICE_LIST.ADDRESS,LISTENER_DIST_FILE_EXONERADOS.XML, LISTENER_DIST_FILE_EXONERADOS.ACCOUNT_INFO_5 FROM LISTENER_DIST_FILE_EXONERADOS JOIN INVOICE_LIST ON(LISTENER_DIST_FILE_EXONERADOS.ID=INVOICE_LIST.IDPROCESS) "
        		+ "WHERE LISTENER_DIST_FILE_EXONERADOS.STATUS = 1 AND INVOICE_LIST.ACCTCODE=? AND INVOICE_LIST.BILLINGCYCLEID=? ";
        
        _coreSelectExo = "SELECT row_number() OVER (ORDER BY NAME ASC) line_number,LISTENER_DIST_FILE_EXONERADOS.ID_PROCESS_FILE,LISTENER_DIST_FILE_EXONERADOS.PRIMARYIDENTITY,PAG_NUM,LISTENER_DIST_FILE_EXONERADOS.STATUS,LISTENER_DIST_FILE_EXONERADOS.ID,INVOICE_LIST.ACCTCODE, INVOICE_LIST.NAME,INVOICE_LIST.UUID,LISTENER_DIST_FILE_EXONERADOS.ROUTE_ID,LISTENER_DIST_FILE_EXONERADOS.NOTIFY_PRINT,LISTENER_DIST_FILE_EXONERADOS.ACCOUNT_CATEGORY,LISTENER_DIST_FILE_EXONERADOS.DEPARTAMENTO,LISTENER_DIST_FILE_EXONERADOS.MUNICIPIO,INVOICE_LIST.ADDRESS, LISTENER_DIST_FILE_EXONERADOS.ACCOUNT_INFO_5 FROM LISTENER_DIST_FILE_EXONERADOS JOIN INVOICE_LIST ON(LISTENER_DIST_FILE_EXONERADOS.ID=INVOICE_LIST.IDPROCESS) "
        		+ "WHERE LISTENER_DIST_FILE_EXONERADOS.ID_PROCESS_FILE = ? AND INVOICE_LIST.BILLINGCYCLEID = <CYCLE> AND LISTENER_DIST_FILE_EXONERADOS.STATUS = 1 AND LISTENER_DIST_FILE_EXONERADOS.NOTIFY_PRINT=0 AND LISTENER_DIST_FILE_EXONERADOS.ROUTE_ID IN (<ROUTE_ID>) AND LISTENER_DIST_FILE_EXONERADOS.ACCOUNT_CATEGORY = ?";

        _coreSelectReExo = "SELECT row_number() OVER (ORDER BY NAME ASC) line_number,LISTENER_DIST_FILE_EXONERADOS.ID_PROCESS_FILE,LISTENER_DIST_FILE.PRIMARYIDENTITY,PAG_NUM_RE AS PAG_NUM,LISTENER_DIST_FILE_EXONERADOS.STATUS,LISTENER_DIST_FILE_EXONERADOS.ID,INVOICE_LIST.ACCTCODE, INVOICE_LIST.NAME,INVOICE_LIST.UUID,LISTENER_DIST_FILE_EXONERADOS.ROUTE_ID,LISTENER_DIST_FILE_EXONERADOS.NOTIFY_PRINT,LISTENER_DIST_FILE_EXONERADOS.ACCOUNT_CATEGORY,LISTENER_DIST_FILE.DEPARTAMENTO,LISTENER_DIST_FILE.MUNICIPIO,INVOICE_LIST.ADDRESS, LISTENER_DIST_FILE_EXONERADOS.ACCOUNT_INFO_5 FROM LISTENER_DIST_FILE_EXONERADOS JOIN INVOICE_LIST ON(LISTENER_DIST_FILE_EXONERADOS.ID=INVOICE_LIST.IDPROCESS) "
        		+ "WHERE LISTENER_DIST_FILE_EXONERADOS.ID_PROCESS_FILE = ? AND INVOICE_LIST.BILLINGCYCLEID = <CYCLE> AND LISTENER_DIST_FILE_EXONERADOS.STATUS = 1 AND LISTENER_DIST_FILE_EXONERADOS.NOTIFY_PRINT_RE=0 AND LISTENER_DIST_FILE_EXONERADOS.ROUTE_ID IN (<ROUTE_ID>) AND LISTENER_DIST_FILE_EXONERADOS.ACCOUNT_CATEGORY = ?";
        	        
        	
        _coreInsert = "INSERT INTO LISTENER_DIST_FILE (ID_PROCESS_FILE,ID_DIST,DATE_INIT,DATE_END,FILE_NAME,ERROR,PROCESS_DATE,CREATED_DATE, STATUS, XML, CUSTCODE, INVOICEID, PRIMARYIDENTITY) VALUES (?,?,?,?,?,?,?,sysdate,?,?,?,?,?) ";
        _coreUpdate = "UPDATE LISTENER_DIST_FILE SET NOTIFY_PRINT = ?, ERROR_PRINT = ?, FILE_NAME_DTA = ?,DEPARTAMENTO=?,MUNICIPIO=?,PAG_NUM=? WHERE ID = ? ";
        _coreUpdateCanceled = "UPDATE LISTENER_DIST_FILE SET NOTIFY_PRINT = ?, ERROR_PRINT = ?, FILE_NAME_DTA = ?,PAG_NUM=? WHERE ID = ? ";
        _coreUpdateRe = "UPDATE LISTENER_DIST_FILE SET NOTIFY_PRINT_RE = ?, ERROR_PRINT_RE = ?, FILE_NAME_DTA_RE = ?,DEPARTAMENTO=?,MUNICIPIO=?,PAG_NUM_RE=? WHERE ID = ? ";
        _coreUpdateStatus = "UPDATE LISTENER_DIST_FILE SET STATUS = ? WHERE ID = ? ";
        
        _coreUpdateExo = "UPDATE LISTENER_DIST_FILE_EXONERADOS SET NOTIFY_PRINT = ?, ERROR_PRINT = ?, FILE_NAME_DTA = ?,DEPARTAMENTO=?,MUNICIPIO=?,PAG_NUM=? WHERE ID = ? ";
        _coreUpdateReExo = "UPDATE LISTENER_DIST_FILE_EXONERADOS SET NOTIFY_PRINT_RE = ?, ERROR_PRINT_RE = ?, FILE_NAME_DTA_RE = ?,DEPARTAMENTO=?,MUNICIPIO=?,PAG_NUM_RE=? WHERE ID = ? ";
        
        _coreSelectCustType = "SELECT row_number() OVER (ORDER BY NAME ASC) line_number,LISTENER_DIST_FILE.ID_PROCESS_FILE,PAG_NUM,LISTENER_DIST_FILE.STATUS,LISTENER_DIST_FILE.ID,INVOICE_LIST.ACCTCODE,INVOICE_LIST.PRIMARYIDENTITY, INVOICE_LIST.NAME,INVOICE_LIST.UUID,LISTENER_DIST_FILE.ROUTE_ID,LISTENER_DIST_FILE.NOTIFY_PRINT,LISTENER_DIST_FILE.ACCOUNT_CATEGORY,LISTENER_DIST_FILE.DEPARTAMENTO,LISTENER_DIST_FILE.MUNICIPIO,INVOICE_LIST.ADDRESS, LISTENER_DIST_FILE.ACCOUNT_INFO_5 FROM LISTENER_DIST_FILE JOIN INVOICE_LIST ON(LISTENER_DIST_FILE.ID=INVOICE_LIST.IDPROCESS) "
            	+ "WHERE LISTENER_DIST_FILE.ID_PROCESS_FILE = ? AND INVOICE_LIST.BILLINGCYCLEID = <CYCLE> AND LISTENER_DIST_FILE.STATUS = 1 AND LISTENER_DIST_FILE.NOTIFY_PRINT=0 AND LISTENER_DIST_FILE.ROUTE_ID IN (<ROUTE_ID>) AND LISTENER_DIST_FILE.ACCOUNT_CATEGORY = ? AND INVOICE_LIST.CUSTTYPE = '<CUSTTYPE>'";
        _coreSelectExoCustType = "SELECT * FROM (SELECT row_number() OVER (ORDER BY NAME ASC) line_number,LISTENER_DIST_FILE_EXONERADOS.ID_PROCESS_FILE,PAG_NUM,LISTENER_DIST_FILE_EXONERADOS.STATUS,LISTENER_DIST_FILE_EXONERADOS.ID,INVOICE_LIST.ACCTCODE,INVOICE_LIST.PRIMARYIDENTITY, INVOICE_LIST.NAME,INVOICE_LIST.UUID,LISTENER_DIST_FILE_EXONERADOS.ROUTE_ID,LISTENER_DIST_FILE_EXONERADOS.NOTIFY_PRINT,LISTENER_DIST_FILE_EXONERADOS.ACCOUNT_CATEGORY,LISTENER_DIST_FILE_EXONERADOS.DEPARTAMENTO,LISTENER_DIST_FILE_EXONERADOS.MUNICIPIO,INVOICE_LIST.ADDRESS, LISTENER_DIST_FILE_EXONERADOS.ACCOUNT_INFO_5 FROM LISTENER_DIST_FILE_EXONERADOS JOIN INVOICE_LIST ON(LISTENER_DIST_FILE_EXONERADOS.ID=INVOICE_LIST.IDPROCESS) "
        		+ "WHERE LISTENER_DIST_FILE_EXONERADOS.ID_PROCESS_FILE = 141 AND INVOICE_LIST.BILLINGCYCLEID = <CYCLE> AND LISTENER_DIST_FILE_EXONERADOS.STATUS = 1 AND LISTENER_DIST_FILE_EXONERADOS.NOTIFY_PRINT=0 AND LISTENER_DIST_FILE_EXONERADOS.ROUTE_ID IN (<ROUTE_ID>) AND LISTENER_DIST_FILE_EXONERADOS.ACCOUNT_CATEGORY = ? AND INVOICE_LIST.CUSTTYPE = '<CUSTTYPE>') WHERE line_number BETWEEN 1 AND 1000";
        _coreSelectReCustType ="SELECT * FROM (SELECT row_number() OVER (ORDER BY NAME ASC) line_number,LISTENER_DIST_FILE.ID_PROCESS_FILE,PAG_NUM_RE,LISTENER_DIST_FILE.STATUS,LISTENER_DIST_FILE.ID,INVOICE_LIST.ACCTCODE,INVOICE_LIST.PRIMARYIDENTITY, INVOICE_LIST.NAME,INVOICE_LIST.UUID,LISTENER_DIST_FILE.ROUTE_ID,LISTENER_DIST_FILE.NOTIFY_PRINT,LISTENER_DIST_FILE.ACCOUNT_CATEGORY,LISTENER_DIST_FILE.DEPARTAMENTO,LISTENER_DIST_FILE.MUNICIPIO,INVOICE_LIST.ADDRESS, LISTENER_DIST_FILE.ACCOUNT_INFO_5 FROM LISTENER_DIST_FILE JOIN INVOICE_LIST ON(LISTENER_DIST_FILE.ID=INVOICE_LIST.IDPROCESS) "
            	+ "WHERE LISTENER_DIST_FILE.ID_PROCESS_FILE = ? AND INVOICE_LIST.BILLINGCYCLEID = <CYCLE> AND LISTENER_DIST_FILE.STATUS = 1 AND LISTENER_DIST_FILE.NOTIFY_PRINT_RE=0 AND LISTENER_DIST_FILE.ROUTE_ID IN (<ROUTE_ID>) AND LISTENER_DIST_FILE.ACCOUNT_CATEGORY = ? AND INVOICE_LIST.CUSTTYPE = '<CUSTTYPE>') WHERE line_number BETWEEN 1 AND 1000";
        _coreSelectExoReCustType ="SELECT * FROM (SELECT row_number() OVER (ORDER BY NAME ASC) line_number,LISTENER_DIST_FILE_EXONERADOS.ID_PROCESS_FILE,PAG_NUM,LISTENER_DIST_FILE_EXONERADOS.STATUS,LISTENER_DIST_FILE_EXONERADOS.ID,INVOICE_LIST.ACCTCODE,INVOICE_LIST.PRIMARYIDENTITY, INVOICE_LIST.NAME,INVOICE_LIST.UUID,LISTENER_DIST_FILE_EXONERADOS.ROUTE_ID,LISTENER_DIST_FILE_EXONERADOS.NOTIFY_PRINT,LISTENER_DIST_FILE_EXONERADOS.ACCOUNT_CATEGORY,LISTENER_DIST_FILE_EXONERADOS.DEPARTAMENTO,LISTENER_DIST_FILE_EXONERADOS.MUNICIPIO,INVOICE_LIST.ADDRESS, LISTENER_DIST_FILE_EXONERADOS.ACCOUNT_INFO_5 FROM LISTENER_DIST_FILE_EXONERADOS JOIN INVOICE_LIST ON(LISTENER_DIST_FILE_EXONERADOS.ID=INVOICE_LIST.IDPROCESS) "
        		+ "WHERE LISTENER_DIST_FILE_EXONERADOS.ID_PROCESS_FILE = 141 AND INVOICE_LIST.BILLINGCYCLEID = <CYCLE> AND LISTENER_DIST_FILE_EXONERADOS.STATUS = 1 AND LISTENER_DIST_FILE_EXONERADOS.NOTIFY_PRINT_RE=0 AND LISTENER_DIST_FILE_EXONERADOS.ROUTE_ID IN (<ROUTE_ID>) AND LISTENER_DIST_FILE_EXONERADOS.ACCOUNT_CATEGORY = ? AND INVOICE_LIST.CUSTTYPE = '<CUSTTYPE>') WHERE line_number BETWEEN 1 AND 1000";
    }

    @Override
    protected final ArrayList<ListenerDistFileDTO> fillList(ResultSet result) throws PersistenceException {
        ListenerDistFileDTO dto;
        ArrayList<ListenerDistFileDTO> lista = new ArrayList<ListenerDistFileDTO>();
        try {
            while (result.next()) {
                dto = new ListenerDistFileDTO();
                dto.setId(result.getLong("ID"));
                dto.setIdProcessFile(result.getLong("ID_PROCESS_FILE"));
                dto.setAcctCode(result.getString("ACCTCODE"));
                dto.setUuid(result.getString("UUID"));
                dto.setRouteId(result.getString("ROUTE_ID"));
                dto.setPagNum(result.getInt("PAG_NUM"));
                dto.setPrimaryIdentity(result.getString("PRIMARYIDENTITY"));
                dto.setDepto(result.getString("DEPARTAMENTO"));
                dto.setMuni(result.getString("MUNICIPIO"));
                dto.setAddress(result.getString("ADDRESS"));
                dto.setAccountInfo5(result.getString("ACCOUNT_INFO_5"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final ListenerDistFileDTO getDistFileNormalByIdTransaction(final String idTransaction) throws PersistenceException {
        String sql = _coreSelect + " WHERE UUID=?";
        List<ListenerDistFileDTO> tempDTO = executeSelectStatement(sql, idTransaction);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    public final ListenerDistFileDTO getDistFileNormalByAcctCode(final String idProcess, final String acctCode, final String cycle, final long reProcess, final int routeId) throws PersistenceException {
        String sql = "";
        if(reProcess == 0) {
			sql = _coreSelectCoorp;
		}else {
			sql = _coreSelectCoorpRe;
		}
        sql = sql + " AND INVOICE_LIST.ACCTCODE=? AND INVOICE_LIST.BILLINGCYCLEID=?) WHERE line_number BETWEEN 1 AND 1000";
        if(routeId==1) {
			sql = sql.replace("<ROUTE_ID>","'01'" );
		}else if (routeId==2){
			sql = sql.replace("<ROUTE_ID>","'02'" );
		}else if (routeId==3){
			sql = sql.replace("<ROUTE_ID>","'03'" );
		}else {
			sql = sql.replace("<ROUTE_ID>","'01','02','03'" );
		}
        //sql = sql.replace("<ROUTE_ID>","'01','02','03'" );
        sql = sql.replace("<ID_DIST>", "1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20");
        List<ListenerDistFileDTO> tempDTO = executeSelectStatement(sql, acctCode, cycle);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    public final ListenerDistFileDTO getDistFileNormalByAcctCodeAndCycle(final String acctCode, final String cycle, final long reProcess,final boolean isExo) throws PersistenceException {
    	String sql = "";
        if(reProcess == 0) {
        	sql = _coreSelectCoorp2+"AND NOTIFY_PRINT=1";
			if(isExo) {
				sql = _coreSelectCoorp2Exo+"AND NOTIFY_PRINT=1";
			}
		}else {
			sql = _coreSelectCoorpRe2+"AND NOTIFY_PRINT_RE=1";
		}
        List<ListenerDistFileDTO> tempDTO = executeSelectStatement(sql, acctCode, cycle);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    public final ListenerDistFileDTO getDistFileNormalByAcctCodeAndCycle2(final String acctCode, final String cycle, final long reProcess,final boolean isExo) throws PersistenceException {
        String sql = "";
        if(reProcess == 0) {
        	sql = _coreSelectCoorp2 + "AND NOTIFY_PRINT=0";
			if(isExo) {
				sql = _coreSelectCoorp2Exo + "AND NOTIFY_PRINT=0";
			}
		}else {
			sql = _coreSelectCoorpRe2 + "AND NOTIFY_PRINT_RE=0";
		}
        List<ListenerDistFileDTO> tempDTO = executeSelectStatement(sql, acctCode, cycle);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }

    public final List<ListenerDistFileDTO> getListDistFile(final long idDist) throws PersistenceException {
        return executeSelectStatement(_coreSelect);
    }
    
    public final List<ListenerDistFileDTO> getListDistFilePrint(final long idDist, final int thread, final int routeId, final long reProcess, final Boolean exo, final String companyCategory, 
    		final String billType, final String cycle) throws PersistenceException {
    	String sql = "";
    	if(billType==null) {
			if(exo) {
				if(reProcess == 0) {
					sql = _coreSelectExo;
				}else {
					sql = _coreSelectReExo;
				}
			}else {
				if(reProcess == 0) {
					sql = _coreSelect;
				}else {
					sql = _coreSelectRe;
				}
			}
		}else if("0".equals(billType)) {
			if(reProcess == 0) {
				sql = _coreSelectCustType;
				sql = sql.replace("<CUSTTYPE>", "Cliente individual");
			}else {
				sql = _coreSelectReCustType;
				sql = sql.replace("<CUSTTYPE>", "Cliente individual");
			}
		}else {
			if(exo) {
				if(reProcess == 0) {
					sql = _coreSelectExoCustType;
					sql = sql.replace("<CUSTTYPE>", "Cliente Corporativo");
				}else {
					sql = _coreSelectExoReCustType;
					sql = sql.replace("<CUSTTYPE>", "Cliente Corporativo");
				}
			}else {
				if(reProcess == 0) {
					sql = _coreSelectCustType;
					sql = sql.replace("<CUSTTYPE>", "Cliente Corporativo");
				}else {
					sql = _coreSelectReCustType;
					sql = sql.replace("<CUSTTYPE>", "Cliente Corporativo");
				}
			}
		}
    	
    	sql = sql.replace("<CYCLE>","'"+cycle+"'" );
    	
		if(routeId==1) {
			sql = sql.replace("<ROUTE_ID>","'01'" );
		}else if (routeId==2){
			sql = sql.replace("<ROUTE_ID>","'02'" );
		}else if (routeId==3){
			sql = sql.replace("<ROUTE_ID>","'03'" );
		}else {
			sql = sql.replace("<ROUTE_ID>","'01','02','03'" );
		}
		if(thread==0) {
			sql = sql.replace("<ID_DIST>", "1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20");
			return executeSelectStatement(sql, idDist, companyCategory);
		}else if(thread==1) {
			sql = sql.replace("<ID_DIST>","1,2,3,4" );
			return executeSelectStatement(sql, idDist, companyCategory);
		}else if(thread==2) {
			sql = sql.replace("<ID_DIST>","5,6,7,8" );
			return executeSelectStatement(sql, idDist, companyCategory);
		}else if(thread==3) {
			sql = sql.replace("<ID_DIST>","9,10,11,12" );
			return executeSelectStatement(sql, idDist, companyCategory);
		}else if(thread==4) {
			sql = sql.replace("<ID_DIST>","13,14,15,16" );
			return executeSelectStatement(sql, idDist, companyCategory);
		}else if(thread==5) {
			sql = sql.replace("<ID_DIST>","17,18,19,20" );
			return executeSelectStatement(sql, idDist, companyCategory);
		}else {
			sql = sql.replace("<ID_DIST>", "1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20");
			return executeSelectStatement(sql, idDist, companyCategory);
		}
		
	}
    
    public final List<ListenerDistFileDTO> getListDistFilePrintCanceled(final long idDist, final int thread, final int routeId, final Boolean exo, final String companyCategory, final String billType) throws PersistenceException {
    	String sql = "";
    	if(billType==null) {
			if(exo) {
				sql = _coreSelectExo;
			}else {
				sql = _coreSelect;
			}
		}
		if(routeId==1) {
			sql = sql.replace("<ROUTE_ID>","'01'" );
		}else if (routeId==2){
			sql = sql.replace("<ROUTE_ID>","'02'" );
		}else if (routeId==3){
			sql = sql.replace("<ROUTE_ID>","'03'" );
		}else {
			sql = sql.replace("<ROUTE_ID>","'01','02','03'" );
		}
		if(thread==0) {
			sql = sql.replace("<ID_DIST>", "1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20");
			return executeSelectStatement(sql, idDist, companyCategory);
		}else if(thread==1) {
			sql = sql.replace("<ID_DIST>","1,2,3,4" );
			return executeSelectStatement(sql, idDist, companyCategory);
		}else if(thread==2) {
			sql = sql.replace("<ID_DIST>","5,6,7,8" );
			return executeSelectStatement(sql, idDist, companyCategory);
		}else if(thread==3) {
			sql = sql.replace("<ID_DIST>","9,10,11,12" );
			return executeSelectStatement(sql, idDist, companyCategory);
		}else if(thread==4) {
			sql = sql.replace("<ID_DIST>","13,14,15,16" );
			return executeSelectStatement(sql, idDist, companyCategory);
		}else if(thread==5) {
			sql = sql.replace("<ID_DIST>","17,18,19,20" );
			return executeSelectStatement(sql, idDist, companyCategory);
		}else {
			sql = sql.replace("<ID_DIST>", "1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20");
			return executeSelectStatement(sql, idDist, companyCategory);
		}
		
	}

    public final void saveDist(final ListenerDistFileDTO dto) throws PersistenceException {
        executeInsertStatement(_coreInsert, dto.getIdProcessFile(), dto.getIdDist(), dto.getDateInit(), dto.getDateEnd(), dto.getFileName(), dto.getError(), dto.getProcessDate(), dto.getCreatedDate(), dto.getStatus(), dto.getXml(), dto.getCustCode(), dto.getInvoiceId(), dto.getPrimaryIdentity());
    }

    public final void updateDist(final ListenerDistFileDTO dto, final long reProcess, final Boolean exo, final String fileName,final String depto,final String muni,final int pag_num) throws PersistenceException{
    	String sql= "";
    	String sqlNotify="";
    	if(exo) {
    		if(reProcess == 0) {
    			sql = _coreUpdateExo;
    			sqlNotify=__coreUpdateExoNotify;
    		}else {
    			sql = _coreUpdateReExo;
    		}
		}else {
			if(reProcess == 0) {
				sql = _coreUpdate;
				sqlNotify=__coreUpdateNormalNotify;
			}else {
				sql = _coreUpdateRe;
			}
		}
    	executeUpdateStatement(sqlNotify, dto.getStatus(), dto.getError(),dto.getId());
		executeUpdateStatement(sql, dto.getStatus(), dto.getError(),fileName,depto,muni,pag_num,dto.getId());
	}
    
    public final void updateDistCanceled(final ListenerDistFileDTO dto, final long reProcess, final Boolean exo, final String fileName,final String depto,final String muni,final int pag_num) throws PersistenceException{
    	String sql= "";
    	if(exo) {
    		sql = _coreUpdateExo;
		}else {
			sql = _coreUpdateCanceled;
		}
		executeUpdateStatement(sql, dto.getStatus(), dto.getError(),fileName,pag_num,dto.getId());
	}
    
    public final void updateAllDist(final long isResume,final long reProcess, final long exo,final long idProcess,final String cycle,final String localidad,final String company) throws PersistenceException {
    	executeUpdateStatement(_coreUpAllDistStatus, isResume,reProcess,exo,idProcess,cycle,localidad,company);
    }
    
    public final void updateDistStatus(final long status, final long id) throws PersistenceException {
        executeUpdateStatement(_coreUpdateStatus, status, id);
    }
}
