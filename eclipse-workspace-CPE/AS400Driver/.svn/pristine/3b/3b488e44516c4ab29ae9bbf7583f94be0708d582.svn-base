package hn.com.tigo.josm.drivers.as400.core;

import java.util.ArrayList;
import java.util.List;

/**
 * AS400ExecuteProgramResponse encapsulates the response from AS400 programs.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0.0
 * @since 19/05/2015 08:32:26
 */
public final class AS400ExecuteProgramResponse {

	/** Attribute that determine result. */
	private boolean result;
	
	/** Attribute that determine parameters. */
	private List<String> parameters;
	
	/**
	 * Checks if is result.
	 *
	 * @return true, if is result
	 */
	public boolean isResult() {
		return result;
	}

	/**
	 * Sets the result.
	 *
	 * @param result the new result
	 */
	public void setResult(boolean result) {
		this.result = result;
	}
	
	/**
	 * Gets the parameters list.
	 *
	 * @return the parameters
	 */
	public List<String> getParameters() {
		if(parameters == null){
			parameters = new ArrayList<String>();
		}
		return parameters;
	}
	
}
