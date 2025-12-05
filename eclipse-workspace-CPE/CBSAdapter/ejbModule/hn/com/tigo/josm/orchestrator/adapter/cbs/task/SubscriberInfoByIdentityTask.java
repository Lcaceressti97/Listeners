/**
 * SubscriberInfoByIdentityTask.java
 * CBSAdapter
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.adapter.cbs.task;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.log4j.Logger;

import com.huawei.bme.cbsinterface.bccommon.CustAccessCode;
import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoRequest;
import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoRequest.QueryObj;
import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoRequest.QueryObj.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoRequestMsg;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.cbs.driver.operations.QueryCustomerInfoByIdentityOperation;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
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
 * <li>CUSTOMER_CODE</li>
 * </ul>
 * 
 * @author Leonardo Vijil
 * @author Harold Castillo
 * 
 * @version 1.0
 * @since 12/12/2015
 */
@WebService
@Stateless(mappedName = "SubscriberInfoByIdentityTask")
public class SubscriberInfoByIdentityTask
		extends AbstractTask<QueryCustomerInfoByIdentityOperation, CbsDriver> implements Task {
	
	/** The Constant LOGGER. */
	protected static final transient Logger LOGGER = Logger.getLogger(SubscriberInfoByIdentityTask.class);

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
	protected QueryCustomerInfoByIdentityOperation createRequest(final TaskRequestType taskType) throws AdapterException {
		final QueryCustomerInfoRequestMsg request = new QueryCustomerInfoRequestMsg();
		request.setRequestHeader(CreateRequestHeader.createRequestHeader(taskType, cbsAdapter.getConfigurationType(), 
				this.getHostAddress()));
		request.setQueryCustomerInfoRequest(createRequestAdjustmentRequest(taskType));
		return new QueryCustomerInfoByIdentityOperation(request);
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
	private QueryCustomerInfoRequest createRequestAdjustmentRequest(final TaskRequestType taskConfigType)
			throws AdapterException {
		
		final QueryCustomerInfoRequest queryCustomerInfoRequest = new QueryCustomerInfoRequest();
		final String primaryIdentity = CbsAdapter.getParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity);
		validateParameter(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity,
				AdapterValidationType.ALFANUMERIC_EXTENDED, false);

		final String customerCode = CbsAdapter.getParameterValue(CbsAdapterConstants.CUSTOMER_CODE_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.CUSTOMER_CODE_PARAM, customerCode);
		validateParameter(CbsAdapterConstants.CUSTOMER_CODE_PARAM, customerCode,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.FALSE);
		
		final QueryObj queryObj = new QueryObj();
		
		if (primaryIdentity != null) {
			final SubAccessCode subAccessCode = new SubAccessCode();
			subAccessCode.setPrimaryIdentity(primaryIdentity);
			queryObj.setSubAccessCode(subAccessCode);
		}
		if (customerCode != null) {
			final CustAccessCode customerCodeRequest = new CustAccessCode();
			customerCodeRequest.setCustomerCode(customerCode);
			queryObj.setCustAccessCode(customerCodeRequest);
		}
		
		if (primaryIdentity != null && customerCode != null) {
			LOGGER.error(AdapterErrorCode.PARAMETERS_ERROR.getMessage());
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, AdapterErrorCode.PARAMETERS_ERROR.getMessage());
		}
		
		if (primaryIdentity == null && customerCode == null) {
			LOGGER.error(CbsAdapterConstants.MISSING_PARAMETER);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, CbsAdapterConstants.MISSING_PARAMETER, null);
		}
		
		queryCustomerInfoRequest.setQueryObj(queryObj);

		return queryCustomerInfoRequest;
	}

}
