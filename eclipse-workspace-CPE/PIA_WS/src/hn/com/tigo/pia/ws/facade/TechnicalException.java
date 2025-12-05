package hn.com.tigo.pia.ws.facade;

/**
 * The Class TechnicalException.
 */
public class TechnicalException extends Exception {

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 5723335009050792365L;

	/**
	 * Instantiates a new technical exception.
	 */
	public TechnicalException() {
		//Do nothing because this method is extended from the Exception class.
	}

	/**
	 * Instantiates a new technical exception.
	 *
	 * @param message the message
	 */
	public TechnicalException(String message) {
		super(message);
	}

	/**
	 * Instantiates a new technical exception.
	 *
	 * @param cause the cause
	 */
	public TechnicalException(Throwable cause) {
		super(cause);
	}

	/**
	 * Instantiates a new technical exception.
	 *
	 * @param message the message
	 * @param cause the cause
	 */
	public TechnicalException(String message, Throwable cause) {
		super(message, cause);
	}

}
