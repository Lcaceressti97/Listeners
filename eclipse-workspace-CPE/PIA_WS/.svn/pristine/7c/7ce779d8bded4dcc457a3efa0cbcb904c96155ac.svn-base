package hn.com.tigo.pia.ws.dao;

import java.sql.Connection;

/**
 * The Class AbstractDAO.
 */
public abstract class AbstractDAO {

	/** The connection. */
	protected Connection connection = null;

	/**
	 * Instantiates a new abstract dao.
	 *
	 * @param connection the connection
	 */
	protected AbstractDAO(Connection connection) {
		setConnection(connection);
	}

	/**
	 * Gets the connection.
	 *
	 * @return the connection
	 */
	public Connection getConnection() {
		return connection;
	}

	/**
	 * Sets the connection.
	 *
	 * @param connection the new connection
	 */
	public void setConnection(Connection connection) {
		this.connection = connection;
	}
}
