package hn.com.tigo.josm.rule.dto;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * FactResponse.
 * Response object Rule Engine.
 *
 * @author Jose David Martinez Rico <mailto:jdmartinez@stefanini.com />
 * @version 
 * @see 
 * @since 26/06/2015 04:21:02 PM
 */
public class FactResponse implements Serializable {	
	
	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = -6852862187299999730L;
	
	/** Attribute that determine status of rule validation. */
	private FactStatus status;
	
	/** Attribute that determine output of rule validation. */
	private Map<String, String> output;
	
	/**
	 * Instantiates a new fact response.
	 */
	public FactResponse(){
		status = FactStatus.SUCCESS;
		output = new HashMap<String, String>();
	}

	/**
	 * Gets the status of rule validation.
	 *
	 * @return the status
	 */
	public FactStatus getStatus() {
		return status;
	}

	/**
	 * Sets the status of rule validation.
	 *
	 * @param status the new status
	 */
	public void setStatus(final FactStatus status) {
		this.status = status;
	}
	
	/**
	 * Gets the output of rule validation.
	 *
	 * @return the output
	 */
	public Map<String, String> getOutput() {
		return output;
	}

	/**
	 * Sets the output of rule validation.
	 *
	 * @param output the output
	 */
	public void setOutput(final Map<String, String> output) {
		this.output = output;
	}

	/**
	 * Sets a entry of the output validation.
	 *
	 * @param key the key
	 * @param value the value
	 */
	public void setEntry(final String key, final String value){
		output.put(key, value);
	}
	

}
