package hn.com.tigo.da.manager;

import java.util.Date;
import java.util.List;

import javax.sql.DataSource;

import hn.com.tigo.da.dto.DaBacAsDTO;
import hn.com.tigo.da.dto.DaCardInfoDTO;
import hn.com.tigo.da.entity.DaBacAsEntity;
import hn.com.tigo.da.entity.DaBankIncluAndExcluEntity;
import hn.com.tigo.da.entity.DaCardInfoEntity;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class DaBacAsManager extends SessionBase {

	public DaBacAsManager(final DataSource dataSource) throws PersistenceException {
		super(dataSource);
	}

	public void saveDaBankIncluAndExclu(final String typeTran, final String anexo, final String noCard,
			final String expDate, final String cycle, final Date created) throws PersistenceException {
		DaBankIncluAndExcluEntity entity = null;
		try {
			entity = new DaBankIncluAndExcluEntity(this);
			entity.saveDaBankIncluAndExclu(typeTran, anexo, noCard, expDate, cycle, created);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<DaBacAsDTO> getListDaBacAsByCcest() throws PersistenceException {
		DaBacAsEntity entity = null;
		try {
			entity = new DaBacAsEntity(this);
			List<DaBacAsDTO> response = entity.getAllByCcest();
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<DaBacAsDTO> getListDaBacAsByCcest2() throws PersistenceException {
		DaBacAsEntity entity = null;
		try {
			entity = new DaBacAsEntity(this);
			List<DaBacAsDTO> response = entity.getAllByCcest2();
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public List<DaCardInfoDTO> getListDaCardInfo(final String acctcode) throws PersistenceException {
		DaCardInfoEntity entity = null;
		try {
			entity = new DaCardInfoEntity(this);
			List<DaCardInfoDTO> response = entity.getCardInfoByAcctcode(acctcode);
			return response;
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());

		}
	}

	public void updateStatusCcest(final String status, final String tcnfol) throws PersistenceException {
		DaBacAsEntity entity = null;
		try {
			entity = new DaBacAsEntity(this);
			entity.updateStatusCcest(status, tcnfol);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

	public void updateStatusCcest2(final String status, final String ctacbs) throws PersistenceException {
		DaBacAsEntity entity = null;
		try {
			entity = new DaBacAsEntity(this);
			entity.updateStatusCcest2(status, ctacbs);
		} catch (PersistenceException e) {
			throw new PersistenceException(e.getMessage());
		}
	}

}
