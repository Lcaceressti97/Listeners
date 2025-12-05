package hn.com.tigo.josm.rule;

import hn.com.tigo.josm.common.exceptions.RuleEngineFault;
import hn.com.tigo.josm.rule.dto.RuleRequest;
import hn.com.tigo.josm.rule.dto.RuleResponse;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;

/**
 * RuleEngine.
 * Web Service Interface for the Rule Engine
 *
 * @author Jose David Martinez Rico <mailto:jdmartinez@stefanini.com />
 * @version 
 * @see 
 * @since 26/06/2015 04:12:40 PM
 */
@WebService(name = "RuleEngine", targetNamespace = "http://tigo.com/josm/rule/service/V1")
public interface RuleEngine {
	
	
	/**
	 * Validate.
	 * Process a request of rule validation
	 *
	 * @param ruleRequest the rule request
	 * @return the rule response
	 * @throws RuleEngineFault the rule engine fault
	 */
	@WebMethod(operationName = "validate")
	@WebResult(name = "ruleResponse",  targetNamespace = "http://tigo.com/josm/rule/service/V1", partName = "parameters")
	RuleResponse validate(
			@WebParam(name = "ruleRequest", targetNamespace = "http://tigo.com/josm/rule/service/V1", partName = "parameters") RuleRequest ruleRequest)
			throws RuleEngineFault;
	
	
	

}
