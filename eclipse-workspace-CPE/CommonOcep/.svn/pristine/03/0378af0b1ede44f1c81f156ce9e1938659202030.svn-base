package hn.com.tigo.ne.common.exceptions;

/**
 * NotificationEngineException.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 22/03/2018 02:25:26 PM 2018
 */
public class NotificationEngineException extends Exception {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine errroCode. */
	private int errroCode;

	/** Attribute that determine message. */
	private String message;

	/**
	 * Instantiates a new ocep exception.
	 *
	 * @param errorCode
	 *            the error code
	 * @param message
	 *            the message
	 * @param e
	 *            the e
	 */
	public NotificationEngineException(final int errorCode, final String message, final Throwable e) {
		super(e);
		this.errroCode = errorCode;
		this.message = message;
	}

	/**
	 * Instantiates a new ocep exception.
	 *
	 * @param message
	 *            the message
	 * @param e
	 *            the e
	 */
	public NotificationEngineException(final String message, final Throwable e) {
		super(e);
		this.message = message;
	}

	/**
	 * Instantiates a new ocep exception.
	 *
	 * @param message
	 *            the message
	 */
	public NotificationEngineException(final String message) {
		this.message = message;
	}

	/**
	 * Gets the errro code.
	 *
	 * @return the errro code
	 */
	public int getErrroCode() {
		return errroCode;
	}

	/**
	 * Sets the errro code.
	 *
	 * @param errroCode
	 *            the new errro code
	 */
	public void setErrroCode(int errroCode) {
		this.errroCode = errroCode;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Throwable#getMessage()
	 */
	public String getMessage() {
		return message;
	}

	/**
	 * Sets the message.
	 *
	 * @param message
	 *            the new message
	 */
	public void setMessage(String message) {
		this.message = message;
	}

}
