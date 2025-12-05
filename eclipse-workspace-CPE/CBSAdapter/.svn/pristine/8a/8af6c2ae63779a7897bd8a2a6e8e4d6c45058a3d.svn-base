/**
 * GetOfferingsBySubscriberTask.java
 * CBSAdapter
 * Copyright (c) Tigo Honduras.
 */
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
 * @author Leonardo Vijil
 * @author Harold Castillo
 * 
 * @version 1.0
 * @since 12/12/2015
 */
@WebService
@Stateless(mappedName = "GetOfferingsBySubscriberTask")
public class GetOfferingsBySubscriberTask
		extends AbstractTask<QueryCustomerInfoByOfferingOperation, CbsDriver> implements Task {

	/**
	 * EJB instance of the adapter {@link CbsAdapter}.
	 */
	@EJB
	private CbsAdapter cbsAdapter;

	private String offeringId;

	private String purchaseSeq;

	private String productId;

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
	@Override
	protected QueryCustomerInfoByOfferingOperation createRequest(final TaskRequestType taskType) throws AdapterException {
		final QueryCustomerInfoRequestMsg request = new QueryCustomerInfoRequestMsg();
		request.setRequestHeader(
				CreateRequestHeader.createRequestHeader(taskType, cbsAdapter.getConfigurationType(),
						this.getHostAddress()));
		request.setQueryCustomerInfoRequest(createRequestQueryCustomerInfoRequest(taskType));
		return new QueryCustomerInfoByOfferingOperation(request, offeringId, purchaseSeq, productId);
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
	 * @return QueryCustomerInfoRequest request is an object request to build the
	 *         requestBody element.
	 * @throws AdapterException
	 *             the adapter exception.
	 */
	private QueryCustomerInfoRequest createRequestQueryCustomerInfoRequest(final TaskRequestType taskConfigType)
			throws AdapterException {
		final QueryCustomerInfoRequest queryCustomerInfoRequest = new QueryCustomerInfoRequest();
		final String subPrimaryIdentity = CbsAdapter.getParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, subPrimaryIdentity);
		validateParameter(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, subPrimaryIdentity,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		this.offeringId = CbsAdapter.getParameterValue(CbsAdapterConstants.OFFERING_ID_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.OFFERING_ID_PARAM, this.offeringId);
		validateParameter(CbsAdapterConstants.OFFERING_ID_PARAM, this.offeringId, AdapterValidationType.NUMERIC,
				Boolean.TRUE);

		this.purchaseSeq = CbsAdapter.getParameterValue(CbsAdapterConstants.PURCHASE_SEQ_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.PURCHASE_SEQ_PARAM, this.purchaseSeq);
		validateParameter(CbsAdapterConstants.PURCHASE_SEQ_PARAM, this.purchaseSeq,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		this.productId = CbsAdapter.getParameterValue(CbsAdapterConstants.PRODUCT_ID_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.PRODUCT_ID_PARAM, this.productId);
		validateParameter(CbsAdapterConstants.PRODUCT_ID_PARAM, this.productId,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.FALSE);

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(subPrimaryIdentity);
		
		final QueryObj queryObj = new QueryObj();
		queryObj.setSubAccessCode(subAccessCode);
		queryCustomerInfoRequest.setQueryObj(queryObj);

		return queryCustomerInfoRequest;
	}

}
