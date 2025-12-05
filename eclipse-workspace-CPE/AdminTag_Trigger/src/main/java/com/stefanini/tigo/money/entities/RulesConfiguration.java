package com.stefanini.tigo.money.entities;

import java.io.Serializable;

import javax.persistence.*;

import com.stefanini.tigo.money.util.PK_RC;



/**
 * The persistent class for the RULES_CONFIGURATION database table.
 * 
 */
@Entity
@IdClass(PK_RC.class)
@Table(name="RULES_CONFIGURATION")
@NamedQuery(name="RulesConfiguration.findAll", query="SELECT r FROM RulesConfiguration r where r.configurationId = :configurationId and r.ruleId = :ruleId")
public class RulesConfiguration implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="RULE_ID")	
	private long ruleId;
	@Id
	@Column(name="CONFIGURATION_ID")
	private long configurationId;
	public long getRuleId() {
		return ruleId;
	}
	public void setRuleId(long ruleId) {
		this.ruleId = ruleId;
	}
	public long getConfigurationId() {
		return configurationId;
	}
	public void setConfigurationId(long configurationId) {
		this.configurationId = configurationId;
	}
	
	public RulesConfiguration() {
	}
	@Override
	public String toString() {
		return "RulesConfiguration [configurationId=" + configurationId + ", ruleId="
				+ ruleId + "]";		
	}
	
	
	
	/*@EmbeddedId
	private RulesConfigurationPK id;

	//bi-directional many-to-one association to Rule
	@ManyToOne
	@JoinColumn(name="RULE_ID")
	private Rule rule;

	//bi-directional many-to-one association to TagTriggerConfiguration
	
	/* DESCOMENTAR
	 * @OneToMany(mappedBy="rulesConfiguration")
	private List<TagTriggerConfiguration> tagTriggerConfigurations

	public RulesConfiguration() {
	}

	public RulesConfigurationPK getId() {
		return this.id;
	}

	public void setId(RulesConfigurationPK id) {
		this.id = id;
	}

	public Rule getRule() {
		return this.rule;
	}

	public void setRule(Rule rule) {
		this.rule = rule;
	}

	/* DESCOMENTOAR 
	 * public List<TagTriggerConfiguration> getTagTriggerConfigurations() {
		return this.tagTriggerConfigurations;
	}

	public void setTagTriggerConfigurations(List<TagTriggerConfiguration> tagTriggerConfigurations) {
		this.tagTriggerConfigurations = tagTriggerConfigurations;
	}

	public TagTriggerConfiguration addTagTriggerConfiguration(TagTriggerConfiguration tagTriggerConfiguration) {
		getTagTriggerConfigurations().add(tagTriggerConfiguration);
		tagTriggerConfiguration.setRulesConfiguration(this);

		return tagTriggerConfiguration;
	}

	public TagTriggerConfiguration removeTagTriggerConfiguration(TagTriggerConfiguration tagTriggerConfiguration) {
		getTagTriggerConfigurations().remove(tagTriggerConfiguration);
		tagTriggerConfiguration.setRulesConfiguration(null);

		return tagTriggerConfiguration;
	}*/

}