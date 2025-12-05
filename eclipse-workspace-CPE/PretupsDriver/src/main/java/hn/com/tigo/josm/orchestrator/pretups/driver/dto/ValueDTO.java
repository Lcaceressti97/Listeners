package hn.com.tigo.josm.orchestrator.pretups.driver.dto;

/**
 * The class ValueDTO contains the structure to query sequences from database
 * for PretupsDriver project.
 *
 * @author erick.rapalo
 * @version 1.0.0
 * @since Sep 19, 2016
 */
public class ValueDTO extends DTO {
	
	/** The value. */
	private long value;

	/**
	 * Gets the sequence value.
	 *
	 * @return the value
	 */
	public final long getValue() {
		return value;
	}

	/**
	 * Sets the sequesce value.
	 *
	 * @param value
	 *            the new value
	 */
	public final void setValue(long value) {
		this.value = value;
	}
}
