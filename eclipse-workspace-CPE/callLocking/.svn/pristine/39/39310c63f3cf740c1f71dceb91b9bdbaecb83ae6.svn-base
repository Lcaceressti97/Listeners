package hn.com.tigo.josm.calllocking.driver.utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.calllocking.constants.CallLockingConstants;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * CallLockingUtils.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 7/09/2018 03:40:00 PM 2018
 */
public final class CallLockingUtils {

	/** Attribute that determine a Constant of LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(CallLockingUtils.class);

	/**
	 * Instantiates a new call locking utils.
	 */
	private CallLockingUtils() {
	}

	/**
	 * Method responsible for reading character by character the string returned by
	 * TELNET and returning that answer.
	 *
	 * @param in the in
	 * @param pattern            the pattern
	 * @return the string
	 * @throws AdapterException             the adapter exception
	 */
	public static String readUntil(final InputStream in, final String pattern) throws AdapterException {

		final StringBuffer sb = new StringBuffer();
		try {
			char ch = (char) in.read();

			while (ch != 0) {
				sb.append(ch);
				if (sb.toString().contains(pattern)) {
					return sb.toString();
				}
				ch = (char) in.read();
			}

		} catch (IOException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage(), e);
		}
		return null;

	}

	/**
	 * Read until 2.
	 *
	 * @param in the in
	 * @param pattern            the pattern
	 * @return the string
	 * @throws AdapterException             the adapter exception
	 */
	public static String readUntil2(final InputStream in, final String pattern) throws AdapterException {

		final StringBuffer sb = new StringBuffer();
		final StringBuffer sb2 = new StringBuffer();
		try {
			char ch = (char) in.read();
			while (ch != 0) {
				sb.append(ch);
				if (sb.toString().contains(pattern)) {
					sb2.append(ch);
					if (sb2.toString().endsWith(CallLockingConstants.END_PROCESS_TELNET)) {
						return sb2.toString();
					}
				}

				ch = (char) in.read();
			}

		} catch (IOException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage(), e);
		}
		return null;

	}

	/**
	 * Read until list.
	 *
	 * @param in the in
	 * @param pattern            the pattern
	 * @return the string
	 * @throws AdapterException             the adapter exception
	 */
	public static String readUntilList(final InputStream in, final String pattern) throws AdapterException {

		String response = null;

		try {
			final BufferedReader inputBuffer = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
			final StringBuffer sb = new StringBuffer(4096);
			while (true) {
				final String str = inputBuffer.readLine();

				if (str != null && str.indexOf("RETCODE") != -1) {
					retCodeEvaluation(str);
				}

				if (str != null && str.indexOf("Number of results") != -1) {
					response = sb.toString().substring(0, sb.toString().length() - 1);
					break;
				}

				if (str != null && str.indexOf("Caller number") != -1) {
					changeNameEvaluation(str, sb);
				}

				if (str != null && str.indexOf(CallLockingConstants.NO_MATCHING_RESULT) != -1) {
					response = str;
					break;
				}

			}
		} catch (IOException e) {
			LOGGER.error(e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage(), e);
		}

		return response;

	}

	/**
	 * Ret code evaluation.
	 *
	 * @param str the str
	 * @throws AdapterException the adapter exception
	 */
	private static void retCodeEvaluation(final String str) throws AdapterException {
		final String[] arrRetCode = str.split(" ");
		if (!arrRetCode[2].equals("0")) {
			LOGGER.error(str);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, str);
		}
	}

	/**
	 * Change name evaluation.
	 *
	 * @param str the str
	 * @param sb the sb
	 */
	private static void changeNameEvaluation(final String str, final StringBuffer sb) {
		if (!(str.contains("change name"))) {
			String[] arrayIn = str.split("=");
			sb.append(arrayIn[1].trim()).append(",");
		}
	}

}
