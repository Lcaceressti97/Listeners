package hn.com.tigo.queue.utils;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import hn.com.tigo.queue.dto.EirEventDTO;

public class EirEventValidator {

	/**
	 * This attribute will store an instance of log4j for
	 * QueueProcessImeiControlListenerThread class.
	 */
	private static final Logger LOGGER = LogManager.getLogger(EirEventValidator.class);

	/**
	 * Instantiates a new eirEvent.
	 */
	public EirEventValidator() {
	}

	public static final void validateJson(final EirEventDTO event) throws IOException {

		if (event.getImei() == null || event.getImsi() == null || event.getMsisdn() == null) {
			final String message = "Invalid JSON structure";
			LOGGER.error(message);
			throw new IOException(message);

		}
	}

	public static final void validateLength(final EirEventDTO event) throws IOException {

		if (event.getImei().length() > ConstansListener.IMEI_LENGHT) {
			final String message = "The Imei size mest be " + ConstansListener.IMEI_LENGHT;
			LOGGER.error(message);
			throw new IOException(message);

		}

		if (event.getMsisdn().length() > ConstansListener.MSISDN_LENGHT) {
			final String message = "The msisdn size mest be " + ConstansListener.MSISDN_LENGHT;
			LOGGER.error(message);
			throw new IOException(message);

		}
	}

}
