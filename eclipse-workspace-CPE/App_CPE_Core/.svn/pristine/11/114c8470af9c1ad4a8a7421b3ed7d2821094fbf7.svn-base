package hn.com.tigo.ocep.exception;


public class NotificationEngineException extends Exception {

	private static final long serialVersionUID = 1L;

	private int errroCode;
	
	private String message;
	
	public NotificationEngineException(final int errorCode, final String message, final Throwable e){
		super(e);
		this.errroCode = errorCode;
		this.message = message;
	}
	
	public NotificationEngineException(final String message, final Throwable e){
		super(e);
		this.message = message;
	}
	
	public NotificationEngineException(final String message){
		this.message = message;
	}


	public int getErrroCode() {
		return errroCode;
	}


	public void setErrroCode(int errroCode) {
		this.errroCode = errroCode;
	}


	public String getMessage() {
		return message;
	}


	public void setMessage(String message) {
		this.message = message;
	}
	
	
}
