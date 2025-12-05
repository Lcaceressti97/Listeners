package com.stefanini.tigo.money.util;

import java.io.Serializable;

public class PK_RC implements Serializable{

	
	private static final long serialVersionUID = 1L;

	private long ruleId;
	private long configurationId;

    public PK_RC(){
    	
    }

    public PK_RC(long ruleId, long configurationId) {
        this.ruleId = ruleId;
        this.configurationId = configurationId;
    }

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
	public boolean equals(Object obj) 
	{
		return (this == obj);
	}
	
	public int hashCode() {
		final int prime = 31;
		int hash = 17;
		hash = hash * prime + ((int) (this.configurationId ^ (this.configurationId >>> 32)));
		hash = hash * prime + ((int) (this.ruleId ^ (this.ruleId >>> 32)));
		
		return hash;
	}
}
