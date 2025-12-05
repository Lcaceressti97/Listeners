package hn.com.tigo.josm.rule.jpa.entities;

import java.io.Serializable;
import javax.persistence.*;


/**
 * The persistent class for the RULE_SESSION database table.
 * 
 */
@Entity
@Table(name="RULE_SESSION")
@NamedQuery(name="RuleSession.findAll", query="SELECT r FROM RuleSession r")
public class RuleSession implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="SESSION_ID")
	private long sessionId;

	private String name;

	//bi-directional many-to-one association to RuleBase
	@ManyToOne
	@JoinColumn(name="BASE_ID")
	private RuleBase ruleBase;

	public RuleSession() {
	}

	public long getSessionId() {
		return this.sessionId;
	}

	public void setSessionId(long sessionId) {
		this.sessionId = sessionId;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public RuleBase getRuleBase() {
		return this.ruleBase;
	}

	public void setRuleBase(RuleBase ruleBase) {
		this.ruleBase = ruleBase;
	}

}