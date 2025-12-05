package hn.com.tigo.josm.orchestrator.adapter.rule;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.RuleEngineFault;
import hn.com.tigo.josm.orchestrator.adapter.rule.driver.RuleEngineDriver;
import hn.com.tigo.josm.rule.dto.RuleRequest;
import hn.com.tigo.josm.rule.dto.RuleResponse;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

/**
 * Session Bean implementation class RuleEngineTask.
 * 
 * @author Jose David Martinez Rico <mailto:jdmartinez@stefanini.com />
 * @version 1.0
 * @see
 * @since 28/07/2015 10:03:30 AM
 */
@WebService
@Stateless(mappedName = "RuleEngineVerifyTask")
public class RuleEngineVerifyTask extends RuleEngineAbstractTask implements Task {

	/** Attribute that determine adapter. */
	@EJB
	private RuleEngineAdapter adapter;

	/**
	 * Default constructor.
	 */
	public RuleEngineVerifyTask() {
		super();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<RuleEngineDriver> getSingletonAdapter() {
		return adapter;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask()
	 */
	@Override
	protected TaskResponseType executeDriverTask(final RuleEngineDriver driver) throws AdapterException {

		return executeDriverRuleTask(driver);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com
	 * .tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected RuleRequest createRequest(final TaskRequestType taskType) throws AdapterException {

		return createRuleRequest(taskType, true);

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * hn.com.tigo.josm.orchestrator.adapter.rule.RuleEngineAbstractTask#getResponse
	 * (hn.com.tigo.josm.orchestrator.adapter.rule.driver.RuleEngineDriver)
	 */
	@Override
	protected RuleResponse getResponse(RuleEngineDriver driver) throws AdapterException, RuleEngineFault {
		return driver.getRuleEngine().verifyRuleDefinition(_request);
	}

}
