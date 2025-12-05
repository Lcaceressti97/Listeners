package hn.com.tigo.josm.drivers.as400.exceptions;

public class AS400ServiceException extends Exception {

	private static final long serialVersionUID = 5580630513725311673L;

	public AS400ServiceException() {
		super();
	}

	public AS400ServiceException(final AS400ServiceErrors as400ServiceErrors) {
		super(as400ServiceErrors.toString());
	}
	
	public AS400ServiceException(final AS400ServiceErrors as400ServiceErrors, final Throwable throwable) {
		super(as400ServiceErrors.toString(), throwable);
	}
	
	public AS400ServiceException(final String message) {
		super(message.toString());
	}
	
	public AS400ServiceException(final String message, final Throwable throwable) {
		super(message.toString(), throwable);
	}

}
