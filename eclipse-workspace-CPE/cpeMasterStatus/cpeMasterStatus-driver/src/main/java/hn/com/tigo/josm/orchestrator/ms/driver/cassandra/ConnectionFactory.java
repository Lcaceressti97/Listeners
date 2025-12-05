package hn.com.tigo.josm.orchestrator.ms.driver.cassandra;

import java.nio.charset.StandardCharsets;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.datastax.driver.core.PreparedStatement;
import com.fasterxml.jackson.databind.ObjectMapper;

import hn.com.tigo.cpe.cassandra.common.Configuration;
import hn.com.tigo.cpe.cassandra.common.ConnectionManager;
import hn.com.tigo.cpe.cassandra.core.CassandraSession;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.common.interfaces.ConfigurationJosmRemote;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;
import hn.com.tigo.josm.common.locator.ServiceLocator;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.MasterStatusConstants;
import hn.com.tigo.josm.orchestrator.ms.driver.queries.MasterStatusQueries;

/**
 * ConnectionFactory class has connection methods and attributes with cassandra
 * database.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 20/06/2018 11:34:55 AM 2018
 */
public final class ConnectionFactory {

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(ConnectionFactory.class);

	/** Attribute that determine a Constant of PATH. */
	private static final String PATH = "./properties/configuration/ms.json";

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

	/** Attribute that determine getSubscriberProfiles. */
	private static PreparedStatement getSubscriberProfilesDetail;

	/** Attribute that determine getSubscriberByProfiles. */
	private static PreparedStatement getSubscriberByProfiles;

	/** Attribute that determine updateState. */
	private static PreparedStatement updateState;

	/** Attribute that determine deleteSubscriber. */
	private static PreparedStatement deleteSubscriber;

	/** Attribute that determine deleteSubscriberProfile. */
	private static PreparedStatement deleteSubscriberProfile;

	/** Attribute that determine getAttributesValues. */
	private static PreparedStatement getAttributesValues;

	/** Attribute that determine insertSubscriberProfileDetail. */
	private static PreparedStatement insertSubscriberProfileDetail;

	/** Attribute that determine getSubscriberProfileDetailByAttribute. */
	private static PreparedStatement getSubscriberProfileDetailByAttribute;

	/** Attribute that determine getSubscriberProfileUnique. */
	private static PreparedStatement getSubscriberProfileUnique;

	/** Attribute that determine insertSubscriberProfileUnique. */
	private static PreparedStatement insertSubscriberProfileUnique;

	/** Attribute that determine deleteSubscriberProfileUnique. */
	private static PreparedStatement deleteSubscriberProfileUnique;

	/** Attribute that determine deleteSubscriberProfileDetail. */
	private static PreparedStatement deleteSubscriberProfileDetail;

