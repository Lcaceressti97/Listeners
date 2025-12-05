package hn.com.tigo.ne.cpe.controller;

/**
 * CpeEvents.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 2/04/2018 02:41:50 PM 2018
 */
public enum CpeEvents {

	/** Attribute that determine NO_EVENT_CONFIGURED. */
	NO_EVENT_CONFIGURED(-2, "This event is not configured."),
	/** Attribute that determine PLATFORM_ERROR. */
	PLATFORM_ERROR(-3, "CPE platform is unreachable."),
	/** Attribute that determine INTERNAL_ERROR. */
	INTERNAL_ERROR(-4, "Server internal error."),	 
	/** Attribute that determine RETRY_ERROR. */
	RETRY_ERROR(-5, "There was no result trying to get the retry number");

	/** Attribute that determine code. */
	private final int code;

	/** Attribute that determine message. */
	private final String message;

	/**
	 * Instantiates a new cpe events.
	 *
	 * @param code
	 *            the code
	 * @param message
	 *            the message
	 */
	private CpeEvents(final int code, final String message) {
		this.code = code;
		this.message = message;
	}

	/**
	 * Gets the code.
	 *
	 * @return the code
	 */
	public int getCode() {
		return code;
	}

	/**
	 * Gets the message.
	 *
	 * @return the message
	 */
	public String getMessage() {
		return message;
	}

}
