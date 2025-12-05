package hn.com.tigo.bsim.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import java.util.List;

import hn.com.tigo.bsim.dto.SimcardPadreDTO;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * Class SimcardPadreEntity. This class is linked to the SIMCARD_PADRE db
 * ASDCMMSSI table
 * 
 * @author Laurent G. Caceres
 * @since 28/11/2023
 */

public class SimcardPadreEntity extends EntityBase<SimcardPadreDTO> {

	private String _coreInsert;
	private String _coreSelectLastId;

	public SimcardPadreEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);

		_coreInsert = "INSERT INTO SIMCARD_PADRE (FILE_NAME, ORDER_DATE, CUSTOMER_NAME, QUANTITY, TYPE, ART_WORK, PROFILE, BATCH, TRANSPORT_KEY, SIM_REFERENCE, GRAPH_REF, IMSI, SER_NB) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
		_coreSelectLastId = "SELECT * FROM (SELECT * FROM SIMCARD_PADRE ORDER BY ID DESC) WHERE ROWNUM = 1";
	}

	@Override
	protected List<SimcardPadreDTO> fillList(ResultSet resultSet) throws PersistenceException {
		SimcardPadreDTO dto;
		ArrayList<SimcardPadreDTO> lista = new ArrayList<>();
		try {
			while (resultSet.next()) {
				dto = new SimcardPadreDTO();
				dto.setId(resultSet.getLong("ID"));
				dto.setFileName(resultSet.getString("FILE_NAME"));
				dto.setOrderDate(resultSet.getString("ORDER_DATE"));
				dto.setCustomerName(resultSet.getString("CUSTOMER_NAME"));
				dto.setQuantity(resultSet.getString("QUANTITY"));
				dto.setType(resultSet.getString("TYPE"));
				dto.setArtWork(resultSet.getString("ART_WORK"));
				dto.setProfile(resultSet.getString("PROFILE"));
				dto.setBatch(resultSet.getString("BATCH"));
				dto.setTransportKey(resultSet.getString("TRANSPORT_KEY"));
				dto.setSimReference(resultSet.getString("SIM_REFERENCE"));
				dto.setGraphRef(resultSet.getString("GRAPH_REF"));
				dto.setImsi(resultSet.getString("IMSI"));
				dto.setSerNB(resultSet.getString("SER_NB"));

				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public final void saveSimcardPadre(final String fileName, final String orderDate, final String customerName,
			final String quantity, final String type, final String artWork, final String profile, final String batch,
			final String transportKey, final String simReference, final String graphRef, final String imsi,
			final String serNB) throws PersistenceException {
		try {
			System.out.println("Executing SQL: " + _coreInsert);

			System.out.println("Values: " + fileName + ", " + orderDate + ", " + customerName + ", " + quantity + ", "
					+ type + ", " + artWork + ", " + profile + ", " + batch + ", " + transportKey + ", " + simReference
					+ ", " + graphRef + ", " + imsi + ", " + serNB);

			executeInsertStatement(_coreInsert, fileName, orderDate, customerName, quantity, type, artWork, profile,
					batch, transportKey, simReference, graphRef, imsi, serNB);
		} catch (PersistenceException e) {
			e.printStackTrace();
			throw e;
		}
	}

	public final SimcardPadreDTO getLastId() throws PersistenceException {
	    List<SimcardPadreDTO> result = executeSelectStatement(_coreSelectLastId);
	    if (!result.isEmpty()) {
	        return result.get(0);
	    } else {
	        return null;
	    }
	}


}
