package hn.com.tigo.josm.cbs.driver.common;

/**
 * IDType.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 11:48:07 AM 2018
 */
public enum IDType {

	/** Attribute that determine ELECTION_CARD. */
	ELECTION_CARD("1"),

	/** Attribute that determine PERSONAL_IDENTIFICATION_CARD. */
	PERSONAL_IDENTIFICATION_CARD("4"),

	/** Attribute that determine RESIDENT_CARD. */
	RESIDENT_CARD("2"),

	/** Attribute that determine PASSPORT. */
	PASSPORT("9"),

	/** Attribute that determine DRIVERS_LINCENSE. */
	DRIVERS_LINCENSE("3"),

	/** Attribute that determine NIT. */
	NIT("5"),

	/** Attribute that determine UNIQUE_IDENTITY_DOCUMENT. */
	UNIQUE_IDENTITY_DOCUMENT("6");

	/** Attribute that determine value. */
	private String value;

	/**
	 * Instantiates a new ID type.
	 *
	 * @param value
	 *            the value
	 */
	private IDType(final String value) {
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
