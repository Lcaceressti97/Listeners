package hn.com.tigo.bsim.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.bsim.dto.SimcardOrderControlDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * Class SimcardOrderControlEntity. This class is linked to the
 * SIMCARD_ORDER_CONTROL db ASDCMMSSI table
 * 
 * @author Laurent G. Caceres
 * @since 22/04/2023
 */

public class SimcardOrderControlEntity extends EntityBase<SimcardOrderControlDTO> {

	private String _coreSelect;
	private String _coreUpdateStatus;

	public SimcardOrderControlEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);

		_coreSelect = "SELECT * FROM SIMCARD_ORDER_CONTROL WHERE STATUS = 'P'";
		_coreUpdateStatus = "UPDATE SIMCARD_ORDER_CONTROL SET STATUS = ? WHERE ID =? ";

	}

	@Override
	protected List<SimcardOrderControlDTO> fillList(ResultSet resultSet) throws PersistenceException {
		SimcardOrderControlDTO dto;
		ArrayList<SimcardOrderControlDTO> lista = new ArrayList<>();
		try {
			while (resultSet.next()) {
				dto = new SimcardOrderControlDTO();
				dto.setId(resultSet.getLong("ID"));
				dto.setIdSupplier(resultSet.getLong("ID_SUPPLIER"));
				dto.setSupplierName(resultSet.getString("SUPPLIER_NAME"));
				dto.setNoOrder(resultSet.getLong("NO_ORDER"));
				dto.setUserName(resultSet.getString("USER_NAME"));
				dto.setCustomerName(resultSet.getString("CUSTOMER_NAME"));
				dto.setInitialImsi(resultSet.getString("INITIAL_IMSI"));
				dto.setInitialIccd(resultSet.getString("INITIAL_ICCD"));
				dto.setOrderQuantity(resultSet.getLong("ORDER_QUANTITY"));
				dto.setFileName(resultSet.getString("FILE_NAME"));
				dto.setOrderFile(resultSet.getString("ORDER_FILE"));
				dto.setOrderDetailFile(resultSet.getString("ORDER_DETAIL_FILE"));
				dto.setCreatedDate(resultSet.getDate("CREATED_DATE"));
				dto.setCustomer(resultSet.getString("CUSTOMER"));
				dto.setHlr(resultSet.getString("HLR"));
				dto.setBatch(resultSet.getString("BATCH"));
				dto.setKey(resultSet.getString("KEY"));
				dto.setType(resultSet.getString("TYPE"));
				dto.setArt(resultSet.getString("ART"));
				dto.setGraphic(resultSet.getString("GRAPHIC"));
				dto.setModel(resultSet.getString("MODEL"));
				dto.setVersionSize(resultSet.getString("VERSION_SIZE"));
				dto.setStatus(resultSet.getString("STATUS"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final List<SimcardOrderControlDTO> getSimcardOrderControlFile() throws PersistenceException {
		return executeSelectStatement(_coreSelect);
	}

	public final void updateStatus(final String status, final long id) throws PersistenceException {
		executeUpdateStatement(_coreUpdateStatus, status, id);
	}
}
