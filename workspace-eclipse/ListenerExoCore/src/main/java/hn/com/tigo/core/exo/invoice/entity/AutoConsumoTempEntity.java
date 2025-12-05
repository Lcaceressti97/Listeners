package hn.com.tigo.core.exo.invoice.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import hn.com.tigo.core.exo.invoice.dto.AutoConsumoTempDTO;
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

public class AutoConsumoTempEntity extends EntityBase<AutoConsumoTempDTO> {

    private String _coreSelect;
    private String _coreSelectDate;
    private String _coreInsert;
    private String _coreUpdate;

    public AutoConsumoTempEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT * FROM AUTO_CONSUMO_TEMP WHERE status = 0 ";
        _coreSelectDate = "SELECT * FROM AUTO_CONSUMO_TEMP WHERE DATA_DATE = ? ";
        _coreInsert = "INSERT INTO AUTO_CONSUMO_TEMP(ID,STATUS,CYCLE,FEE_ITEM_AMOUNT,DISCOUNTED_AMOUNT,EXT_ATTRIBUTE,PRODUCT_ID,CHARGE_CODE_TYPE,PRI_IDENT_OF_SUBSC,DATA_DATE) VALUES(?,?,?,?,?,?,?,?,?,?)";
        _coreUpdate = "UPDATE AUTO_CONSUMO_TEMP SET STATUS = ?, MESSAGE = ? WHERE ID = ? ";
    }

    @Override
    protected final ArrayList<AutoConsumoTempDTO> fillList(ResultSet result) throws PersistenceException {
        AutoConsumoTempDTO dto;
        ArrayList<AutoConsumoTempDTO> lista = new ArrayList<AutoConsumoTempDTO>();
        try {
            while (result.next()) {
                dto = new AutoConsumoTempDTO();
                dto.setId(result.getString("ID"));
                dto.setCreated(result.getDate("CREATED"));
                dto.setStatus(result.getLong("STATUS"));
                dto.setCycle(result.getString("CYCLE"));
                dto.setFreeItemAmount(result.getString("FEE_ITEM_AMOUNT"));
                dto.setDiscountedAmount(result.getString("DISCOUNTED_AMOUNT"));
                dto.setExtAttribute(result.getString("EXT_ATTRIBUTE"));
                dto.setProductId(result.getString("PRODUCT_ID"));
                dto.setChargeCodeType(result.getString("CHARGE_CODE_TYPE"));
                dto.setPrimaryIdentity(result.getString("PRI_IDENT_OF_SUBSC"));
                dto.setMessage(result.getString("MESSAGE"));
                dto.setDataDate(result.getString("DATA_DATE"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final List<AutoConsumoTempDTO> selectAutoConsumoTemp() throws PersistenceException {
        return executeSelectStatement(_coreSelect);
    }
    
    public final List<AutoConsumoTempDTO> selectAutoConsumoTempByDate(final String date) throws PersistenceException {
        return executeSelectStatement(_coreSelectDate, date);
    }

    public void insertAutoConsumoTemp(final AutoConsumoTempDTO dto) throws PersistenceException {
        executeInsertStatement(_coreInsert, dto.getId(),dto.getStatus(),dto.getCycle(),dto.getFreeItemAmount(),dto.getDiscountedAmount(),dto.getExtAttribute(),dto.getProductId(),dto.getChargeCodeType(),dto.getPrimaryIdentity(),dto.getDataDate());
    }
    
    public void updateAutoConsumoTemp(final long status, final String message, final String id) throws PersistenceException {
        executeUpdateStatement(_coreUpdate, status, message, id);
    }
}
