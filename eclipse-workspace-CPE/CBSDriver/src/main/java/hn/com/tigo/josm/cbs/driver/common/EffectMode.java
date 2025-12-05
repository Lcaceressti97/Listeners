package hn.com.tigo.josm.cbs.driver.common;

/**
 * EffectMode.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 11:47:51 AM 2018
 */
public enum EffectMode {

	/** Attribute that determine IMMEDIATELY. */
	IMMEDIATELY("I"),

	/** Attribute that determine NEXT_BILL_CYCLE. */
	NEXT_BILL_CYCLE("N"),

	/** Attribute that determine SPECIFIED_TIME. */
	SPECIFIED_TIME("S");

	/** Attribute that determine value. */
	private String value;

	/**
	 * Instantiates a new effect mode.
	 *
	 * @param value
	 *            the value
	 */
	private EffectMode(String value) {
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
