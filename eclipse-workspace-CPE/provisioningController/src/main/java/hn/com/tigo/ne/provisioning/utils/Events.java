package hn.com.tigo.ne.provisioning.utils;

public enum Events {


	NO_EVENT_CONFIGURED(-2, "This event is not configured."),

	PLATFORM_ERROR(-3, "CPE platform is unreachable."),

	INTERNAL_ERROR(-4, "Server internal error."),	 

	RETRY_ERROR(-5, "There was no result trying to get the retry number");


	private final int code;


	private final String message;

	private Events(final int code, final String message) {
		this.code = code;
		this.message = message;
	}

	public int getCode() {
		return code;
	}

	public String getMessage() {
		return message;
	}
}
