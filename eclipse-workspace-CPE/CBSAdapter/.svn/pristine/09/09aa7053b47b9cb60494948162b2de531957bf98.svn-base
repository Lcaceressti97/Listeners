package hn.com.tigo.josm.orchestrator.adapter.cbs.task;

import java.math.BigInteger;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import com.huawei.bme.cbsinterface.arservices.AdjustmentRequest;
import com.huawei.bme.cbsinterface.arservices.AdjustmentRequest.AdjustmentObj;
import com.huawei.bme.cbsinterface.arservices.AdjustmentRequestMsg;
import com.huawei.cbs.ar.wsservice.arcommon.BalanceAdjustment;
import com.huawei.cbs.ar.wsservice.arcommon.SimpleProperty;
import com.huawei.cbs.ar.wsservice.arcommon.SubAccessCode;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.cbs.driver.operations.AdjustmentOperation;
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
import hn.com.tigo.josm.orchestrator.adapter.cbs.ParameterFilter;

/**
 * When an external system invokes this interface, the Adjustment operation is
 * executed in the CBSInterface_AR_Services.wsdl file. This interface is used
 * for adjust subscriber or account‘s balances and free units.
 * 
 * @author Leonardo Vijil
 * @author Harold Castillo
 * 
 * @version 1.0
 * @since 12/12/2015
 */
