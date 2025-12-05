package hn.com.tigo.josm.drivers.as400.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;


/**
 * The V1GruFacEntity class is a entity that find the billingDay of client.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 10/07/2015 09:50:19 AM 2015
 */
public class V1GruFacEntity extends EntityBase<V1GruFacEntity>{

	/** Attribute that determine billingDay. */
	private String billingDay;
	
	/**
	 * Instantiates a new v1 gru fac entity.
	 */
	public V1GruFacEntity(){
		super();
	}
	
	/**
	 * Instantiates a new v1 gru fac entity.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public V1GruFacEntity(final SessionBase sessionBase) throws PersistenceException{
		super(sessionBase);
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<V1GruFacEntity> fillList(ResultSet resultSet) throws PersistenceException {
		final List<V1GruFacEntity> result = new ArrayList<V1GruFacEntity>();

		try {
			while (resultSet.next()) {
				final V1GruFacEntity v1GruFacEntity = new V1GruFacEntity();
				v1GruFacEntity.setBillingDay(resultSet.getString("TCDI01"));
				result.add(v1GruFacEntity);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}

		return result;
	}
	
	/**
	 * Method responsible to consult the entity information .
	 *
	 * @param billingCycle the billing cycle
	 * @return the list
	 * @throws PersistenceException the persistence exception
	 */
	public List<V1GruFacEntity> selectRows(final String billingCycle) throws PersistenceException{
		List<V1GruFacEntity> result = null;
		final String query = "select TCDI01 from V4STCD.V1GRUFAC where TCCGRF = ?";
		result = super.executeSelectStatement(query, billingCycle);
		return result;
	}

	/**
	 * Method responsible to gets the billing day.
	 *
	 * @return the billing day
	 */
	public String getBillingDay() {
		return billingDay;
	}

	/**
	 * Method responsible to sets the billing day.
	 *
	 * @param billingDay the new billing day
	 */
	public void setBillingDay(String billingDay) {
		this.billingDay = billingDay;
	}
	
	

}
