package hn.com.tigo.josm.orchestrator.adapter.cbs.task;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import com.huawei.bme.cbsinterface.arservices.QueryBalanceRequest;
import com.huawei.bme.cbsinterface.arservices.QueryBalanceRequest.QueryObj;
import com.huawei.bme.cbsinterface.arservices.QueryBalanceRequestMsg;
import com.huawei.cbs.ar.wsservice.arcommon.SubAccessCode;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.cbs.driver.operations.QueryBalanceOperation;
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
 * When an external system invokes this interface, the QueryBalance operation is
 * executed in the CBSInterface_AR_Services.wsdl file. This interface is used
 * for a subscriber or a account’s balance.
 * 
 * @author Leonardo Vijil
 * @author Harold Castillo
 * 
 * @version 1.0
 * @since 12/12/2015
 */
@WebService
@Stateless(mappedName = "GetBalanceBySubIdentityTask")
public class GetBalanceBySubIdentityTask extends AbstractTask<QueryBalanceOperation, CbsDriver>
		implements Task {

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
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	protected QueryBalanceOperation createRequest(final TaskRequestType taskType) throws AdapterException {
		final QueryBalanceRequestMsg request = new QueryBalanceRequestMsg();
		request.setRequestHeader(CreateRequestHeader.createRequestHeader(taskType, cbsAdapter.getConfigurationType(),
				this.getHostAddress()));
		request.setQueryBalanceRequest(createRequestQueryBalanceRequest(taskType));
		return new QueryBalanceOperation(request);
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(CbsDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}

	/**
	 * Creates the request body.
	 * 
	 * @param taskConfigType
	 *            is the task configuration type is a request parameter represented
	 *            by a set of parameters.
	 * @return ChangeSubOffering request is an object request to build the
	 *         requestBody element.
	 * @throws AdapterException
	 *             the adapter exception.
	 */
	private QueryBalanceRequest createRequestQueryBalanceRequest(final TaskRequestType taskConfigType)
			throws AdapterException {
		final QueryBalanceRequest queryBalanceRequest = new QueryBalanceRequest();
		final String primaryIdentity = CbsAdapter.getParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity);
		validateParameter(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final String balanceType = CbsAdapter.getParameterValue(CbsAdapterConstants.BALANCE_TYPE_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.BALANCE_TYPE_PARAM, balanceType);
		validateParameter(CbsAdapterConstants.BALANCE_TYPE_PARAM, balanceType,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.FALSE);

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(primaryIdentity);
		
		final QueryObj queryObj = new QueryObj();
		queryObj.setSubAccessCode(subAccessCode);
		queryBalanceRequest.setQueryObj(queryObj);
		if (balanceType != null && !CbsAdapterConstants.STRING_EMPTY.equals(balanceType)) {
			queryBalanceRequest.setBalanceType(balanceType);
		}

		return queryBalanceRequest;
	}

}
