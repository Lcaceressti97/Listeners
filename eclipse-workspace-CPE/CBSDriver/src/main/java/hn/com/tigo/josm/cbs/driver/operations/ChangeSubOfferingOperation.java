package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import com.huawei.bme.cbsinterface.bcservices.ChangeSubOfferingRequestMsg;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubOfferingResult.ModifyOffering;
import com.huawei.bme.cbsinterface.bcservices.ChangeSubOfferingResultMsg;

import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.common.interfaces.producer.InterfaceFactory;

/**
 * CBS allows subscribers to change their primary offerings, supplementary
 * offerings, or both. The payment types for the old and new primary offerings
 * must be the same. When an external system invokes this interface, the
 * ChangeSubOffering operation is executed in the CBSInterface_BC_Services.wsdl
 * file. This interface will be used for change a subscriber’s offering.we can
 * add, delete or modify the offering subscription.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 11/04/2018 11:15:39 AM 2018
 */
public class ChangeSubOfferingOperation extends AbstractDriver<ChangeSubOfferingResultMsg> {

	/** Attribute that determine request. */
	private final ChangeSubOfferingRequestMsg request;

	/**
	 * Instantiates a new operation for {@link ChangeSubOfferingRequestMsg}
	 *
	 * @param request
	 *            the request
	 */
	public ChangeSubOfferingOperation(final ChangeSubOfferingRequestMsg request) {
		this.request = request;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.cbs.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		return this.changeSubOffering();
	}

	/**
	 * Executes the ChangeSubOffering method from BcService.
	 *
	 * @return the task response type
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public TaskResponseType changeSubOffering() throws AdapterException {

		TaskResponseType response = null;

		try {
			final String requestStr = crearRequestHttp(request);
			final String result = cbsBc.invoke(requestStr, StandardCharsets.UTF_8);
			final ChangeSubOfferingResultMsg responseService = this.getResult(result, ChangeSubOfferingResultMsg.class);
			final ParameterArray parameterArray = new ParameterArray();

			if (this.validateModificationOperation(responseService)) {
				this.executeModificationResponse(responseService, parameterArray);
			} else if (this.taskType != null
					&& CbsDriverConstants.CODE_REINTENTO.equals(responseService.getResultHeader().getResultCode())) {
				this.executefeeDeductionTask(parameterArray);
			}

			response = createDriverToAdapterResponse(responseService.getResultHeader().getResultCode(),
					responseService.getResultHeader().getResultDesc(), parameterArray);
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, e.getMessage());
		}

		return super.validateResponse(response);
	}

	/**
	 * Method that builds the request to call the feededuction.
	 *
	 * @param request
	 *            ChangeSubOfferingRequestMsg
	 * @param taskType
	 *            the task type
	 * @return taskRequestType
	 */
	private TaskRequestType requestFeeDeduction() {

		final TaskRequestType taskRequestType = new TaskRequestType();
		taskRequestType
				.setTransactionId(this.request.getChangeSubOfferingRequest().getSubAccessCode().getPrimaryIdentity());
		final ParameterArray params = new ParameterArray();
		ParameterType paramType = new ParameterType();
		paramType.setName(CbsDriverConstants.SUBPRIMARY_IDENTITY_PARAM);
		paramType.setValue(this.request.getChangeSubOfferingRequest().getSubAccessCode().getPrimaryIdentity());
		params.getParameter().add(paramType);
		final SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS");
		paramType = new ParameterType();
		paramType.setName(CbsDriverConstants.DEDUCT_SERIAL_NO_PARAM);
		paramType.setValue(format.format(Calendar.getInstance().getTime()));
		params.getParameter().add(paramType);
		paramType = new ParameterType();
		paramType.setName(CbsDriverConstants.CHARGE_AMT_PARAM);
		paramType.setValue(CbsDriverConstants.VALUE_CHARGE_AMT);
		params.getParameter().add(paramType);
		paramType = new ParameterType();
		paramType.setName(CbsDriverConstants.C_REMARCKS_PARAM);
		final String cRemarck = CbsDriverConstants.VALUE_C_REMARCKS_PARAM
				.replace(CbsDriverConstants.TRANSACTION_C_REMARCKS_PARAM, this.taskType.getTransactionId());
		paramType.setValue(cRemarck);
		params.getParameter().add(paramType);
		taskRequestType.setParameters(params);

		this.taskType = null;
		return taskRequestType;
	}

	/**
	 * Executefee deduction task.
	 *
	 * @param taskResponseType
	 *            the task response type
	 * @param arrayParam
	 *            the array param
	 * @return the task response type
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private void executefeeDeductionTask(final ParameterArray arrayParam) throws AdapterException {
		final InterfaceFactory ifactory = new InterfaceFactory();
		final Task feeDeductionTaskService = ifactory.getFeeDeductionTask();
		final TaskRequestType taskRequestType = this.requestFeeDeduction();
		feeDeductionTaskService.executeTask(taskRequestType);
		this.changeSubOffering();

	}

	/**
	 * Validate modification operation.
	 *
	 * @param responseService
	 *            the response service
	 * @return true, if successful
	 */
	private boolean validateModificationOperation(final ChangeSubOfferingResultMsg responseService) {
		if (responseService != null && responseService.getChangeSubOfferingResult() != null
				&& !responseService.getChangeSubOfferingResult().getModifyOffering().isEmpty()) {
			return true;
		}
		return false;
	}

	/**
	 * Execute modification response.
	 *
	 * @param responseService
	 *            the response service
	 * @param parameterArray
	 *            the parameter array
	 */
	private void executeModificationResponse(final ChangeSubOfferingResultMsg responseService,
			final ParameterArray parameterArray) {
		int index = 0;
		for (ModifyOffering modOffering : responseService.getChangeSubOfferingResult().getModifyOffering()) {
			index++;
			parameterArray.getParameter().add(buildNewParameter(concatParam(CbsDriverConstants.NEW_EFFECTIVE_TIME_PARAM,
					CbsDriverConstants.NUMERIC_SEPARATOR, index), modOffering.getNewEffectiveTime()));
			parameterArray.getParameter()
					.add(buildNewParameter(concatParam(CbsDriverConstants.NEW_EXPIRATION_TIME_PARAM,
							CbsDriverConstants.NUMERIC_SEPARATOR, index), modOffering.getNewExpirationTime()));
		}
	}

}
