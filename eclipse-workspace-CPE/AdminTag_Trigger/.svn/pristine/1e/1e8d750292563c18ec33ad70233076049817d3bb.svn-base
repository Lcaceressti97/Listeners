package com.stefanini.tigo.money.entities;

import java.io.Serializable;
import javax.persistence.*;

/**
 * The primary key class for the RULES_CONFIGURATION database table.
 * 
 */
@Embeddable
public class RulesConfigurationPK implements Serializable {
	//default serial version id, required for serializable classes.
	private static final long serialVersionUID = 1L;

	@Column(name="CONFIGURATION_ID")
	private long configurationId;

	@Column(name="RULE_ID", insertable=false, updatable=false)
	private long ruleId;

	public RulesConfigurationPK() {
	}
	public long getConfigurationId() {
		return this.configurationId;
	}
	public void setConfigurationId(long configurationId) {
		this.configurationId = configurationId;
	}
	public long getRuleId() {
		return this.ruleId;
	}
	public void setRuleId(long ruleId) {
		this.ruleId = ruleId;
	}

	public boolean equals(Object other) {
		if (this == other) {
			return true;
		}
		if (!(other instanceof RulesConfigurationPK)) {
			return false;
		}
		RulesConfigurationPK castOther = (RulesConfigurationPK)other;
		return 
			(this.configurationId == castOther.configurationId)
			&& (this.ruleId == castOther.ruleId);
	}

	public int hashCode() {
		final int prime = 31;
		int hash = 17;
		hash = hash * prime + ((int) (this.configurationId ^ (this.configurationId >>> 32)));
		hash = hash * prime + ((int) (this.ruleId ^ (this.ruleId >>> 32)));
		
		return hash;
	}
}