package hn.com.tigo.josm.orchestrator.adapter.rule.driver;

import hn.com.tigo.josm.rule.RuleEngineImp;

/**
 * RuleEngineDriver is used to create knowdlege base container to execute drool files.
 * 
 * @author Jhon Fredy Cortes Gaspar <mailto:jfgaspar@stefanini.com />
 * @version 1.0
 * @since 4/05/2016 09:56:50 AM
 */
public class RuleEngineDriver {
	
	/** The _rule engine. */
	private RuleEngineImp _ruleEngine;
	
	/**
	 * Instantiates a new rule engine driver.
	 * 
	 * @param ruleEngineImp
	 *            the rule engine imp
	 */
	public RuleEngineDriver(final RuleEngineImp ruleEngineImp){
		_ruleEngine = ruleEngineImp;
		
	}
	
	
	/**
	 * Gets the rule engine session to execute request.
	 * 
	 * @return the rule engine
	 */
	public RuleEngineImp getRuleEngine(){
		return _ruleEngine;
	}
	
	

}
