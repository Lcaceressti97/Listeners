package hn.com.tigo.josm.orchestrator.ms.driver.constants;

/**
 * EnumStates.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 7/06/2018 10:15:05 AM 2018
 */
public enum EnumStates {

	/** Attribute that determine ACTIVE. */
	ACTIVE(1),

	/** Attribute that determine INACTIVE. */
	INACTIVE(0),

	/** Attribute that determine CHANGE. */
	PORTABILITY(20);

	/** Attribute that determine code. */
	private final int code;

	/**
	 * Instantiates a new enum states.
	 *
	 * @param code the code
	 */
	private EnumStates(int code) {
		this.code = code;
	}

	/**
	 * Gets the code.
	 *
	 * @return the code
	 */
	public int getCode() {
		return code;
	}

}
