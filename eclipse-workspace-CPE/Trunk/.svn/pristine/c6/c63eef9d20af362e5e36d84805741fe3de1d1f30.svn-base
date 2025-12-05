package hn.com.tigo.cpe.siebel.driver.common;

/**
 * SiebelResponse, Defines the response parameters.
 *
 * @author David Diaz
 * @version 1.0
 * @since 11/05/2018 2:37 P.M.
 */
public enum SiebelResponse {

	/** Attribute that determine SUCCES. */
	SUCCES(0, "Operation successfully");
	

	/** Attribute that determine the Constant CODE_ERROR. */
	public static final int CODE_ERROR = -1;

	/** The Constant ERROR_MESSAGE. */
	public final static String ERROR_MESSAGE = "A processing error by invoking the service has occurred.";

	/**  The code of response. */
	private final int code;

	/**  The message of response. */
	private final String message;

	/**
	 * Instantiates a new siebel response.
	 *
	 * @param code the code
	 * @param message the message
	 */
	private SiebelResponse(final int code, final String message) {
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
