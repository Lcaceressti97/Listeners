package hn.com.tigo.da.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.da.dto.DaBacAsDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * Class DaBacAsEntity. This class is linked to the DA_BAC_AS db BANK table
 * 
 * @author Laurent Caceres
 * @since 20/06/2023
 */
public class DaBacAsEntity extends EntityBase<DaBacAsDTO> {

	private String _coreSelectByCcest;
	private String _coreSelectByCcest2;
	private String _coreUpdateCcest;
	private String _coreUpdateCcest2;

	public DaBacAsEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreSelectByCcest = "SELECT * FROM DA_BAC_AS WHERE CCEST = '0' AND ROWNUM  < 1001";
		_coreSelectByCcest2 = "SELECT * FROM DA_BAC_AS WHERE CCEST = '1' AND CCEST2 = '0' AND ROWNUM  < 1001";
		_coreUpdateCcest = "UPDATE DA_BAC_AS SET CCEST = ? WHERE TCNFOL =? ";
		_coreUpdateCcest2 = "UPDATE DA_BAC_AS SET CCEST2 = ? WHERE CTACBS =? ";

	}

	@Override
	protected final ArrayList<DaBacAsDTO> fillList(ResultSet result) throws PersistenceException {
		DaBacAsDTO dto;
		ArrayList<DaBacAsDTO> list = new ArrayList<DaBacAsDTO>();
		try {
			while (result.next()) {
				dto = new DaBacAsDTO();
				dto.setTcnfol(result.getString("TCNFOL"));
				dto.setCtacbs(result.getString("CTACBS"));
				dto.setCcncta(result.getString("CCNCTA"));
				dto.setCciclo(result.getString("CCICLO"));
				dto.setCcven(result.getString("CCVEN"));
				dto.setCcest(result.getString("CCEST"));
				dto.setCcest2(result.getString("CCEST2"));
				list.add(dto);
			}
			return list;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final List<DaBacAsDTO> getAllByCcest() throws PersistenceException {
		return executeSelectStatement(_coreSelectByCcest);
	}

	public final List<DaBacAsDTO> getAllByCcest2() throws PersistenceException {
		return executeSelectStatement(_coreSelectByCcest2);
	}

	public final void updateStatusCcest(final String status, final String tcnfol) throws PersistenceException {
		executeUpdateStatement(_coreUpdateCcest, status, tcnfol);
	}

	public final void updateStatusCcest2(final String status, final String ctacbs) throws PersistenceException {
		executeUpdateStatement(_coreUpdateCcest2, status, ctacbs);
	}

}
