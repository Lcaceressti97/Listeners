package hn.com.tigo.josm.orchestrator.adapter.cbs;

/**
 * The class parameterFilter contains the token-value structure for parameters in CBSAdapter project.
 *
 * @author Joseph Cooper
 * @version 1.0
 * @since 01/10/2015
 */
public class ParameterFilter {
	private String token;
	private String name;
	private String value;

	/**
	 * Void Constructor for parameterFilter object.
	 */
	public ParameterFilter() {
		super();
		this.token = null;
		this.name = null;
		this.value = null;
	}
	
	/**
	 * the token parameter
	 * @return the token
	 */
	public String getToken() {
		return token;
	}
	/**
	 * the token to set
	 * @param token the token to set
	 */
	public void setToken(final String token) {
		this.token = token;
	}
	/**
	 * the value Parameter
	 * @return the value
	 */
	public String getValue() {
		return value;
	}
	/**
	 * the value to set
	 * @param value the value to set
	 */
	public void setValue(final String value) {
		this.value = value;
	}
	/**
	 *  parameter
	 * @return the name
	 */
	public String getName() {
		return name;
	}
	/**
	 * the name to set
	 * @param name the name to set
	 */
	public void setName(final String name) {
		this.name = name;
	}
}
