package hn.com.tigo.home.supermarket.exceptions;

public class GeneralException extends Exception {

	private static final long serialVersionUID = 1L;

	private final String status;
	private final String statusType;
	private final String message;
	private final String messageException;
	
	/**
	 * 
	 * @param status
	 * @param message
	 * @param processAdapter
	 * @param cause
	 */
	public GeneralException(String status, String statusType, String message, String messageException, Throwable cause) {
		super(message, cause);
		this.status = status;
		this.statusType = statusType;
		this.message = message;
		this.messageException = messageException;
	}
	
	/**
	 * 
	 * @param status
	 * @param message
	 * @param processAdapter
	 */
	public GeneralException(String status, String statusType, String message, String messageException) {
		super(message);
		this.status = status;
		this.statusType = statusType;
		this.message = message;
		this.messageException = messageException;
	}

	/**
	 * @return the status
	 */
	public final String getStatus() {
		return status;
	}

	/**
	 * @return the statusType
	 */
	public final String getStatusType() {
		return statusType;
	}

	/**
	 * @return the message
	 */
	public final String getMessage() {
		return message;
	}

	/**
	 * @return the messageException
	 */
	public final String getMessageException() {
		return messageException;
	}

}


