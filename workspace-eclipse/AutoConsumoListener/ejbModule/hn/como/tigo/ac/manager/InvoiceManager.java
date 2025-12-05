package hn.como.tigo.ac.manager;

import java.util.HashMap;
import java.util.List;

import javax.sql.DataSource;

import hn.com.tigo.ac.entity.ParametersEntity;
import hn.com.tigo.core.invoice.dto.AutoConsumoTempDTO;
import hn.com.tigo.core.invoice.entity.AutoConsumoTempEntity;
import hn.com.tigo.core.invoice.entity.LogAutoconsumoEntity;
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
public class InvoiceManager extends SessionBase {

	public InvoiceManager(final DataSource dataSource) throws PersistenceException {
		 super(dataSource);
	}
	
	public HashMap<String, String> listAllParamByProcess(final long idProcess) throws PersistenceException {
		ParametersEntity entity = null;
		try {
			entity = new ParametersEntity(this);
			HashMap<String, String> response = entity.listAllParamByProcess(idProcess);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public List<AutoConsumoTempDTO> selectAutoConsumoTemp() throws PersistenceException {
		AutoConsumoTempEntity entity = null;
		try {
			entity = new AutoConsumoTempEntity(this);
			List<AutoConsumoTempDTO> response = entity.selectAutoConsumoTemp();
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public void updateAutoConsumoTemp(final long status, final String message, final String id) throws PersistenceException {
		AutoConsumoTempEntity entity = null;
		try {
			entity = new AutoConsumoTempEntity(this);
			entity.updateAutoConsumoTemp(status, message, id);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public void insertLogAutoConsumoTemp(final String error,final String thread) throws PersistenceException {
		LogAutoconsumoEntity entity = null;
		try {
			entity = new LogAutoconsumoEntity(this);
			entity.insertLogAutoconsumo(error,thread);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
}
