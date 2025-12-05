package hn.com.tigo.queue.manager;

import java.util.List;

import javax.sql.DataSource;

import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.queue.dto.GenerationReportInvDTO;
import hn.com.tigo.queue.entity.GenerationReportInvEntity;

public class AsdcmmssiManager extends SessionBase {

	public AsdcmmssiManager(final DataSource dataSource) throws PersistenceException {
		super(dataSource);
	}

	public List<GenerationReportInvDTO> getReportInvByStatus() throws PersistenceException {
		GenerationReportInvEntity entity = null;
		try {
			entity = new GenerationReportInvEntity(this);
			List<GenerationReportInvDTO> response = entity.getReportInvByStatus();
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void updateStatus(final long status, final long id) throws PersistenceException {
		GenerationReportInvEntity entity = null;
		try {
			entity = new GenerationReportInvEntity(this);
			entity.updateStatus(status, id);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}
}
