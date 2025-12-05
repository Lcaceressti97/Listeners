package hn.com.tigo.josm.orchestrator.adapter.tigoapi;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.tigoapi.core.TigoApiDriver;
import hn.com.tigo.josm.tigoapi.rulesengine.RuleExecuterRequest;
import hn.com.tigo.josm.tigoapi.constants.TigoApiAdapterConstants;
import hn.com.tigo.josm.tigoapi.operations.RulesExecuterOperation;

/**
 * The class RulesExecuterTigoMoneyTask contains the RulesExecuterTigoMoneyTask
 * its function is to obtain the parameters for running queries  for TigoApiAdapter project. *
 * @author Hsabillon <mailto:hsabillon@stefaninicolombia.com/>, update ana.sorto
 * @version 1.0.0
 * @since 29-feb-2016
 */

@WebService
@Stateless(mappedName = "RulesExecuterTigoMoneyTask")
public class RulesExecuterTigoMoneyTask extends AbstractTask<RulesExecuterOperation, TigoApiDriver> implements Task {

	/**
	 * Inject  TigoApiAdapter EJB.
	 */
	@EJB
	private TigoApiAdapter adapter;

	/**
	 * Instantiates a new rules executer tigo money task.
	 */
	public RulesExecuterTigoMoneyTask(){
		super();
	}

	/**
	 * Method responsible to create the request for execute queries.
	 * 
	 * @param arg0 the arg0 is an object with a set of parameters with pair values.
	 * @return RuleExecuterRequest It is an object that contains the values of request
	 * @throws AdapterException exception controlled
	 */
	@Override
	protected RulesExecuterOperation createRequest(TaskRequestType arg0) throws AdapterException {
		for (ParameterType param : arg0.getParameters().getParameter()) {
			param.setName(param.getName().toUpperCase());
		}
		final RuleExecuterRequest request = new RuleExecuterRequest();
		final String projectId = TigoApiAdapter.getParameterValue(TigoApiAdapterConstants.ATTRIBUTE_PROJECT_ID, arg0);
		printParameterValue(TigoApiAdapterConstants.ATTRIBUTE_PROJECT_ID, projectId);
		validateParameter(TigoApiAdapterConstants.ATTRIBUTE_PROJECT_ID, projectId, AdapterValidationType.ALFANUMERIC_ALL, true);

		final String componentId = TigoApiAdapter.getParameterValue(TigoApiAdapterConstants.ATTRIBUTE_COMPONENT_ID, arg0);
		printParameterValue(TigoApiAdapterConstants.ATTRIBUTE_COMPONENT_ID, componentId);
		validateParameter(TigoApiAdapterConstants.ATTRIBUTE_COMPONENT_ID, componentId, AdapterValidationType.ALFANUMERIC_ALL, true);

		final String type = TigoApiAdapter.getParameterValue(TigoApiAdapterConstants.ATTRIBUTE_TYPE, arg0);
		printParameterValue(TigoApiAdapterConstants.ATTRIBUTE_TYPE, type);
		validateParameter(TigoApiAdapterConstants.ATTRIBUTE_TYPE, type, AdapterValidationType.ALFANUMERIC, false);

		final String ruleId = TigoApiAdapter.getParameterValue(TigoApiAdapterConstants.ATTRIBUTE_RULE_ID, arg0);
		printParameterValue(TigoApiAdapterConstants.ATTRIBUTE_RULE_ID, ruleId);
		validateParameter(TigoApiAdapterConstants.ATTRIBUTE_RULE_ID, ruleId, AdapterValidationType.NUMERIC, false);

		final String msisdn = TigoApiAdapter.getParameterValue(TigoApiAdapterConstants.ATTRIBUTE_MSISDN, arg0);
		printParameterValue(TigoApiAdapterConstants.ATTRIBUTE_MSISDN, msisdn);
		validateParameter(TigoApiAdapterConstants.ATTRIBUTE_MSISDN, msisdn, AdapterValidationType.NUMERIC, false);

		final String productId = TigoApiAdapter.getParameterValue(TigoApiAdapterConstants.ATTRIBUTE_PRODUCT_ID, arg0);
		printParameterValue(TigoApiAdapterConstants.ATTRIBUTE_PRODUCT_ID, productId);
		validateParameter(TigoApiAdapterConstants.ATTRIBUTE_PRODUCT_ID , productId , AdapterValidationType.NUMERIC, false);

		final String idNumber = TigoApiAdapter.getParameterValue(TigoApiAdapterConstants.ATTRIBUTE_IDNUMBER, arg0);
		printParameterValue(TigoApiAdapterConstants.ATTRIBUTE_IDNUMBER, idNumber);
		validateParameter(TigoApiAdapterConstants.ATTRIBUTE_IDNUMBER , idNumber , AdapterValidationType.NUMERIC, false);

		request.setProjectId(projectId);
		request.setComponentId(componentId);
		request.setType(type);
		request.setRuleId(ruleId);
		request.setMsisdn(msisdn);
		request.setProductId(productId);
		request.setIdNumber(idNumber);
		request.setParameters(sendParams(arg0));
		return new RulesExecuterOperation(request);
	}

	/**
	 * Method used to get Singleton for TigoApiAdapter.
	 * @return the singleton adapter
	 */
	@Override
	protected AbstractAdapter<TigoApiDriver> getSingletonAdapter() {
			return adapter;
	}

	/**
	 * Method main responsible to execute RuleExecuterTigoMoney task. This method
	 * executes queries to retrieve a message to deliver at subscriber
	 * @param driver the driver.
	 * @return taskResponse is a object response with Code and Description attributes.
	 * @throws AdapterException the adapter exception
	 */
	@Override
	protected TaskResponseType executeDriverTask(TigoApiDriver driver)throws AdapterException {
		return driver.executeDriver(request);
	}

	/**
	 * Send parameters. Convert a TaskRequestType parameters to a ParameterArray object.
	 * @param taskType is a object response with the necessary parameters what we need to send to driver
	 * @return ParameterArray a simplified array object with the parameters to consume
	 */
	protected ParameterArray sendParams(final TaskRequestType taskType){
		ParameterArray array = new ParameterArray();
		for(ParameterType param: taskType.getParameters().getParameter()){
			array.getParameter().add(param);
		}
		return array;
	}
}
