package hn.com.tigo.pia.ws.err;

import java.util.Date;

/**
 * The Class EAFBaseException.
 */
public class EAFBaseException extends Exception {

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** The time stamp. */
	private final Date timeStamp;

	/**
	 * Instantiates a new EAF base exception.
	 *
	 * @param message the message
	 * @param timeStamp the time stamp
	 */
	public EAFBaseException(String message, Date timeStamp) {
		super(message);
		this.timeStamp = timeStamp;
	}

	/**
	 * Gets the time stamp.
	 *
	 * @return the time stamp
	 */
	public Date getTimeStamp() {
		return timeStamp;
	}
}