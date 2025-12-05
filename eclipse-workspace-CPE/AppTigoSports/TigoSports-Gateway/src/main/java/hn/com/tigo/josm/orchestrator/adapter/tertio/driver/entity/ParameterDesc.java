package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity;

import java.io.Serializable;

/**
 * This class is a entityDTO for object ParameterDesc.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 02:09:09 PM 2019
 */
public class ParameterDesc implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** Attribute that determine parameterTag. */
	private String parameterTag;

	/** Attribute that determine parameterValue. */
	private String parameterValue;

	/**
	 * Instantiates a new parameter desc.
	 */
	public ParameterDesc() {
	}

	/**
	 * Gets the parameter tag.
	 *
	 * @return the parameter tag
	 */
	public String getParameterTag() {
		return parameterTag;
	}

	/**
	 * Sets the parameter tag.
	 *
	 * @param ParameterTag the new parameter tag
	 */
	public void setParameterTag(String ParameterTag) {
		parameterTag = ParameterTag;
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
	 * @param ParameterValue the new parameter value
	 */
	public void setParameterValue(String ParameterValue) {
		parameterValue = ParameterValue;
	}

}
