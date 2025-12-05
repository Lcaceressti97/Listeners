package hn.com.tigo.bsim.entity;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.bsim.dto.SimcardDetailDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * Class SimcardDetailEntity. This class is linked to the SIMCARD_DETAIL db
 * ASDCMMSSI table
 * 
 * @author Laurent G. Caceres
 * @since 28/11/2023
 */

public class SimcardDetailEntity extends EntityBase<SimcardDetailDTO> {

	private String _coreInsert;

	public SimcardDetailEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);

		_coreInsert = "INSERT INTO SIMCARD_DETAIL (ID_ORDER_CONTROL, ICC, IMSI, IMSIB, KI, PIN1, PUK1, PIN2, PUK2, ADM1, ADM2, ADM3, ACC,STATUS,ORDER_EBS,CUSTOMER_EBS,BILLING_STATUS,MODEL,WAREHOUSE) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
	}

	@Override
	protected List<SimcardDetailDTO> fillList(ResultSet resultSet) throws PersistenceException {
		SimcardDetailDTO dto;
		ArrayList<SimcardDetailDTO> lista = new ArrayList<>();
		try {
			while (resultSet.next()) {
				dto = new SimcardDetailDTO();
				dto.setId(resultSet.getLong("ID"));
				dto.setIdOrderControl(resultSet.getLong("ID_ORDER_CONTROL"));
				dto.setIcc(resultSet.getString("ICC"));
				dto.setImsi(resultSet.getString("IMSI"));
				dto.setImsib(resultSet.getString("IMSIB"));
				dto.setKi(resultSet.getString("KI"));
				dto.setPin1(resultSet.getString("PIN1"));
				dto.setPuk1(resultSet.getString("PUK1"));
				dto.setPin2(resultSet.getString("PIN2"));
				dto.setPuk2(resultSet.getString("PUK2"));
				dto.setAdm1(resultSet.getString("ADM1"));
				dto.setAdm2(resultSet.getString("ADM2"));
				dto.setAdm3(resultSet.getString("ADM3"));
				dto.setAcc(resultSet.getString("ACC"));
				dto.setStatus(resultSet.getString("STATUS"));
				dto.setOrderEbs(resultSet.getString("ORDER_EBS"));
				dto.setCustomerEbs(resultSet.getString("CUSTOMER_EBS"));
				dto.setBillingStatus(resultSet.getString("BILLING_STATUS"));
				dto.setModel(resultSet.getString("MODEL"));
				dto.setWarehouse(resultSet.getString("WAREHOUSE"));

				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	public boolean existsSimcardDetail(String icc, String imsi) throws PersistenceException {
		String query = "SELECT COUNT(*) FROM SIMCARD_DETAIL WHERE ICC = ? AND IMSI = ?";
		try (PreparedStatement statement = getConnection().prepareStatement(query)) {
			statement.setString(1, icc);
			statement.setString(2, imsi);

			ResultSet resultSet = statement.executeQuery();
			if (resultSet.next()) {
				return resultSet.getInt(1) > 0;
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
		return false;
	}

	public final void saveSimcardDetail(final long idOrderControl, final String icc, final String imsi,
			final String imsib, final String ki, final String pin1, final String puk1, final String pin2,
			final String puk2, final String adm1, final String adm2, final String adm3, final String acc,
			final String status, String orderEbs, String customerEbs, String billingStatus, String model,
			String warehouse) throws PersistenceException {
		try {

			executeInsertStatement(_coreInsert, idOrderControl, icc, imsi, imsib, ki, pin1, puk1, pin2, puk2, adm1,
					adm2, adm3, acc, status, orderEbs, customerEbs, billingStatus, model, warehouse);
		} catch (PersistenceException e) {
			e.printStackTrace();
			throw e;
		}
	}

}
