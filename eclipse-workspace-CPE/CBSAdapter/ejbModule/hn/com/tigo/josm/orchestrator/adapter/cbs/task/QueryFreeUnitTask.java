package hn.com.tigo.josm.orchestrator.adapter.cbs.task;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import com.huawei.bme.cbsinterface.bbcommon.SimpleProperty;
import com.huawei.bme.cbsinterface.bbcommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitRequest;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitRequest.QueryObj;
import com.huawei.bme.cbsinterface.bbservices.QueryFreeUnitRequestMsg;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.cbs.driver.operations.QueryFreeUnitOperation;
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
 * @author Harold Castillo
 * 
 * @version 1.0
 * @since 12/12/2015
 */
@WebService
@Stateless(mappedName = "QueryFreeUnitTask")
public class QueryFreeUnitTask extends AbstractTask<QueryFreeUnitOperation, CbsDriver>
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
	protected QueryFreeUnitOperation createRequest(final TaskRequestType taskType) throws AdapterException {
		final QueryFreeUnitRequestMsg request = new QueryFreeUnitRequestMsg();
		request.setRequestHeader(CreateRequestHeader.createRequestHeader(cbsAdapter.getConfigurationType(),
				this.getHostAddress()));
		request.setQueryFreeUnitRequest(createRequestQueryFreeUnitRequest(taskType));
		return new QueryFreeUnitOperation(request);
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
	private QueryFreeUnitRequest createRequestQueryFreeUnitRequest(final TaskRequestType taskConfigType)
			throws AdapterException {
		final QueryFreeUnitRequest queryFreeUnitRequest = new QueryFreeUnitRequest();
		final String primaryIdentity = CbsAdapter.getParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity);
		validateParameter(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final String operateType = CbsAdapter.getParameterValue(CbsAdapterConstants.AP_C_OPERATE_TYPE, taskConfigType);
		printParameterValue(CbsAdapterConstants.AP_C_OPERATE_TYPE, operateType);
		validateParameter(CbsAdapterConstants.AP_C_OPERATE_TYPE, operateType, AdapterValidationType.NUMERIC, false);
		
		if (operateType != null) {
			final SimpleProperty simpleProperty = new SimpleProperty();
			simpleProperty.setCode("C_OPERATE_TYPE");
			simpleProperty.setValue(operateType);
			queryFreeUnitRequest.getAdditionalProperty().add(simpleProperty);
		}

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(primaryIdentity);
		
		final QueryObj queryObj = new QueryObj();
		queryObj.setSubAccessCode(subAccessCode);
		queryFreeUnitRequest.setQueryObj(queryObj);
		return queryFreeUnitRequest;
	}

}
