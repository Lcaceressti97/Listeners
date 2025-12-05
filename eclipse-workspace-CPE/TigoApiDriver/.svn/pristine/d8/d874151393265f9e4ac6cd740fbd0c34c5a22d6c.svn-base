package hn.com.tigo.josm.tigoapi.dto;

import java.util.Map;
import java.util.TreeMap;

import hn.com.tigo.josm.persistence.core.Entity;


/**
 * The class DataRow contains the representation of an entity 
 * when the object of the bd is obtained for TigoApiDriver project.
 *
 *
 * @author Peter Galdamez, Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 27/04/2016
 */
public class DataRow implements Entity {

	/** The values. */
	private Map<String, Object> values;

	/**
	 * Method responsible to Gets the values.
	 *
	 * @return the values
	 */
	public Map<String, Object> getValues() {
		if (values == null) {
			values = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
		}
		return values;
	}

	/**
	 * Sets the values.
	 *
	 * @param values the values
	 */
	public void setValues(Map<String, Object> values) {
		this.values = values;
	}

	/**the method toString is responsible to Overwriting method of adding the string #
	 * @return substring the position 0 to the chain length -1
	 */
	@Override
	public String toString() {
		if (!this.getValues().isEmpty()) {
			String result = "";
			for (String key : this.getValues().keySet()) {
				result += String.valueOf(this.getValues().get(key)) + "#";
			}

			if (result.length() > 0) {
				result = result.substring(0, result.length() - 1);
			}

			return result;
		} else {
			return "";
		}
	}
}
