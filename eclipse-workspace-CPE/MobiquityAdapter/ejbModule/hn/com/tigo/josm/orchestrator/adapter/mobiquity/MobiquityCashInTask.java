package hn.com.tigo.josm.orchestrator.adapter.mobiquity;

import java.math.BigDecimal;
import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterConstants;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.mobiquity.core.MobiquityCashInRequest;
import hn.com.tigo.josm.mobiquity.driver.MobiquityDriver;
import hn.com.tigo.josm.mobiquity.executor.CashInExecutor;
import hn.com.tigo.josm.orchestrator.adapter.mobiquity.utils.MobiquityDriverConfig;

import static hn.com.tigo.josm.mobiquity.util.MobiquityConstants.*;
import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import static hn.com.tigo.josm.orchestrator.adapter.mobiquity.MobiquityAdapterConstants.*;

/**
 * The Class MobiquityCashInTask is used to retrieve information over entity
 * tables .The response is an error code and description error field.
 *
 * @author Laura Urrego, Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 15-jan-2015
 */
@WebService
@Stateless(mappedName = "MobiquityCashInTask")
public class MobiquityCashInTask extends AbstractTask<CashInExecutor, MobiquityDriver, MobiquityDriverConfig> implements Task {

	/**
	 * Inject  MobiquityAdapter EJB.
	 */
	@EJB
	private MobiquityAdapter adapter;

	/**
	 * Instantiates a new Mobiquity Get Info Task.
	 */
	public MobiquityCashInTask() {
		super();
	}

	/**
	 * Method responsible to create the request for execute queries.
	 * 
	 * @param arg0 the arg0 is an object with a set of parameters with pair values.
	 * @return the MobiquityRequest
	 * @throws AdapterException exception controlled
	 */
	@Override
	protected CashInExecutor createRequest(TaskRequestType arg0) throws AdapterException {
		final MobiquityCashInRequest request = new MobiquityCashInRequest();

		final String msisdn = MobiquityAdapter.getParameterValue(ATTRIBUTE_MSISDN, arg0);
		printParameterValue(ATTRIBUTE_MSISDN, msisdn);
		validateParameter(ATTRIBUTE_MSISDN, msisdn, AdapterValidationType.NUMERIC, true);

		validateLength(msisdn, MAX_MSISDN_LENGTH, ATTRIBUTE_MSISDN,
				MESSAGE_ERROR_MSISDN + " Msisdn1 (PDV)");

		final String msisdn2 = MobiquityAdapter.getParameterValue(ATTRIBUTE_MSISDN2, arg0);
		printParameterValue(ATTRIBUTE_MSISDN2, msisdn2);
		validateParameter(ATTRIBUTE_MSISDN2, msisdn2, AdapterValidationType.NUMERIC, true);

		validateLength(msisdn2, MAX_MSISDN_LENGTH, ATTRIBUTE_MSISDN2,
				MESSAGE_ERROR_MSISDN + " Msisdn2 (numeroTelefonoRemitente)");

		final String msisdn3 = MobiquityAdapter.getParameterValue(ATTRIBUTE_MSISDN3, arg0);
		printParameterValue(ATTRIBUTE_MSISDN3, msisdn3);
		validateParameter(ATTRIBUTE_MSISDN3, msisdn3, AdapterValidationType.NUMERIC, true);

		validateLength(msisdn3, MAX_MSISDN_LENGTH, ATTRIBUTE_MSISDN3, MESSAGE_ERROR_MSISDN + " Msisdn3 (numeroTelefonoCliente)");

		final String requestorId = MobiquityAdapter.getParameterValue(ATTRIBUTE_REQUESTORID, arg0);
		printParameterValue(ATTRIBUTE_REQUESTORID, requestorId);
		validateParameter(ATTRIBUTE_REQUESTORID, requestorId, AdapterValidationType.NUMERIC, true);

		String amount = MobiquityAdapter.getParameterValue(ATTRIBUTE_AMOUNT, arg0);
		validateParameter(ATTRIBUTE_AMOUNT, amount, AdapterValidationType.DECIMAL, true);
		amount = validateAmount(amount);
		printParameterValue(ATTRIBUTE_AMOUNT, amount);

		final String pin = MobiquityAdapter.getParameterValue(ATTRIBUTE_PIN, arg0);
		printParameterValue(ATTRIBUTE_PIN, pin);
		validateParameter(ATTRIBUTE_PIN, pin, AdapterValidationType.NUMERIC, true);

		request.setType(ATTRIBUTE_TYPE_CASHIN);
		request.setMsisdn(msisdn);
		request.setMsisdn2(msisdn2);
		request.setMsisdn3(msisdn3);
		request.setRequestorId(requestorId);
		request.setAmount(amount);
		request.setPin(pin);
		return new CashInExecutor(request);
	}

	/**
	 * Validate amount.
	 *
	 * @param amountToValidate the amount to validate
	 * @return the string
	 * @throws AdapterException the adapter exception
	 */
	private String validateAmount(final String amountToValidate) throws AdapterException {
		String amount = amountToValidate;
		try {
			if(amount !=null ){
				if(amount.length() == SIZE_AMOUNT && ".".equals(amount.substring(1))){
					throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, String.format(
							AdapterConstants.MSG_INVALID_PARAMETER, ATTRIBUTE_AMOUNT));
				}
				double f = Double.parseDouble(amount);
				amount = String.format("%.2f", new BigDecimal(f));
				amount = amount.replace(',', '.');
			}
		} catch (NumberFormatException e) {
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, String.format(
					AdapterConstants.MSG_INVALID_PARAMETER, ATTRIBUTE_AMOUNT));
		}
		return amount;
	}

	/**
	 * Validate length.
	 *
	 * @param value the value to validate
	 * @param length the length to validate
	 * @param attribute the attribute name
	 * @param errorMessage the error message to throw
	 * @throws AdapterException the adapter exception
	 */
	private void validateLength(final String value, final int length, final String attribute, final String errorMessage) throws AdapterException{
		if (value.length() != length) {
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, String.format(errorMessage, attribute));
		}
	}

	/**
	 * Method main responsible to execute Mobiquity task. This method
	 * executes queries to retrieve a single message to deliver at subscriber
	 *
	 * @param driver the driver
	 * @return taskResponse is a object response with Code and Description attributes.
	 * @throws AdapterException the adapter exception
	 */
	@Override
	protected TaskResponseType executeDriverTask(final MobiquityDriver driver) throws AdapterException  {
		return driver.executeDriver(_request);
	}

	/**
	 * Method used to get Singleton for MobiquityAdapter.
	 * 
	 * @return the singleton adapter
	 */
	@Override
	protected AbstractAdapter<MobiquityDriver, MobiquityDriverConfig> getSingletonAdapter() {
		return this.adapter;
	}
}
