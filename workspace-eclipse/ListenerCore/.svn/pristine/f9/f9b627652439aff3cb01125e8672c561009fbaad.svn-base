package hn.com.tigo.core.invoice.manager;

import java.util.List;

import javax.sql.DataSource;

import hn.com.tigo.core.invoice.dto.ExchangeRateTBODTO;
import hn.com.tigo.core.invoice.dto.ToCbsFeeDetailsdDTO;
import hn.com.tigo.core.invoice.entity.ExchangeRateTBOEntity;
import hn.com.tigo.core.invoice.entity.ToCbsFeeDetailsdEntity;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * This class makes use of the DTO call that comes from the database.
 *
 * @author Leonardo Vijil
 * @version 1.0.0
 * @see 
 * @since 12-17-2019 04:33:45 PM 2018
 */
public class DWHManager extends SessionBase {

	public DWHManager(final DataSource dataSource) throws PersistenceException {
		 super(dataSource);
	}
	
	
	public List<ToCbsFeeDetailsdDTO> selectToCbsFeeDetails(final String date) throws PersistenceException {
		ToCbsFeeDetailsdEntity entity = null;
        try {
            entity = new ToCbsFeeDetailsdEntity(this);
            List<ToCbsFeeDetailsdDTO> response = entity.selectToCbsFeeDetails(date);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
	
	public List<ExchangeRateTBODTO> selectToCbsExchangeRate(final String date) throws PersistenceException {
		ExchangeRateTBOEntity entity = null;
        try {
            entity = new ExchangeRateTBOEntity(this);
            List<ExchangeRateTBODTO> response = entity.selectToCbsExchangeRate(date);
            return response;
        } catch (PersistenceException e) {
            throw new PersistenceException(e.getMessage());

        }
    }
	
}
