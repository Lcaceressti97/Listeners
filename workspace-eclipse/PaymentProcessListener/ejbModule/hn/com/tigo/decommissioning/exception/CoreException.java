package hn.com.tigo.decommissioning.exception;

public class CoreException extends Exception {

	protected String mDetails;

	public CoreException() {
		super();
	}

	public CoreException(String message, String details, Throwable t) {
		super(message, t);
		setDetails(details);
	}

	public CoreException(CoreErrors e, Throwable t) {
		this(e.toString(), t.getMessage(), t);
	}

	public CoreException(CoreErrors e) {
		super(e.toString());
	}

	public CoreException(CoreErrors e, String details) {
		super(e.toString());
		setDetails(details);
	}

	public CoreException(String message) {
		super(message);
	}

	public CoreException(String message, Throwable t) {
		super(message, t);
		setDetails(t.getMessage());
	}

	public CoreException(String message, String details) {
		super(message);
		setDetails(details);
	}

	private void setDetails(String details) {
		mDetails = details;
		if (mDetails != null && mDetails.length() > 255)
			mDetails = mDetails.substring(0, 255);
	}

	public String getDetails() {
		return mDetails;
	}

	private static final long serialVersionUID = 4447230310263629235L;

}
