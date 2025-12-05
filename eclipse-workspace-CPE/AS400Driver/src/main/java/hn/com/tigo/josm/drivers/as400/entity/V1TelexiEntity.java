package hn.com.tigo.josm.drivers.as400.entity;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class V1TelexiEntity extends EntityBase<V1TelexiEntity> {

	private String msisdn;

	private String state;

	public V1TelexiEntity() {
		super();
	}

	public V1TelexiEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}

	@Override
	protected List<V1TelexiEntity> fillList(final ResultSet resultSet) throws PersistenceException {

		final List<V1TelexiEntity> result = new ArrayList<V1TelexiEntity>();

		try {
			while (resultSet.next()) {
				final V1TelexiEntity v1TelexiEntity = new V1TelexiEntity();
				v1TelexiEntity.setMsisdn(resultSet.getString("TCNTEL"));
				v1TelexiEntity.setState(resultSet.getString("TCESTA"));
				result.add(v1TelexiEntity);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

		return result;
	}

	public List<V1TelexiEntity> selectRows(final String codigoPlan) throws PersistenceException {
		List<V1TelexiEntity> result = null;
		final String select = "Select TCNTEL,TCESTA From V4STCD.V1TELEXI Where TCNTEL = ?";
		result = super.executeSelectStatement(select, codigoPlan);

		return result;
	}

	public String getMsisdn() {
		return msisdn;
	}

	public void setMsisdn(final String msisdn) {
		this.msisdn = msisdn;
	}

	public String getState() {
		return state;
	}

	public void setState(final String state) {
		this.state = state;
	}

}
