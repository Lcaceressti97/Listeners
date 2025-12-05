package hn.com.tigo.josm.cbs.driver.common;

/**
 * CbsClass.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 11:42:07 AM 2018
 */
public enum CbsClass {

	/** Attribute that determine FORMAL. */
	FORMAL("1"),

	/** Attribute that determine TEST. */
	TEST("2"),

	/** Attribute that determine THIRDPARTY. */
	THIRDPARTY("3");

	/** Attribute that determine value. */
	private String value;

	/**
	 * Instantiates a new cbs class.
	 *
	 * @param value
	 *            the value
	 */
	private CbsClass(final String value) {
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
