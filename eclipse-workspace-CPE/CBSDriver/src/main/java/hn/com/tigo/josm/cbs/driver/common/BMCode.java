package hn.com.tigo.josm.cbs.driver.common;

/**
 * BMCode.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 11:41:44 AM 2018
 */
public enum BMCode {

	/** Attribute that determine PAPER. */
	PAPER("1"),

	/** Attribute that determine SMS. */
	SMS("2"),

	/** Attribute that determine EMAIL. */
	EMAIL("3"),

	/** Attribute that determine FAX. */
	FAX("4"),

	/** Attribute that determine E_BILL. */
	E_BILL("5");

	/** Attribute that determine value. */
	private final String value;

	/**
	 * Instantiates a new BM code.
	 *
	 * @param value
	 *            the value
	 */
	private BMCode(final String value) {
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
