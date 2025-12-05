package hn.com.tigo.core.invoice.entity;

import hn.com.tigo.core.invoice.dto.NotifyStatusDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author HIGHTECH
 */

public class NotifyStatusEntity extends EntityBase<NotifyStatusDTO> {
    private String _coreInsert;
    private String _coreUpdate;
    private String _coreUpdateExo;

    public NotifyStatusEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreInsert = "INSERT INTO INVOICE_NOTIFY_STATUS (id,status_email,status_sms,status_print, cycle, ERROR_EMAIL, ERROR_SMS, ERROR_PRINT, RESPONSE_EMAIL, RESPONSE_SMS, TYPE_NOTIFICATION, EMAIL_1, EMAIL_2, EMAIL_3, EMAIL_4, EMAIL_5, SMS_ADRESS) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        _coreUpdate = "UPDATE INVOICE_NOTIFY_STATUS SET ERROR_EMAIL = ?, STATUS_EMAIL = ? WHERE ID = ? ";
        _coreUpdateExo = "UPDATE INVOICE_NOTIFY_STATUS_EXO SET ERROR_EMAIL = ?, STATUS_EMAIL = ? WHERE ID = ? ";
    }

    @Override
    protected final ArrayList<NotifyStatusDTO> fillList(ResultSet result) throws PersistenceException {
        NotifyStatusDTO dto;
        ArrayList<NotifyStatusDTO> lista = new ArrayList<NotifyStatusDTO>();
        try {
            while (result.next()) {
                dto = new NotifyStatusDTO();
                dto.setId(result.getLong("id"));                
                dto.setCreated(result.getDate("created"));
                dto.setEstatusEmail(result.getString("status_email"));
                dto.setEstatusSms(result.getString("status_sms"));
                dto.setEstatusPrint(result.getString("status_print"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    public void insertNotifyStatus(final long id,final long statusEmail,final long statusSms,final long statusPrint, final String cycle, final String errorEmail, final String errorSms, final String errorPrint, final String responseEmail, final String responseSms, final String typeNotification, final String email1, final String email2, final String email3, final String email4, final String email5, final String smsAddres) throws PersistenceException {
        executeInsertStatement(_coreInsert,id,statusEmail,statusSms,statusPrint,cycle,errorEmail,errorSms,errorPrint,responseEmail,responseSms, typeNotification, email1, email2, email3, email4, email5, smsAddres);
    }
    
    public void updateNotifyStatus(final long id,final long statusEmail, final String errorEmail) throws PersistenceException {
        executeUpdateStatement(_coreUpdate,errorEmail,statusEmail,id);
    }
    
    public void updateExoNotifyStatus(final long id,final long statusEmail, final String errorEmail) throws PersistenceException {
    	executeUpdateStatement(_coreUpdateExo,errorEmail,statusEmail,id);
    }
}
