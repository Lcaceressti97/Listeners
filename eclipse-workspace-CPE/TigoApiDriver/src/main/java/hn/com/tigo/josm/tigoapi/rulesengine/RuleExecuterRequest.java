package hn.com.tigo.josm.tigoapi.rulesengine;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;

/**
 * The class RuleExecuterRequest is used to store the request for TigoApiDriver project.
 *
 * @author Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 29/2016
 */
public class RuleExecuterRequest {

	/** The proyect id. */
	private String projectId;

	/** The component id. */
	private String componentId;

	/** The Type. */
	private String type;

	/** The rule id. */
	private String ruleId;

	/**  The msisdn client. */
	private String msisdn;

	/** The product id. */
	private String productId;

	/** The number id client. */
	private String idNumber;

	/**  Aditional parameter in request. */
	private ParameterArray parameters;

	/**
	 * Gets the proyect id.
	 *
	 * @return the proyect id
	 */
	public String getProjectId() {
		return projectId;
	}
	
	/**
	 * Sets the proyect id.
	 *
	 * @param projectId the new project id
	 */
	public void setProjectId(String projectId) {
		this.projectId = projectId;
	}
	
	/**
	 * Gets the component id.
	 *
	 * @return the component id
	 */
	public String getComponentId() {
		return componentId;
	}
	
	/**
	 * Sets the component id.
	 *
	 * @param componentId the new component id
	 */
	public void setComponentId(String componentId) {
		this.componentId = componentId;
	}
	
	/**
	 * Gets the type.
	 *
	 * @return the type
	 */
	public String getType() {
		return type;
	}
	
	/**
	 * Sets the type.
	 *
	 * @param type the new type
	 */
	public void setType(String type) {
		this.type = type;
	}
	
	/**
	 * Gets the rule id.
	 *
	 * @return the rule id
	 */
	public String getRuleId() {
		return ruleId;
	}
	
	/**
	 * Sets the rule id.
	 *
	 * @param ruleId the new rule id
	 */
	public void setRuleId(String ruleId) {
		this.ruleId = ruleId;
	}

	/**
	 * Gets the msisdn.
	 *
	 * @return the msisdn
	 */
	public String getMsisdn() {
		return msisdn;
	}

	/**
	 * Sets the msisdn.
	 *
	 * @param msisdn the new msisdn
	 */
	public void setMsisdn(String msisdn) {
		this.msisdn = msisdn;
	}

	/**
	 * Gets the product id.
	 *
	 * @return the product id
	 */
	public String getProductId() {
		return productId;
	}

	/**
	 * Sets the product id.
	 *
	 * @param productId the new product id
	 */
	public void setProductId(String productId) {
		this.productId = productId;
	}

	/**
	 * Gets the id number.
	 *
	 * @return the id number
	 */
	public String getIdNumber() {
		return idNumber;
	}

	/**
	 * Sets the id number.
	 *
	 * @param idNumber the new id number
	 */
	public void setIdNumber(String idNumber) {
		this.idNumber = idNumber;
	}

	/**
	 * Gets the parameters.
	 *
	 * @return the parameters
	 */
	public ParameterArray getParameters() {
		return parameters;
	}

	/**
	 * Sets the parameters.
	 *
	 * @param parameters the new parameters
	 */
	public void setParameters(ParameterArray parameters) {
		this.parameters = parameters;
	}

}
