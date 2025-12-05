package hn.com.tigo.josm.orchestrator.adapter.cbs.task;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import com.huawei.bme.cbsinterface.arservices.QueryInvoiceRequest;
import com.huawei.bme.cbsinterface.arservices.QueryInvoiceRequest.AcctAccessCode;
import com.huawei.bme.cbsinterface.arservices.QueryInvoiceRequest.TimePeriod;
import com.huawei.bme.cbsinterface.arservices.QueryInvoiceRequestMsg;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.cbs.driver.operations.QueryInvoiceOperation;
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
 * When an external system invokes this interface, the QueryInvoice operation is
 * executed in the CBSInterface_AR_Services.wsdl file.If Customer wants to get
 * the last N Invoices list, can still use this interface, and set the
 * TimePeriod parameter, and CBS will return all the invoice list during this
 * period, if need, TIGOAPI can filter the last N invoices for requirement. 
 * 
 * For the unpaid invoice information, TIGO API can filter the response result with
 * outstandingAmount as the filter condition. This interface is used for query
 * invoice information. .
 *
 * @author Hector Sabillon
 * @author Harold Castillo
 * 
 * @version 1.0.0
 * @since 19-jun-2017
 */
@WebService
@Stateless(mappedName = "QueryInvoiceTask")
public class QueryInvoiceTask extends AbstractTask<QueryInvoiceOperation, CbsDriver>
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
	protected QueryInvoiceOperation createRequest(TaskRequestType taskType) throws AdapterException {
		final QueryInvoiceRequestMsg request = new QueryInvoiceRequestMsg();
		request.setRequestHeader(CreateRequestHeader.createRequestHeader(cbsAdapter.getConfigurationType(),
				this.getHostAddress()));
		request.setQueryInvoiceRequest(createQueryInvoiceRequest(taskType));
		return new QueryInvoiceOperation(request);
	}

	/**
	 * Method responsible to create the request for QueryInvoiceRequestMsg
	 * (CbsDriver).
	 *
	 * @param taskType
	 *            is a request parameter represented by a set of parameters.
	 * @return the query invoice request contains the input parameters for the query
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private QueryInvoiceRequest createQueryInvoiceRequest(final TaskRequestType taskType) throws AdapterException {
		final QueryInvoiceRequest queryInvoiceRequest = new QueryInvoiceRequest();

		final String accountKey = CbsAdapter.getParameterValue(CbsAdapterConstants.ACCOUNT_KEY_PARAM, taskType);
		printParameterValue(CbsAdapterConstants.ACCOUNT_KEY_PARAM, accountKey);
		validateParameter(CbsAdapterConstants.ACCOUNT_KEY_PARAM, accountKey, AdapterValidationType.ALFANUMERIC,
				Boolean.TRUE);
		validateParameterLength(CbsAdapterConstants.ACCOUNT_KEY_PARAM, accountKey, 64);

		final String payType = CbsAdapter.getParameterValue(CbsAdapterConstants.PAY_TYPE_PARAM, taskType);
		printParameterValue(CbsAdapterConstants.PAY_TYPE_PARAM, payType);
		validateParameter(CbsAdapterConstants.PAY_TYPE_PARAM, payType, AdapterValidationType.NUMERIC, Boolean.TRUE);
		validateParameterLength(CbsAdapterConstants.PAY_TYPE_PARAM, payType, 1);

		final String startTime = CbsAdapter.getParameterValue(CbsAdapterConstants.START_TIME, taskType);
		printParameterValue(CbsAdapterConstants.START_TIME, startTime);
		validateParameter(CbsAdapterConstants.START_TIME, startTime, AdapterValidationType.ALFANUMERIC_EXTENDED,
				Boolean.TRUE);
		validateParameterLength(CbsAdapterConstants.START_TIME, startTime, 14);

		final String endTime = CbsAdapter.getParameterValue(CbsAdapterConstants.END_TIME, taskType);
		printParameterValue(CbsAdapterConstants.END_TIME, endTime);
		validateParameter(CbsAdapterConstants.END_TIME, endTime, AdapterValidationType.ALFANUMERIC_EXTENDED,
				Boolean.TRUE);
		validateParameterLength(CbsAdapterConstants.END_TIME, endTime, 14);

		final AcctAccessCode accAccessCode = new AcctAccessCode();
		accAccessCode.setAccountKey(accountKey);
		accAccessCode.setPayType(payType);
		queryInvoiceRequest.setAcctAccessCode(accAccessCode);

		final TimePeriod timePeriod = new TimePeriod();
		timePeriod.setStartTime(startTime);
		timePeriod.setEndTime(endTime);
		queryInvoiceRequest.setTimePeriod(timePeriod);

		return queryInvoiceRequest;
	}

}
