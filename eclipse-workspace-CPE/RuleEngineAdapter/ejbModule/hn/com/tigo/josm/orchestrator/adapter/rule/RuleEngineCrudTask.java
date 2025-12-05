package hn.com.tigo.josm.orchestrator.adapter.rule;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.RuleEngineFault;
import hn.com.tigo.josm.orchestrator.adapter.rule.driver.RuleEngineDriver;
import hn.com.tigo.josm.orchestrator.adapter.rule.util.EnumRuleOperations;
import hn.com.tigo.josm.rule.dto.RuleRequest;
import hn.com.tigo.josm.rule.dto.RuleResponse;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

/**
 * Session Bean implementation class RuleEngineCrudTask to implement Rule engine
 * driver executions. which is responsible to perform create, get, update,
 * delete the files .drl in the rule table.
 * 
 * @author Leticia Martinez <mailto:lmartinezv@stefanini.com/>
 * @version 1.0
 * @see
 * @since 26/08/2016 9:00:30 AM
 */
@WebService
@Stateless(mappedName = "RuleEngineCrudTask")
public class RuleEngineCrudTask extends RuleEngineAbstractTask implements Task {

	/**
	 * Attribute that determine a Constant of P_ACTION.
	 */
	private static final String P_ACTION = "ACTION";

	/**
	 * Attribute that determine a Constant of P_PACKAGE.
	 */
	private static final String PACKAGE = "PACKAGE";

	/** The Constant NAME. */
	private static final String NAME = "NAME";

	/** Attribute that determine a Constant of SESSION. */
	private static final String SESSION = "SESSION";

	/** The Constant SESSION_PATTERN. */
	private static final String SESSION_PATTERN = ".*KS";

	/** The Constant NAME_PATTERN. */
	private static final String NAME_PATTERN = ".*?\\.drl$";
	
	/** The max length of the session */
	private static final int SESSION_LENGTH = 100;
	
	/** The max length of the name */
	private static final int NAME_LENGTH = 30;
	
	/** The max lenght of the package */
	private static final int PACKAGE_LENGTH = 100;
	

	/**
	 * Attribute that determine the execute action (ADD and REMOVE).
	 */
	private String _action;

	/** Attribute that determine adapter. */
	@EJB
	private RuleEngineAdapter _adapter;

	/**
	 * Default constructor.
	 */
	public RuleEngineCrudTask() {
		super();
	}

	@Override
	protected AbstractAdapter<RuleEngineDriver> getSingletonAdapter() {
		return _adapter;
	}

	@Override
	protected TaskResponseType executeDriverTask(RuleEngineDriver driver)
			throws AdapterException {
		return executeDriverRuleTask(driver);
	}

	@Override
	protected RuleRequest createRequest(TaskRequestType taskType)throws AdapterException {
		RuleRequest request = new RuleRequest();

		_action = RuleEngineAdapter.getParameterValue(P_ACTION, taskType);
		printParameterValue(P_ACTION, _action);
		validateParameter(P_ACTION, _action, AdapterValidationType.ALFANUMERIC,
				true);

		if (_action.equals(EnumRuleOperations.GET.name())) {
			final String session = AbstractAdapter.getParameterValue(SESSION,taskType);
			super.printParameterValue(SESSION, session);
			super.validateParameter(SESSION, session, SESSION_PATTERN, false);
			if(session!=null){
				super.validateParameterLength(SESSION, session, SESSION_LENGTH);
			}
			request.setSession(session);

			final String ruleName = AbstractAdapter.getParameterValue(NAME,taskType);
			super.printParameterValue(NAME, ruleName);
			super.validateParameter(NAME, ruleName, NAME_PATTERN, false);
			if(ruleName!=null){
				super.validateParameterLength(NAME, ruleName, NAME_LENGTH);
			}
			request.setRuleName(ruleName);

		} else if (_action.equals(EnumRuleOperations.CREATE.name())|| _action.equals(EnumRuleOperations.UPDATE.name())) {
			final String packages = AbstractAdapter.getParameterValue(PACKAGE,taskType);
			super.printParameterValue(PACKAGE, packages);
			super.validateParameter(PACKAGE, packages,
					AdapterValidationType.ALFANUMERIC_ALL, true);
			super.validateParameterLength(PACKAGE, packages, PACKAGE_LENGTH);

			request = createRuleRequest(taskType, true);
			request.setRulePackage(packages);

		} else if (_action.equals(EnumRuleOperations.DELETE.name())) {
			request = createRuleRequest(taskType, false);
		}

		return request;
	}

	@Override
	protected RuleResponse getResponse(RuleEngineDriver driver)
			throws AdapterException, RuleEngineFault {
		return driver.getRuleEngine().executeOperation(_request, _action);
	}

}
