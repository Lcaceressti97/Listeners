package hn.com.tigo.josm.orchestrator.adapter.ms.util;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.EnumMasterStatusResponse;

/**
 * MasterStatusUtil.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 8/06/2018 07:41:11 AM 2018
 */
public final class MasterStatusUtil {

	/**
	 * This attribute will store an instance of log4j for MasterStatusAdapter class.
	 */
	private static final transient Logger LOGGER = Logger.getLogger(MasterStatusUtil.class);

	/**
	 * Instantiates a new master status util.
	 */
	private MasterStatusUtil() {
	}

	/**
	 * Validate integer.
	 *
	 * @param value
	 *            the value
	 * @throws AdapterException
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

}
