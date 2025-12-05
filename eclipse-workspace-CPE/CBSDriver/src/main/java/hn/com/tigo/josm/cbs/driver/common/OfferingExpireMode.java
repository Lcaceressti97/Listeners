package hn.com.tigo.josm.cbs.driver.common;

/**
 * OfferingExpireMode.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version  1.0.0
 * @see
 * @since 25/04/2018 11:48:37 AM 2018
 */
public enum OfferingExpireMode {

	/** Attribute that determine NEXT_BILL_CYCLE. */
	NEXT_BILL_CYCLE("N"),
	/** Attribute that determine SPECIFIED_DATE. */
	SPECIFIED_DATE("S");

	/** Attribute that determine value. */
	private String value;

	/**
	 * Instantiates a new offering expire mode.
	 *
	 * @param value
	 *            the value
	 */
	private OfferingExpireMode(final String value) {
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
