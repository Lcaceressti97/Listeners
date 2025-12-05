package hn.com.tigo.core.da.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.core.da.dto.DADetailReprocessDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class DADetailReprocessEntity extends EntityBase<DADetailReprocessDTO> {

	private String _coreSelect;

	public DADetailReprocessEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreSelect = "SELECT UUID, ID_REPROCESS, CLIENT, ACCOUNT, SUBSCRIBER, CYCLE, CREATED from DA_DETAIL_REPROCESS ";
	}

	@Override
	protected List<DADetailReprocessDTO> fillList(ResultSet resultSet) throws PersistenceException {
		DADetailReprocessDTO dto;
		ArrayList<DADetailReprocessDTO> lista = new ArrayList<DADetailReprocessDTO>();
		try {
			while (resultSet.next()) {
				dto = new DADetailReprocessDTO();
				dto.setUuid(resultSet.getString("UUID"));
				dto.setIdReprocess(resultSet.getString("ID_REPROCESS"));
				dto.setClient(resultSet.getString("CLIENT"));
				dto.setAccount(resultSet.getString("ACCOUNT"));
				dto.setSubscriber(resultSet.getString("SUBSCRIBER"));
				dto.setCycle(resultSet.getString("CYCLE"));
				dto.setCreated(resultSet.getDate("CREATED"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}
	
	public final List<DADetailReprocessDTO> selectDADReprocess(final String idReprocess, final String cycle) throws PersistenceException {
		String sql = _coreSelect + " WHERE ID_REPROCESS = ? AND CYCLE = ? ";
		return executeSelectStatement(sql, idReprocess, cycle);
	}

}
