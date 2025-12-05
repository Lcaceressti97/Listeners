package hn.com.tigo.josm.orchestrator.ms.driver.cassandra;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.datastax.driver.core.PreparedStatement;
import com.fasterxml.jackson.databind.ObjectMapper;

import hn.com.tigo.cpe.cassandra.common.Configuration;
import hn.com.tigo.cpe.cassandra.common.ConnectionManager;
import hn.com.tigo.cpe.cassandra.core.CassandraSession;
import hn.com.tigo.cpe.cassandra.exception.CassandraException;
import hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.locator.ServiceLocator;
import hn.com.tigo.josm.common.locator.ServiceLocatorException;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.MasterStatusConstants;
import hn.com.tigo.josm.orchestrator.ms.driver.queries.MasterStatusQueries;

/**
 * A factory for creating Connection objects.
 */
public final class ConnectionFactory {

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(ConnectionFactory.class);

	/** Attribute that determine a Constant of PATH. */
	private static final String PATH = "./properties/cassandra.json";

	/** Attribute that determine con. */
	private static ConnectionManager connectionManager;

	/** The statement get promotions. */
	private static PreparedStatement insertSubscriber;

	/** Attribute that determine insertSubscriberHistory. */
	private static PreparedStatement insertSubscriberHistory;

	/** Attribute that determine insertSubscriberProfile. */
	private static PreparedStatement insertSubscriberProfile;

	/** Attribute that determine insertSubscriberProfileHistory. */
	private static PreparedStatement insertSubscriberProfileHistory;

	/** Attribute that determine getSubscriber. */
	private static PreparedStatement getSubscriber;

	/** Attribute that determine getSubscriberByProfile. */
	private static PreparedStatement getSubscriberByProfile;

	/** Attribute that determine getSubscriberProfiles. */
	private static PreparedStatement getSubscriberProfiles;

	/** Attribute that determine updateState. */
	private static PreparedStatement updateState;

	/** Attribute that determine deleteSubscriber. */
	private static PreparedStatement deleteSubscriber;

	/** Attribute that determine deleteSubscriberProfile. */
	private static PreparedStatement deleteSubscriberProfile;

	static {

		final ServiceLocator locator = ServiceLocator.getInstance();
		final ObjectMapper objectMapper = new ObjectMapper();
		try {
			final ConfigurationJosmRemote configurationJOSM = locator
					.getService(InterfaceFactory.COMMON_CONFIGURATION_REMOTE);
			final byte[] configuration = configurationJOSM.getFileFromSystem(PATH);
			final String s = new String(configuration, StandardCharsets.UTF_8);
			final Configuration response = objectMapper.readValue(s, Configuration.class);
			ConnectionFactory.connectionManager = CassandraSession.getInstance().getConnectionManager(response,
					MasterStatusConstants.KEY_SPACE);
			ConnectionFactory.insertSubscriber = ConnectionFactory.connectionManager.getSession()
					.prepare(MasterStatusQueries.INSERT_SUBSCRIBER);
			ConnectionFactory.insertSubscriberHistory = ConnectionFactory.connectionManager.getSession()
					.prepare(MasterStatusQueries.INSERT_SUBSCRIBER_HISTORY);
			ConnectionFactory.insertSubscriberProfile = ConnectionFactory.connectionManager.getSession()
					.prepare(MasterStatusQueries.INSERT_SUBSCRIBER_PROFILE);
			ConnectionFactory.insertSubscriberProfileHistory = ConnectionFactory.connectionManager.getSession()
					.prepare(MasterStatusQueries.INSERT_SUBSCRIBER_PROFILE_HISTORY);
			ConnectionFactory.getSubscriber = ConnectionFactory.connectionManager.getSession()
					.prepare(MasterStatusQueries.GET_SUBSCRIBER);
			ConnectionFactory.getSubscriberByProfile = ConnectionFactory.connectionManager.getSession()
					.prepare(MasterStatusQueries.GET_SUBSCRIBER_BY_PROFILE);
			ConnectionFactory.getSubscriberProfiles = ConnectionFactory.connectionManager.getSession()
					.prepare(MasterStatusQueries.GET_SUBSCRIBER_PROFILES);
			ConnectionFactory.updateState = ConnectionFactory.connectionManager.getSession()
					.prepare(MasterStatusQueries.UPDATE_SUBSCRIBER_STATE);
			ConnectionFactory.deleteSubscriber = ConnectionFactory.connectionManager.getSession()
					.prepare(MasterStatusQueries.DELETE_SUBSCRIBER);
			ConnectionFactory.deleteSubscriberProfile = ConnectionFactory.connectionManager.getSession()
					.prepare(MasterStatusQueries.DELETE_SUBSCRIBER_PROFILE);
		} catch (IOException | CassandraException | ServiceLocatorException e) {
			LOGGER.error(e.getMessage(), e);
			throw new IllegalArgumentException(e);
		}

	}

	/**
	 * Instantiates a new connection factory.
	 */
	private ConnectionFactory() {
	}

	/**
	 * Gets the connection manager.
	 *
	 * @return the connection manager
	 */
	public static ConnectionManager getConnectionManager() {
		return connectionManager;
	}

	/**
	 * Gets the insert subscriber.
	 *
	 * @return the insert subscriber
	 */
	public static PreparedStatement getInsertSubscriber() {
		return insertSubscriber;
	}

	/**
	 * Gets the insert subscriber profile.
	 *
	 * @return the insert subscriber profile
	 */
	public static PreparedStatement getInsertSubscriberProfile() {
		return insertSubscriberProfile;
	}

	/**
	 * Gets the gets the subscriber.
	 *
	 * @return the gets the subscriber
	 */
	public static PreparedStatement getGetSubscriber() {
		return getSubscriber;
	}

	/**
	 * Gets the gets the subscriber by profile.
	 *
	 * @return the gets the subscriber by profile
	 */
	public static PreparedStatement getGetSubscriberByProfile() {
		return getSubscriberByProfile;
	}

	/**
	 * Gets the gets the subscriber profiles.
	 *
	 * @return the gets the subscriber profiles
	 */
	public static PreparedStatement getGetSubscriberProfiles() {
		return getSubscriberProfiles;
	}

	/**
	 * Gets the update state.
	 *
	 * @return the update state
	 */
	public static PreparedStatement getUpdateState() {
		return updateState;
	}

	/**
	 * Gets the delete subscriber.
	 *
	 * @return the delete subscriber
	 */
	public static PreparedStatement getDeleteSubscriber() {
		return deleteSubscriber;
	}

	/**
	 * Gets the delete subscriber profile.
	 *
	 * @return the delete subscriber profile
	 */
	public static PreparedStatement getDeleteSubscriberProfile() {
		return deleteSubscriberProfile;
	}

	/**
	 * Gets the insert subscriber history.
	 *
	 * @return the insert subscriber history
	 */
	public static PreparedStatement getInsertSubscriberHistory() {
		return insertSubscriberHistory;
	}

	/**
	 * Gets the insert subscriber profile history.
	 *
	 * @return the insert subscriber profile history
	 */
	public static PreparedStatement getInsertSubscriberProfileHistory() {
		return insertSubscriberProfileHistory;
	}

}
