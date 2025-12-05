package hn.com.tigo.josm.orchestrator.adapter.cbs.task;

import java.math.BigInteger;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import com.huawei.bme.cbsinterface.bccommon.OfferingKey;
import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.QueryOfferingRentCycleRequest;
import com.huawei.bme.cbsinterface.bcservices.QueryOfferingRentCycleRequest.OfferingInst;
import com.huawei.bme.cbsinterface.bcservices.QueryOfferingRentCycleRequest.OfferingInst.OfferingOwner;
import com.huawei.bme.cbsinterface.bcservices.QueryOfferingRentCycleRequestMsg;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.cbs.driver.operations.QueryOfferingOperation;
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
 * When an external system invokes this interface, the QueryOfferingRentCycle
 * operation is executed in the CBSInterface_BC_Services.wsdl file. This
 * interface will be used for query a offering rental status.
 * 
 * @author Leonardo Vijil
 * @author Harold Castillo
 * 
 * @version 1.0
 * @since 03/12/2015
 */
@WebService
@Stateless(mappedName = "QueryRentCycleTask")
public class QueryRentCycleTask extends AbstractTask<QueryOfferingOperation, CbsDriver>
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
	protected QueryOfferingOperation createRequest(final TaskRequestType taskType) throws AdapterException {
		final QueryOfferingRentCycleRequestMsg request = new QueryOfferingRentCycleRequestMsg();
		request.setRequestHeader(CreateRequestHeader.createRequestHeader(taskType, cbsAdapter.getConfigurationType(),
				this.getHostAddress()));
		request.setQueryOfferingRentCycleRequest(createRequestQueryOfferingRentCycleRequest(taskType));
		return new QueryOfferingOperation(request);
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
	 * @return QueryOfferingRentCycle request is an object request to build the
	 *         requestBody element.
	 * @throws AdapterException
	 *             the adapter exception.
	 */
	private QueryOfferingRentCycleRequest createRequestQueryOfferingRentCycleRequest(
			final TaskRequestType taskConfigType) throws AdapterException {
		final QueryOfferingRentCycleRequest queryOfferingRequest = new QueryOfferingRentCycleRequest();
		final String primaryIdentity = CbsAdapter.getParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity);
		validateParameter(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final String offeringId = CbsAdapter.getParameterValue(CbsAdapterConstants.OFFERING_ID_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.OFFERING_ID_PARAM, offeringId);
		validateParameter(CbsAdapterConstants.OFFERING_ID_PARAM, offeringId, AdapterValidationType.NUMERIC,
				Boolean.TRUE);
		CbsAdapteUtils.validateParameterLength(CbsAdapterConstants.OFFERING_ID_PARAM, offeringId, Integer.MAX_VALUE);

		final String purchaseSeq = CbsAdapter.getParameterValue(CbsAdapterConstants.PURCHASE_SEQ_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.PURCHASE_SEQ_PARAM, purchaseSeq);
		validateParameter(CbsAdapterConstants.PURCHASE_SEQ_PARAM, purchaseSeq,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		
		final SubAccessCode accessCode = new SubAccessCode();
		accessCode.setPrimaryIdentity(primaryIdentity);
		final OfferingOwner ownerValue = new OfferingOwner();
		ownerValue.setSubAccessCode(accessCode);
		final OfferingKey keyValue = new OfferingKey();
		keyValue.setOfferingID(BigInteger.valueOf(Integer.parseInt(offeringId)));
		keyValue.setPurchaseSeq(purchaseSeq);
		final OfferingInst ints = new OfferingInst();
		ints.setOfferingKey(keyValue);
		ints.setOfferingOwner(ownerValue);
		queryOfferingRequest.getOfferingInst().add(ints);
		return queryOfferingRequest;
	}

}
