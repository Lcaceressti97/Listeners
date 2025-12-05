package hn.com.tigo.josm.tigoapi.operations;

import hn.com.tigo.josm.abstractsdriver.DataBaseAbstractDriver;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.constans.ConstansRuleEngine;
import hn.com.tigo.josm.tigoapi.rulesengine.GetRules;
import hn.com.tigo.josm.tigoapi.rulesengine.RuleExecuterRequest;
import hn.com.tigo.josm.tigoapi.rulesengine.RulesEngineExecuter;
import hn.com.tigo.josm.tigoapi.rulesengine.dto.Rule;

import java.util.HashMap;
import java.util.List;

import org.apache.log4j.Logger;

/**
 * The class RulesExecuterOperation contains the method execute
 * to tag and trigger service.
 *
 * @author ana.sorto
 * @version 1.0.0
 * @since 12/10/2018
 */
public class RulesExecuterOperation extends DataBaseAbstractDriver{

	/** Attribute that determine the LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(RulesExecuterOperation.class.getName());

	/** The request. */
	private RuleExecuterRequest request;

	/** The response code. */
	private int responseCode;

	/**
	 * Instantiates a new tag and trigger request.
	 *
	 * @param request the request
	 * @throws AdapterException the adapter exception
	 */
	public RulesExecuterOperation(final RuleExecuterRequest request) throws AdapterException {
		this.request = request;
	}

	/**
	 * Execute database operations in concrete classes.
	 *
	 * @throws AdapterException the adapter exception
	 */
	public TaskResponseType execute() throws AdapterException {
		TaskResponseType response = null;
		StringBuilder componentId = new StringBuilder();
		ParameterArray array = null;
		try {
			List<Rule> listRuleMapping = GetRules.getListRules(request,sessionBase);
			if (!listRuleMapping.isEmpty()) {
				responseCode = 0;
				array = rulesEngine(request, listRuleMapping);
				componentId=getComponentId(array, listRuleMapping);
			} else {
				componentId.append(ConstansRuleEngine.RESPONSE_LIST_RULE_NOT_EXECUTE);
			}
		} catch (Exception e) {
			componentId.append(ConstansRuleEngine.RESPONSE_ERROR_GENERAL);
			LOGGER.error(e.getMessage(), e);
		}
		response = createResponse(responseCode, componentId.toString(), array);
		return response;
	}

	/**
	 * Gets the component id from list of rules.
	 *
	 * @param array the array
	 * @param listRuleMapping the list rule mapping
	 * @return the component id
	 */
	private StringBuilder getComponentId(ParameterArray array, List<Rule> listRuleMapping) {
		StringBuilder componentId= new StringBuilder();
		componentId.append(ConstansRuleEngine.RESPONSE_RULE_AMOUNT_EXECUTED.toUpperCase()).append(listRuleMapping.size()).append(")");
		for (ParameterType p : array.getParameter()) {
			if (ConstansRuleEngine.PARAM_TYPE_ERROR.equals(p.getValue())) {
				componentId.delete(0, componentId.length());
				componentId.append(ConstansRuleEngine.PARAM_TYPE_ERROR);
				responseCode = 1;
				break;
			}
		}
		return componentId;
	}


	/**
	 * Rules engine.
	 *
	 * @param request the request
	 * @param listRules the list rules
	 * @return the parameter array
	 */
	public ParameterArray rulesEngine(RuleExecuterRequest request,List<Rule> listRules) {
		ParameterArray array = null;
		HashMap<String, String> adapterValues = new HashMap<>();
		adapterValues.put(ConstansRuleEngine.ATTRIBUTE_PROJECT_ID,request.getProjectId());
		adapterValues.put(ConstansRuleEngine.ATTRIBUTE_COMPONENT_ID,request.getComponentId());
		adapterValues.put(ConstansRuleEngine.ATTRIBUTE_CONFIG_ID,request.getComponentId());
		for (ParameterType requestParam : request.getParameters().getParameter()) {
			if (!(adapterValues.containsKey(requestParam.getName()))) {
				adapterValues.put(requestParam.getName(),requestParam.getValue());
			}
		}
		RulesEngineExecuter ruleExecuter= new RulesEngineExecuter(serviceSession);
		array = ruleExecuter.execute(listRules, adapterValues);
		return array;
	}
}
