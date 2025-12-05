package hn.com.tigo.josm.orchestrator.ms.driver.constants;

/**
 * EnumMasterStatusResponse.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 5/06/2018 01:42:05 PM 2018
 */
public enum EnumMasterStatusResponse {

	/** The no found. */
	NOT_FOUND(1, "Not found", "Data entered not generate any results"),
	
	/** Attribute that determine SUBSCRIBER_FOUND. */
	SUBSCRIBER_FOUND(2, "Subscriber found", "The subscriber already exists."),
	
	/** The subscriber not exist. */
	SUBSCRIBER_NOT_EXIST(3, "The subscriber does not exist", "Check that it exists in the database"),
	
	/** Attribute that determine INTEGER_ERROR. */
	INTEGER_ERROR(4, "The value must be a valid Integer", "The %s value is an invalid Integer."),
	
	/** Attribute that determine LONG_ERROR. */
	LONG_ERROR(5, "The value must be a valid Long", "The %s value is an invalid Long.");

	/** The code. */
	private final int code;

	/** The message. */
	private final String message;

	/** The message detail. */
	private final String messageDetail;

	/**
	 * Instantiates a new enum master status response.
	 *
	 * @param code
	 *            the code
	 * @param message
	 *            the message
	 * @param messageDetail
	 *            the message detail
	 */
	private EnumMasterStatusResponse(int code, String message, String messageDetail) {
		this.code = code;
		this.message = message;
		this.messageDetail = messageDetail;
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

	/**
	 * Gets the message detail.
	 *
	 * @return the message detail
	 */
	public String getMessageDetail() {
		return messageDetail;
	}

}
