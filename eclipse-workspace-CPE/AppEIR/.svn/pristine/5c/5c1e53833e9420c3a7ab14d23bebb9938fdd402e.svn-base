package hn.com.tigo.ne.validator;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import hn.com.tigo.ne.common.exceptions.NotificationEngineException;
import hn.com.tigo.ne.common.nevents.EirEvent;
import hn.com.tigo.ne.eir.constants.EirConstants;

/**
 * EirValidator.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 26/10/2018 09:13:00 AM 2018
 */
public final class EirValidator {

	/** The Constant LOGGER. */
	private static final Log LOGGER = LogFactory.getFactory().getInstance(EirValidator.class);

	/**
	 * Instantiates a new eir validator.
	 */
	private EirValidator() {
	}

	/**
	 * Validate json.
	 *
	 * @param event
	 *            the event
	 * @throws NotificationEngineException
	 *             the notification engine exception
	 */
	public static final void validateJson(final EirEvent event) throws NotificationEngineException {
		if (event.getImei() == null || event.getImsi() == null || event.getMsisdn() == null) {
			final String message = "Invalid JSON structure";
			LOGGER.error(message);
			throw new NotificationEngineException(message);
		}
	}

	/**
	 * Validate length.
	 *
	 * @param event
	 *            the event
	 * @throws NotificationEngineException
	 *             the notification engine exception
	 */
	public static final void validateLength(final EirEvent event) throws NotificationEngineException {
		if (event.getImei().length() > EirConstants.IMEI_LENGHT) {
			final String message = "The imei size must be " + EirConstants.IMEI_LENGHT;
			LOGGER.error(message);
			throw new NotificationEngineException(message);
		}
		
		if (event.getMsisdn().length() > EirConstants.MSISDN_LENGHT) {
			final String message = "The msisdn size must be " + EirConstants.MSISDN_LENGHT;
			LOGGER.error(message);
			throw new NotificationEngineException(message);
		}
	}

}
