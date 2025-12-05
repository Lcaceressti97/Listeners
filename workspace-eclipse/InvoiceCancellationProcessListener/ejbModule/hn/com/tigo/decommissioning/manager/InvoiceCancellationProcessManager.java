package hn.com.tigo.decommissioning.manager;

import java.util.Date;
import java.util.HashMap;
import java.util.List;

import javax.sql.DataSource;

import hn.com.tigo.decommissioning.dto.BillingDTO;
import hn.com.tigo.decommissioning.dto.ChannelDTO;
import hn.com.tigo.decommissioning.entity.BillingEntity;
import hn.com.tigo.decommissioning.entity.ChannelEntity;
import hn.com.tigo.decommissioning.entity.ConfigParametersEntity;
import hn.com.tigo.decommissioning.entity.ControlCancellationEntity;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class InvoiceCancellationProcessManager extends SessionBase {

	public InvoiceCancellationProcessManager(final DataSource dataSource) throws PersistenceException {
		super(dataSource);
	}

	public List<BillingDTO> getListUnissuedInvoices() throws PersistenceException {
		BillingEntity entity = null;
		try {
			entity = new BillingEntity(this);
			List<BillingDTO> response = entity.getUnissuedInvoices();
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void saveControlCancellation(final long idPrefecture, final long typeCancellation, final String description,
			final String userCreate, final Date created) throws PersistenceException {
		ControlCancellationEntity entity = null;
		try {
			entity = new ControlCancellationEntity(this);
			entity.saveControlCancellation(idPrefecture, typeCancellation, description, userCreate, created);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public void updateStatus(final long status, final long id) throws PersistenceException {
		BillingEntity entity = null;
		try {
			entity = new BillingEntity(this);
			entity.updateStatusInvoice(status, id);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public HashMap<String, String> listAllParamByIdApplication(final long idApplication) throws PersistenceException {
		ConfigParametersEntity entity = null;
		try {
			entity = new ConfigParametersEntity(this);
			HashMap<String, String> response = entity.listAllParamByIdApplication(idApplication);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<ChannelDTO> getChannelById(final long id) throws PersistenceException {
		ChannelEntity entity = null;
		try {
			entity = new ChannelEntity(this);
			List<ChannelDTO> response = entity.getChannelById(id);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}
}
