package hn.com.tigo.ne.response;


public enum GatewayResponseDetail {

	/** Attribute that determine SUCCESS. */
	SUCCESS(0, "Successful"),

	/** Attribute that determine MALFORMED. */
	MALFORMED(1, "Malformed json");

	/** Attribute that determine code. */
	private final int code;

	/** Attribute that determine message. */
	private final String message;

	/**
	 * Instantiates a new gateway response detail.
	 *
	 * @param code
	 *            the code
	 * @param message
	 *            the message
	 */
	private GatewayResponseDetail(final int code, final String message) {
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
