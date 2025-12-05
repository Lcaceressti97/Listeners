package hn.com.tigo.josm.rule;

import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.RuleEngineFault;
import hn.com.tigo.josm.rule.constants.RuleEngineConstants;
import hn.com.tigo.josm.rule.dto.FactData;
import hn.com.tigo.josm.rule.dto.FactRequest;
import hn.com.tigo.josm.rule.dto.FactResponse;
import hn.com.tigo.josm.rule.dto.FactStatus;
import hn.com.tigo.josm.rule.dto.RuleEngineException;
import hn.com.tigo.josm.rule.dto.RuleRequest;
import hn.com.tigo.josm.rule.dto.RuleResponse;
import hn.com.tigo.josm.rule.dto.VerifyResponse;
import hn.com.tigo.josm.rule.entity.RuleFile;
import hn.com.tigo.josm.rule.interceptor.RuleEngineInterceptorBinding;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;

import org.apache.log4j.Logger;
import org.kie.api.runtime.KieSession;
import org.kie.api.runtime.rule.FactHandle;

/**
 * Session Bean implementation class RuleEngine contain that methods call of tasks.
 *
 * @author Jose David Martinez Rico <mailto:jdmartinez@stefanini.com />
 * @version 1.0
 * @see 
 * @since 26/06/2015 04:27:58 PM
 */

@Stateless
@LocalBean
@TransactionManagement(TransactionManagementType.BEAN)
public class RuleEngineImp { 

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(RuleEngineImp.class);

	/**  Attribute that determine a Constant of message successful */
	private static final String MSG_SUCCESS= "Operation is successful";

	/** Attribute that determine factory. */
	@EJB
	private RuleSessionFactory factory;

	/**
	 * Default constructor.
	 */
	public RuleEngineImp() {
	}

	/**
	 * It is responsible for verifying request syntax based on the rule session.
	 * 
	 * @param ruleRequest
	 *            the rule request
	 * @return the rule response
	 * @throws RuleEngineFault
	 *             the rule engine fault
	 */
	@RuleEngineInterceptorBinding
	public RuleResponse validate(final RuleRequest ruleRequest)throws RuleEngineFault {

		final FactRequest factRequest = getInputs(ruleRequest);
		final KieSession ksession = factory.getSession(ruleRequest.getSession());
		return  executeRule(ruleRequest, factRequest, ksession);
	}

	/**
	 * Verify rule definition with syntax and semantic definitions.
	 *
	 * @param ruleRequest the rule request
	 * @return the rule response
	 * @throws RuleEngineFault the rule engine fault
	 */
	public RuleResponse verifyRuleDefinition(final RuleRequest ruleRequest) throws RuleEngineFault{

		final RuleFile ruleFile = buildRuleFileRequest(ruleRequest);
		final VerifyResponse verResponse = factory.createKeyCointainer(ruleFile,false);
		RuleResponse response = new RuleResponse();

		if("".equals(verResponse.getMessage())){
			final FactRequest factRequest = getInputs(ruleRequest);
			final KieSession ksession = factory.getSessionVerify(ruleRequest.getSession());
			response =  executeRule(ruleRequest, factRequest, ksession);
		}else{
			response.setCode(1);
			response.setMessage(verResponse.getMessage());
		}

		return response;

	}

	/**
	 * Execute action of create a rule in the table
	 * 
	 * @param ruleRequest
	 * @return the rule response
	 * @throws RuleEngineFault 
	 * @throws AdapterException 
	 */
	public RuleResponse createRule(final RuleRequest ruleRequest) throws RuleEngineFault{
		final RuleEngineException ruleException = new RuleEngineException();
		RuleResponse response = new RuleResponse();
		Object[] params = {ruleRequest.getRuleName(), RuleEngineConstants.TYPE, ruleRequest.getDefinition(),
				ruleRequest.getRulePackage(), ruleRequest.getSession()};		

		if( verifyRuleDefinition(ruleRequest).getCode()!=0){
			String msg = "The definition is no valid. ";
			ruleException.setError(RuleEngineConstants.ERROR_PARAMETERS);
			throw new RuleEngineFault(msg, ruleException);
		}

		if(isExistRule(ruleRequest)){
			factory.executeInsertRule(params);
			response.setCode(0);
			response.setMessage(MSG_SUCCESS);
		}else {
			final String msg = "Rule already exists";
			throw throwRuleEngine(RuleEngineConstants.ERROR_RULE_EXIST,msg);
		}

		return response;

	}

