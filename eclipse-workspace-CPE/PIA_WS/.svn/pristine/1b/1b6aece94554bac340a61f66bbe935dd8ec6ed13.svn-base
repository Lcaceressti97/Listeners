package hn.com.tigo.pia.ws.db;

import hn.com.tigo.pia.ws.util.ContextProperties;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Collections;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;
import javax.sql.DataSource;

import org.apache.log4j.Logger;

	/**
	 * The Class ConnectionManager.
	 */
	public class ConnectionManager {

	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(ConnectionManager.class);

	/** The Constant JNDI_NAME. */
	private static final String JNDI_NAME = "jndi.dataSource";

	private static final String MSJ_ERROR_CLOSE="Error cerrando el Statement.";

	/** The initial context. */
	private static InitialContext initialContext;

	/** The env context. */
	private static Context envContext;

	/** The Constant LOGGER. */

	/** The cache. */
	private static Map<String, Object> cache;

	/**
	 * Instantiates a new connection manager.
	 */
	private ConnectionManager(){
	}

	static {
		try {
			initialContext = new InitialContext();
			envContext = (Context) initialContext.lookup("java:/comp/env");
			cache = Collections.synchronizedMap(new HashMap<String, Object>());
		} catch (NamingException e) {
			LOGGER.error("Error inicializando el contexto de la conexión.", e);
		}
	}

	/**
	 * Gets the EAF connection.
	 *
	 * @return the EAF connection
	 * @throws DBConnectionException the DB connection exception
	 */
	public static Connection getEAFConnection() throws DBConnectionException {
		try {
			DataSource dataSource = null;
			if(cache.containsKey(ContextProperties.getProperty(JNDI_NAME))){
				dataSource = (DataSource)cache.get(ContextProperties.getProperty(JNDI_NAME));
			} else{
				dataSource = (DataSource)envContext.lookup(ContextProperties.getProperty(JNDI_NAME));
				cache.put(ContextProperties.getProperty(JNDI_NAME), dataSource);
			}
			return dataSource.getConnection();
		} catch (NamingException e) {
			throw new DBConnectionException("No se encontró el recurso: " + ContextProperties.getProperty(JNDI_NAME), e);
		} catch (SQLException e) {
			throw new DBConnectionException("No se pudo obtener la conexión a base de datos", e);
		}
	}

	/**
	 * Gets the connection.
	 *
	 * @param lookupName the lookup name
	 * @return the connection
	 * @throws DBConnectionException the DB connection exception
	 */
	public static Connection getConnection(String lookupName) throws DBConnectionException {
		try {
			InitialContext ic = new InitialContext();
			DataSource ds = (DataSource) ic.lookup(lookupName);
			return ds.getConnection();
		} catch (NamingException e) {
			throw new DBConnectionException("No se encontró el recurso: " + lookupName, e);
		} catch (SQLException e) {
			throw new DBConnectionException("No se pudo obtener la conexión a base de datos", e);
		}
	}

	/**
	 * Close.
	 *
	 * @param rs the rs
	 * @param statement the statement
	 */
	public static void close(ResultSet rs, Statement statement) {
		if (rs != null) {
			try {
				rs.close();
			} catch (SQLException e) {
				LOGGER.error("Error cerrando el ResultSet.", e);
			}
		}
		close(statement);
	}

	/**
	 * Close.
	 *
	 * @param statement the statement
	 */
	public static void close(Statement statement) {
		if (statement != null) {
			try {
				statement.close();
			} catch (SQLException e) {
				LOGGER.error(MSJ_ERROR_CLOSE, e);
			}
		}
	}

	/**
	 * Close connection.
	 *
	 * @param connection the connection
	 */
	public static void closeConnection(Connection connection) {
		if (connection != null) {
			try {
				connection.close();
			} catch (SQLException e) {
				LOGGER.error(MSJ_ERROR_CLOSE, e);
			}
		}
	}

	/**
	 * Commit.
	 *
	 * @param connection the connection
	 */
	public static void commit(Connection connection) {
		if (connection != null) {
			try {
				connection.commit();
			} catch (SQLException e) {
				LOGGER.error(MSJ_ERROR_CLOSE, e);
			}
		}
	}

	/**
	 * Rollback.
	 *
	 * @param connection the connection
	 */
	public static void rollback(Connection connection) {
		if (connection != null) {
			try {
				connection.rollback();
			} catch (SQLException e) {
				LOGGER.error(MSJ_ERROR_CLOSE, e);
			}
		}
	}

	/**
	 * Gets the ldap connection.
	 *
	 * @return the ldap connection
	 * @throws LDAPConnectionException the LDAP connection exception
	 */
	public static DirContext getLdapConnection() throws LDAPConnectionException {
		Hashtable<String, String> env = new Hashtable<String, String>();
		DirContext ctx = null;

		env.put(Context.INITIAL_CONTEXT_FACTORY, ContextProperties.getProperty("ldap.context"));
		env.put(Context.PROVIDER_URL,ContextProperties.getProperty("ldap.url") + ContextProperties.getProperty("ldap.domain"));
		env.put(Context.SECURITY_AUTHENTICATION, "simple");
		env.put(Context.SECURITY_PRINCIPAL,ContextProperties.getProperty("ldap.user"));
		env.put(Context.SECURITY_CREDENTIALS,ContextProperties.getProperty("ldap.password"));
		try {
			ctx = new InitialDirContext(env);
		} catch (NamingException e) {
			throw new LDAPConnectionException("No se pudo obtener el contexto LDAP", e);
		}

		return ctx;
	}
}
