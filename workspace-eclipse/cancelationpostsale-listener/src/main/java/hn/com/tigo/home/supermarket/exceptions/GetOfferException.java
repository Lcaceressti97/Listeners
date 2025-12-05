package hn.com.tigo.home.supermarket.exceptions;

public class GetOfferException  extends Exception{
	
	
	private static final long serialVersionUID = 1L;
	private final String message;
	
	public GetOfferException(String message) {
		super(message);
		this.message = message;
	}

	/**
	 * @return the message
	 */
	public final String getMessage() {
		return message;
	}


}
