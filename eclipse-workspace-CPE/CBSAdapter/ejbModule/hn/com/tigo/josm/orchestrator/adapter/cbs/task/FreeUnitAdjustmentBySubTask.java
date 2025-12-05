package hn.com.tigo.josm.orchestrator.adapter.cbs.task;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import com.huawei.bme.cbsinterface.arservices.AdjustmentRequest;
import com.huawei.bme.cbsinterface.arservices.AdjustmentRequest.AdjustmentObj;
import com.huawei.bme.cbsinterface.arservices.AdjustmentRequest.FreeUnitAdjustmentInfo;
import com.huawei.bme.cbsinterface.arservices.AdjustmentRequestMsg;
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
@Stateless(mappedName = "FreeUnitAdjustmentBySubTask")
public class FreeUnitAdjustmentBySubTask extends AbstractTask<AdjustmentOperation, CbsDriver>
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
		request.setRequestHeader(
				CreateRequestHeader.createRequestHeader(taskType, cbsAdapter.getConfigurationType(), this.getHostAddress()));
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
		final AdjustmentRequest adjustmentRequest = new AdjustmentRequest();

		final String adjustmentSerial = CbsAdapter.getParameterValue(CbsAdapterConstants.ADJUSTMENT_SERIAL_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.ADJUSTMENT_SERIAL_PARAM, adjustmentSerial);
		validateParameter(CbsAdapterConstants.ADJUSTMENT_SERIAL_PARAM, adjustmentSerial,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		adjustmentRequest.setAdjustmentSerialNo(adjustmentSerial);

		final String primaryIdentity = CbsAdapter.getParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity);
		validateParameter(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final String optype = CbsAdapter.getParameterValue(CbsAdapterConstants.OPTYPE_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.OPTYPE_PARAM, optype);
		validateParameter(CbsAdapterConstants.OPTYPE_PARAM, optype, AdapterValidationType.ALFANUMERIC_EXTENDED,
				Boolean.TRUE);

		final String adjustmentProperty = CbsAdapter.getParameterValue(CbsAdapterConstants.ADJUSTMENT_PROPERTY_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.ADJUSTMENT_PROPERTY_PARAM, adjustmentProperty);
		validateParameter(CbsAdapterConstants.ADJUSTMENT_PROPERTY_PARAM, adjustmentProperty,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final String adjustmentValue = CbsAdapter.getParameterValue(CbsAdapterConstants.ADJUSTMENT_VALUE_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.ADJUSTMENT_VALUE_PARAM, adjustmentValue);
		validateParameter(CbsAdapterConstants.ADJUSTMENT_VALUE_PARAM, adjustmentValue,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final String instanceId = CbsAdapter.getParameterValue(CbsAdapterConstants.INSTANCE_ID_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.INSTANCE_ID_PARAM, instanceId);
		validateParameter(CbsAdapterConstants.INSTANCE_ID_PARAM, instanceId, AdapterValidationType.NUMERIC,
				Boolean.FALSE);

		final String unitType = CbsAdapter.getParameterValue(CbsAdapterConstants.UNIT_TYPE_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.UNIT_TYPE_PARAM, unitType);
		validateParameter(CbsAdapterConstants.UNIT_TYPE_PARAM, unitType, AdapterValidationType.ALFANUMERIC_EXTENDED,
				Boolean.TRUE);

		final String adjustmentType = CbsAdapter.getParameterValue(CbsAdapterConstants.ADJUSTMENT_TYPE_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.ADJUSTMENT_TYPE_PARAM, adjustmentType);
		validateParameter(CbsAdapterConstants.ADJUSTMENT_TYPE_PARAM, adjustmentType,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		String amount = CbsAdapter.getParameterValue(CbsAdapterConstants.AMOUNT_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.AMOUNT_PARAM, amount);
		validateParameter(CbsAdapterConstants.AMOUNT_PARAM, amount, AdapterValidationType.NUMERIC, Boolean.TRUE);

		int digitosFaltantes = Integer.parseInt(cbsAdapter.getConfigurationType().getDriverConfig().getConnections()
				.get(CbsAdapterConstants.HEADER).getParameters().get(CbsAdapterConstants.CEROS));
		for (int i = 1; i <= digitosFaltantes; i++) {
			amount = amount + "0";
		}

		final String effectiveTime = CbsAdapter.getParameterValue(CbsAdapterConstants.EFFECTIVE_TIME_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.EFFECTIVE_TIME_PARAM, effectiveTime);
		validateParameter(CbsAdapterConstants.EFFECTIVE_TIME_PARAM, effectiveTime,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final String expireTime = CbsAdapter.getParameterValue(CbsAdapterConstants.EXPIRE_TIME_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.EXPIRE_TIME_PARAM, expireTime);
		validateParameter(CbsAdapterConstants.EXPIRE_TIME_PARAM, expireTime, AdapterValidationType.ALFANUMERIC_EXTENDED,
				Boolean.TRUE);

		final String cRemarck = CbsAdapter.getParameterValue(CbsAdapterConstants.C_REMARCKS_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.C_REMARCKS_PARAM, cRemarck);
		validateParameter(CbsAdapterConstants.C_REMARCKS_PARAM, cRemarck, AdapterValidationType.ALFANUMERIC_EXTENDED,
				Boolean.FALSE);

		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(primaryIdentity);

		final AdjustmentObj adjustmentObj = new AdjustmentObj();
		adjustmentObj.setSubAccessCode(subAccessCode);
		adjustmentRequest.setAdjustmentObj(adjustmentObj);
		adjustmentRequest.setOpType(optype);

		final FreeUnitAdjustmentInfo freeUnitAdjustmentInfo = new FreeUnitAdjustmentInfo();
		if (instanceId != null && !CbsAdapterConstants.STRING_EMPTY.equals(instanceId)) {
			CbsAdapteUtils.validateParameterLength(CbsAdapterConstants.INSTANCE_ID_PARAM, instanceId, Long.MAX_VALUE);
			freeUnitAdjustmentInfo.setFreeUnitInstanceID(Long.valueOf(instanceId));
		}
		freeUnitAdjustmentInfo.setFreeUnitType(unitType);
		freeUnitAdjustmentInfo.setAdjustmentType(adjustmentType);
		freeUnitAdjustmentInfo.setAdjustmentAmt(Long.parseLong(amount));
		freeUnitAdjustmentInfo.setEffectiveTime(effectiveTime);
		freeUnitAdjustmentInfo.setExpireTime(expireTime);
		adjustmentRequest.getFreeUnitAdjustmentInfo().add(freeUnitAdjustmentInfo);

		SimpleProperty simpleProperty = new SimpleProperty();
		simpleProperty.setCode(adjustmentProperty);
		simpleProperty.setValue(adjustmentValue);
		adjustmentRequest.getAdditionalProperty().add(simpleProperty);
		if(cRemarck!=null){
			simpleProperty = new SimpleProperty();
			simpleProperty.setCode(CbsAdapterConstants.C_REMARCKS_PARAM);
			simpleProperty.setValue(cRemarck);
			adjustmentRequest.getAdditionalProperty().add(simpleProperty);
		}

		return adjustmentRequest;
	}

}
