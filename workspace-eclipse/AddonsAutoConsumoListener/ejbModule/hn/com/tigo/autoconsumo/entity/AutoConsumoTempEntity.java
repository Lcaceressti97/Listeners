package hn.com.tigo.autoconsumo.entity;

import hn.com.tigo.autoconsumo.dto.AutoConsumoTempDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AutoConsumoTempEntity extends EntityBase<AutoConsumoTempDTO> {
    private String _coreSelect;
    
    public AutoConsumoTempEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
		_coreSelect = "SELECT TO_CHAR(CREATED,'DD/MM/YYYY') AS CREATED,CYCLE,STATUS,FEE_ITEM_AMOUNT,PRODUCT_ID,CHARGE_CODE_TYPE,PRI_IDENT_OF_SUBSC,MESSAGE,ITEM_NAME FROM AUTO_CONSUMO_TEMP JOIN CHARGE_CODE_AUTOCONSUMO ON(CHARGE_CODE_TYPE=CHARGE_CODE) WHERE CREATED BETWEEN TRUNC(ADD_MONTHS(SYSDATE,?), 'MM') AND TRUNC(LAST_DAY(ADD_MONTHS(SYSDATE,?))) ORDER BY CREATED ASC";
    }
    
     @Override
    protected final ArrayList<AutoConsumoTempDTO> fillList(ResultSet result) throws PersistenceException {
    	 AutoConsumoTempDTO dto;
        ArrayList<AutoConsumoTempDTO> lista = new ArrayList<AutoConsumoTempDTO>();
        try {
            while (result.next()) {
                dto = new AutoConsumoTempDTO();
                dto.setDateString(result.getString("CREATED"));
                dto.setCycle(result.getString("CYCLE"));
                dto.setStatus(result.getString("STATUS"));
                dto.setMonto(result.getString("FEE_ITEM_AMOUNT"));                
                dto.setProducId(result.getString("PRODUCT_ID"));
                dto.setChargeCodeType(result.getString("CHARGE_CODE_TYPE"));
                dto.setSubscriber(result.getString("PRI_IDENT_OF_SUBSC"));
                dto.setMessage(result.getString("MESSAGE"));
                dto.setAddons(result.getString("ITEM_NAME"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }
    
     public final List<AutoConsumoTempDTO> getAutoCosumoTempAddons(final String mesAnterior) throws PersistenceException {
 		 return executeSelectStatement(_coreSelect,mesAnterior,mesAnterior);
 	}
}
