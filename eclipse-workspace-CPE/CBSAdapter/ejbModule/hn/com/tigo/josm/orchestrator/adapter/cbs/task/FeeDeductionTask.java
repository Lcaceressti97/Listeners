package hn.com.tigo.josm.orchestrator.adapter.cbs.task;

import java.math.BigInteger;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import com.huawei.bme.cbsinterface.bccommon.SimpleProperty;
import com.huawei.bme.cbsinterface.bccommon.SubAccessCode;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRequest;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRequest.DeductInfo;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRequest.DeductObj;
import com.huawei.bme.cbsinterface.bcservices.FeeDeductionRequestMsg;

import hn.com.tigo.josm.cbs.driver.core.CbsDriver;
import hn.com.tigo.josm.cbs.driver.operations.FeeDeductionOperation;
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
 * When an external system invokes this interface, the FeeDeduction operation is
 * executed in the CBSInterface_BC_Services.wsdl file. This interface is used
 * for deduct one fee from the 3rd party system.
 * 
 * @author Leonardo Vijil
 * @author Harold Castillo
 * 
 * @version 1.0
 * @since 12/12/2015
 */
@WebService
@Stateless(mappedName = "FeeDeductionTask")
public class FeeDeductionTask extends AbstractTask<FeeDeductionOperation, CbsDriver>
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
	protected FeeDeductionOperation createRequest(final TaskRequestType taskType) throws AdapterException {
		final FeeDeductionRequestMsg request = new FeeDeductionRequestMsg();
		request.setRequestHeader(CreateRequestHeader.createRequestHeader(taskType, cbsAdapter.getConfigurationType(), 
				this.getHostAddress()));
		request.setFeeDeductionRequest(createRequestFeeDeductionRequest(taskType));
		return new FeeDeductionOperation(request);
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
	 * @return FeeDeductionRequest request is an object request to build the
	 *         requestBody element.
	 * @throws AdapterException
	 *             the adapter exception.
	 */
	private FeeDeductionRequest createRequestFeeDeductionRequest(final TaskRequestType taskConfigType)
			throws AdapterException {
		
		final FeeDeductionRequest feeDeductionRequest = new FeeDeductionRequest();
		final String primaryIdentity = CbsAdapter.getParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity);
		validateParameter(CbsAdapterConstants.SUBPRIMARY_IDENTITY_PARAM, primaryIdentity,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);

		final String deductSerialNo = CbsAdapter.getParameterValue(CbsAdapterConstants.DEDUCT_SERIAL_NO_PARAM,
				taskConfigType);
		printParameterValue(CbsAdapterConstants.DEDUCT_SERIAL_NO_PARAM, deductSerialNo);
		validateParameter(CbsAdapterConstants.DEDUCT_SERIAL_NO_PARAM, deductSerialNo,
				AdapterValidationType.ALFANUMERIC_EXTENDED, Boolean.TRUE);
		feeDeductionRequest.setDeductSerialNo(deductSerialNo);

		final String chargeCode = CbsAdapter.getParameterValue(CbsAdapterConstants.CHARGE_CODE_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.CHARGE_CODE_PARAM, chargeCode);
		validateParameter(CbsAdapterConstants.CHARGE_CODE_PARAM, chargeCode, AdapterValidationType.ALFANUMERIC_EXTENDED,
				Boolean.FALSE);

		final String chargeAmt = CbsAdapter.getParameterValue(CbsAdapterConstants.CHARGE_AMT_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.CHARGE_AMT_PARAM, chargeAmt);
		validateParameter(CbsAdapterConstants.CHARGE_AMT_PARAM, chargeAmt, AdapterValidationType.ALFANUMERIC_EXTENDED,
				Boolean.TRUE);

		final String currencyId = CbsAdapter.getParameterValue(CbsAdapterConstants.CURRENCY_ID_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.CURRENCY_ID_PARAM, currencyId);
		validateParameter(CbsAdapterConstants.CURRENCY_ID_PARAM, currencyId, AdapterValidationType.NUMERIC,
				Boolean.FALSE);

		final String cRemarck = CbsAdapter.getParameterValue(CbsAdapterConstants.C_REMARCKS_PARAM, taskConfigType);
		printParameterValue(CbsAdapterConstants.C_REMARCKS_PARAM, cRemarck);
		validateParameter(CbsAdapterConstants.C_REMARCKS_PARAM, cRemarck, AdapterValidationType.ALFANUMERIC_EXTENDED,
				Boolean.FALSE);
		
		final SubAccessCode subAccessCode = new SubAccessCode();
		subAccessCode.setPrimaryIdentity(primaryIdentity);
		final DeductObj deductObj = new DeductObj();
		deductObj.setSubAccessCode(subAccessCode);
		feeDeductionRequest.setDeductObj(deductObj);

		final DeductInfo info = new DeductInfo();
		if (chargeCode == null) {
			info.setChargeCode(CbsAdapterConstants.CHARGE_CODE_VALUE);
		} else {
			info.setChargeCode(chargeCode);
		}
		final String[] amountSeparado = chargeAmt.trim().split("\\.");
		
		validateChargeAmt(chargeAmt, info, amountSeparado);
		validateCurrencyId(currencyId, info);
		
		feeDeductionRequest.getDeductInfo().add(info);
		if (cRemarck != null) {
			final SimpleProperty property = new SimpleProperty();
			property.setCode(CbsAdapterConstants.C_REMARCKS_PARAM);
			property.setValue(cRemarck);
			feeDeductionRequest.getAdditionalProperty().add(property);
		}
		return feeDeductionRequest;
	}

	/**
	 * Validate currency id.
	 *
	 * @param currencyId the currency id
	 * @param info the info
	 * @throws AdapterException the adapter exception
	 */
	private void validateCurrencyId(final String currencyId, final DeductInfo info) throws AdapterException {
		if (currencyId == null) {
			info.setCurrencyID(BigInteger.valueOf(Integer.parseInt(CbsAdapterConstants.CURRENCY_VALUE)));
		} else {
			CbsAdapteUtils.validateParameterLength(CbsAdapterConstants.CURRENCY_ID_PARAM, currencyId, Integer.MAX_VALUE);
			info.setCurrencyID(BigInteger.valueOf(Integer.parseInt(currencyId)));
		}
	}

	/**
	 * Validate charge amt.
	 *
	 * @param chargeAmt the charge amt
	 * @param info the info
	 * @param amountSeparado the amount separado
	 * @throws AdapterException the adapter exception
	 */
	private void validateChargeAmt(final String chargeAmt, final DeductInfo info, final String[] amountSeparado)
			throws AdapterException {
		if (amountSeparado.length == 1 && !chargeAmt.endsWith(".")) {
			CbsAdapteUtils.validateParameterLength(CbsAdapterConstants.CHARGE_AMT_PARAM, chargeAmt, Long.MAX_VALUE);
			info.setChargeAmt(Long.parseLong(chargeAmt));
		} else {
			final int digitosObtenidos = amountSeparado.length == 1 ? 0 : amountSeparado[1].length();
			final int digitosFaltantes = 6 - digitosObtenidos;
			String digitosTotales = "";
			for (int i = 1; i <= digitosFaltantes; i++) {
				if (digitosFaltantes == 6) {
					digitosTotales = digitosTotales + "0";
				} else {
					amountSeparado[1] = amountSeparado[1] + "0";
				}
			}
			CbsAdapteUtils.validateParameterLength(CbsAdapterConstants.CHARGE_AMT_PARAM,
					amountSeparado[0] + (amountSeparado.length == 1 ? digitosTotales : amountSeparado[1]),
					Long.MAX_VALUE);
			info.setChargeAmt(Long
					.parseLong(amountSeparado[0] + (amountSeparado.length == 1 ? digitosTotales : amountSeparado[1])));
		}
	}

}
