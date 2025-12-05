
package hn.com.tigo.core.exo.invoice.entity;

import hn.com.tigo.core.exo.invoice.dto.ListenerDistFileResumeParamDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


/**
 * this class is linked to the table LISTENER_DIST_FILE_RESUME db INVOICE_CONFIG
 * Class ListenerDistFileResumeParamEntity.
 *
 * @author Yuny Rene Rodriguez Perez {@literal<mailto: yrodriguez@hightech-corp.com />}
 * @version  1.0.0
 * @since 11-09-2022 11:05:25 AM 2022
 */
public class ListenerDistFileResumeParamEntity extends EntityBase<ListenerDistFileResumeParamDTO>{

    /** The core insert 2. */
    private final String _coreInsert2;
        
     /**
      * Instantiates a new listener dist file resume param entity.
      *
      * @param sessionBase the session base
      * @throws PersistenceException the persistence exception
      */
     public ListenerDistFileResumeParamEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
       _coreInsert2 = "INSERT INTO LISTENER_DIST_FILE_RESUME (ID_PROCESS_FILE,ID_DIST,STATUS,FILE_NAME,XML,CUSTCODE,ACCTCODE,PRIMARYIDENTITY,PROCESS_RESUME,PATH,ACCOUNT_INFO_1,ACCOUNT_INFO_2,ACCOUNT_INFO_3,ACCOUNT_INFO_4,ACCOUNT_INFO_5,ROUTE_ID) VALUES (?,?,0,?,?,?,?,?,0,?,?,?,?,?,?,?) ";
      
    }
     
    /**
     * Fill list.
     *
     * @param result the result
     * @return the array list
     * @throws PersistenceException the persistence exception
     */
    @Override
    protected final ArrayList<ListenerDistFileResumeParamDTO> fillList(ResultSet result) throws PersistenceException {
        ListenerDistFileResumeParamDTO dto;
        ArrayList<ListenerDistFileResumeParamDTO> lista = new ArrayList<>();
        try {
            while (result.next()) {
                dto = new ListenerDistFileResumeParamDTO();
                dto.setId(result.getLong("id"));
                dto.setIdProcessFile(result.getLong("id_process_file"));
                dto.setIdDist(result.getLong("id_dist"));
                dto.setDateInit(result.getDate("date_init"));
                dto.setDateEnd(result.getDate("date_end"));
                dto.setFileName(result.getString("file_name"));
                dto.setStatus(result.getLong("status"));
                dto.setError(result.getString("error"));
                dto.setCreateDate(result.getDate("created_date"));
                dto.setCustCod(result.getString("custcode"));                
                dto.setAcctCode(result.getString("acctcode"));
                dto.setSuscriptor(result.getString("primaryidentity"));
                dto.setXml(result.getString("xml"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    /**
     * Save dist resume 2.
     *
     * @param id the id
     * @param thread the thread
     * @param fileName the file name
     * @param xml the xml
     * @param custCode the cust code
     * @param acctCode the acct code
     * @param Subs the subs
     * @param path the path
     * @param acctInfo1 the acct info 1
     * @param acctInfo2 the acct info 2
     * @param acctInfo3 the acct info 3
     * @param acctInfo4 the acct info 4
     * @param route the route
     * @throws PersistenceException the persistence exception
     */
    public final void saveDistResume2(final long id,final long thread, final String fileName,final String xml,final String custCode,final String acctCode,
    		final String Subs,final String path,final String acctInfo1,final String acctInfo2,final String acctInfo3,final String acctInfo4,final String acctInfo5,final String route) throws PersistenceException {
        executeInsertStatement(_coreInsert2,id,thread,fileName,xml,custCode,acctCode,Subs,path,acctInfo1,acctInfo2,acctInfo3,acctInfo4,acctInfo5,route);
    }
    
}
