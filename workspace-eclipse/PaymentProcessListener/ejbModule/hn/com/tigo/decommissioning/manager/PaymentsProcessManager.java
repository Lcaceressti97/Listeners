package hn.com.tigo.decommissioning.manager;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;

import javax.sql.DataSource;

import hn.com.tigo.decommissioning.dto.PaymentsNavegaDTO;
import hn.com.tigo.decommissioning.entity.ConfigParametersEntity;
import hn.com.tigo.decommissioning.entity.PaymentsNavegaEntity;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class PaymentsProcessManager extends SessionBase {

	public PaymentsProcessManager(final DataSource dataSource) throws PersistenceException {
		super(dataSource);
	}

	public List<PaymentsNavegaDTO> getListPayment() throws PersistenceException {
		PaymentsNavegaEntity entity = null;
		try {
			entity = new PaymentsNavegaEntity(this);
			List<PaymentsNavegaDTO> response = entity.getPayments();
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void updateStatusPayment(final String status, final BigDecimal receiptNumber, final long id)
			throws PersistenceException {
		PaymentsNavegaEntity entity = null;
		try {
			entity = new PaymentsNavegaEntity(this);
			entity.updateStatusPayment(status, receiptNumber, id);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public HashMap<String, String> listAllParamByProcess(final long idProcess) throws PersistenceException {
		ConfigParametersEntity entity = null;
		try {
			entity = new ConfigParametersEntity(this);
			HashMap<String, String> response = entity.listAllParamByProcess(idProcess);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

}
