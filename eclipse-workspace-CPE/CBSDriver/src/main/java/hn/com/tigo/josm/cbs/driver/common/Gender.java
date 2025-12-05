package hn.com.tigo.josm.cbs.driver.common;

/**
 * Gender.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 11:47:57 AM 2018
 */
public enum Gender {

	/** Attribute that determine MALE. */
	MALE("1"),
	/** Attribute that determine FEMALE. */
	FEMALE("2");

	/** Attribute that determine value. */
	private String value;

	/**
	 * Instantiates a new gender.
	 *
	 * @param value
	 *            the value
	 */
	Gender(String value) {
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
