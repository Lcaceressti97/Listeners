package hn.com.tigo.josm.orchestrator.adapter.cbs.task;

import java.math.BigInteger;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import com.huawei.bme.cbsinterface.arservices.QueryAdjustLogRequest;
import com.huawei.bme.cbsinterface.arservices.QueryAdjustLogRequest.QueryObj;
import com.huawei.bme.cbsinterface.arservices.QueryAdjustLogRequestMsg;
import com.huawei.cbs.ar.wsservice.arcommon.SubAccessCode;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.cbs.driver.operations.QueryAdjustLogOperation;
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
 * When an external system invokes this interface, the QueryAdjustLog operation
 * is executed in the CBSInterface_AR_Services.wsdl file. This interface is used
 * for subscriber or account’s adjustment log..
 * 
 * <b>This version task works with the database configuration.</b>
 * 
 * @author Leonardo Vijil
 * @author Harold Castillo
 * 
 * @version 2.0
 * @since 24/06/2015
 */
@WebService
@Stateless(mappedName = "QueryAdjustLogTask")
public class QueryAdjustLogTask extends AbstractTask<QueryAdjustLogOperation, CbsDriver>
		implements Task {

	/**
	 * EJB instance of the adapter {@link CbsAdapter}.
	 */
	@EJB
	private CbsAdapter cbsAdapter;

	/*
	 * (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<CbsDriver> getSingletonAdapter() {
		return cbsAdapter;
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected QueryAdjustLogOperation createRequest(final TaskRequestType taskType) throws AdapterException {
		final QueryAdjustLogRequestMsg request = new QueryAdjustLogRequestMsg();
		request.setRequestHeader(CreateRequestHeader.createRequestHeader(cbsAdapter.getConfigurationType(),
				this.getHostAddress()));
		request.setQueryAdjustLogRequest(createRequestQueryAdjustLogRequest(taskType));
		return new QueryAdjustLogOperation(request);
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
	 * @return QueryAdjustLogRequest request is an object request to build the
	 *         requestBody element.
	 * @throws AdapterException
	 *             the generic adapter exception.
	 */
	private QueryAdjustLogRequest createRequestQueryAdjustLogRequest(final TaskRequestType taskConfigType)
			throws AdapterException {
		
		final QueryAdjustLogRequest queryFreeAdjustLogRequest = new QueryAdjustLogRequest();
		final String primaryIdentity = CbsAdapter.getParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity);
		validateParameter(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity, AdapterValidationType.NUMERIC,
				Boolean.TRUE);
		validateParameterLength(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity, 8);

		final String totalRowNum = CbsAdapter.getParameterValue(CbsAdapterConstants.TOTAL_NUM, taskConfigType);
		printParameterValue(CbsAdapterConstants.TOTAL_NUM, totalRowNum);
		validateParameter(CbsAdapterConstants.TOTAL_NUM, totalRowNum, AdapterValidationType.NUMERIC, Boolean.TRUE);
		validateParameterLength(CbsAdapterConstants.TOTAL_NUM, totalRowNum, 8);
		queryFreeAdjustLogRequest.setTotalRowNum(BigInteger.valueOf(Long.parseLong(totalRowNum)));

		final String fetchRowNum = CbsAdapter.getParameterValue(CbsAdapterConstants.FETCH_NUM, taskConfigType);
		printParameterValue(CbsAdapterConstants.FETCH_NUM, fetchRowNum);
		validateParameter(CbsAdapterConstants.FETCH_NUM, fetchRowNum, AdapterValidationType.NUMERIC, Boolean.TRUE);
		validateParameterLength(CbsAdapterConstants.FETCH_NUM, fetchRowNum, 8);
		queryFreeAdjustLogRequest.setFetchRowNum(BigInteger.valueOf(Long.parseLong(fetchRowNum)));

		final String startTime = CbsAdapter.getParameterValue(CbsAdapterConstants.START_TIME, taskConfigType);
		printParameterValue(CbsAdapterConstants.START_TIME, startTime);
		validateParameter(CbsAdapterConstants.START_TIME, startTime, AdapterValidationType.NUMERIC, Boolean.TRUE);
		validateParameterLength(CbsAdapterConstants.START_TIME, startTime, 14);
		queryFreeAdjustLogRequest.setStartTime(startTime);

		final String endTime = CbsAdapter.getParameterValue(CbsAdapterConstants.END_TIME, taskConfigType);
		printParameterValue(CbsAdapterConstants.END_TIME, endTime);
		validateParameter(CbsAdapterConstants.END_TIME, endTime, AdapterValidationType.NUMERIC, Boolean.TRUE);
		validateParameterLength(CbsAdapterConstants.END_TIME, endTime, 14);
		queryFreeAdjustLogRequest.setEndTime(endTime);
		queryFreeAdjustLogRequest.setBeginRowNum(BigInteger.valueOf(0));

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(primaryIdentity);
		
		final QueryObj queryObj = new QueryObj();
		queryObj.setSubAccessCode(subAccessCode);
		queryFreeAdjustLogRequest.setQueryObj(queryObj);

		return queryFreeAdjustLogRequest;
	}

}
