package hn.com.tigo.josm.rule.dto;

import java.io.Serializable;
import java.util.Map;

/**
 * FactRequest.
 * Request object Rule Engine.
 *
 * @author Jose David Martinez Rico <mailto:jdmartinez@stefanini.com />
 * @version 
 * @see 
 * @since 26/06/2015 04:23:22 PM
 */
public class FactRequest implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 7749508733462466537L;

	/** Attribute that determine input of rule validation. */
	private Map<String, String> input;


	/**
	 * Instantiates a new fact request.
	 */
	public FactRequest() {
		
	}

	/**
	 * Gets the input of rule validation.
	 *
	 * @return the input
	 */
	public Map<String, String> getInput() {
		return input;
	}

	/**
	 * Sets the input of rule validation.
	 *
	 * @param input the input
	 */
	public void setInput(final Map<String, String> input) {
		this.input = input;
	}
	
	/**
	 * Sets  a entry of the input validation.
	 *
	 * @param key the key
	 * @param value the value
	 */
	public void setEntry(final String key, final String value){
		input.put(key, value);
	}
	
	/**
	 * Removes a entry of the input validation.
	 *
	 * @param key the key
	 * @return the string
	 */
	public String removeEntry(final String key){
		return input.remove(key);
	}

	
	
	

}
