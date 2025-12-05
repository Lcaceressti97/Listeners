package hn.com.tigo.josm.drivers.as400.entity;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * V1PlaComEntity.
 *
 * @author Jhon Fredy Cortes Gaspar <mailto:jfgaspar@stefanini.com />
 * @version 1.0
 * @since 07-01-2015 06:15:52 PM 2015
 */
public class V1PlaComEntity extends EntityBase<V1PlaComEntity> {

	/** The plan code. */
	private String planCode;

	/** The subscriber type. */
	private String subscriberType;

	/**
	 * Instantiates a new v1 pla com entity.
	 */
	public V1PlaComEntity() {
		super();
	}

	/**
	 * Instantiates a new v1 pla com entity.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public V1PlaComEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<V1PlaComEntity> fillList(final ResultSet resultSet) throws PersistenceException {

		final ArrayList<V1PlaComEntity> result = new ArrayList<V1PlaComEntity>();

		try {
			while (resultSet.next()) {
				final V1PlaComEntity v1PlaComEntity = new V1PlaComEntity();
				v1PlaComEntity.setPlanCode(resultSet.getString("PLCOPL"));
				v1PlaComEntity.setSubscriberType(resultSet.getString("PLCTPL"));
				result.add(v1PlaComEntity);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

		return result;
	}

	/**
	 * Select rows.
	 *
	 * @param codigoPlan the codigo plan
	 * @return the list
	 * @throws PersistenceException the persistence exception
	 */
	public List<V1PlaComEntity> selectRows(final String codigoPlan) throws PersistenceException {
		List<V1PlaComEntity> result = null;
		final String select = "Select PLCOPL,PLCTPL From V4STCD.V1PLACOM Where PLCOPL = ?";
		result = super.executeSelectStatement(select, codigoPlan);

		return result;
	}

	/**
	 * Gets the subscriber type.
	 *
	 * @return the subscriber type
	 */
	public String getSubscriberType() {
		return subscriberType;
	}

	/**
	 * Sets the subscriber type.
	 *
	 * @param plcTpl the new subscriber type
	 */
	public void setSubscriberType(final String plcTpl) {
		this.subscriberType = plcTpl;
	}

	/**
	 * Gets the plan code.
	 *
	 * @return the plan code
	 */
	public String getPlanCode() {
		return planCode;
	}

	/**
	 * Sets the plan code.
	 *
	 * @param tccOpl the new plan code
	 */
	public void setPlanCode(final String tccOpl) {
		this.planCode = tccOpl;
	}

}
