package hn.com.tigo.josm.orchestrator.adapter.amsys.util;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.AdapterConstants;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * AmsysAdapterUtils.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 23/05/2018 08:25:18 AM 2018
 */
public final class AmsysAdapterUtils {

	/** Attribute that determine {@link Logger} instance. */
	private final transient static Logger LOGGER = Logger.getLogger(AmsysAdapterUtils.class);

	/** Attribute that determine a Constant of MSG_INVALID_PARAMETER_LENGTH. */
	public static final String MSG_INVALID_PARAMETER_LENGTH = "The maximum value [%s] is [%s]";

	/**
	 * Instantiates a new amsys adapter utils.
	 */
	private AmsysAdapterUtils() {
	}

	/**
	 * Validate integer.
	 *
	 * @param paramName
	 *            the param name
	 * @param paramValue
	 *            the param value
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public static void validateInteger(final String paramName, final String paramValue) throws AdapterException {

		try {
			Integer.parseInt(paramValue);
		} catch (NumberFormatException e) {
			final String msg = String.format(AdapterConstants.MSG_INVALID_PARAMETER_LENGTH, paramName,
					Integer.MAX_VALUE);
			LOGGER.error(msg);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, msg);
		}

	}

}
