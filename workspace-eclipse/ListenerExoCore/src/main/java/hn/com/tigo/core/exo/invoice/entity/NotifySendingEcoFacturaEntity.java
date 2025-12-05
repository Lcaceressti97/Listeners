/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.core.exo.invoice.entity;

import hn.com.tigo.core.exo.invoice.dto.NotifySendingEcoFacturaDto;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author htc
 */
public class NotifySendingEcoFacturaEntity extends EntityBase<NotifySendingEcoFacturaDto> {
    private final String _coreSelect;
    private final String _coreUpdate;
    
    public NotifySendingEcoFacturaEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT UUID, CREATED, STATUS, SENDTYPE, JSON FROM NOTIFY_SENDING_ECOFACTURA  WHERE STATUS = ?";
        _coreUpdate = "UPDATE NOTIFY_SENDING_ECOFACTURA SET STATUS=? WHERE UUID=?";
    }
    
    @Override
    protected final ArrayList<NotifySendingEcoFacturaDto> fillList(ResultSet r) throws PersistenceException {
        NotifySendingEcoFacturaDto dto;
        ArrayList<NotifySendingEcoFacturaDto> lista = new ArrayList<NotifySendingEcoFacturaDto>();
        try {
            while (r.next()) {
                dto = new NotifySendingEcoFacturaDto();
                dto.setUuid(r.getString("UUID"));
                dto.setCreated(r.getDate("CREATED"));
                dto.setStatus(r.getString("STATUS"));
                dto.setSendType(r.getString("SENDTYPE"));
                dto.setJson(r.getString("JSON"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
    public final List<NotifySendingEcoFacturaDto> getSendEcoFactura(final String status) throws PersistenceException {
		return executeSelectStatement(_coreSelect, status);
	}
    
    public final void UpdateSendingEcoFactura(final String status, final String uuid) throws PersistenceException {
        executeUpdateStatement(_coreUpdate,status,uuid);
    }
}
