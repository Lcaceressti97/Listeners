package hn.com.tigo.josm.rule.jpa.entities;

import hn.com.tigo.josm.common.util.QueryParameter;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.NamedQuery;
import javax.persistence.Table;


/**
 * The persistent class for the "RULE" database table.
 * 
 */
@Entity
@Table(name="\"RULE\"")
@NamedQuery(name=QueryParameter.QUERY_RULE_FIND_ALL, query="SELECT r FROM Rule r")
public class Rule implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="RULE_ID")
	private long ruleId;

	@Lob
	@Column(name="\"DEFINITION\"")
	private String definition;

	private String name;

	@Column(name="RULE_PACKAGE")
	private String rulePackage;

	@Column(name="\"TYPE\"")
	private String type;

	public Rule() {
	}

	public long getRuleId() {
		return this.ruleId;
	}

	public void setRuleId(long ruleId) {
		this.ruleId = ruleId;
	}

	public String getDefinition() {
		return this.definition;
	}

	public void setDefinition(String definition) {
		this.definition = definition;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getRulePackage() {
		return this.rulePackage;
	}

	public void setRulePackage(String rulePackage) {
		this.rulePackage = rulePackage;
	}

	public String getType() {
		return this.type;
	}

	public void setType(String type) {
		this.type = type;
	}

}