package hn.com.tigo.josm.cbs.driver.common;

/**
 * Status.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version  1.0.0
 * @see
 * @since 25/04/2018 01:51:02 PM 2018
 */
public enum Status {

	/** Attribute that determine IDLE. */
	IDLE("1"),

	/** Attribute that determine ACTIVE. */
	ACTIVE("2"),

	/** Attribute that determine CALLBARRING. */
	CALLBARRING("3"),

	/** Attribute that determine SUSPEND. */
	SUSPEND("4"),

	/** Attribute that determine PREDEACTIVATION. */
	PREDEACTIVATION("8"),

	/** Attribute that determine DEACTIVATION. */
	DEACTIVATION("9");

	/** Attribute that determine value. */
	private final String value;

	/**
	 * Instantiates a new status.
	 *
	 * @param value
	 *            the value
	 */
	private Status(final String value) {
		this.value = value;
	}

	/**
	 * Gets the value.
	 *
	 * @return the value
	 */
	public String getValue() {
		return value;
	}

}
