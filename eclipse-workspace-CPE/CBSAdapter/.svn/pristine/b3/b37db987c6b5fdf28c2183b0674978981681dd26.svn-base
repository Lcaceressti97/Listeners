package hn.com.tigo.josm.orchestrator.adapter.cbs.task;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import com.huawei.bme.cbsinterface.bbservices.QueryUnbilledAmountRequest;
import com.huawei.bme.cbsinterface.bbservices.QueryUnbilledAmountRequest.AcctAccessCode;
import com.huawei.bme.cbsinterface.bbservices.QueryUnbilledAmountRequestMsg;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.cbs.driver.operations.QueryUnbilledAmountOperation;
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
 * When an external system invokes this interface, the QueryUnbilledAmount
 * operation is executed in the CBSInterface_BB_Services.wsdl file. This
 * interface is used for query the unbilled amount.
 *
 * @author Hector Sabillon
 * @author Harold Castillo
 * 
 * @version 1.0.0
 * @since 19-jun-2017
 */
@WebService
@Stateless(mappedName = "QueryUnbilledAmountTask")
public class QueryUnbilledAmountTask
		extends AbstractTask<QueryUnbilledAmountOperation, CbsDriver> implements Task {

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
	protected QueryUnbilledAmountOperation createRequest(TaskRequestType taskType) throws AdapterException {
		final QueryUnbilledAmountRequestMsg request = new QueryUnbilledAmountRequestMsg();
		request.setRequestHeader(CreateRequestHeader.createRequestHeader(cbsAdapter.getConfigurationType(), 
				this.getHostAddress()));
		request.setQueryUnbilledAmountRequest(createQueryUnbilledAmountRequest(taskType));
		return new QueryUnbilledAmountOperation(request);
	}

	/**
	 * Method in charge of receiving the parameters required for the query and
	 * validate them to form the object QueryUnbilledAmountRequest and make the
	 * request to the driver by means of the method queryUnbilledAmount.
	 *
	 * @param taskType
	 *            the task type
	 * @return the query unbilled amount request
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private QueryUnbilledAmountRequest createQueryUnbilledAmountRequest(final TaskRequestType taskType)
			throws AdapterException {
		
		final QueryUnbilledAmountRequest request = new QueryUnbilledAmountRequest();
		final String accountKey = CbsAdapter.getParameterValue(CbsAdapterConstants.ACCOUNT_KEY_PARAM, taskType);
		printParameterValue(CbsAdapterConstants.ACCOUNT_KEY_PARAM, accountKey);
		validateParameter(CbsAdapterConstants.ACCOUNT_KEY_PARAM, accountKey, AdapterValidationType.ALFANUMERIC,
				Boolean.TRUE);
		validateParameterLength(CbsAdapterConstants.ACCOUNT_KEY_PARAM, accountKey, 64);

		final String payType = CbsAdapter.getParameterValue(CbsAdapterConstants.PAY_TYPE_PARAM, taskType);
		printParameterValue(CbsAdapterConstants.PAY_TYPE_PARAM, payType);
		validateParameter(CbsAdapterConstants.PAY_TYPE_PARAM, payType, AdapterValidationType.NUMERIC, Boolean.TRUE);
		validateParameterLength(CbsAdapterConstants.PAY_TYPE_PARAM, payType, 1);

		final AcctAccessCode accAccessCode = new AcctAccessCode();
		accAccessCode.setAccountKey(accountKey);
		accAccessCode.setPayType(payType);
		request.setAcctAccessCode(accAccessCode);

		return request;
	}

}
