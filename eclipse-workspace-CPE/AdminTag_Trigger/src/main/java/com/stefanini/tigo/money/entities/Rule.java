package com.stefanini.tigo.money.entities;

import java.io.Serializable;

import javax.persistence.*;

import java.math.BigDecimal;


/**
 * The persistent class for the RULES database table.
 * 
 */
@Entity
@Table(name="RULES")
@NamedQuery(name="Rule.findAll", query="SELECT r FROM Rule r")
public class Rule implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="RULE_ID")
	@SequenceGenerator(name = "TT_RULEID_GENERATOR", sequenceName = "SEQ_RULE", allocationSize = 1, initialValue = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "TT_RULEID_GENERATOR")
	private long ruleId;

	private BigDecimal active;

	private String datasource;

	private String description;

	@Column(name="QUERY_RESULT")
	private String queryResult;

	@Column(name="\"TYPE\"")
	private String type;

	@Column(name="VALIDATION_QUERY")
	private String validationQuery;

	public Rule() {
	}

	public long getRuleId() {
		return this.ruleId;
	}

	public void setRuleId(long ruleId) {
		this.ruleId = ruleId;
	}

	public BigDecimal getActive() {
		return this.active;
	}

	public void setActive(BigDecimal active) {
		this.active = active;
	}

	public String getDatasource() {
		return this.datasource;
	}

	public void setDatasource(String datasource) {
		this.datasource = datasource;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getQueryResult() {
		return this.queryResult;
	}

	public void setQueryResult(String queryResult) {
		this.queryResult = queryResult;
	}

	public String getType() {
		return this.type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getValidationQuery() {
		return this.validationQuery;
	}

	public void setValidationQuery(String validationQuery) {
		this.validationQuery = validationQuery;
	}

	@Override
	public String toString() {
		return "Rule [ruleId=" + ruleId + ", active=" + active
				+ ", datasource=" + datasource + ", description=" + description
				+ ", queryResult=" + queryResult + ", type=" + type
				+ ", validationQuery=" + validationQuery + "]";
	}

}