package hn.com.tigo.core.invoice.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import hn.com.tigo.core.invoice.dto.ConfigExchangeRateDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.util.List;
import java.util.UUID;

/**
 * this class is linked to the table CONFIG_EXCHANGE_RATES db INVOICE_CONFIG
 * Class ConfigExchangeRateEntity.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */

public class ConfigExchangeRateEntity extends EntityBase<ConfigExchangeRateDTO> {

    private String _coreSelect;
    private String _coreInsert;

    public ConfigExchangeRateEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT * FROM CONFIG_EXCHANGE_RATES WHERE created = ? ";
        _coreInsert = "INSERT INTO CONFIG_EXCHANGE_RATES(UUID, CREATED, VALUE, PURCHASE_PRICE) VALUES(?,?,?,?)";
    }

    @Override
    protected final ArrayList<ConfigExchangeRateDTO> fillList(ResultSet result) throws PersistenceException {
        ConfigExchangeRateDTO dto;
        ArrayList<ConfigExchangeRateDTO> lista = new ArrayList<ConfigExchangeRateDTO>();
        try {
            while (result.next()) {
                dto = new ConfigExchangeRateDTO();
                dto.setUuid(result.getString("UUID"));
                dto.setCreated(result.getString("CREATED"));
                dto.setValue(result.getString("VALUE"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final List<ConfigExchangeRateDTO> selectEchangeRate(final String created) throws PersistenceException {
        return executeSelectStatement(_coreSelect, created);
    }

    public void insertExchangeRate(final String created, final String value, final String purchasePrice) throws PersistenceException {
        executeInsertStatement(_coreInsert, UUID.randomUUID().toString(), created, value, purchasePrice);
    }
    
}