@WebService
@Stateless(mappedName = "BalanceAdjustmentBySubTask")
public class BalanceAdjustmentBySubTask extends AbstractTask<AdjustmentOperation, CbsDriver>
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
	protected AdjustmentOperation createRequest(final TaskRequestType taskType) throws AdapterException {
		final AdjustmentRequestMsg request = new AdjustmentRequestMsg();
		request.setRequestHeader(CreateRequestHeader.createRequestHeader(taskType, cbsAdapter.getConfigurationType(), 
				this.getHostAddress()));
		request.setAdjustmentRequest(createRequestAdjustment(taskType));
		return new AdjustmentOperation(request);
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
	 * @return AdjustmentRequest request is an object request to build the
	 *         requestBody element.
	 * @throws AdapterException
	 *             the adapter exception.
	 */
	private AdjustmentRequest createRequestAdjustment(final TaskRequestType taskConfigType) throws AdapterException {

		final String adjustmentSerial = CbsAdapter.getParameterValue(CbsAdapterConstants.ADJUSTMENT_SERIAL_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.ADJUSTMENT_SERIAL_PARAM, adjustmentSerial);
		validateParameter(CbsAdapterConstants.ADJUSTMENT_SERIAL_PARAM, adjustmentSerial,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final String primaryIdentity = CbsAdapter.getParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity);
		validateParameter(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final String optype = CbsAdapter.getParameterValue(CbsAdapterConstants.OPTYPE_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.OPTYPE_PARAM, optype);
		validateParameter(CbsAdapterConstants.OPTYPE_PARAM, optype, AdapterValidationType.ALFANUMERIC_EXTENDED,
				Boolean.TRUE);

		final String balance = CbsAdapter.getParameterValue(CbsAdapterConstants.BALANCE_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.BALANCE_PARAM, balance);
		validateParameter(CbsAdapterConstants.BALANCE_PARAM, balance, AdapterValidationType.ALFANUMERIC_EXTENDED,
				Boolean.TRUE);

		final String currency = CbsAdapter.getParameterValue(CbsAdapterConstants.CURRENCY_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.CURRENCY_PARAM, currency);
		validateParameter(CbsAdapterConstants.CURRENCY_PARAM, currency, AdapterValidationType.ALFANUMERIC_EXTENDED,
				Boolean.FALSE);

		final String adjustmentType = CbsAdapter.getParameterValue(CbsAdapterConstants.ADJUSTMENT_TYPE_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.ADJUSTMENT_TYPE_PARAM, adjustmentType);
		validateParameter(CbsAdapterConstants.ADJUSTMENT_TYPE_PARAM, adjustmentType,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final String amount = CbsAdapter.getParameterValue(CbsAdapterConstants.AMOUNT_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.AMOUNT_PARAM, amount);
		validateParameter(CbsAdapterConstants.AMOUNT_PARAM, amount, AdapterValidationType.DECIMAL, Boolean.TRUE);

		final String effectiveTime = CbsAdapter.getParameterValue(CbsAdapterConstants.EFFECTIVE_TIME_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.EFFECTIVE_TIME_PARAM, effectiveTime);
		validateParameter(CbsAdapterConstants.EFFECTIVE_TIME_PARAM, effectiveTime,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.FALSE);

		final String expireTime = CbsAdapter.getParameterValue(CbsAdapterConstants.EXPIRE_TIME_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.EXPIRE_TIME_PARAM, expireTime);
		validateParameter(CbsAdapterConstants.EXPIRE_TIME_PARAM, expireTime, AdapterValidationType.ALFANUMERIC_EXTENDED,
				Boolean.FALSE);

		final String balanceId = CbsAdapter.getParameterValue(CbsAdapterConstants.BALANCEID_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.BALANCEID_PARAM, balanceId);
		validateParameter(CbsAdapterConstants.BALANCEID_PARAM, balanceId, AdapterValidationType.NUMERIC, Boolean.FALSE);
		
		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(primaryIdentity);
		
		final AdjustmentObj adjustmentObj = new AdjustmentObj();
		adjustmentObj.setSubAccessCode(subAccessCode);
		
		final BalanceAdjustment balanceAdjustement = new BalanceAdjustment();
		balanceAdjustement.setBalanceType(balance);
		balanceAdjustement.setAdjustmentType(adjustmentType);
		balanceAdjustement.setAdjustmentAmt(CbsAdapteUtils.toServiceAmount(amount));
		if (currency != null && !CbsAdapterConstants.STRING_EMPTY.equals(currency)) {
			balanceAdjustement.setCurrencyID(BigInteger.valueOf(Integer.parseInt(currency)));
		}
		if (effectiveTime != null && !CbsAdapterConstants.STRING_EMPTY.equals(effectiveTime)) {
			balanceAdjustement.setEffectiveTime(effectiveTime);
		}
		if (expireTime != null && !CbsAdapterConstants.STRING_EMPTY.equals(expireTime)) {
			balanceAdjustement.setExpireTime(expireTime);
		}
		if (balanceId != null && !CbsAdapterConstants.STRING_EMPTY.equals(balanceId)) {
			balanceAdjustement.setBalanceID(Long.parseLong(balanceId));
		}
		
		final AdjustmentRequest adjustmentRequest = new AdjustmentRequest();
		adjustmentRequest.setAdjustmentSerialNo(adjustmentSerial);
		adjustmentRequest.setAdjustmentObj(adjustmentObj);
		adjustmentRequest.setOpType(optype);
		adjustmentRequest.getAdjustmentInfo().add(balanceAdjustement);

		final List<ParameterFilter> apParam = CbsAdapteUtils.getParameterListByName(CbsAdapterConstants.AP_PARAM,
				taskConfigType, true);
		buildGetPropertyAp(taskConfigType, adjustmentRequest, apParam);

		return adjustmentRequest;
	}

	private void buildGetPropertyAp(final TaskRequestType taskRequestType, final AdjustmentRequest adjustmentRequest,
			final List<ParameterFilter> parameterFilterList) throws AdapterException {
		if (!parameterFilterList.isEmpty()) {
			SimpleProperty property;
			for (ParameterFilter param : parameterFilterList) {
				final String propertyAp = CbsAdapter.getParameterValue(param.getToken(), taskRequestType);
				printParameterValue(param.getToken(), propertyAp);
				validateParameter(param.getToken(), propertyAp, AdapterValidationType.ALFANUMERIC_EXTENDED,
						Boolean.FALSE);
				property = new SimpleProperty();
				property.setCode(param.getName());
				property.setValue(propertyAp);
				adjustmentRequest.getAdditionalProperty().add(property);
			}
		}
	}

}
