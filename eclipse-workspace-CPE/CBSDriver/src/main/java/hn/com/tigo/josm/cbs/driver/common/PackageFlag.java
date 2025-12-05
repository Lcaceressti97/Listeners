package hn.com.tigo.josm.cbs.driver.common;

/**
 * PackageFlag.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 01:48:56 PM 2018
 */
public enum PackageFlag {

	/** Attribute that determine ATOMIC. */
	ATOMIC("A"),
	/** Attribute that determine COMPOSITE. */
	COMPOSITE("C");

	/** Attribute that determine value. */
	private String value;

	/**
	 * Instantiates a new package flag.
	 *
	 * @param value
	 *            the value
	 */
	private PackageFlag(final String value) {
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
