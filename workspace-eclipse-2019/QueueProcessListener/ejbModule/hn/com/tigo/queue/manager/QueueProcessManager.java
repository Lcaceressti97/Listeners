package hn.com.tigo.queue.manager;

import java.util.Date;
import java.util.HashMap;

import javax.sql.DataSource;

import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import hn.com.tigo.queue.entity.ImeiControlFileEntity;
import hn.com.tigo.queue.entity.ParametersEntity;

/**
 * QueueProcessManager
 * 
 * @author Laurent G. Caceres
 * @version 1.0.0
 * @since 11/08/2023
 */
/**
 * @author laure
 *
 */
public class QueueProcessManager extends SessionBase {

	public QueueProcessManager(final DataSource dataSource) throws PersistenceException {
		super(dataSource);
	}

	public void saveImeiControlFile(final String transactionId, final String phone, final String imei,
			final String imsi, final long status, final Date created) throws PersistenceException {
		ImeiControlFileEntity entity = null;
		try {
			entity = new ImeiControlFileEntity(this);
			entity.saveImeiControlFile(transactionId, phone, imei, imsi, status, created);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public void updateStatus(final long status, final String msisdn) throws PersistenceException {
		ImeiControlFileEntity entity = null;
		try {
			entity = new ImeiControlFileEntity(this);
			entity.updateStatus(status, msisdn);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public boolean checkExistsPhone(String phone) throws PersistenceException {
		ImeiControlFileEntity entity = null;
		try {
			entity = new ImeiControlFileEntity(this);
			return entity.checkExistsPhone(phone);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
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

}
