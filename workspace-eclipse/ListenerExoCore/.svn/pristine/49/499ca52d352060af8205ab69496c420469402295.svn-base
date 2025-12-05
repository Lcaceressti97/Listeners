package hn.com.tigo.core.exo.invoice.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import hn.com.tigo.core.exo.invoice.dto.AccountBillDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.util.List;

/**
 * this class is linked to the table ACCOUNT_BILL db INVOICE_CONFIG
 * Class AccountBillEntity.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */

public class AccountBillEntity extends EntityBase<AccountBillDTO> {

    private String _coreSelect;

    public AccountBillEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT id,idaccount,integrationid,client,name,identify,rtn,adress,cycle,phone,type,exonerated,diplomat,carnet,facturadora,agrupadora,unificada,email,billmedium,typeaccount, SELECTED FROM Account_bill ";
    }

    @Override
    protected final ArrayList<AccountBillDTO> fillList(ResultSet result) throws PersistenceException {
        AccountBillDTO dto;
        ArrayList<AccountBillDTO> lista = new ArrayList<AccountBillDTO>();
        try {
            while (result.next()) {
                dto = new AccountBillDTO();
                dto.setId(result.getLong("id"));
                dto.setIdaccount(result.getString("idaccount"));
                dto.setIntegrationid(result.getString("integrationid"));
                dto.setClient(result.getString("client"));
                dto.setName(result.getString("name"));
                dto.setIdentify(result.getString("identify"));
                dto.setRtn(result.getString("rtn"));
                dto.setAdress(result.getString("adress"));
                dto.setCycle(result.getString("cycle"));
                dto.setPhone(result.getString("phone"));
                dto.setType(result.getString("type"));
                dto.setExonerated(result.getString("exonerated"));
                dto.setDiplomat(result.getString("diplomat"));
                dto.setCarnet(result.getString("carnet"));
                dto.setFacturadora(result.getString("facturadora"));
                dto.setAgrupadora(result.getString("agrupadora"));
                dto.setUnificada(result.getString("unificada"));
                dto.setEmail(result.getString("email"));
                dto.setBillmedium(result.getString("billmedium"));
                dto.setTypeaccount(result.getString("typeaccount"));
                dto.setSelected(result.getLong("SELECTED"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final AccountBillDTO selectById(final long id) throws PersistenceException {
        String sql = _coreSelect + " where id=?";
        List<AccountBillDTO> tempDTO = executeSelectStatement(sql, id);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }

    public final AccountBillDTO selectByIdIntegration(final String id) throws PersistenceException {
        String sql = _coreSelect + " where integrationid=?";
        List<AccountBillDTO> tempDTO = executeSelectStatement(sql, id);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }
    
    public final AccountBillDTO selectByIdClient(final String id) throws PersistenceException {
        String sql = _coreSelect + " where client=?";
        List<AccountBillDTO> tempDTO = executeSelectStatement(sql, id);
        return tempDTO.isEmpty() ? null : tempDTO.iterator().next();
    }

    public final List<AccountBillDTO> getAll() throws PersistenceException {
        return executeSelectStatement(_coreSelect);
    }
}
