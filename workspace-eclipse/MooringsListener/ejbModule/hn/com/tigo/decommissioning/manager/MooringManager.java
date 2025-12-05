package hn.com.tigo.decommissioning.manager;

import java.util.List;

import javax.sql.DataSource;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import hn.com.tigo.decommissioning.dto.MooringBillingDTO;
import hn.com.tigo.decommissioning.dto.MooringDTO;
import hn.com.tigo.decommissioning.entity.MooringBillingEntity;
import hn.com.tigo.decommissioning.entity.MooringEntity;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class MooringManager extends SessionBase {

	private static final Logger LOGGER = LogManager.getLogger(MooringManager.class);

	public MooringManager(final DataSource dataSource) throws PersistenceException {
		super(dataSource);
	}

	public List<MooringBillingDTO> getListExpiredMoorings() throws PersistenceException {
		MooringBillingEntity entity = null;
		try {
			entity = new MooringBillingEntity(this);
			List<MooringBillingDTO> response = entity.getExpiredMoorings();
			return response;
		} catch (PersistenceException e) {
		    LOGGER.error("Error al obtener las moratorias expiradas", e);
		    throw new PersistenceException(e.getMessage(), e); 
		}
	}

	public void updateStatus(final String status, final long id) throws PersistenceException {
		MooringBillingEntity entity = null;
		try {
			entity = new MooringBillingEntity(this);
			entity.updateStatusInvoice(status, id);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public List<MooringDTO> getMooringsByIdMooringBilling(final long idMooringBilling) throws PersistenceException {
		MooringEntity entity = null;
		try {
			entity = new MooringEntity(this);
			List<MooringDTO> response = entity.getMooringsByIdMooringBilling(idMooringBilling);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void updateStatusMooring(final long status, final long idMooringBilling) throws PersistenceException {
		MooringEntity entity = null;
		try {
			entity = new MooringEntity(this);
			entity.updateStatusMooring(status, idMooringBilling);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

}