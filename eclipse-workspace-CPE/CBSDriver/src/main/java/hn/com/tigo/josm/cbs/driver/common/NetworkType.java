package hn.com.tigo.josm.cbs.driver.common;

/**
 * NetworkType.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version  1.0.0
 * @see
 * @since 25/04/2018 11:48:26 AM 2018
 */
public enum NetworkType {

	/** Attribute that determine UNSPECIFIED. */
	UNSPECIFIED("0"),

	/** Attribute that determine GSM. */
	GSM("1"),

	/** Attribute that determine CDMA. */
	CDMA("2"),

	/** Attribute that determine ADSL. */
	ADSL("3"),

	/** Attribute that determine FIX. */
	FIX("4"),

	/** Attribute that determine WIMAX. */
	WIMAX("5"),

	/** Attribute that determine VOIP. */
	VOIP("6"),

	/** Attribute that determine OTTO_VOIP. */
	OTTO_VOIP("7"),

	/** Attribute that determine CABLETV. */
	CABLETV("8"),

	/** Attribute that determine DATALINK. */
	DATALINK("9");

	/** Attribute that determine value. */
	private final String value;

	/**
	 * Instantiates a new network type.
	 *
	 * @param value
	 *            the value
	 */
	private NetworkType(final String value) {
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
