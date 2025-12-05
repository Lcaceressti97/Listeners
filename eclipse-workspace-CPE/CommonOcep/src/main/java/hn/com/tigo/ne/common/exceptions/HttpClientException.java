package hn.com.tigo.ne.common.exceptions;

/**
 * HttpClientException.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 22/03/2018 09:36:07 AM 2018
 */
public class HttpClientException extends RuntimeException {

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Instantiates a new http client exception.
	 *
	 * @param message
	 *            the message
	 */
	public HttpClientException(final String message) {
		super(message);
	}

	/**
	 * Instantiates a new http client exception.
	 *
	 * @param message
	 *            the message
	 * @param cause
	 *            the cause
	 */
	public HttpClientException(final String message, final Throwable cause) {
		super(message, cause);
	}

	/**
	 * Instantiates a new http client exception.
	 *
	 * @param cause
	 *            the cause
	 */
	public HttpClientException(final Throwable cause) {
		super(cause);
	}

}
