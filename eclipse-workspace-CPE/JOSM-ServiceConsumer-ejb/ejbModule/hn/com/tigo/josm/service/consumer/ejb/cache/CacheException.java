package hn.com.tigo.josm.service.consumer.ejb.cache;

import java.io.Serializable;

/**
 * Exception used by the EJB classes when the port fails to load by a handled
 * error for JOSM Service Consumer-ejb project.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com/>
 * @version 1.0.0
 * @since Jun 23, 2017
 */
public class CacheException extends Exception implements Serializable {

	/**
	 * Attribute that determine a Constant of serialVersionUID.
	 */
	private static final long serialVersionUID = -413598152374972246L;

	/** The error. */
	private String error;

	/** The message. */
	private String message;

	/**
	 * Instantiates a new cache exception.
	 */
	public CacheException() {
		super();
	}

	/**
	 * Default constructor.
	 * 
	 * @param message
	 *            the message of the exception.
	 * @param cause
	 *            the cause of the exception.
	 */
	public CacheException(final String message, final Throwable cause) {
		super(message, cause);
		this.message = message;
	}

	/**
	 * Instantiates a new cache exception.
	 *
	 * @param error
	 *            the error
	 * @param message
	 *            the message
	 */
	public CacheException(final String error, final String message) {
		super(message);
	}

	/**
	 * Instantiates a new cache exception.
	 *
	 * @param cause
	 *            the cause
	 */
	public CacheException(final Throwable cause) {
		super(cause);
	}

	/**
	 * Gets the error.
	 *
	 * @return the error
	 */
	public String getError() {
		return error;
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
	 * Sets the error.
	 *
	 * @param error
	 *            the new error
	 */
	public void setError(final String error) {
		this.error = error;
	}

	/**
	 * Sets the message.
	 *
	 * @param message
	 *            the new message
	 */
	public void setMessage(final String message) {
		this.message = message;
	}

}
