package hn.com.tigo.josm.cbs.driver.common;

/**
 * ActiveMode.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 11:41:31 AM 2018
 */
public enum ActiveMode {

	/** Attribute that determine FIRST_USE_ACTIVATION. */
	FIRST_USE_ACTIVATION("U"),

	/** Attribute that determine MANUAL_ACTIVATION. */
	MANUAL_ACTIVATION("M"),

	/** Attribute that determine AUTOMATIC_ACTIVATION. */
	AUTOMATIC_ACTIVATION("A");

	/** Attribute that determine value. */
	private String value;

	/**
	 * Instantiates a new active mode.
	 *
	 * @param value
	 *            the value
	 */
	private ActiveMode(String value) {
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
