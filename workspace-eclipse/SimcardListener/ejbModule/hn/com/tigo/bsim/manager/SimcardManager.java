package hn.com.tigo.bsim.manager;

import java.util.List;

import javax.sql.DataSource;

import hn.com.tigo.bsim.dto.SimcardControlDTO;
import hn.com.tigo.bsim.dto.SimcardModelDTO;
import hn.com.tigo.bsim.dto.SimcardOrderControlDTO;
import hn.com.tigo.bsim.dto.SimcardPadreDTO;
import hn.com.tigo.bsim.entity.SimcardControlEntity;
import hn.com.tigo.bsim.entity.SimcardDetailEntity;
import hn.com.tigo.bsim.entity.SimcardModelEntity;
import hn.com.tigo.bsim.entity.SimcardOrderControlEntity;
import hn.com.tigo.bsim.entity.SimcardPadreEntity;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * QueueProcessManager
 * 
 * @author Laurent G. Caceres
 * @version 1.0.0
 * @since 28/11/2023
 */

public class SimcardManager extends SessionBase {

	private static final Logger LOGGER = LogManager.getLogger(SimcardManager.class);

	public SimcardManager(final DataSource dataSource) throws PersistenceException {
		super(dataSource);
	}

	public List<SimcardControlDTO> getSimcardControlByStatus() throws PersistenceException {
		SimcardControlEntity entity = null;
		try {
			entity = new SimcardControlEntity(this);
			List<SimcardControlDTO> response = entity.getSimcardControlByStatus();
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<SimcardOrderControlDTO> getSimcardOrderControlFile() throws PersistenceException {
		SimcardOrderControlEntity entity = null;
		try {
			entity = new SimcardOrderControlEntity(this);
			List<SimcardOrderControlDTO> response = entity.getSimcardOrderControlFile();
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void updateStatus(final long status, final long idSimcardPadre, final long id) throws PersistenceException {
		SimcardControlEntity entity = null;
		try {
			entity = new SimcardControlEntity(this);
			entity.updateStatus(status, idSimcardPadre, id);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public void updateStatusOrderControl(final String status, final long id) throws PersistenceException {
		SimcardOrderControlEntity entity = null;
		try {
			entity = new SimcardOrderControlEntity(this);
			entity.updateStatus(status, id);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public void saveSimcardPadre(final String fileName, final String orderDate, final String customerName,
			final String quantity, final String type, final String artWork, final String profile, final String batch,
			final String transportKey, final String simReference, final String graphRef, final String imsi,
			final String serNB) throws PersistenceException {
		SimcardPadreEntity entity = null;
		try {
			entity = new SimcardPadreEntity(this);
			entity.saveSimcardPadre(fileName, orderDate, customerName, quantity, type, artWork, profile, batch,
					transportKey, simReference, graphRef, imsi, serNB);
		} catch (PersistenceException e) {
			LOGGER.error("Error al intentar guardar el registro. Detalles: " + e.getMessage(), e);
			throw e;
		}
	}

	public SimcardPadreDTO getLastId() throws PersistenceException {
		SimcardPadreEntity entity = null;
		try {
			entity = new SimcardPadreEntity(this);
			SimcardPadreDTO response = entity.getLastId();
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void saveSimcardDetail(final long idOrderControl, final String icc, final String imsi, final String imsib,
			final String ki, final String pin1, final String puk1, final String pin2, final String puk2,
			final String adm1, final String adm2, final String adm3, final String acc, final String status,
			String orderEbs, String customerEbs, String billingStatus, String model, String warehouse)
			throws PersistenceException {
		SimcardDetailEntity entity = null;
		try {
			entity = new SimcardDetailEntity(this);
			// Verifica si el detalle de SIM ya existe
			if (entity.existsSimcardDetail(icc, imsi)) {
				LOGGER.warn("El detalle de SIM con ICC: " + icc + " y IMSI: " + imsi + " ya existe. No se guardará.");
				return;
			}
			entity.saveSimcardDetail(idOrderControl, icc, imsi, imsib, ki, pin1, puk1, pin2, puk2, adm1, adm2, adm3,
					acc, status, orderEbs, customerEbs, billingStatus, model, warehouse);
		} catch (PersistenceException e) {
			LOGGER.error("Error al intentar guardar el detalle. Detalles: " + e.getMessage(), e);
			throw e;
		}
	}

	public SimcardModelDTO getSimcardModelById(final long id) throws PersistenceException {
		SimcardModelEntity entity = null;
		try {
			entity = new SimcardModelEntity(this);
			SimcardModelDTO response = entity.getSimcardModelById(id);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

}
