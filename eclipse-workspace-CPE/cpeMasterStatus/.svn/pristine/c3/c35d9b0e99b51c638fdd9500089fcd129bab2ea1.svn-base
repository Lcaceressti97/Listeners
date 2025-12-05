package hn.com.tigo.josm.orchestrator.ms.driver.utils;

import java.util.List;

import org.apache.log4j.Logger;

import com.datastax.driver.core.ConsistencyLevel;

import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.ms.driver.cassandra.ConnectionFactory;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.EnumMasterStatusResponse;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberEntity;
import hn.com.tigo.josm.orchestrator.ms.driver.entities.SubscriberProfileEntity;

/**
 * MasterStatusUtilities class that has the necessary utilities for the master status, validations, getSubscriber, getSubsriberProfile..
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 19/06/2018 01:50:20 PM 2018
 */
public final class MasterStatusUtilities {

	/**
	 * This attribute will store an instance of log4j for MasterStatusAdapter class.
	 */
	private static final transient Logger LOGGER = Logger.getLogger(MasterStatusUtilities.class);

	/**
	 * Instantiates a new master status util.
	 */
	private MasterStatusUtilities() {
	}

	/**
	 * Validate integer.
	 *
	 * @param value
	 *            the value
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public static void validateInteger(final String value) throws AdapterException {
		try {
			Integer.parseInt(value);
		} catch (NumberFormatException e) {
			final String message = String.format(EnumMasterStatusResponse.INTEGER_ERROR.getMessageDetail(), value);
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR,
					EnumMasterStatusResponse.INTEGER_ERROR.getMessage(), message, null);
		}
	}

	/**
	 * Validate long.
	 *
	 * @param value
	 *            the value
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public static void validateLong(final String value) throws AdapterException {
		try {
			Long.parseLong(value);
		} catch (NumberFormatException e) {
			final String message = String.format(EnumMasterStatusResponse.LONG_ERROR.getMessageDetail(), value);
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR,
					EnumMasterStatusResponse.LONG_ERROR.getMessage(), message, null);
		}
	}

	/**
	 * Gets the subscriber.
	 *
	 * @param subscriber
	 *            the subscriber
	 * @return the subscriber
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public static List<SubscriberEntity> getSubscriber(final long subscriber) throws AdapterException {
		final SubscriberEntity entity = new SubscriberEntity(ConnectionFactory.getConnectionManager());
		final Object[] params = { subscriber };
		final List<SubscriberEntity> result = entity.execute(ConnectionFactory.getGetSubscriber(), ConsistencyLevel.ONE,
				params);

		if (result.isEmpty()) {
			LOGGER.error(EnumMasterStatusResponse.SUBSCRIBER_NOT_EXIST.getMessageDetail());
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR,
					EnumMasterStatusResponse.SUBSCRIBER_NOT_EXIST.getMessage(),
					EnumMasterStatusResponse.SUBSCRIBER_NOT_EXIST.getMessageDetail(), null);
		}

		return result;

	}

	/**
	 * Gets the subscriber profile.
	 *
	 * @param subscriber
	 *            the subscriber
	 * @return the subscriber profile
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public static List<SubscriberProfileEntity> getSubscriberProfile(final long subscriber, final String profile) throws AdapterException {
		final SubscriberProfileEntity entity = new SubscriberProfileEntity(ConnectionFactory.getConnectionManager());
		final Object[] params = { subscriber, profile };
		final List<SubscriberProfileEntity> result = entity.execute(ConnectionFactory.getGetSubscriberProfileDetailByAttribute(),
				ConsistencyLevel.ONE, params);

		if (result.isEmpty()) {
			LOGGER.error(EnumMasterStatusResponse.NOT_FOUND.getMessageDetail());
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR,
					EnumMasterStatusResponse.NOT_FOUND.getMessage(),
					EnumMasterStatusResponse.NOT_FOUND.getMessageDetail(), null);
		}

		return result;

	}

	/**
	 * Gets the valid subscriber.
	 *
	 * @param subscriber
	 *            the subscriber
	 * @return the valid subscriber
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public static List<SubscriberEntity> getValidSubscriber(final long subscriber) throws AdapterException {
		final SubscriberEntity entity = new SubscriberEntity(ConnectionFactory.getConnectionManager());
		final Object[] params = { subscriber };
		final List<SubscriberEntity> result = entity.execute(ConnectionFactory.getGetSubscriber(), ConsistencyLevel.ONE,
				params);

		if (!result.isEmpty()) {
			LOGGER.error(EnumMasterStatusResponse.SUBSCRIBER_FOUND.getMessageDetail());
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR,
					EnumMasterStatusResponse.SUBSCRIBER_FOUND.getMessage(),
					EnumMasterStatusResponse.SUBSCRIBER_FOUND.getMessageDetail(), null);
		}

		return result;

	}

}
