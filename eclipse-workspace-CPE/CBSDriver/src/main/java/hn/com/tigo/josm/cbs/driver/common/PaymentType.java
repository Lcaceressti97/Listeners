package hn.com.tigo.josm.cbs.driver.common;

/**
 * PaymentType.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 01:49:07 PM 2018
 */
public enum PaymentType {

	/** Attribute that determine PREPAID. */
	PREPAID("0"),
	/** Attribute that determine POSTPAID. */
	POSTPAID("1"),
	/** Attribute that determine HIBRATE. */
	HIBRATE("2");

	/** Attribute that determine value. */
	private String value;

	/**
	 * Instantiates a new payment type.
	 *
	 * @param value
	 *            the value
	 */
	private PaymentType(final String value) {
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
