package hn.com.tigo.josm.calllocking.driver.operations;

import hn.com.tigo.josm.calllocking.constants.CallLockingConstants;
import hn.com.tigo.josm.calllocking.driver.core.AbstractDriver;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * This class has operations necessary for the tasks of obtaining numbers.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 27/08/2018 09:55:59 AM 2018
 */
public class GetListNumbers extends AbstractDriver {

	/**
	 * Instantiates a new gets the list numbers.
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
	public GetListNumbers(final String number, final String dsp, final String operation) throws AdapterException {
		super(number, dsp, operation);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.calllocking.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		final TaskResponseType response = new TaskResponseType();
		final ParameterArray paramArray = new ParameterArray();

		final String commandTelnet = this.setCommandTelnet();

		super.login();

		String result = this.getAllNumbers(CallLockingConstants.TGU_CITY, commandTelnet, operation);

		paramArray.getParameter().add(super.getParameter(CallLockingConstants.JSON_TGU, result));

		result = getAllNumbers(CallLockingConstants.SPS_CITY, commandTelnet, operation);

		paramArray.getParameter().add(super.getParameter(CallLockingConstants.JSON_SPS, result));

		super.logout();

		response.setParameters(paramArray);

		response.setResponseCode(0);

		response.setResponseDescription(CallLockingConstants.OPERATION_SUCCESS);

		return response;
	}

	/**
	 * Method for mapping the response obtained from TELNET subscribers to add them
	 * to _listDiscrimination.
	 *
	 * @param city
	 *            the city
	 * @param command
	 *            the command
	 * @param operation
	 *            the operation
	 * @return the all numbers
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private String getAllNumbers(final String city, final String command, final String operation)
			throws AdapterException {

		final String pattern = super.registerCity(city);
		String response = "";
		if (operation.equals(CallLockingConstants.OPERATION_ALL_LIST)) {
			response = super.sendCommand3(command, CallLockingConstants.END_PROCESS_TELNET);
		} else {
			response = super.sendCommand2(command, String.format(CallLockingConstants.ROOT_PATTERN, pattern));
		}

		super.verifyResult(response, CallLockingConstants.ERROR_GET_LIST);

		if (!response.contains(CallLockingConstants.NO_MATCHING_RESULT)) {
			if (operation.equals(CallLockingConstants.OPERATION_ALL_LIST)) {
				response = String.format(CallLockingConstants.JSON_RESULT, response);
			} else {
				this.verifyList2(response);
				response = response.substring(response.indexOf(CallLockingConstants.DISCRIMINATION_GROUP_NUMBER),
						response.indexOf(CallLockingConstants.END_PROCESS_TELNET));
			}

		}

		super.unRegisterCity(city);

		return response;
	}

	/**
	 * Verify list 2.
	 *
	 * @param response
	 *            the response
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private void verifyList2(String response) throws AdapterException {

		if (response.indexOf("RETCODE = 0") == -1) {

			String responseVerify = response.substring(response.indexOf(CallLockingConstants.RETCODE),
					response.indexOf(CallLockingConstants.END_PROCESS_TELNET));
			LOGGER.error(responseVerify);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, responseVerify);
		}
	}

	/**
	 * Sets the command telnet.
	 *
	 * @return the string
	 * @throws AdapterException
	 *             the adapter exception
	 */
	private String setCommandTelnet() throws AdapterException {

		String commandTelnet = "";

		switch (operation) {

		case CallLockingConstants.OPERATION_ALL_LIST:

			commandTelnet = String.format(CallLockingConstants.COMMNAND_GET_ALL_LIST, dsp);

			break;
		case CallLockingConstants.OPERATION_LIST:

			commandTelnet = String.format(CallLockingConstants.COMMAND_GET_LIST, dsp, number, number);

			break;

		default:
			final String message = "The command operation must not be null.";
			LOGGER.error(message);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message);
		}

		return commandTelnet;
	}

}
