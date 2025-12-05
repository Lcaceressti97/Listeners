package hn.com.tigo.josm.rule.jpa.entities;

import hn.com.tigo.josm.common.util.QueryParameter;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;


/**
 * The persistent class for the RULE_BASE database table.
 * 
 */
@Entity
@Table(name="RULE_BASE")
@NamedQuery(name=QueryParameter.QUERY_RULE_BASE_FIND_ALL, query="SELECT r FROM RuleBase r INNER JOIN r.ruleSessions rs")
public class RuleBase implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="BASE_ID")
	private long baseId;

	private String name;

	@Column(name="RULE_PACKAGES")
	private String rulePackages;

	//bi-directional many-to-one association to RuleSession
	@OneToMany(mappedBy="ruleBase")
	private List<RuleSession> ruleSessions;

	public RuleBase() {
	}

	public long getBaseId() {
		return this.baseId;
	}

	public void setBaseId(long baseId) {
		this.baseId = baseId;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getRulePackages() {
		return this.rulePackages;
	}

	public void setRulePackages(String rulePackages) {
		this.rulePackages = rulePackages;
	}

	public List<RuleSession> getRuleSessions() {
		return this.ruleSessions;
	}

	public void setRuleSessions(List<RuleSession> ruleSessions) {
		this.ruleSessions = ruleSessions;
	}

	public RuleSession addRuleSession(RuleSession ruleSession) {
		getRuleSessions().add(ruleSession);
		ruleSession.setRuleBase(this);

		return ruleSession;
	}

	public RuleSession removeRuleSession(RuleSession ruleSession) {
		getRuleSessions().remove(ruleSession);
		ruleSession.setRuleBase(null);

		return ruleSession;
	}

}