package hn.com.tigo.printInvoice.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.printInvoice.dto.ListenerDistPrintDTO;


public class ListenerDistPrintEntity  extends EntityBase<ListenerDistPrintDTO> {

    private String _coreSelect;
    private String _coreSelectExo;
    private String _coreSelectAnexos; 
    private String _coreSelectExoAnexos; 

    public ListenerDistPrintEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT UUID,ACCTCODE,NAME,ADDRESS,FILE_NAME_DTA,'' AS PRIMARYIDENTITY,DEPARTAMENTO,MUNICIPIO FROM LISTENER_DIST_FILE  JOIN INVOICE_LIST ON(LISTENER_DIST_FILE.ID=INVOICE_LIST.IDPROCESS) ";
        _coreSelectExo = "SELECT UUID,ACCTCODE,NAME,ADDRESS,FILE_NAME_DTA,'' AS PRIMARYIDENTITY,DEPARTAMENTO,MUNICIPIO FROM LISTENER_DIST_FILE_EXONERADOS JOIN INVOICE_LIST ON(LISTENER_DIST_FILE_EXONERADOS.ID=INVOICE_LIST.IDPROCESS) ";
        _coreSelectAnexos = "SELECT UUID,ACCTCODE,NAME,ADDRESS,FILE_NAME_DTA,LISTENER_DIST_FILE.PRIMARYIDENTITY,DEPARTAMENTO,MUNICIPIO FROM LISTENER_DIST_FILE  JOIN INVOICE_LIST ON(LISTENER_DIST_FILE.ID=INVOICE_LIST.IDPROCESS) ";
        _coreSelectExoAnexos = "SELECT UUID,ACCTCODE,NAME,ADDRESS,FILE_NAME_DTA,LISTENER_DIST_FILE_EXONERADOS.PRIMARYIDENTITY,DEPARTAMENTO,MUNICIPIO FROM LISTENER_DIST_FILE_EXONERADOS JOIN INVOICE_LIST ON(LISTENER_DIST_FILE_EXONERADOS.ID=INVOICE_LIST.IDPROCESS) ";
    }

    @Override
    protected final ArrayList<ListenerDistPrintDTO> fillList(ResultSet result) throws PersistenceException {
    	ListenerDistPrintDTO dto;
        ArrayList<ListenerDistPrintDTO> lista = new ArrayList<ListenerDistPrintDTO>();
        try {
            while (result.next()) {
                dto = new ListenerDistPrintDTO();
                dto.setUuid(result.getString("UUID"));
                dto.setAcctCode(result.getString("ACCTCODE"));
                dto.setName(result.getString("NAME"));
                dto.setAddress(result.getString("ADDRESS"));
                dto.setFileName(result.getString("FILE_NAME_DTA")); 
                dto.setTel(result.getString("PRIMARYIDENTITY"));
                dto.setDepto(result.getString("DEPARTAMENTO"));
                dto.setMuni(result.getString("MUNICIPIO"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final List<ListenerDistPrintDTO> getListDistPrintFile(final long idProcess, final String localidad, final String company) throws PersistenceException {
        return executeSelectStatement(_coreSelect+"WHERE ID_PROCESS_FILE=? AND ROUTE_ID=? AND NOTIFY_PRINT=1 AND ACCOUNT_CATEGORY=? AND FILE_NAME_DTA NOT LIKE '%R-F%' ORDER BY TO_NUMBER(SUBSTR(REPLACE(FILE_NAME_DTA,'-F.DTA',''),3)) ASC",idProcess,localidad,company);
    }
    
    public final List<ListenerDistPrintDTO> getListDistExoPrintFile(final long idProcess, final String billingCycleId, final String localidad, final String company) throws PersistenceException {
        return executeSelectStatement(_coreSelectExo+"WHERE ID_PROCESS_FILE=? AND INVOICE_LIST.BILLINGCYCLEID=? AND ROUTE_ID=? AND NOTIFY_PRINT=1 AND ACCOUNT_CATEGORY=? AND FILE_NAME_DTA NOT LIKE '%R-F%' ORDER BY TO_NUMBER(SUBSTR(REPLACE(FILE_NAME_DTA,'-F.DTA',''),3)) ASC",idProcess,localidad,company);
    }
    
    public final List<ListenerDistPrintDTO> getListDistPrintNoDirFile(final long idProcess, final String localidad, final String company) throws PersistenceException {
        return executeSelectStatement(_coreSelectAnexos+"WHERE ID_PROCESS_FILE=? AND ROUTE_ID=? AND NOTIFY_PRINT=4 AND ACCOUNT_CATEGORY=? AND FILE_NAME_DTA NOT LIKE '%R-F%' ORDER BY TO_NUMBER(SUBSTR(REPLACE(FILE_NAME_DTA,'-F.DTA',''),3)) ASC",idProcess,localidad,company);
    }
    
    public final List<ListenerDistPrintDTO> getListExoPrintNoDirFile(final long idProcess,final String billingCycleId, final String localidad, final String company, final String billCycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectExoAnexos+"WHERE ID_PROCESS_FILE=? AND INVOICE_LIST.BILLINGCYCLEID=? AND ROUTE_ID=? AND NOTIFY_PRINT=4 AND ACCOUNT_CATEGORY=? AND BILLINGCYCLEID=? AND FILE_NAME_DTA NOT LIKE '%R-F%' ORDER BY TO_NUMBER(SUBSTR(REPLACE(FILE_NAME_DTA,'-F.DTA',''),3)) ASC",idProcess,localidad,company, billCycle);
    }
    
    public final List<ListenerDistPrintDTO> getListDistNormalAnexos(final long idProcess, final String localidad, final String company) throws PersistenceException {
        return executeSelectStatement(_coreSelectAnexos+"WHERE ID_PROCESS_FILE=? AND ROUTE_ID=? AND NOTIFY_PRINT=1 AND ACCOUNT_CATEGORY=? AND FILE_NAME_DTA NOT LIKE '%R-F%' ORDER BY TO_NUMBER(SUBSTR(REPLACE(FILE_NAME_DTA,'-F.DTA',''),3)) ASC",idProcess,localidad,company);
    }
    
    public final List<ListenerDistPrintDTO> getListDistExoAnexos(final long idProcess,final String billingCycleId, final String localidad, final String company, final String billCycle) throws PersistenceException {
        return executeSelectStatement(_coreSelectExoAnexos+"WHERE ID_PROCESS_FILE=? AND INVOICE_LIST.BILLINGCYCLEID=? AND ROUTE_ID=? AND NOTIFY_PRINT=1 AND ACCOUNT_CATEGORY=? AND BILLINGCYCLEID=? AND FILE_NAME_DTA NOT LIKE '%R-F%' ORDER BY TO_NUMBER(SUBSTR(REPLACE(FILE_NAME_DTA,'-F.DTA',''),3)) ASC",idProcess,localidad,company, billCycle);
    }

}
