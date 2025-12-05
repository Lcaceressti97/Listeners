package hn.com.tigo.core.exo.invoice.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.exo.invoice.dto.DistFileResumeParamDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class DistFileResumerParamEntity extends EntityBase<DistFileResumeParamDTO>{



/** The core select. */
private final String _coreSelect;

 /**
  * Instantiates a new listener dist file resume param entity.
  *
  * @param sessionBase the session base
  * @throws PersistenceException the persistence exception
  */
 public DistFileResumerParamEntity(final SessionBase sessionBase) throws PersistenceException {
    super(sessionBase);
    _coreSelect = "SELECT DISTINCT A.ID_PROCESS_FILE FROM LISTENER_DIST_FILE_RESUME A, LISTENER_DIST_FILE_EXONERADOS B WHERE A.CUSTCODE=B.CUSTCODE AND A.ID_DIST = 1 AND A.STATUS = ? AND B.ACCOUNT_INFO_5 IS NOT NULL AND TRUNC(TO_DATE(A.CREATED_DATE, 'dd-MM-yyyy')) <= TRUNC(TO_DATE(SYSDATE, 'dd-MM-yyyy')) AND ROWNUM < 501";
}
 
/**
 * Fill list.
 *
 * @param result the result
 * @return the array list
 * @throws PersistenceException the persistence exception
 */
@Override
protected final ArrayList<DistFileResumeParamDTO> fillList(ResultSet result) throws PersistenceException {
	DistFileResumeParamDTO dto;
    ArrayList<DistFileResumeParamDTO> lista = new ArrayList<>();
    try {
        while (result.next()) {
            dto = new DistFileResumeParamDTO();
            dto.setIdProcessFile(result.getLong("ID_PROCESS_FILE"));
            lista.add(dto);
        }
        return lista;
    } catch (SQLException e) {
        throw new PersistenceException(PersistenceError.SQL, e);
    }
}


/**
 * Dist resume by id process.
 *
 * @param status the status
 * @return the list
 * @throws PersistenceException the persistence exception
 */
public final List<DistFileResumeParamDTO> distResumeByIdProcess(final long status) throws PersistenceException {
    return executeSelectStatement(_coreSelect,status);
}

}
