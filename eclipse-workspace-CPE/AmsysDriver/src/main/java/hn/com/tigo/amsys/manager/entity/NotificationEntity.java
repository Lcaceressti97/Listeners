package hn.com.tigo.amsys.manager.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * This Class manages the execution of a pl to data base.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.1
 * @see
 * @since 10/05/2018 05:47:57 PM 2018
 */
public class NotificationEntity extends EntityBase<NotificationEntity> {

	/** Attribute that determine tag. */
	private String response;

	/**
	 * Instantiates a new notification entity.
	 */
	public NotificationEntity() {
		super();
	}

	/**
	 * Instantiates a new notification entity.
	 *
	 * @param sessionBase
	 *            the session base
	 * @throws PersistenceException
	 *             the persistence exception
	 */
	public NotificationEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected List<NotificationEntity> fillList(ResultSet resultSet) throws PersistenceException {
		final List<NotificationEntity> lista = new ArrayList<>();
		try {
			while (resultSet.next()) {
				final NotificationEntity entity = new NotificationEntity();
				entity.setResponse(resultSet.getString("response"));
				lista.add(entity);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	/**
	 * Gets the response.
	 *
	 * @return the response
	 */
	public String getResponse() {
		return response;
	}

	/**
	 * Sets the response.
	 *
	 * @param response
	 *            the new response
	 */
	public void setResponse(String response) {
		this.response = response;
	}

}
