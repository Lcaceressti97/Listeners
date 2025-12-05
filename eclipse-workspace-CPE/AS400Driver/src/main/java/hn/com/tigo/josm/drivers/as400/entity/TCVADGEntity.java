package hn.com.tigo.josm.drivers.as400.entity;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TCVADGEntity extends EntityBase<TCVADGEntity> {

	private double deposit;

	public TCVADGEntity() {
		super();
	}

	public TCVADGEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}

	@Override
	protected List<TCVADGEntity> fillList(final ResultSet resultSet) throws PersistenceException {

		final List<TCVADGEntity> result = new ArrayList<TCVADGEntity>();

		try {
			while (resultSet.next()) {
				final TCVADGEntity v1TelexiEntity = new TCVADGEntity();
				v1TelexiEntity.setDeposit(resultSet.getDouble("TCVADG"));
				result.add(v1TelexiEntity);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

		return result;
	}
	
	public final TCVADGEntity selectRows(final String codigoPlan) throws PersistenceException {
		String sql = "Select TCVADG From V4STCD.V1DEPGAP Where TCCOPL = ? ";
		List<TCVADGEntity> tempDTO= executeSelectStatement(sql, codigoPlan);
		return tempDTO.isEmpty()?null:tempDTO.iterator().next();
	}

	/**
	 * @return the deposit
	 */
	public final double getDeposit() {
		return deposit;
	}

	/**
	 * @param deposit the deposit to set
	 */
	public final void setDeposit(double deposit) {
		this.deposit = deposit;
	}

}
