package hn.com.tigo.josm.orchestrator.adapter.cbs.task;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRollBackRequest;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRollBackRequest.DeductObj;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRollBackRequest.DeductObj.AcctAccessCode;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRollBackRequestMsg;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.cbs.driver.operations.FeeDeductionRollBackOperation;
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
 * When an external system invokes this interface, the DeductionRollBack
 * operation is executed in the CBSInterface_BC_Services.wsdl file. This
 * interface is used for add bill statements for customer.
 * 
 * @author Leonardo Vijil
 * @author Harold Castillo
 * 
 * @version 1.0
 * @since 12/12/2015
 */
@WebService
@Stateless(mappedName = "FeeDeductionRollBackTask")
public class FeeDeductionRollBackTask
		extends AbstractTask<FeeDeductionRollBackOperation, CbsDriver> implements Task {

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
	@Override
	protected FeeDeductionRollBackOperation createRequest(final TaskRequestType taskType) throws AdapterException {
		final FeeDeductionRollBackRequestMsg request = new FeeDeductionRollBackRequestMsg();
		request.setRequestHeader(CreateRequestHeader.createRequestHeader(cbsAdapter.getConfigurationType(), 
				this.getHostAddress()));
		request.setFeeDeductionRollBackRequest(createRequestFeeDeductionRollBackRequest(taskType));
		return new FeeDeductionRollBackOperation(request);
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
	 * @return FeeDeductionRollBackRequest request is an object request to build the
	 *         requestBody element.
	 * @throws AdapterException
	 *             the adapter exception.
	 */
	private FeeDeductionRollBackRequest createRequestFeeDeductionRollBackRequest(final TaskRequestType taskConfigType)
			throws AdapterException {
		final FeeDeductionRollBackRequest feeDeductionRollBackRequest = new FeeDeductionRollBackRequest();
		final String primaryIdentity = CbsAdapter.getParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity);
		validateParameter(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.FALSE);

		final String deductSerialNo = CbsAdapter.getParameterValue(CbsAdapterConstants.DEDUCT_SERIAL_NO_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.DEDUCT_SERIAL_NO_PARAM, deductSerialNo);
		validateParameter(CbsAdapterConstants.DEDUCT_SERIAL_NO_PARAM, deductSerialNo,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final String accountKey = CbsAdapter.getParameterValue(CbsAdapterConstants.ACCOUNT_KEY_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.ACCOUNT_KEY_PARAM, accountKey);
		validateParameter(CbsAdapterConstants.ACCOUNT_KEY_PARAM, accountKey, AdapterValidationType.ALFANUMERIC_EXTENDED,
				Boolean.FALSE);

		final String accountCode = CbsAdapter.getParameterValue(CbsAdapterConstants.ACCOUNT_CODE_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.ACCOUNT_CODE_PARAM, accountCode);
		validateParameter(CbsAdapterConstants.ACCOUNT_CODE_PARAM, accountCode, AdapterValidationType.NUMERIC,
				Boolean.FALSE);

		final String payType = CbsAdapter.getParameterValue(CbsAdapterConstants.PAY_TYPE_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.PAY_TYPE_PARAM, payType);
		validateParameter(CbsAdapterConstants.PAY_TYPE_PARAM, payType, AdapterValidationType.NUMERIC, Boolean.TRUE);

		feeDeductionRollBackRequest.setDeductSerialNo(deductSerialNo);
		DeductObj deductObj = new DeductObj();
		AcctAccessCode accAccessCode = new AcctAccessCode();
		if (primaryIdentity != null) {
			accAccessCode.setPrimaryIdentity(primaryIdentity);
		}
		if (accountKey != null) {
			accAccessCode.setAccountKey(accountKey);
		}
		if (accountCode != null) {
			accAccessCode.setAccountCode(accountCode);
		}
		accAccessCode.setPayType(payType);
		deductObj.setAcctAccessCode(accAccessCode);
		feeDeductionRollBackRequest.setDeductObj(deductObj);

		return feeDeductionRollBackRequest;
	}

}
