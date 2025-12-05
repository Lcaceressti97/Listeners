package com.millicom.rm.api.exceptions;

/**
 * @author gquinones
 *
 */
public class JobExecutionException extends BaseException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * @param message
	 */
	public JobExecutionException(String message) {
		super(message);
	}

	/**
	 * @param message
	 * @param cause
	 */
	public JobExecutionException(String message, Throwable cause) {
		super(message, cause);
	}
}
