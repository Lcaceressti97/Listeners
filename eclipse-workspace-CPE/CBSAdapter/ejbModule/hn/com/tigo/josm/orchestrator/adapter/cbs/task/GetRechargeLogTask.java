package hn.com.tigo.josm.orchestrator.adapter.cbs.task;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import com.huawei.bme.cbsinterface.arservices.QueryRechargeLogRequest;
import com.huawei.bme.cbsinterface.arservices.QueryRechargeLogRequest.QueryObj;
import com.huawei.bme.cbsinterface.arservices.QueryRechargeLogRequestMsg;
import com.huawei.cbs.ar.wsservice.arcommon.SubAccessCode;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.cbs.driver.operations.QueryRechargeLogOperation;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapteUtils;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapter;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CbsAdapterConstants;
import hn.com.tigo.josm.orchestrator.adapter.cbs.CreateRequestHeader;

/**
 * When an external system invokes this interface, the QueryRechargeLog
 * operation is executed in the CBSInterface_AR_Services.wsdl file. This
 * interface is used for query the recharge log.
 * 
 * @author Leonardo Vijil
 * @author Harold Castillo
 * 
 * @version 1.0
 * @since 12/12/2015
 */
@WebService
@Stateless(mappedName = "GetRechargeLogTask")
public class GetRechargeLogTask extends AbstractTask<QueryRechargeLogOperation, CbsDriver>
		implements Task {

	/**
	 * EJB instance of the adapter {@link CbsAdapter}.
	 */
	@EJB
	private CbsAdapter cbsAdapter;

	private String pdv;
	private long flat;
	private String billetera;
	private long rechargeType;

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
	protected QueryRechargeLogOperation createRequest(final TaskRequestType taskType) throws AdapterException {
		final QueryRechargeLogRequestMsg request = new QueryRechargeLogRequestMsg();
		request.setRequestHeader(CreateRequestHeader.createRequestHeader(cbsAdapter.getConfigurationType(),
				this.getHostAddress()));
		request.setQueryRechargeLogRequest(createRequestQueryRechargeLogRequest(taskType));
		return new QueryRechargeLogOperation(request, pdv, flat, billetera, rechargeType);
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
	 * @return QueryRechargeLogRequest request is an object request to build the
	 *         requestBody element.
	 * @throws AdapterException
	 *             the adapter exception.
	 */
	private QueryRechargeLogRequest createRequestQueryRechargeLogRequest(final TaskRequestType taskConfigType)
			throws AdapterException {
		final QueryRechargeLogRequest queryRechargeRequest = new QueryRechargeLogRequest();
		final String primaryIdentity = CbsAdapter.getParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity);
		validateParameter(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final String startDate = CbsAdapter.getParameterValue(CbsAdapterConstants.START_TIME, taskConfigType);
		printParameterValue(CbsAdapterConstants.START_TIME, startDate);
		validateParameter(CbsAdapterConstants.START_TIME, startDate, AdapterValidationType.ALFANUMERIC_EXTENDED,
				Boolean.TRUE);

		final String endDate = CbsAdapter.getParameterValue(CbsAdapterConstants.END_TIME, taskConfigType);
		printParameterValue(CbsAdapterConstants.END_TIME, endDate);
		validateParameter(CbsAdapterConstants.END_TIME, endDate, AdapterValidationType.ALFANUMERIC_EXTENDED,
				Boolean.TRUE);

		final String fetchNum = CbsAdapter.getParameterValue(CbsAdapterConstants.FETCH_NUM, taskConfigType);
		printParameterValue(CbsAdapterConstants.FETCH_NUM, fetchNum);
		validateParameter(CbsAdapterConstants.FETCH_NUM, fetchNum, AdapterValidationType.NUMERIC, Boolean.FALSE);

		this.pdv = CbsAdapter.getParameterValue(CbsAdapterConstants.PDV_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.PDV_PARAM, pdv);
		validateParameter(CbsAdapterConstants.PDV_PARAM, pdv, AdapterValidationType.ALFANUMERIC_EXTENDED,
				Boolean.FALSE);

		final String flatParam = CbsAdapter.getParameterValue(CbsAdapterConstants.FLAT_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.FLAT_PARAM, flatParam);
		validateParameter(CbsAdapterConstants.FLAT_PARAM, flatParam, AdapterValidationType.NUMERIC, Boolean.TRUE);
		CbsAdapteUtils.validateParameterLength(CbsAdapterConstants.FLAT_PARAM, flatParam, Long.MAX_VALUE);
		this.flat = Long.parseLong(flatParam);

		this.billetera = CbsAdapter.getParameterValue(CbsAdapterConstants.BALANCE_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.BALANCE_PARAM, billetera);
		validateParameter(CbsAdapterConstants.BALANCE_PARAM, billetera, AdapterValidationType.ALFANUMERIC_EXTENDED,
				Boolean.FALSE);

		final String rechargeTypeParam = CbsAdapter.getParameterValue(CbsAdapterConstants.RECHARGE_TYPE_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.RECHARGE_TYPE_PARAM, rechargeTypeParam);
		validateParameter(CbsAdapterConstants.RECHARGE_TYPE_PARAM, rechargeTypeParam, AdapterValidationType.NUMERIC,
				Boolean.FALSE);
		if(rechargeTypeParam != null) {
			CbsAdapteUtils.validateParameterLength(CbsAdapterConstants.RECHARGE_TYPE_PARAM, rechargeTypeParam, Long.MAX_VALUE);
			this.rechargeType = Long.parseLong(rechargeTypeParam);
		}
		
		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(primaryIdentity);
		
		final QueryObj queryObj = new QueryObj();
		queryObj.setSubAccessCode(subAccessCode);
		queryRechargeRequest.setQueryObj(queryObj);
		queryRechargeRequest.setTotalRowNum(0);
		queryRechargeRequest.setBeginRowNum(0);
		
		if (fetchNum == null) {
			queryRechargeRequest.setFetchRowNum(Long.parseLong(cbsAdapter.getConfigurationType().getDriverConfig()
					.getConnections().get(CbsAdapterConstants.HEADER).getParameters().get(CbsAdapterConstants.FETCH_ROWS)));
		} else {
			queryRechargeRequest.setFetchRowNum(Long.parseLong(fetchNum));
		}
		queryRechargeRequest.setStartTime(startDate);
		queryRechargeRequest.setEndTime(endDate);
		
		return queryRechargeRequest;
	}

}