	/**
	 * Execute action of update a rule in the table
	 * 
	 * @param ruleRequest
	 * @return the rule response
	 * @throws RuleEngineFault 
	 */
	public RuleResponse updateRule(final RuleRequest ruleRequest) throws RuleEngineFault{
		boolean result = true;
		RuleResponse response = new RuleResponse();
		Object[] params = {RuleEngineConstants.TYPE, ruleRequest.getDefinition(), ruleRequest.getRulePackage(), 
				ruleRequest.getRuleName(), ruleRequest.getSession()};		

		if( verifyRuleDefinition(ruleRequest).getCode()!=0){
			final RuleEngineException ruleException = new RuleEngineException();
			String msg = "The definition is no valid. ";
			ruleException.setError(RuleEngineConstants.ERROR_PARAMETERS);
			throw new RuleEngineFault(msg, ruleException);
		}

		if(!isExistRule(ruleRequest)){
			result = factory.executeUpdateRule(params, ruleRequest.getSession());
			if(result){
				response.setCode(0);
				response.setMessage(MSG_SUCCESS);
			}else{
				final String msg = "The rule does not exist";
				throw throwRuleEngine(RuleEngineConstants.ERROR_RULE_EXIST,msg);
			}			
		}else {
			final String msg = "The rule does not exist";
			throw throwRuleEngine(RuleEngineConstants.ERROR_RULE_EXIST,msg);
		}
		return response;
	}

	/**
	 * Execute action of delete a rule in the table
	 * 
	 * @param ruleRequest
	 * @return the rule response
	 * @throws RuleEngineFault 
	 */
	public RuleResponse deleteRule(final RuleRequest ruleRequest) throws RuleEngineFault{
		boolean result = true;
		RuleResponse response = new RuleResponse();
		Object[] params = {ruleRequest.getSession()};		

		if(!isExistRule(ruleRequest)){
			result = factory.executeDeleteRule(params, ruleRequest.getSession()); 
			if(result){
				response.setCode(0);
				response.setMessage(MSG_SUCCESS);
			}else{
				final String msg = "The rule does not exist";
				throw throwRuleEngine(RuleEngineConstants.ERROR_RULE_EXIST,msg);
			}
		}else {
			final String msg = "The rule does not exist";
			throw throwRuleEngine(RuleEngineConstants.ERROR_RULE_EXIST,msg);
		}
		return response;

	}


	/**
	 * Method responsible to throws rule engine exception.
	 *
	 * @param message the message
	 * @param param the param
	 * @throws RuleEngineFault the rule engine fault
	 */
	private RuleEngineFault throwRuleEngine(int code, String  msg){
		final RuleEngineException ex = new RuleEngineException();
		LOGGER.error(msg);
		ex.setError(code);
		ex.setDescription(msg);
		return new RuleEngineFault(msg, ex);
	}

	/**
	 * Verify exist rule before action specific
	 * 
	 * @param ruleRequest
	 * @return
	 * @throws RuleEngineFault
	 */
	private boolean isExistRule(final RuleRequest ruleRequest) throws RuleEngineFault{
		List<RuleFile> list = null;

		list = factory.getRules(ruleRequest.getSession(), "");
		if(list.isEmpty()){
			return true; 
		}else{
			return false; 
		}
	}

	/**
	 * Execute action of get rule
	 * 
	 * @param ruleRequest
	 * @return the rule response
	 * @throws AdapterException 
	 * @throws RuleEngineFault 
	 */
	public  RuleResponse getRule(final RuleRequest ruleRequest) throws RuleEngineFault{
		RuleResponse response = new RuleResponse();
		final FactResponse factResponse = new FactResponse();
		List<RuleFile> list = null;

		list = factory.getRules(ruleRequest.getSession(), ruleRequest.getRuleName());

		if(list.isEmpty()){
			final RuleEngineException ruleException = new RuleEngineException();
			final String msg = "Data not found";
			ruleException.setError(RuleEngineConstants.ERROR_NOT_DATA);
			LOGGER.error(msg);
			throw new RuleEngineFault(msg, ruleException);
		}

		for (RuleFile ruleFile : list) {
			factResponse.setEntry("SESSION", ruleFile.getKieSession());
			factResponse.setEntry("NAME", ruleFile.getName());
			factResponse.setEntry("DEFINITION", ruleFile.getDefinition());
			factResponse.setEntry("PACKAGE", ruleFile.getRulePackage());
			factResponse.setEntry("TYPE", ruleFile.getType());	
		}	

		getOutputList(response.getOutput(), factResponse.getOutput());

		response.setCode(0);
		response.setMessage(MSG_SUCCESS);
		return response;
	}

