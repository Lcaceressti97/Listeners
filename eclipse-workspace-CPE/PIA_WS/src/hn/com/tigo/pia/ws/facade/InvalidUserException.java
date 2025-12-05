package hn.com.tigo.pia.ws.facade;

/**
 * The Class InvalidUserException.
 */
public class InvalidUserException extends Exception {

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -40874436638702567L;

	/**
	 * Instantiates a new invalid user exception.
	 */
	public InvalidUserException() {
		//Do nothing because this method is extends from the Exception class.
	}

	/**
	 * Instantiates a new invalid user exception.
	 *
	 * @param message the message
	 */
	public InvalidUserException(String message) {
		super(message);
	}

	/**
	 * Instantiates a new invalid user exception.
	 *
	 * @param cause the cause
	 */
	public InvalidUserException(Throwable cause) {
		super(cause);
	}

	/**
	 * Instantiates a new invalid user exception.
	 *
	 * @param message the message
	 * @param cause the cause
	 */
	public InvalidUserException(String message, Throwable cause) {
		super(message, cause);
	}

}
