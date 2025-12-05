package hn.com.tigo.josm.orchestrator.adapter.zerobalance.driver.constants;

/**
 * Message.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 2.0.0
 * @see 
 * @since 17/07/2018 10:57:55 AM 2018
 */
public enum Message {
	
	/** Attribute that determine METHOD_ERROR. */
	METHOD_ERROR("Failed to execute REST service %s, no element was obtained (%s) response"),
	
	/** Attribute that determine SERVICE_ERROR. */
	SERVICE_ERROR("%s Error in service execution."),
	
	/** Attribute that determine MISSING_PARAM. */
	MISSING_PARAM("Missing parameter while executing operation %s"),
	
	/** Attribute that determine JSON_INVALID. */
	JSON_INVALID("JSON INVALID , CHECK THE STATUS OF SERVICE REST OF ZEROBALANCE."),
	
	/** Attribute that determine SUCCESS. */
	SUCCESS(0, "SUCCESS"),
	
	/** Attribute that determine ERROR. */
	ERROR(1, "ERROR"),
	
	/** Attribute that determine ENDPOINT_NULL. */
	ENDPOINT_NULL("EndPoint empty or null."),
	
	/** Attribute that determine FAILURE. */
	FAILURE("FAILURE");
	
	/** Attribute that determine message. */
	private final String message;
	
	/** Attribute that determine code. */
	private int code;

	/**
	 * Instantiates a new message.
	 *
	 * @param message the message
	 */
	private Message(final String message) {
		this.message = message;
	}

	/**
	 * Instantiates a new message.
	 *
	 * @param code the code
	 * @param message the message
	 */
	private Message(final int code, final String message) {
		this.message = message;
		this.code = code;
	}

	/**
	 * Gets the message.
	 *
	 * @return the message
	 */
	public String getMessage() {
		return message;
	}

	/**
	 * Gets the code.
	 *
	 * @return the code
	 */
	public int getCode() {
		return code;
	}
	
}
