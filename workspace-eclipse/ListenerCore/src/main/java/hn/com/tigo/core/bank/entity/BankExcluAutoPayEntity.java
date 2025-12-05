package hn.com.tigo.core.bank.entity;

import hn.com.tigo.core.bank.dto.BankExcluAutoPayDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class BankExcluAutoPayEntity extends EntityBase<BankExcluAutoPayDTO> {
    private final String _coreInsert;
    
    public BankExcluAutoPayEntity(final SessionBase sessionBase)throws PersistenceException {
        super(sessionBase);
        _coreInsert = "INSERT INTO BANK_EXCLU_AUTOPAY(UUID,ID_BANK_PROCESS,TRAMA,TYPE) VALUES (?,?,?,?)";
    }
    
    @Override
    protected final ArrayList<BankExcluAutoPayDTO> fillList(ResultSet result) throws PersistenceException {
        BankExcluAutoPayDTO dto;
        ArrayList<BankExcluAutoPayDTO> lista = new ArrayList<BankExcluAutoPayDTO>();
        try {
            while(result.next()){
            dto = new BankExcluAutoPayDTO();
            lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
        throw new PersistenceException(PersistenceError.SQL,e);
        }
    }
        
    public final void saveBankExcluAutoPay(final String uuid,final String idBankProcess,final String trama, final long type) throws PersistenceException {
        executeInsertStatement(_coreInsert,uuid, idBankProcess, trama,type);
    }
}
