package hn.com.tigo.josm.orchestrator.adapter.rule;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterConstants;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.RuleEngineFault;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.rule.driver.RuleEngineDriver;
import hn.com.tigo.josm.rule.dto.FactData;
import hn.com.tigo.josm.rule.dto.RuleRequest;
import hn.com.tigo.josm.rule.dto.RuleResponse;

import java.util.List;

import org.apache.log4j.Logger;

/**
 * RuleEngine AbstractTask is abstract class implemented by all tasks of RuleEngineAdapter .
 * 
 * @author Jhon Fredy Cortes Gaspar <mailto:jfgaspar@stefanini.com />
 * @version 1.0
 * @since 29/06/2016 06:15:52 PM
 */
public abstract class RuleEngineAbstractTask extends AbstractTask<RuleRequest, RuleEngineDriver> implements Task {

	/** Attribute that determine a Constant of SESSION. */
	private static final String SESSION = "SESSION";
	
	/** The Constant SESSION_PATTERN. */
	private static final String SESSION_PATTERN = ".*KS";
	
	/** The Constant DEFINITION. */
	private static final String DEFINITION = "DEFINITION";
	
	/** The Constant NAME. */
	private static final String NAME = "NAME";
	
	/** The Constant NAME_PATTERN. */
	private static final String NAME_PATTERN = ".+?\\.drl$";	
	
	/** The max length of the param name */
	private static final int NAME_LENGTH = 30;

	/** The max length of the param session */
	private static final int SESSION_LENGTH = 100;
	
	/** The Constant LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(RuleEngineAbstractTask.class);

	
	/**
	 * Instantiates a new rule engine abstract task.
	 */
	public RuleEngineAbstractTask() {

	}

	/**
	 * Execute driver rule task to execute rules set on drl engine.
	 *
	 * @param driver            the driver
	 * @return the task response type
	 * @throws AdapterException             the adapter exception
	 */
	protected TaskResponseType executeDriverRuleTask(final RuleEngineDriver driver) throws AdapterException {

		TaskResponseType resType = new TaskResponseType();
		try {
			final RuleResponse response = getResponse(driver);
			final List<FactData> outputFact = response.getOutput();

			resType = new TaskResponseType();
			resType.setResponseCode(response.getCode());
			resType.setResponseDescription(response.getMessage());

			final ParameterArray responseArray = new ParameterArray();
			final List<ParameterType> responseParameter = responseArray.getParameter();
			resType.setParameters(responseArray);

			ParameterType param = null;
			for (final FactData output : outputFact) {
				param = new ParameterType();
				param.setName(output.getName());
				param.setValue(output.getValue());
				responseParameter.add(param);
			}
		} catch (RuleEngineFault e) {
			LOGGER.error(e);
			throw new AdapterException(AdapterErrorCode.TASK_ERROR, e.getMessage());
		}
		return resType;

	}
	
	
	/**
	 * Creates the rule request based on input fields like session, definition, name and parameters.
	 *
	 * @param taskType the task type
	 * @param isMandatory the is mandatory
	 * @return the rule request
	 * @throws AdapterException the adapter exception
	 */
	protected RuleRequest createRuleRequest(final TaskRequestType taskType, final Boolean isMandatory)
			throws AdapterException {

		final RuleRequest request = new RuleRequest();
		final List<FactData> inputs = request.getInput();
		FactData input = null;

		request.setRulePackage("");
		request.setSession("");
		request.setDefinition("");
		request.setRuleName("");
		
		final String session = AbstractAdapter.getParameterValue(SESSION, taskType);
		super.printParameterValue(SESSION, session);
		super.validateParameter(SESSION, session,SESSION_PATTERN, true);
		super.validateParameterLength(SESSION, session, SESSION_LENGTH);
		request.setSession(session);

		if(isMandatory){
			
			final String definition = AbstractAdapter.getParameterValue(DEFINITION, taskType);
			super.printParameterValue(DEFINITION, definition);
			super.validateParameter(DEFINITION, definition, AdapterValidationType.ALL, true);		
			request.setDefinition(definition);
			

			final String ruleName = AbstractAdapter.getParameterValue(NAME, taskType);
			super.printParameterValue(NAME, ruleName);
			super.validateParameter(NAME, ruleName,NAME_PATTERN, isMandatory);
			super.validateParameterLength(NAME, ruleName, NAME_LENGTH);
		
			request.setRuleName(ruleName);
		}

		final ParameterArray parArray = taskType.getParameters();
		final List<ParameterType> parameters = parArray.getParameter();

		for (final ParameterType param : parameters) {
			input = new FactData();
			input.setName(param.getName());
			input.setValue(param.getValue());
			inputs.add(input);
		}

		return request;
		
		
	}

	/**
	 * Gets the response with code and description.
	 *
	 * @param driver the driver
	 * @return the response
	 * @throws AdapterException             the adapter exception
	 * @throws RuleEngineFault the rule engine fault
	 */
	protected abstract RuleResponse getResponse(final RuleEngineDriver driver) throws AdapterException,RuleEngineFault;

}
