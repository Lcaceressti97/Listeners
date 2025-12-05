package hn.com.tigo.josm.orchestrator.adapter.cbs.task;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import com.huawei.bme.cbsinterface.bbcommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitRequest;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitRequest.QueryObj;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitRequestMsg;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.cbs.driver.operations.QueryFreeUnitAcumulatedOperation;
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
 * When an external system invokes this interface, the QueryFreeUnit operation
 * is executed in the CBSInterface_BB_Services.wsdl file. This interface is used
 * for customer,subscriber or subscriber group’s current free resources.
 * 
 * @author Leonardo Vijil
 * @version 1.0
 * @since 12/12/2015
 */
@WebService
@Stateless(mappedName = "GetOfferingAcumulatedTask")
public class GetOfferingAcumulatedTask extends AbstractTask<QueryFreeUnitAcumulatedOperation, CbsDriver>
		implements Task {

	/**
	 * EJB instance of the adapter {@link CbsAdapter}.
	 */
	@EJB
	private CbsAdapter cbsAdapter;

	private String offeringsParam;

	/**
	 * Instantiates a new instance of {@link GetOfferingAcumulatedTask}.
	 */
	public GetOfferingAcumulatedTask() {
		super();
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected QueryFreeUnitAcumulatedOperation createRequest(final TaskRequestType taskType) throws AdapterException {
		final QueryFreeUnitRequestMsg request = new QueryFreeUnitRequestMsg();
		request.setRequestHeader(
				CreateRequestHeader.createRequestHeader(taskType, cbsAdapter.getConfigurationType(), this.getHostAddress()));
		request.setQueryFreeUnitRequest(createRequestQueryBalanceRequest(taskType));
		return new QueryFreeUnitAcumulatedOperation(request, offeringsParam);
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(CbsDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<CbsDriver> getSingletonAdapter() {
		return cbsAdapter;
	}

	/**
	 * Creates the request body.
	 * 
	 * @param taskConfigType
	 *            is the task configuration type is a request parameter represented
	 *            by a set of parameters.
	 * @return QueryFreeUnit request is an object request to build the requestBody
	 *         element.
	 * @throws AdapterException
	 *             the adapter exception.
	 */
	private QueryFreeUnitRequest createRequestQueryBalanceRequest(final TaskRequestType taskConfigType)
			throws AdapterException {
		final QueryFreeUnitRequest queryBalanceRequest = new QueryFreeUnitRequest();
		final String primaryIdentity = CbsAdapter.getParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity);
		validateParameter(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final String offerings = CbsAdapter.getParameterValue(CbsAdapterConstants.OFFERINGS_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.OFFERINGS_PARAM, offerings);
		validateParameter(CbsAdapterConstants.OFFERINGS_PARAM, offerings, AdapterValidationType.ALFANUMERIC_EXTENDED,
				Boolean.TRUE);
		
		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(primaryIdentity);
		
		final QueryObj queryObj = new QueryObj();
		queryObj.setSubAccessCode(subAccessCode);
		queryBalanceRequest.setQueryObj(queryObj);

		offeringsParam = offerings;

		return queryBalanceRequest;
	}

}
