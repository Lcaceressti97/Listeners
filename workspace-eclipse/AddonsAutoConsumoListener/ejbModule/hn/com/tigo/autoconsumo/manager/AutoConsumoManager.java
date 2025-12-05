package hn.com.tigo.autoconsumo.manager;

import java.util.HashMap;
import java.util.List;

import javax.sql.DataSource;

import hn.com.tigo.autoconsumo.dto.AutoConsumoTempDTO;
import hn.com.tigo.autoconsumo.dto.AutoConsumoTempSendEmailsDTO;
import hn.com.tigo.autoconsumo.dto.ParametersDTO;
import hn.com.tigo.autoconsumo.entity.AutoConsumoTempEntity;
import hn.com.tigo.autoconsumo.entity.AutoConsumoTempSendEmailsEntity;
import hn.com.tigo.autoconsumo.entity.ParametersEntity;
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
public class AutoConsumoManager extends SessionBase {

	public AutoConsumoManager(final DataSource dataSource) throws PersistenceException {
		super(dataSource);
	}

	public List<AutoConsumoTempDTO> getAutoCosumoTempAddons(final String mesReport) throws PersistenceException {
		AutoConsumoTempEntity entity = null;
		try {
			entity = new AutoConsumoTempEntity(this);
			List<AutoConsumoTempDTO> response = entity.getAutoCosumoTempAddons(mesReport);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}

	}
	
	public List<AutoConsumoTempDTO> getAutoCosumoTempSendEmails(final String mesReport) throws PersistenceException {
		AutoConsumoTempEntity entity = null;
		try {
			entity = new AutoConsumoTempEntity(this);
			List<AutoConsumoTempDTO> response = entity.getAutoCosumoTempAddons(mesReport);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}

	}
	
	public void insertSendEmails(final AutoConsumoTempSendEmailsDTO dto) throws PersistenceException {
		AutoConsumoTempSendEmailsEntity entity = null;
        try {
            entity = new AutoConsumoTempSendEmailsEntity(this);
            entity.insertSendEmails(dto);
        } catch (PersistenceException e) {
                throw new PersistenceException(e.getMessage());

        }
    }
	
	public List<AutoConsumoTempSendEmailsDTO> getAutoConsumoTempSendEmails(final int month,final int year) throws PersistenceException {
		AutoConsumoTempSendEmailsEntity entity = null;
		try {
			entity = new AutoConsumoTempSendEmailsEntity(this);
			List<AutoConsumoTempSendEmailsDTO> response = entity.getAutoConsumoTempSendEmails(month,year);
			return response;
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
	
	public ParametersDTO paramDayGenerateReport() throws PersistenceException {
		ParametersEntity entity = null;
		try {
			entity = new ParametersEntity(this);
			ParametersDTO response = entity.paramDayGenerateReport();
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
	
	public ParametersDTO monthReport() throws PersistenceException {
		ParametersEntity entity = null;
		try {
			entity = new ParametersEntity(this);
			ParametersDTO response = entity.paramMonthReport();
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
}