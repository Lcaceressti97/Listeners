package hn.com.tigo.ebs.manager;

import java.util.List;

import javax.sql.DataSource;

import hn.com.tigo.ebs.dto.EbsProvisioningDTO;
import hn.com.tigo.ebs.dto.SerialRangeDTO;
import hn.com.tigo.ebs.entity.EbsProvisioningEntity;
import hn.com.tigo.ebs.entity.SerialRangeEntity;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * ProvisioningManager
 * 
 * @author Laurent G. Caceres
 * @version 1.0.0
 * @since 13/12/2024
 */

public class ProvisioningManager extends SessionBase {

	public ProvisioningManager(final DataSource dataSource) throws PersistenceException {
		super(dataSource);
	}

	public List<EbsProvisioningDTO> getEbsProvisioning() throws PersistenceException {
		EbsProvisioningEntity entity = null;
		try {
			entity = new EbsProvisioningEntity(this);
			List<EbsProvisioningDTO> response = entity.getEbsProvisioning();
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void updateStatusEbsProvisioning(final String status, final int quantity, final String detail,
			final String result, final int retryNumber, final long id) throws PersistenceException {
		EbsProvisioningEntity entity = null;
		try {
			entity = new EbsProvisioningEntity(this);
			entity.updateStatus(status, quantity, detail, result, retryNumber, id);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}
	
	public void incrementRetryNumber(final long id) throws PersistenceException {
		EbsProvisioningEntity entity = null;
		try {
			entity = new EbsProvisioningEntity(this);
			entity.incrementRetryNumber(id);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	
	public List<SerialRangeDTO> getSerialRanges(long fileId) throws PersistenceException {
		SerialRangeEntity entity = null;
		try {
			entity = new SerialRangeEntity(this);
			return entity.getSerialRanges(fileId);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}
}
