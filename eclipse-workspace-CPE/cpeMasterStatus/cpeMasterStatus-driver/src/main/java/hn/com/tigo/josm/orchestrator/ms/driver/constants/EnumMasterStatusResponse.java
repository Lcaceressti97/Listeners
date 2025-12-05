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
	
	/** Attribute that determine SUCCESS. */
	SUCCESS(0, "Operation successful", "The operation has been success"),

	/** The no found. */
	NOT_FOUND(1, "Not found", "Data entered not generate any results"),
	
	/** Attribute that determine SUBSCRIBER_FOUND. */
	SUBSCRIBER_FOUND(2, "Subscriber found", "The subscriber already exists."),
	
	/** The subscriber not exist. */
	SUBSCRIBER_NOT_EXIST(3, "The subscriber does not exist", "Check that it exists in the database"),
	
	/** Attribute that determine INTEGER_ERROR. */
	INTEGER_ERROR(4, "The value must be a valid Integer", "The %s value is an invalid Integer."),
	
	/** Attribute that determine LONG_ERROR. */
	LONG_ERROR(5, "The value must be a valid Long", "The %s value is an invalid Long."),
	
	/** Attribute that determine ATTRIBUTE_ERROR. */
	NO_ATTRIBUTES_FOUND(6, "No attributes found", "There are no attributes for this subscriber."),
	
	/** Attribute that determine NO_PROLILES_ERROR. */
	NO_PROLILES_FOUND(7, "No profiles found", "The subscriber doesnt have profiles."),
	
	/** Attribute that determine RANGE_ERROR. */
	RANGE_ERROR(8, "No range found", "The final range is less than the initial range random.");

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
