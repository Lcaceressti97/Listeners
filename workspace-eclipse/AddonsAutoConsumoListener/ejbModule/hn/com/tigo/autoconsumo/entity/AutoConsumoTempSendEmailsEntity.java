package hn.com.tigo.autoconsumo.entity;

import hn.com.tigo.autoconsumo.dto.AutoConsumoTempSendEmailsDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AutoConsumoTempSendEmailsEntity extends EntityBase<AutoConsumoTempSendEmailsDTO> {
    private String _coreInsert;
    private String _coreSelect;
    
    public AutoConsumoTempSendEmailsEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreInsert = "INSERT INTO AUTO_CONSUMO_TEMP_SEND_EMAILS(EMAILS,FILE_B64,EXTENSION,DATE_IN,DATE_END,MONTH_,YEAR_,STATUS,MESSAGE) VALUES(?,?,?,?,?,?,?,?,?)";
        _coreSelect = "SELECT EMAILS,DATE_IN,DATE_END FROM AUTO_CONSUMO_TEMP_SEND_EMAILS WHERE MONTH_=? AND YEAR_=? AND STATUS='1'";
    }
    
     @Override
    protected final ArrayList<AutoConsumoTempSendEmailsDTO> fillList(ResultSet result) throws PersistenceException {
    	 AutoConsumoTempSendEmailsDTO dto;
        ArrayList<AutoConsumoTempSendEmailsDTO> lista = new ArrayList<AutoConsumoTempSendEmailsDTO>();
        try {
            while (result.next()) {
                dto = new AutoConsumoTempSendEmailsDTO();
                dto.setEmails(result.getString("EMAILS"));            
                dto.setDateIn(result.getString("DATE_IN"));
                dto.setDateEnd(result.getString("DATE_END"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    public List<AutoConsumoTempSendEmailsDTO>getAutoConsumoTempSendEmails(final int month,final int year) throws PersistenceException {
 		 return executeSelectStatement(_coreSelect, month,year);
 	} 
     
    public void insertSendEmails(final AutoConsumoTempSendEmailsDTO dto) throws PersistenceException {
 		 executeInsertStatement(_coreInsert,dto.getEmails(),dto.getFileB64(),dto.getExtension(),dto.getDateIn(),dto.getDateEnd(),dto.getMonth(),dto.getYear(),dto.getStatus(),dto.getMessage());
 	}
}
