package hn.com.tigo.josm.orchestrator.adapter.cbs.task;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoRequest;
import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoRequest.QueryObj;
import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoRequest.QueryObj.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoRequestMsg;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.cbs.driver.operations.QueryCustomerInfoByOfferingOperation;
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
 * <b>Parameters</b>
 * <ul>
 * <li>SUBPRIMARY_IDENTITY</li>
 * <li>OFFERING_ID</li>
 * <li>PURCHASE_SEQ</li>
 * <li>OFFERINGS</li>
 * </ul>
 * 
 * @author Leonardo Vijil
 * @author Harold Castillo
 * 
 * @version 1.0
 * @since 12/12/2015
 */
@WebService
@Stateless(mappedName = "SubscriberInfoByOfferingTask")
public class SubscriberInfoByOfferingTask
		extends AbstractTask<QueryCustomerInfoByOfferingOperation, CbsDriver> implements Task {

	@EJB
	private CbsAdapter cbsAdapter;

	/**
	 * The Offering id. Used by SubscriberInfoByOfferingTask to validate the
	 * offeringId to respond
	 */
	private String offeringIdParam;

	/**
	 * The purchase sequence. Used by SubscriberInfoByOfferingTask to validate the
	 * purchase sequence to respond
	 */
	private String purchaseSeqParam;

	/**
	 * The offerings. Used by SubscriberInfoByOfferingTask to validate the offerings
	 * to respond
	 */
	private String offeringsParam;
	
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
	protected QueryCustomerInfoByOfferingOperation createRequest(final TaskRequestType taskType) throws AdapterException {
		final QueryCustomerInfoRequestMsg request = new QueryCustomerInfoRequestMsg();
		request.setRequestHeader(
				CreateRequestHeader.createRequestHeader(taskType, cbsAdapter.getConfigurationType(), 
						this.getHostAddress()));
		request.setQueryCustomerInfoRequest(createRequestQueryCustomerInfo(taskType));
		return new QueryCustomerInfoByOfferingOperation(request, offeringIdParam, purchaseSeqParam, offeringsParam);
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final CbsDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}

	/**
	 * Creates the request body.
	 * 
	 * @param taskConfigType
	 *            is the task configuration type is a request parameter represented
	 *            by a set of parameters.
	 * @return QueryCustomerInfoRequest request is an object request to build the
	 *         requestBody element.
	 * @throws AdapterException
	 *             the adapter exception.
	 */
	private QueryCustomerInfoRequest createRequestQueryCustomerInfo(final TaskRequestType taskConfigType)
			throws AdapterException {
		final QueryCustomerInfoRequest queryCustomerInfoRequest = new QueryCustomerInfoRequest();

		final String primaryIdentity = CbsAdapter.getParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity);
		validateParameter(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		this.offeringIdParam = CbsAdapter.getParameterValue(CbsAdapterConstants.OFFERING_ID_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.OFFERING_ID_PARAM, this.offeringIdParam);
		validateParameter(CbsAdapterConstants.OFFERING_ID_PARAM, this.offeringIdParam, AdapterValidationType.NUMERIC,
				Boolean.TRUE);

		this.purchaseSeqParam = CbsAdapter.getParameterValue(CbsAdapterConstants.PURCHASE_SEQ_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.PURCHASE_SEQ_PARAM, this.purchaseSeqParam);
		validateParameter(CbsAdapterConstants.PURCHASE_SEQ_PARAM, this.purchaseSeqParam,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		this.offeringsParam = CbsAdapter.getParameterValue(CbsAdapterConstants.OFFERINGS_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.OFFERINGS_PARAM, this.offeringsParam);
		validateParameter(CbsAdapterConstants.OFFERINGS_PARAM, this.offeringsParam, AdapterValidationType.ALFANUMERIC_EXTENDED,
				Boolean.TRUE);

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(primaryIdentity);
		final QueryObj queryObj = new QueryObj();
		queryObj.setSubAccessCode(subAccessCode);
		queryCustomerInfoRequest.setQueryObj(queryObj);

		return queryCustomerInfoRequest;
	}

}
