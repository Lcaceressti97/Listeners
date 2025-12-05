package com.millicom.rm.api.exceptions;

import javax.ejb.ApplicationException;

/**
 * @author gquinones
 *
 */
@ApplicationException(rollback = true)
public class SynchronizationException extends BaseException{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * @param message
	 */
	public SynchronizationException(String message) {
		super(message);
	}

	/**
	 * @param message
	 * @param cause
	 */
	public SynchronizationException(String message, Throwable cause) {
		super(message, cause);
	}

}
