package hn.com.tigo.core.invoice.entity;

import hn.com.tigo.core.invoice.dto.ExchangeRateTBODTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ExchangeRateTBOEntity extends EntityBase<ExchangeRateTBODTO> {

    private String _coreSelect;

    public ExchangeRateTBOEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT currency_rate, data_date FROM ( SELECT exchange_rate_id, currency_rate, data_date FROM T_O_CBS_EXCHANGE_RATE_D WHERE TO_DATE ('<DATE_DATE>'||'000000','rrrrmmddhh24miss') BETWEEN to_date(eff_date,'yyyymmddhh24miss') - 0.25 AND to_date(exp_date,'yyyymmddhh24miss') - 0.25 AND S_CURRENCY_ID = '1153'  AND D_CURRENCY_ID = '1061' AND eff_date IS NOT NULL AND exp_date IS NOT NULL AND data_date = '<DATE_DATE>' ORDER BY eff_date DESC) WHERE ROWNUM = 1 ";
    }

    @Override
    protected final ArrayList<ExchangeRateTBODTO> fillList(ResultSet result) throws PersistenceException {
        ExchangeRateTBODTO dto;
        ArrayList<ExchangeRateTBODTO> lista = new ArrayList<ExchangeRateTBODTO>();
        try {
            while (result.next()) {
                dto = new ExchangeRateTBODTO();
                dto.setCurrencyRate(result.getString("currency_rate"));
                dto.setDataDate(result.getString("data_date"));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final List<ExchangeRateTBODTO> selectToCbsExchangeRate(final String date) throws PersistenceException {
        return executeSelectStatement(_coreSelect.replace("<DATE_DATE>", date));
    }

}