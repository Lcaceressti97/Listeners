package hn.com.tigo.josm.calllocking.driver.core;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;

import org.apache.commons.net.telnet.TelnetClient;
import org.apache.log4j.Logger;

import hn.com.tigo.josm.calllocking.constants.CallLockingConstants;
import hn.com.tigo.josm.calllocking.driver.utils.CallLockingUtils;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * This class has necessary resources for the operation task of the adapter
 * CallLocking.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 27/08/2018 09:21:01 AM 2018
 */
public abstract class AbstractDriver {

	/** Attribute that determine a Constant of LOGGER. */
	protected static final transient Logger LOGGER = Logger.getLogger(AbstractDriver.class);

	/** Attribute it contains The telnet client. */
	protected TelnetClient telnetClient;

	/** Attribute it contains The in. */
	protected InputStream in;

	/** Attribute it containsThe out. */
	protected PrintStream out;

	/** Attribute it contains The host. */
	protected String host;

	/** Attribute it containsThe port. */
	protected int port;

	/** Attribute it contains The username. */
	protected String username;

	/** Attribute it containsThe password. */
	protected String password;

	/** Attribute that determine number. */
	protected final String number;

	/** Attribute that determine dsp. */
	protected final String dsp;

	/** Attribute that determine operation. */
	protected final String operation;

	/**
	 * Instantiates a new abstract driver.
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
	public AbstractDriver(final String number, final String dsp, final String operation) throws AdapterException {
		this.number = number;
		this.dsp = dsp;
		this.operation = operation;
		this.telnetClient = new TelnetClient();
	}

	/**
	 * Execute.
	 *
	 * @return the task response type
	 * @throws AdapterException
	 *             the adapter exception
	 */
	public abstract TaskResponseType execute() throws AdapterException;

	/**
	 * Method in charge of making a connection through telnet through a user and
	 * password.
	 *
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected void login() throws AdapterException {

		try {

			this.telnetClient.connect(this.host, this.port);
			this.in = this.telnetClient.getInputStream();
			this.out = new PrintStream(this.telnetClient.getOutputStream(), false, "UTF-8");
			this.write("LGI:OP=\"" + this.username + "\", PWD=\"" + password + "\";");
			CallLockingUtils.readUntil(this.in, CallLockingConstants.PATTERN_RESPONSE);
		} catch (IOException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage(), null);
		}

	}

	/**
	 * Method in charge of obtaining a response parameter, through the result
	 * obtained by telnet.
	 *
	 * @param city
	 *            the city
	 * @param result
	 *            the result
	 * @return the parameter
	 */
	protected ParameterType getParameter(final String city, final String result) {
		ParameterType param = null;

		final String[] arrayResult = result.split("\n");

		for (String row : arrayResult) {
			if (row.trim().equals(CallLockingConstants.NOT_RESULT_LIST)) {
				param = setParameter(city, CallLockingConstants.NOT_RESULT_LIST);
				return param;
			}
		}

		param = setParameter(city, result);

		return param;
	}

	/**
	 * Method responsible to generate a parameterType, key-value of the parameters
	 * received in the method.
	 *
	 * @param name
	 *            the name
	 * @param value
	 *            the value
	 * @return the parameter type
	 */
	protected ParameterType setParameter(final String name, final String value) {
		final ParameterType param = new ParameterType();
		param.setName(name);
		param.setValue(value);
		return param;
	}

