package hn.com.tigo.josm.tigoapi.rulesengine.dto;

import hn.com.tigo.josm.persistence.core.Entity;
import hn.com.tigo.josm.tigoapi.rulesengine.links.LinkTypes;
import hn.com.tigo.josm.tigoapi.rulesengine.operators.OperationTypes;

/**
 * The class Rule contains the values mapped from a record in the table Rule for
 * TigoApiDriver project.
 *
 * @author Peter Galdamez, Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 27/04/2016
 */
public class Rule implements Entity {

	/** The id rule. */
	private long idRule;

	/** The query rule. */
	private String queryRule;

	/** The description. */
	private String description;

	/** The type. */
	private String type;

	/** The operator. */
	private OperationTypes operator;

	/** The constraint value. */
	private String constraintValue;

	/** The link. */
	private LinkTypes link;

	/** The datasource. */
	private String datasource;

	/** The active. */
	private int active;

	/** The query parameter. */
	private String queryParameter;

	/** The timeout. */
	private int timeout;

	/** The ok message. */
	private String okMessage;

	/** The error message. */
	private String errorMessage;

	/**
	 * Gets the id rule.
	 *
	 * @return the id rule
	 */
	public long getIdRule() {
		return idRule;
	}

	/**
	 * Sets the id rule.
	 *
	 * @param idRule
	 *            the new id rule
	 */
	public void setIdRule(long idRule) {
		this.idRule = idRule;
	}

	/**
	 * Gets the operator.
	 *
	 * @return the operator
	 */
	public OperationTypes getOperator() {
		return operator;
	}

	/**
	 * Sets the operator.
	 *
	 * @param operator
	 *            the new operator
	 */
	public void setOperator(OperationTypes operator) {
		this.operator = operator;
	}

	/**
	 * Sets the operator.
	 *
	 * @param operator
	 *            the new operator
	 */
	public void setOperator(String operator) {
		this.operator = OperationTypes.parse(operator);
	}

	/**
	 * Gets the constraint value.
	 *
	 * @return the constraint value
	 */
	public String getConstraintValue() {
		if (constraintValue == null) {
			constraintValue = "";
		}
		return constraintValue;
	}

	/**
	 * Sets the constraint value.
	 *
	 * @param constraintValue
	 *            the new constraint value
	 */
	public void setConstraintValue(String constraintValue) {
		this.constraintValue = constraintValue;
	}

	/**
	 * Gets the link.
	 *
	 * @return the link
	 */
	public LinkTypes getLink() {
		return link;
	}

	/**
	 * Sets the link.
	 *
	 * @param link
	 *            the new link
	 */
	public void setLink(LinkTypes link) {
		this.link = link;
	}

	/**
	 * Sets the link.
	 *
	 * @param link
	 *            the new link
	 */
	public void setLink(String link) {
		this.link = LinkTypes.parse(link);
	}

	/**
	 * Gets the query rule.
	 *
	 * @return the query rule
	 */
	public String getQueryRule() {
		if (queryRule == null) {
			queryRule = "";
		}
		return queryRule;
	}

	/**
	 * Sets the query rule.
	 *
	 * @param queryRule
	 *            the new query rule
	 */
	public void setQueryRule(String queryRule) {
		this.queryRule = queryRule;
	}

	/**
	 * Gets the type.
	 *
	 * @return the type
	 */
	public String getType() {
		if (type == null) {
			type = "";
		}
		return type;
	}

	/**
	 * Sets the type.
	 *
	 * @param type
	 *            the new type
	 */
	public void setType(String type) {
		this.type = type;
	}

	/**
	 * Gets the datasource.
	 *
	 * @return the datasource
	 */
	public String getDatasource() {
		if (datasource == null) {
			datasource = "";
		}
		return datasource;
	}

	/**
	 * Sets the datasource.
	 *
	 * @param datasource
	 *            the new datasource
	 */
	public void setDatasource(String datasource) {
		this.datasource = datasource;
	}

	/**
	 * Gets the active.
	 *
	 * @return the active
	 */
	public int getActive() {
		return active;
	}

	/**
	 * Sets the active.
	 *
	 * @param active
	 *            the new active
	 */
	public void setActive(int active) {
		this.active = active;
	}

	/**
	 * Gets the description.
	 *
	 * @return the description
	 */
	public String getDescription() {
		if (description == null) {
			description = "";
		}
		return description;
	}

	/**
	 * Sets the description.
	 *
	 * @param description
	 *            the new description
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/**
	 * Gets the query parameter.
	 *
	 * @return the query parameter
	 */
	public String getQueryParameter() {
		if (queryParameter == null) {
			queryParameter = "";
		}
		return queryParameter;
	}

	/**
	 * Sets the query parameter.
	 *
	 * @param queryParameter
	 *            the new query parameter
	 */
	public void setQueryParameter(String queryParameter) {
		this.queryParameter = queryParameter;
	}

	/**
	 * Gets the timeout.
	 *
	 * @return the timeout
	 */
	public int getTimeout() {
		return timeout;
	}

	/**
	 * Sets the timeout.
	 *
	 * @param timeout
	 *            the new timeout
	 */
	public void setTimeout(int timeout) {
		this.timeout = timeout;
	}

	/**
	 * Gets the ok message.
	 *
	 * @return the ok message
	 */
	public String getOkMessage() {
		return okMessage;
	}

	/**
	 * Sets the ok message.
	 *
	 * @param okMessage
	 *            the new ok message
	 */
	public void setOkMessage(String okMessage) {
		this.okMessage = okMessage;
	}

	/**
	 * Gets the error message.
	 *
	 * @return the error message
	 */
	public String getErrorMessage() {
		return errorMessage;
	}

	/**
	 * Sets the error message.
	 *
	 * @param errorMessage
	 *            the new error message
	 */
	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

}
