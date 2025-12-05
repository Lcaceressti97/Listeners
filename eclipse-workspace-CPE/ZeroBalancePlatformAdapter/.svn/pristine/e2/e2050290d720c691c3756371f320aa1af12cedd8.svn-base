package hn.com.tigo.josm.orchestrator.adapter.zerobalance.util;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * ZeroBalanceUtilies.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 26/09/2018 03:18:25 PM 2018
 */
public final class ZeroBalanceUtilies {

	/** Attribute that determine log. */
	private final transient static Logger LOGGER = Logger.getLogger(ZeroBalanceUtilies.class);

	/**
	 * Instantiates a new zero balance utilies.
	 */
	private ZeroBalanceUtilies() {

	}

	/**
	 * Validate integer.
	 *
	 * @param param
	 *            the param
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public static void validateInteger(final String param) throws AdapterException {
		final String message = "The value must be a integer from 1-3 digits";
		try {
			Integer.parseInt(param);
			if (param.length() < 1 || param.length() > 3) {
				LOGGER.error(message);
				throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR.getError(), message);
			}
		} catch (NumberFormatException e) {
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR.getError(), message);
		}
	}

}
