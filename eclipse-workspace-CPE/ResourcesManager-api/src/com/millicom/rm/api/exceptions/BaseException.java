package com.millicom.rm.api.exceptions;

import org.apache.commons.lang.StringUtils;

/**
 * Exception basic for the exceptions that will be defined in the system. 
 * Contains methods that enables the creation of an exception with a key 
 * with a message of the internationalization file
 * 
 * @author gquinones
 *
 */
public class BaseException extends Exception{

	/**
	 * The serialVersionUID.
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The messageCode.
	 */
	private String messageCode;
	
	/**
	 * The originalException.
	 */
	private Exception originalException;
	
	/**
	 * The messageParameters.
	 */
	private Object[] messageParameters;
	
	/**
	 * @param exceptionMessage
	 */
	public BaseException(String exceptionMessage){
		super(exceptionMessage);
	}
	
	/**
	 * @param exceptionMessage
	 * @param originalException
	 */
	public BaseException(String exceptionMessage, Exception originalException){
		super(exceptionMessage, originalException);
		this.originalException = originalException;
	}
	
	/**
	 * @param excepcionMessage
	 * @param originalException
	 * @param messageCode
	 * @param messageParameters
	 */
	public BaseException(String excepcionMessage, Exception originalException,
			String messageCode, Object... messageParameters){
		super(excepcionMessage, originalException);
		this.originalException = originalException;
		this.messageCode = messageCode;
		this.messageParameters = messageParameters;
	}
	
	/**
	 * @param excepcionMessage
	 * @param messageCode
	 * @param messageParameter
	 */
	public BaseException(String excepcionMessage, String messageCode,
			Object... messageParameter){
		super(excepcionMessage);
		this.messageCode = messageCode;
		this.messageParameters = messageParameter;
	}
	
	/**
	 * @param messageCode
	 * @param messageParameters
	 */
	public BaseException(String messageCode,
			Object... messageParameters){
		super(StringUtils.EMPTY);
		this.messageCode = messageCode;
		this.messageParameters = messageParameters;
	}	

	/**
	 * @return the messageCode
	 */
	public String getMessageCode() {
		return messageCode;
	}	

	/**
	 * @return the originalException
	 */
	public Exception getOriginalException() {
		return originalException;
	}	
	
	/**
	 * @return the messageParameters
	 */
	public Object[] getMessageParameters() {
		return messageParameters;
	}

	/* (non-Javadoc)
	 * @see java.lang.Throwable#getMessage()
	 */
	@Override
	public String getMessage() {
        if (this.originalException != null) {
            return originalException.toString() + " - " + super.getMessage();
        }
        
        return super.getMessage();	        
    }
	
	/* (non-Javadoc)
	 * @see java.lang.Throwable#toString()
	 */
	@Override
	public String toString() {
		return getMessage();
	}
}

