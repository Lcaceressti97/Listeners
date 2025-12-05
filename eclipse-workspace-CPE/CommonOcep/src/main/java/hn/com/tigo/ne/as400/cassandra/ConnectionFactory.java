package hn.com.tigo.ne.as400.cassandra;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.datastax.driver.core.PreparedStatement;
import com.fasterxml.jackson.databind.ObjectMapper;

import hn.com.tigo.cpe.cassandra.common.Configuration;
import hn.com.tigo.cpe.cassandra.common.ConnectionManager;
import hn.com.tigo.cpe.cassandra.core.CassandraSession;
import hn.com.tigo.ne.as400.constants.AS400Constants;
import hn.com.tigo.ne.as400.queries.AS400Queries;
import hn.com.tigo.ne.common.utils.ConfigurationService;

/**
 * A factory for creating Connection objects.
 */
public final class ConnectionFactory {

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(ConnectionFactory.class);

	/** Attribute that determine a Constant of PATH. */
	private static final String PATH = "./properties/cassandra.json";

	/** Attribute that determine con. */
	private static ConnectionManager con;

	/** The statement get promotions. */
	private static PreparedStatement insertLogs;

	/** The statement get promotions. */
	private static PreparedStatement updateLogs;

	/** Attribute that determine updateRetries. */
	private static PreparedStatement updateRetries;

	/** The statement get promotions. */
	private static PreparedStatement getTransaction;

	static {

		final byte[] configuration = ConfigurationService.getFileFromSystem(PATH);
		final ObjectMapper objectMapper = new ObjectMapper();
		try {
			final String s = new String(configuration, "UTF-8");
			final Configuration response = objectMapper.readValue(s, Configuration.class);
			ConnectionFactory.con = CassandraSession.getInstance().getConnectionManager(response,
					AS400Constants.KEY_SPACE);
			ConnectionFactory.getTransaction = ConnectionFactory.con.getSession()
					.prepare(AS400Queries.GET_BY_TRANSACTION);
			ConnectionFactory.insertLogs = ConnectionFactory.con.getSession().prepare(AS400Queries.INSERT);
			ConnectionFactory.updateLogs = ConnectionFactory.con.getSession().prepare(AS400Queries.UPDATE);
			ConnectionFactory.updateRetries = ConnectionFactory.con.getSession().prepare(AS400Queries.UPDATE_RETRIES);
		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
		}

	}

	/**
	 * Instantiates a new connection factory.
	 */
	private ConnectionFactory() {
	}

	/**
	 * Gets the con.
	 *
	 * @return the con
	 */
	public static ConnectionManager getCon() {
		return con;
	}

	/**
	 * Gets the insert logs.
	 *
	 * @return the insert logs
	 */
	public static PreparedStatement getInsertLogs() {
		return insertLogs;
	}

	/**
	 * Gets the update logs.
	 *
	 * @return the update logs
	 */
	public static PreparedStatement getUpdateLogs() {
		return updateLogs;
	}

	/**
	 * Gets the gets the transaction.
	 *
	 * @return the gets the transaction
	 */
	public static PreparedStatement getGetTransaction() {
		return getTransaction;
	}

	/**
	 * Gets the update retries.
	 *
	 * @return the update retries
	 */
	public static PreparedStatement getUpdateRetries() {
		return updateRetries;
	}

}
