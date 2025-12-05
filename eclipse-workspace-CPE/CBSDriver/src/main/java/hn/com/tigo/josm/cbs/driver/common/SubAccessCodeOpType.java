package hn.com.tigo.josm.cbs.driver.common;

/**
 * SubAccessCodeOpType.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 01:51:31 PM 2018
 */
public enum SubAccessCodeOpType {

	/** Attribute that determine PREDEACTIVATION. */
	PREDEACTIVATION("1"),
	/** Attribute that determine DEACTIVATION. */
	DEACTIVATION("2");

	/** Attribute that determine value. */
	private String value;

	/**
	 * Instantiates a new sub access code op type.
	 *
	 * @param value
	 *            the value
	 */
	private SubAccessCodeOpType(String value) {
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