	/**
	 * Method to register TGU / SPS cities to send telnet commands to said cities.
	 *
	 * @param city
	 *            the city
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected String registerCity(final String city) throws AdapterException {
		String response = "";
		if (city.equals(CallLockingConstants.TGU_CITY)) {
			response = this.registerTGU();
		} else if (city.equals(CallLockingConstants.SPS_CITY)) {
			response = this.registerSPS();
		}

		return response;
	}

	/**
	 * Method to Unregister TGU / SPS cities to send telnet commands to said cities.
	 *
	 * @param city
	 *            the city
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected void unRegisterCity(final String city) throws AdapterException {
		if (city.equals(CallLockingConstants.TGU_CITY)) {
			this.unregisterTGU();
		} else if (city.equals(CallLockingConstants.SPS_CITY)) {
			this.unregisterSPS();
		}
	}

	/**
	 * Method in charge of sending commands to register in city TGU.
	 *
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected String registerTGU() throws AdapterException {
		final String result = sendCommand(
				String.format(CallLockingConstants.REGISTER_IGW, CallLockingConstants.IGW_TGU),
				CallLockingConstants.END_PROCESS_TELNET);
		this.verifyResult(result, "Fail register to HNTGUIMSC1");
		return "HNTGUIMSC1";
	}

	/**
	 * Method in charge of sending commands to register in city SPS.
	 *
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected String registerSPS() throws AdapterException {
		String result = sendCommand(String.format(CallLockingConstants.REGISTER_IGW, CallLockingConstants.IGW_SPS),
				CallLockingConstants.END_PROCESS_TELNET);
		this.verifyResult(result, "Fail register to HNSPSIMSC1");
		return "HNSPSIMSC1";
	}

	/**
	 * Method in charge of performing a telnet disconnection.
	 *
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected void logout() throws AdapterException {
		try {
			this.sendCommand(String.format(CallLockingConstants.LOGOUT_OPERATOR, this.username),
					CallLockingConstants.END_PROCESS_TELNET);

			out.close();
			in.close();
			telnetClient.disconnect();

		} catch (IOException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage(), null);
		}
	}

	/**
	 * Method in charge of sending commands to unregister in city TGU.
	 *
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected void unregisterTGU() throws AdapterException {
		final String result = sendCommand(
				String.format(CallLockingConstants.UNREGISTER_IGW, CallLockingConstants.IGW_TGU),
				CallLockingConstants.END_PROCESS_TELNET);
		this.verifyResult(result, "fail to unregister TGU");
	}

	/**
	 * Method in charge of sending commands to unregister in city SPS.
	 *
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected void unregisterSPS() throws AdapterException {
		final String result = sendCommand(
				String.format(CallLockingConstants.UNREGISTER_IGW, CallLockingConstants.IGW_SPS),
				CallLockingConstants.END_PROCESS_TELNET);
		this.verifyResult(result, "fail to unregister SPS");

	}

	/**
	 * Method in charge of verifying if the telnet response is not null.
	 *
	 * @param response
	 *            the response
	 * @param msg
	 *            the msg
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected void verifyResult(final String response, final String msg) throws AdapterException {

		if (response == null) {
			LOGGER.error(msg);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, msg);
		}
	}

	/**
	 * Method in charge of obtaining a command and to process it by means of the
	 * method readUntil ().
	 *
	 * @param command
	 *            the command
	 * @param patternReadUntil
	 *            the pattern read until
	 * @return the string
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected String sendCommand(final String command, String patternReadUntil) throws AdapterException {
		this.write(command);
		return CallLockingUtils.readUntil(this.in, patternReadUntil);
	}

	/**
	 * Send command 2.
	 *
	 * @param command
	 *            the command
	 * @param patternReadUntil
	 *            the pattern read until
	 * @return the string
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected String sendCommand2(final String command, String patternReadUntil) throws AdapterException {
		this.write(command);
		return CallLockingUtils.readUntil2(this.in, patternReadUntil);
	}

	/**
	 * Send command 3.
	 *
	 * @param command
	 *            the command
	 * @param patternReadUntil
	 *            the pattern read until
	 * @return the string
	 * @throws AdapterException
	 *             the adapter exception
	 */
	protected String sendCommand3(final String command, String patternReadUntil) throws AdapterException {
		this.write(command);
		return CallLockingUtils.readUntilList(this.in, patternReadUntil);
	}

	/**
	 * Method in charge of writing commands to telnet.
	 *
	 * @param value
	 *            the value
	 */
	private void write(final String value) {
		out.println(value);
		out.flush();

	}

	/**
	 * Sets the host.
	 *
	 * @param host
	 *            the new host
	 */
	public void setHost(String host) {
		this.host = host;
	}

	/**
	 * Sets the port.
	 *
	 * @param port
	 *            the new port
	 */
	public void setPort(int port) {
		this.port = port;
	}

	/**
	 * Sets the username.
	 *
	 * @param username
	 *            the new username
	 */
	public void setUsername(String username) {
		this.username = username;
	}

	/**
	 * Sets the password.
	 *
	 * @param password
	 *            the new password
	 */
	public void setPassword(String password) {
		this.password = password;
	}

}