	/**
	 * Execute action CRUD(create, update, delete, get ) according to option parameter 
	 * 
	 * @param ruleRequest
	 * @param action
	 * @return the rule response
	 * @throws RuleEngineFault
	 */
	public RuleResponse executeOperation(final RuleRequest ruleRequest, String action) throws RuleEngineFault{
		final RuleEngineException ruleException = new RuleEngineException();
		RuleResponse response = new RuleResponse();
		String msg =null;

		switch (action) {

		case "CREATE":  
			response = createRule(ruleRequest);
			break;

		case "UPDATE":  
			response = updateRule(ruleRequest);
			break;

		case "DELETE":  
			response=deleteRule(ruleRequest);
			break;
		case "GET":
			validateParameters(ruleRequest.getRuleName(), ruleRequest.getSession());
			response=getRule(ruleRequest);
			break;

		default: 
			msg = "The action is not recognized. Use CREATE, DELETE, UPDATE or GET";
			ruleException.setError(RuleEngineConstants.ERROR_ACTION);
			throw new RuleEngineFault(msg, ruleException);
		}

		return response;
	}

	/**
	 *  Get error specific in the parameters
	 * 
	 * @param name
	 * @param session
	 * @throws RuleEngineFault
	 */
	private void validateParameters(String name, String session) throws RuleEngineFault {
		final RuleEngineException ruleException = new RuleEngineException();
		final String msg = " Must specify NAME or SESSION. ";
		ruleException.setError(RuleEngineConstants.ERROR_PARAMETERS);
		if ((name==null) && (session==null)) {
			throw new RuleEngineFault(msg, ruleException);
		}
	}


	/** 
	 * Builds the rule file request.
	 *
	 * @param ruleRequest the rule request
	 * @return the rule file
	 */
	private RuleFile buildRuleFileRequest(final RuleRequest ruleRequest) {
		final RuleFile ruleFile = new RuleFile();
		ruleFile.setKieSession(ruleRequest.getSession());
		ruleFile.setDefinition(ruleRequest.getDefinition());
		ruleFile.setName(ruleRequest.getRuleName());
		ruleFile.setRulePackage(ruleRequest.getRulePackage());
		return ruleFile;
	}

	/**
	 * Execute rule and built response.
	 *
	 * @param ruleRequest the rule request
	 * @param factRequest the fact request
	 * @param ksession the ksession
	 * @return the rule response
	 * @throws RuleEngineFault the rule engine fault
	 */
	private RuleResponse executeRule(final RuleRequest ruleRequest, final FactRequest factRequest, final KieSession ksession) throws RuleEngineFault {

		final RuleResponse response = new RuleResponse();
		final FactResponse factResponse = new FactResponse();

		try{
			if (ksession != null) {

				ksession.insert(factRequest);
				ksession.setGlobal("response", factResponse);
				ksession.fireAllRules();
				getOutputList(response.getOutput(), factResponse.getOutput());

				if (factResponse.getStatus().equals(FactStatus.SUCCESS)) {
					response.setCode(0);
					response.setMessage("Process Completed");
				} else {
					response.setCode(1);
					response.setMessage("Process Error");
				}

				for (FactHandle handle : ksession.getFactHandles()) {
					ksession.delete(handle);
				}

				LOGGER.info("Validate RuleEngine RESPONSE session: "+ ruleRequest.getSession() + " :: RESULT "+ factResponse.getStatus());
				LOGGER.info("Output: " + factResponse.getOutput());

			}else{
				final String msg = "Not Session found";
				final RuleEngineException ruleException = new RuleEngineException();
				ruleException.setError(1);
				ruleException.setDescription(msg);
				throw new RuleEngineFault(msg, ruleException);
			}

		} finally {
			if(ksession != null){
				ksession.dispose();
			}
		}
		return response;
	}

	/**
	 * Gets the inputs.
	 *
	 * @param ruleRequest the rule request
	 * @return the inputs
	 */
	private FactRequest getInputs(final RuleRequest ruleRequest) {
		LOGGER.info("Validate RuleEngine REQUEST session: "+ ruleRequest.getSession());

		final Map<String, String> inputs = getInputMap(ruleRequest.getInput());
		LOGGER.info("Input: " + inputs);

		final FactRequest factRequest = new FactRequest();
		factRequest.setInput(inputs);
		return factRequest;
	}

	/**
	 * Utility method to get the input map. 
	 *
	 * @param inputs the inputs
	 * @return the input map
	 */
	private Map<String, String> getInputMap(final List<FactData> inputs) {

		final Map<String, String> map = new HashMap<String, String>();
		for (FactData input : inputs) {
			map.put(input.getName(), input.getValue());
		}

		return map;
	}

	/**
	 * Utility method to get the output list.
	 *
	 * @param outputList the output list
	 * @param outputs the outputs
	 * @return the output list
	 */
	private List<FactData> getOutputList(final List<FactData> outputList,
			final Map<String, String> outputs) {

		final Set<String> keys = outputs.keySet();

		FactData fact = null;
		for (String key : keys) {
			fact = new FactData();
			fact.setName(key);
			final String outValue = outputs.get(key).replace(RuleEngineConstants.REPLACE_CHAR, RuleEngineConstants.SOURCE_CHAR); 
			fact.setValue(outValue);
			outputList.add(fact);
		}

		return outputList;
	}

}
