package hn.com.tigo.josm.jdbc.entities;

/**
 * The class GatewayParamTypeLog contains the <Usage of this class> for DataServices project.
 *
 * @author HectorFernando <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 27-mar-2017
 */
public class GatewayParamTypeLog {

	/** Attribute that determine the additional parameter name. */
	private String parameterName;

	/** Attribute that determine the additional parameter value. */
	private String parameterValue;

	/**
	 * Instantiates a new gateway param type log.
	 *
	 * @param parameterName the parameter name
	 * @param parameterValue the parameter value
	 */
	public GatewayParamTypeLog(final String parameterName, final String parameterValue) {
		super();//TODO: No necesita llamar el constructor de la clase padre que por defecto es Object
		this.parameterName = parameterName;
		this.parameterValue = parameterValue;
	}

	/**
	 * Instantiates a new gateway param type log.
	 */
	public GatewayParamTypeLog() {
		super();
	}

	/**
	 * Gets the parameter name.
	 *
	 * @return the parameter name
	 */
	public String getParameterName() {
		return parameterName;
	}

	/**
	 * Sets the parameter name.
	 *
	 * @param parameterName the new parameter name
	 */
	public void setParameterName(String parameterName) {
		this.parameterName = parameterName;
	}

	/**
	 * Gets the parameter value.
	 *
	 * @return the parameter value
	 */
	public String getParameterValue() {
		return parameterValue;
	}

	/**
	 * Sets the parameter value.
	 *
	 * @param parameterValue the new parameter value
	 */
	public void setParameterValue(String parameterValue) {
		this.parameterValue = parameterValue;
	}
	
	
	
	
	
}
