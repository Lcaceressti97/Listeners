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
public class ListenerDistFileXmlEntity extends EntityBase<ListenerDistFileDTO> {

    private String _coreSelect;
    private String _coreSelectExo;
    private String _coreSelect2;
    private String _coreSelectExo2;

    public ListenerDistFileXmlEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT XML,LISTENER_DIST_FILE.ID,LISTENER_DIST_FILE.PRIMARYIDENTITY, INVOICE_LIST.DEAD_LINE, INVOICE_LIST.DEI_NUMBER_START, INVOICE_LIST.DEI_NUMBER_STOP, INVOICE_LIST.IDVOUCHERSERVICE, INVOICE_LIST.CAI FROM LISTENER_DIST_FILE JOIN LISTENER_PROCESS_FILE ON(ID_PROCESS_FILE=LISTENER_PROCESS_FILE.ID) JOIN INVOICE_LIST ON(LISTENER_DIST_FILE.ID=INVOICE_LIST.IDPROCESS) "
        		+ "WHERE INVOICE_LIST.UUID = ?";
        _coreSelectExo ="SELECT LISTENER_DIST_FILE_EXONERADOS.XML,LISTENER_DIST_FILE_EXONERADOS.ID,LISTENER_DIST_FILE_EXONERADOS.PRIMARYIDENTITY, INVOICE_LIST.DEAD_LINE, INVOICE_LIST.DEI_NUMBER_START, INVOICE_LIST.DEI_NUMBER_STOP, INVOICE_LIST.IDVOUCHERSERVICE, INVOICE_LIST.CAI FROM LISTENER_DIST_FILE_EXONERADOS JOIN LISTENER_PROCESS_FILE_EXO ON(LISTENER_DIST_FILE_EXONERADOS.ID_PROCESS_FILE=LISTENER_PROCESS_FILE_EXO.ID) JOIN INVOICE_LIST ON(LISTENER_DIST_FILE_EXONERADOS.ID=INVOICE_LIST.IDPROCESS) WHERE INVOICE_LIST.UUID = ? ";
        _coreSelect2 = "SELECT XML,LISTENER_DIST_FILE.ID,LISTENER_DIST_FILE.PRIMARYIDENTITY, INVOICE_LIST.DEAD_LINE, INVOICE_LIST.DEI_NUMBER_START, INVOICE_LIST.DEI_NUMBER_STOP, INVOICE_LIST.IDVOUCHERSERVICE, INVOICE_LIST.CAI FROM LISTENER_DIST_FILE JOIN LISTENER_PROCESS_FILE ON(ID_PROCESS_FILE=LISTENER_PROCESS_FILE.ID) JOIN INVOICE_LIST ON(LISTENER_DIST_FILE.ID=INVOICE_LIST.IDPROCESS) "
        		+ "WHERE INVOICE_LIST.ACCTCODE=? AND INVOICE_LIST.BILLINGCYCLEID=?";
        _coreSelectExo2 ="SELECT LISTENER_DIST_FILE_EXONERADOS.XML,LISTENER_DIST_FILE_EXONERADOS.ID,LISTENER_DIST_FILE_EXONERADOS.PRIMARYIDENTITY, INVOICE_LIST.DEAD_LINE, INVOICE_LIST.DEI_NUMBER_START, INVOICE_LIST.DEI_NUMBER_STOP, INVOICE_LIST.IDVOUCHERSERVICE, INVOICE_LIST.CAI FROM LISTENER_DIST_FILE_EXONERADOS JOIN LISTENER_PROCESS_FILE_EXO ON(LISTENER_DIST_FILE_EXONERADOS.ID_PROCESS_FILE=LISTENER_PROCESS_FILE_EXO.ID) JOIN INVOICE_LIST ON(LISTENER_DIST_FILE_EXONERADOS.ID=INVOICE_LIST.IDPROCESS) WHERE INVOICE_LIST.ACCTCODE=? AND INVOICE_LIST.BILLINGCYCLEID=?";
    }

    @Override
    protected final ArrayList<ListenerDistFileDTO> fillList(ResultSet result) throws PersistenceException {
        ListenerDistFileDTO dto;
        ArrayList<ListenerDistFileDTO> lista = new ArrayList<ListenerDistFileDTO>();
        try {
            while (result.next()) {
                dto = new ListenerDistFileDTO();
                dto.setId(result.getLong("ID"));
                dto.setPrimaryIdentity(result.getString("PRIMARYIDENTITY"));
                dto.setXml(result.getString("XML"));
                dto.setDeadLine(result.getString("DEAD_LINE"));
                dto.setDeiNumberStart(result.getString("DEI_NUMBER_START"));
                dto.setDeiNumberEnd(result.getString("DEI_NUMBER_STOP"));
                dto.setNoFactura(result.getString("IDVOUCHERSERVICE"));
                dto.setCai(result.getString("CAI"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final ListenerDistFileDTO getDistFileNormalByUuid(final String idTransaction, final boolean exo) throws PersistenceException {
        String sql= "";
        if(exo) {
        	sql = _coreSelectExo;
        }else {
        	sql = _coreSelect;
        }
    	List<ListenerDistFileDTO> tempDTO = executeSelectStatement(sql, idTransaction);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    public final ListenerDistFileDTO getDistFileNormalXmlByAcctAndBillCycle(final String acctCode, final String cycle, final long reprocess,final boolean isExo) throws PersistenceException {
        String sql= "";
        if(isExo) {
        	sql = _coreSelectExo2;
        }else {
        	sql = _coreSelect2;
        }
    	List<ListenerDistFileDTO> tempDTO = executeSelectStatement(sql, acctCode,cycle);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
}