	static {
		try {
			ConnectionFactory.getConection();
		} catch (AdapterException e) {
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
	 * Gets the conection.
	 *
	 * @return the conection
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public static void getConection() throws AdapterException {
		final ServiceLocator locator = ServiceLocator.getInstance();
		final ObjectMapper objectMapper = new ObjectMapper();
		try {
			final ConfigurationJosmRemote configurationJOSM = locator
					.getService(InterfaceFactory.COMMON_CONFIGURATION_REMOTE);
			final byte[] configuration = configurationJOSM.getFileFromSystem(PATH);
			final String s = new String(configuration, StandardCharsets.UTF_8);
			LOGGER.info("Configuration ::: " + s);
			final Configuration response = objectMapper.readValue(s, Configuration.class);

			if (ConnectionFactory.connectionManager != null) {
				CassandraSession.getInstance().reset(response, MasterStatusConstants.KEY_SPACE);
			}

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
			ConnectionFactory.getSubscriberProfilesDetail = ConnectionFactory.connectionManager.getSession()
					.prepare(MasterStatusQueries.GET_SUBSCRIBER_PROFILES_DETAIL);
			ConnectionFactory.updateState = ConnectionFactory.connectionManager.getSession()
					.prepare(MasterStatusQueries.UPDATE_SUBSCRIBER_STATE);
			ConnectionFactory.deleteSubscriber = ConnectionFactory.connectionManager.getSession()
					.prepare(MasterStatusQueries.DELETE_SUBSCRIBER);
			ConnectionFactory.deleteSubscriberProfile = ConnectionFactory.connectionManager.getSession()
					.prepare(MasterStatusQueries.DELETE_SUBSCRIBER_PROFILE);
			ConnectionFactory.getSubscriberByProfiles = ConnectionFactory.connectionManager.getSession()
					.prepare(MasterStatusQueries.GET_SUBSCRIBER_BY_PROFILES);
			ConnectionFactory.getAttributesValues = ConnectionFactory.connectionManager.getSession()
					.prepare(MasterStatusQueries.GET_ATTRIBUTES_VALUES);
			ConnectionFactory.insertSubscriberProfileDetail = ConnectionFactory.connectionManager.getSession()
					.prepare(MasterStatusQueries.INSERT_SUBSCRIBER_PROFILE_DETAIL);
			ConnectionFactory.getSubscriberProfileDetailByAttribute = ConnectionFactory.connectionManager.getSession()
					.prepare(MasterStatusQueries.GET_SUBSCRIBER_PROFILES_DETAIL_BY_ATTRIBUTE);
			ConnectionFactory.getSubscriberProfileUnique = ConnectionFactory.connectionManager.getSession()
					.prepare(MasterStatusQueries.GET_SUBSCRIBER_PROFILES_UNIQUE);
			ConnectionFactory.insertSubscriberProfileUnique = ConnectionFactory.connectionManager.getSession()
					.prepare(MasterStatusQueries.INSERT_SUBSCRIBER_PROFILE_UNIQUE);
			ConnectionFactory.deleteSubscriberProfileUnique = ConnectionFactory.connectionManager.getSession()
					.prepare(MasterStatusQueries.DELETE_SUBSCRIBER_PROFILE_UNIQUE);
			ConnectionFactory.deleteSubscriberProfileDetail = ConnectionFactory.connectionManager.getSession()
					.prepare(MasterStatusQueries.DELETE_SUBSCRIBER_PROFILE_DETAIL);
		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage(), e);
		}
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
	 * Gets the subscriber.
	 *
	 * @return gets the subscriber
	 */
	public static PreparedStatement getGetSubscriber() {
		return getSubscriber;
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

	/**
	 * Gets the subscriber by profiles.
	 *
	 * @return the gets the subscriber by profiles
	 */
	public static PreparedStatement getGetSubscriberByProfiles() {
		return getSubscriberByProfiles;
	}

	/**
	 * Gets the attributes values.
	 *
	 * @return the gets the attributes values
	 */
	public static PreparedStatement getGetAttributesValues() {
		return getAttributesValues;
	}

	/**
	 * Gets the subscriber profiles detail.
	 *
	 * @return the gets the subscriber profiles detail
	 */
	public static PreparedStatement getGetSubscriberProfilesDetail() {
		return getSubscriberProfilesDetail;
	}

	/**
	 * Gets the insert subscriber profile detail.
	 *
	 * @return the insert subscriber profile detail
	 */
	public static PreparedStatement getInsertSubscriberProfileDetail() {
		return insertSubscriberProfileDetail;
	}

	/**
	 * Gets the subscriber profile detail by attribute.
	 *
	 * @return the gets the subscriber profile detail by attribute
	 */
	public static PreparedStatement getGetSubscriberProfileDetailByAttribute() {
		return getSubscriberProfileDetailByAttribute;
	}

	/**
	 * Gets the subscriber profile unique.
	 *
	 * @return the gets the subscriber profile unique
	 */
	public static PreparedStatement getGetSubscriberProfileUnique() {
		return getSubscriberProfileUnique;
	}

	/**
	 * Gets the insert subscriber profile unique.
	 *
	 * @return the insert subscriber profile unique
	 */
	public static PreparedStatement getInsertSubscriberProfileUnique() {
		return insertSubscriberProfileUnique;
	}

	/**
	 * Gets the delete subscriber profile unique.
	 *
	 * @return the delete subscriber profile unique
	 */
	public static PreparedStatement getDeleteSubscriberProfileUnique() {
		return deleteSubscriberProfileUnique;
	}

	/**
	 * Gets the delete subscriber profile detail.
	 *
	 * @return the delete subscriber profile detail
	 */
	public static PreparedStatement getDeleteSubscriberProfileDetail() {
		return deleteSubscriberProfileDetail;
	}

}
