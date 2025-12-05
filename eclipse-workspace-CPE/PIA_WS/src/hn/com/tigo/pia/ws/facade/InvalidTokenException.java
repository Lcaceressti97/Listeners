package hn.com.tigo.pia.ws.facade;

/**
 * The Class InvalidTokenException.
 */
public class InvalidTokenException extends Exception {

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 8872102428751180634L;

	/**
	 * Instantiates a new invalid token exception.
	 *
	 * @param message the message
	 */
	public InvalidTokenException(String message) {
		super(message);
	}

	/**
	 * Instantiates a new invalid token exception.
	 *
	 * @param cause the cause
	 */
	public InvalidTokenException(Throwable cause) {
		super(cause);
	}

	/**
	 * Instantiates a new invalid token exception.
	 *
	 * @param message the message
	 * @param cause the cause
	 */
	public InvalidTokenException(String message, Throwable cause) {
		super(message, cause);
	}

}
