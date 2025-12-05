package hn.com.tigo.josm.orchestrator.adapter.cbs.task;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoRequest;
import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoRequest.QueryObj;
import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoRequest.QueryObj.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoRequestMsg;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.cbs.driver.operations.QueryCustomerInfoBySubsKeyOperation;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapter;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CreateRequestHeader;

/**
 * When an external system invokes this interface, the QueryCustomerInfo
 * operation is executed in the CBSInterface_BC_Services.wsdl file. This
 * interface will be used for query a customer’s information.
 *
 * @author Hector Sabillon
 * @author Harold Castillo
 * 
 * @version 1.0.0
 * @since 19/06/2017
 */
@WebService
@Stateless(mappedName = "QueryCustomerInfoBySusbKeyTask")
public class QueryCustomerInfoBySusbKeyTask
		extends AbstractTask<QueryCustomerInfoBySubsKeyOperation, CbsDriver> implements Task {

	/**
	 * EJB instance of the adapter {@link CbsAdapter}.
	 */
	@EJB
	private CbsAdapter cbsAdapter;
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<CbsDriver> getSingletonAdapter() {
		return cbsAdapter;
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(CbsDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected QueryCustomerInfoBySubsKeyOperation createRequest(TaskRequestType taskType) throws AdapterException {
		final QueryCustomerInfoRequestMsg request = new QueryCustomerInfoRequestMsg();
		request.setRequestHeader(CreateRequestHeader.createRequestHeader(cbsAdapter.getConfigurationType(),
				this.getHostAddress()));
		request.setQueryCustomerInfoRequest(createQueryCustomerInfoRequest(taskType));
		return new QueryCustomerInfoBySubsKeyOperation(request);
	}

	/**
	 * Method in charge of receiving the parameters required for the query and
	 * validate them to form the object QueryCustomerInfoRequest and make the
	 * request to the driver by means of the method queryCustomerInfoBySubsKey.
	 *
	 * @param taskType
	 *            the task type
	 * @return the query customer info request
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private QueryCustomerInfoRequest createQueryCustomerInfoRequest(final TaskRequestType taskType)
			throws AdapterException {
		
		final String subscriberKey = CbsAdapter.getParameterValue(CbsAdapterConstants.SUBSCRIBER_KEY_PARAM, taskType);
		printParameterValue(CbsAdapterConstants.SUBSCRIBER_KEY_PARAM, subscriberKey);
		validateParameter(CbsAdapterConstants.SUBSCRIBER_KEY_PARAM, subscriberKey, AdapterValidationType.ALFANUMERIC,
				Boolean.TRUE);
		validateParameterLength(CbsAdapterConstants.SUBSCRIBER_KEY_PARAM, subscriberKey, 64);

		final SubAccessCode subAcc = new SubAccessCode();
		subAcc.setSubscriberKey(subscriberKey);
		
		final QueryObj queryObj = new QueryObj();
		queryObj.setSubAccessCode(subAcc);
		
		final QueryCustomerInfoRequest queryCustomerInfoRequest = new QueryCustomerInfoRequest();
		queryCustomerInfoRequest.setQueryObj(queryObj);

		return queryCustomerInfoRequest;
	}

}
