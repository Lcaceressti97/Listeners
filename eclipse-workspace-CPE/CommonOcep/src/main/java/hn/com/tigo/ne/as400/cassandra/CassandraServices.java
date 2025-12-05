package hn.com.tigo.ne.as400.cassandra;

import java.net.InetAddress;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.datastax.driver.core.ConsistencyLevel;

import hn.com.tigo.ne.as400.entity.AS400DTO;
import hn.com.tigo.ne.as400.event.As400Event;
import hn.com.tigo.ne.common.cache.ObjectFactoryCache;

/**
 * CassandraServices.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 2/04/2018 05:48:45 PM 2018
 */
public final class CassandraServices {

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(CassandraServices.class);

	/**
	 * Instantiates a new cassandra services.
	 */
	private CassandraServices() {
	}

	/**
	 * Creates the transaction.
	 *
	 * @param entity
	 *            the entity
	 * @return true, if successful
	 */
	public static boolean createTransaction(final AS400DTO entity) {
		try {
			if (ConnectionFactory.getCon() != null) {
				final DateFormat df = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				final Date today = Calendar.getInstance().getTime();
				final String date = df.format(today);
				final Object[] params = { entity.getTransaction(), date, entity.getSubscirber(), entity.getEvent(),
						entity.getSubevent(), entity.getSubscriberType(), entity.getTypePlan(), entity.getAnnex(),
						entity.getAdditionalsParams(), 0, InetAddress.getLocalHost().getHostAddress() };
				entity.execute(ConnectionFactory.getInsertLogs(), ConsistencyLevel.ONE, params);
			}
		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
			return false;
		}
		return true;
	}

	/**
	 * Creates the transaction.
	 *
	 * @param json
	 *            the json
	 * @return true, if successful
	 */
	public static boolean createTransaction(final As400Event json) {
		boolean result = true;
		final DateFormat df = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		final Date today = Calendar.getInstance().getTime();
		final String date = df.format(today);
		try {
			if (ConnectionFactory.getCon() != null) {
				final AS400DTO entity = new AS400DTO(ConnectionFactory.getCon());
				entity.setAdditionalsParams(ObjectFactoryCache.getInstance().getMapper().writeValueAsString(json));
				entity.setAnnex(json.getAnnex());
				entity.setEvent(json.getEventType());
				entity.setResponseCode(-1);
				entity.setResponseDescription(null);
				entity.setSubevent(json.getSubevent());
				entity.setSubscirber(json.getSubscriber());
				entity.setSubscriberType(json.getSubscriberType());
				entity.setTransaction(json.getTransactionId());
				entity.setTypePlan(json.getTypePlan());
				final Object[] params = { entity.getTransaction(), date, entity.getSubscirber(), entity.getEvent(),
						entity.getSubevent(), entity.getSubscriberType(), entity.getTypePlan(), entity.getAnnex(),
						entity.getAdditionalsParams(), 0, InetAddress.getLocalHost().getHostAddress() };
				entity.execute(ConnectionFactory.getInsertLogs(), ConsistencyLevel.ONE, params);
			}

		} catch (Exception e) {
			result = false;
			LOGGER.error(e.getMessage(), e);
		}

		return result;
	}

	/**
	 * Update transaction.
	 *
	 * @param code
	 *            the code
	 * @param description
	 *            the description
	 * @param externalTransaction
	 *            the external transaction
	 * @param transaction
	 *            the transaction
	 * @return true, if successful
	 */
	public static boolean updateTransaction(final int code, final String description, final String externalTransaction,
			final String transaction) {

		try {
			final DateFormat df = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			final Date today = Calendar.getInstance().getTime();
			final String date = df.format(today);
			if (ConnectionFactory.getCon() != null) {
				final AS400DTO entity = new AS400DTO(ConnectionFactory.getCon());
				final Object[] params = { date, code, description, externalTransaction, transaction };
				entity.execute(ConnectionFactory.getUpdateLogs(), ConsistencyLevel.ONE, params);
			}
		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
			return false;
		}
		return true;
	}

	/**
	 * Update retries.
	 *
	 * @param retry
	 *            the retry
	 * @param transaction
	 *            the transaction
	 * @return true, if successful
	 */
	public static boolean updateRetries(final int retry, final String transaction) {
		try {
			if (ConnectionFactory.getCon() != null) {
				final AS400DTO entity = new AS400DTO(ConnectionFactory.getCon());
				final Object[] params = { retry, transaction };
				entity.execute(ConnectionFactory.getUpdateRetries(), ConsistencyLevel.ONE, params);
			}
		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
			return false;
		}
		return true;
	}

	/**
	 * Gets the gets the transaction.
	 *
	 * @param transaction
	 *            the transaction
	 * @return the gets the transaction
	 */
	public static List<AS400DTO> getGetTransaction(final String transaction) {

		try {
			if (ConnectionFactory.getCon() != null) {
				final AS400DTO entity = new AS400DTO(ConnectionFactory.getCon());
				final Object[] params = { transaction };
				final List<AS400DTO> result = entity.execute(ConnectionFactory.getGetTransaction(),
						ConsistencyLevel.ONE, params);
				return result;
			}
		} catch (Exception e) {
			LOGGER.error(e.getMessage(), e);
		}
		return null;
	}

}
