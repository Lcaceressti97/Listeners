package hn.com.tigo.josm.cbs.driver.common;

/**
 * BMType.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 11:41:52 AM 2018
 */
public enum BMType {

	/** Attribute that determine CLOSING_BILL_MEDIUM. */
	CLOSING_BILL_MEDIUM("0"),
	/** Attribute that determine SUMMARY_BILL. */
	SUMMARY_BILL("1"),
	/** Attribute that determine ITEMIZED_BILL. */
	ITEMIZED_BILL("2");

	/** Attribute that determine value. */
	private final String value;

	/**
	 * Instantiates a new BM type.
	 *
	 * @param value
	 *            the value
	 */
	private BMType(final String value) {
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
