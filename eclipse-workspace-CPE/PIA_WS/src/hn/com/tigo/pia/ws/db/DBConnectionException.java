package hn.com.tigo.pia.ws.db;

/**
 * The Class DBConnectionException.
 */
public class DBConnectionException extends Exception {

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = -4280205562879198690L;

	/**
	 * Instantiates a new DB connection exception.
	 *
	 * @param message the message
	 */
	public DBConnectionException(String message) {
		super(message);
	}

	/**
	 * Instantiates a new DB connection exception.
	 *
	 * @param cause the cause
	 */
	public DBConnectionException(Throwable cause) {
		super(cause);
	}

	/**
	 * Instantiates a new DB connection exception.
	 *
	 * @param message the message
	 * @param cause the cause
	 */
	public DBConnectionException(String message, Throwable cause) {
		super(message, cause);
	}

}
