package com.millicom.rm.api.exceptions;

/**
 * @author gquinones
 *
 */
public class LDAPException extends BaseException{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * @param message
	 */
	public LDAPException(String message) {
		super(message);
	}

	/**
	 * @param message
	 * @param cause
	 */
	public LDAPException(String message, Throwable cause) {
		super(message, cause);
	}

}
