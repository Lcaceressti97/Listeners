package hn.com.tigo.josm.calllocking.driver.operations;

import hn.com.tigo.josm.calllocking.constants.CallLockingConstants;
import hn.com.tigo.josm.calllocking.driver.core.AbstractDriver;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * ManageNumber this class has operations necessary for the tasks of locking and
 * unlocking numbers.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 27/08/2018 09:55:41 AM 2018
 */
public class ManageNumber extends AbstractDriver {

	/**
	 * Instantiates a new manage number.
	 *
	 * @param number
	 *            the number
	 * @param dsp
	 *            the dsp
	 * @param operation
	 *            the operation
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public ManageNumber(final String number, final String dsp, final String operation) throws AdapterException {
		super(number, dsp, operation);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.calllocking.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		final TaskResponseType response = new TaskResponseType();
		final ParameterArray paramArray = new ParameterArray();
		final String commandTelnet = setCommandTelnet();
		
		super.login();
		String result = operationCity(CallLockingConstants.TGU_CITY, commandTelnet);
		super.verifyResult(result, String.format(CallLockingConstants.FAIL_OPERATION_CITY, operation, number));
		super.unRegisterCity(CallLockingConstants.TGU_CITY);
		paramArray.getParameter().add(setParameter(CallLockingConstants.TGU_CITY, result));

		result = operationCity(CallLockingConstants.SPS_CITY, commandTelnet);
		super.verifyResult(result, String.format(CallLockingConstants.FAIL_OPERATION_CITY, operation, number));
		super.unRegisterCity(CallLockingConstants.SPS_CITY);
		paramArray.getParameter().add(setParameter(CallLockingConstants.SPS_CITY, result));

		super.logout();

		response.setParameters(paramArray);
		response.setResponseCode(0);
		response.setResponseDescription(CallLockingConstants.OPERATION_SUCCESS);

		return response;
	}

	/**
	 * Method responsible for registering in a given city, then execute a telnet
	 * lock / unlock command if the process has been successful, perform a city
	 * unregistration and return a response.
	 *
	 * @param city
	 *            the city
	 * @param commandTelnet
	 *            the command telnet
	 * @return the string
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private String operationCity(final String city, final String commandTelnet) throws AdapterException {

		final String response = super.registerCity(city);		
		return this.getResponseTelnet(commandTelnet, String.format(CallLockingConstants.ROOT_PATTERN, response));
	}

	/**
	 * Method responsible for getting is a string format, the telnet response that
	 * returns from the IGW platform.
	 *
	 * @param command            the command
	 * @param pattern the pattern
	 * @return the response telnet
	 * @throws AdapterException             the adapter exception
	 */
	private String getResponseTelnet(final String command, final String pattern) throws AdapterException {
		final String responseCmd = sendCommand2(command, pattern);
		String response = responseCmd.substring(responseCmd.indexOf(CallLockingConstants.RETCODE),
				responseCmd.indexOf(CallLockingConstants.END_PROCESS_TELNET));

		final String[] arrayResponse = response.split("\n");
		for (String row : arrayResponse) {
			if (!row.isEmpty()) {
				response = row;
				break;
			}
		}

		return response;
	}

	/**
	 * Sets the command telnet.
	 *
	 * @return the string
	 * @throws AdapterException the adapter exception
	 */
	private String setCommandTelnet() throws AdapterException {
		String commandTelnet = "";

		switch (this.operation) {
		case CallLockingConstants.LOCK_OPERATION:
			commandTelnet = String.format(CallLockingConstants.COMMAND_LOCK_NUMBER, dsp, number);
			break;
		case CallLockingConstants.UNLOCK_OPERATION:
			commandTelnet = String.format(CallLockingConstants.COMMAND_UNLOCK_NUMBER, dsp, number);
			break;
		default:
			final String message = "The command operation must not be null.";
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
		}

		return commandTelnet;
	}

}
