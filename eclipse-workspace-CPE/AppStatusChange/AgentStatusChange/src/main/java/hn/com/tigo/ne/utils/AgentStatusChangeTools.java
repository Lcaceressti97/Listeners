package hn.com.tigo.ne.utils;

import java.io.Serializable;
import java.util.List;

import hn.com.tigo.ne.as400.configuration.StatusChangeConfiguration;
import hn.com.tigo.ne.as400.configuration.StatusChangeDTO;
import hn.com.tigo.ne.common.nevents.CbsOcepEvent;
import hn.com.tigo.ne.common.utils.AdittionalParams;
import hn.com.tigo.ne.common.utils.GenericTools;

/**
 * AgentStatusChangeTools.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 
 * @see 
 * @since 05-28-2020 09:11:52 AM 2020
 */
public class AgentStatusChangeTools implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Instantiates a new agent status change tools.
	 */
	public AgentStatusChangeTools() {

	}

	/**
	 * Sets the additional parameters.
	 *
	 * @param attribute the attribute
	 * @param value the value
	 * @return the adittional params
	 */
	public static AdittionalParams setAdditionalParameters(final String attribute, final String value) {

		AdittionalParams params = new AdittionalParams();
		params.setAttribute(attribute);
		params.setValue(value);
		return params;
	}

	/**
	 * Obtain value add params.
	 *
	 * @param adittionalParams the adittional params
	 * @param attribute the attribute
	 * @return the string
	 */
	public static String obtainValueAddParams(final List<AdittionalParams> adittionalParams, final String attribute) {
		String value = "";

		for (int i = 0; i < adittionalParams.size(); i++) {
			if (adittionalParams.get(i).getAttribute().equals(attribute)) {
				return adittionalParams.get(i).getValue();
			}
		}

		return value;
	}

	/**
	 * Generate request simple.
	 *
	 * @param channelId the channel id
	 * @param subscriberId the subscriber id
	 * @param productId the product id
	 * @param quantity the quantity
	 * @param externalTransacionId the external transacion id
	 * @param comment the comment
	 * @param additionalParams the additional params
	 * @param header the header
	 * @param body the body
	 * @return the string
	 */
	public static String generateRequestSimple(final String channelId, final String subscriberId,
			final String productId, final String quantity, final String externalTransacionId, final String comment,
			final String additionalParams, final String header, final String body) {

		final StringBuilder xmlCommand = new StringBuilder(header);
		xmlCommand.append(body);

		return String.format(xmlCommand.toString(), channelId, subscriberId, productId, quantity, externalTransacionId,
				comment, additionalParams);
	}

	/**
	 * Gets the configuration.
	 *
	 * @param statusChangeConfiguration the status change configuration
	 * @param opType the op type
	 * @param oldStatusDetail the old status detail
	 * @return the configuration
	 */
	public static StatusChangeDTO getConfiguration(final StatusChangeConfiguration statusChangeConfiguration,
			final String opType, final String oldStatusDetail) {

		for (int i = 0; i < statusChangeConfiguration.getAgentStatusChange().size(); i++) {
			if (statusChangeConfiguration.getAgentStatusChange().get(i).getOpType().equals(opType)) {
				char[] strArray = oldStatusDetail.toCharArray();
				String digitPosition = statusChangeConfiguration.getAgentStatusChange().get(i).getDigitPosition();
				int position = (Integer.parseInt(digitPosition) - 1);
				char digit = strArray[position];
				String checkDigit = statusChangeConfiguration.getAgentStatusChange().get(i).getStringDigit();

				if (String.valueOf(digit).equals(checkDigit)) {
					return statusChangeConfiguration.getAgentStatusChange().get(i);
				}

			}
		}

		return null;
	}

	/**
	 * Gets the additional params.
	 *
	 * @param additionalParams the additional params
	 * @param queueParams the queue params
	 * @param subscriberNumber the subscriber number
	 * @return the additional params
	 */
	public static StringBuilder getAdditionalParams(final List<AdittionalParams> additionalParams,
			final String queueParams, final String subscriberNumber) {

		StringBuilder parameters = new StringBuilder();
		for (int i = 0; i < additionalParams.size(); i++) {

			if (additionalParams.get(i).getAttribute().equals(AgentStatusChangeConstants.ACCESS_CODE)) {
				parameters.append(" <parameter>\r\n<key>" + additionalParams.get(i).getAttribute() + "</key>\r\n<value>"
						+ subscriberNumber + "</value>\r\n</parameter>");
			} else {
				parameters.append(" <parameter>\r\n<key>" + additionalParams.get(i).getAttribute() + "</key>\r\n<value>"
						+ additionalParams.get(i).getValue() + "</value>\r\n</parameter>");
			}
		}

		parameters.append(" <parameter>\r\n<key>DATA</key>\r\n<value>" + queueParams + "</value>\r\n</parameter>");
		return parameters;

	}

	/**
	 * Save response.
	 *
	 * @param cbsOcepEvent the cbs ocep event
	 * @param response the response
	 * @param codeStart the code start
	 * @param codeEnd the code end
	 * @param messageStart the message start
	 * @param messageEnd the message end
	 */
	public static void saveResponse(final CbsOcepEvent cbsOcepEvent, final String response, final String codeStart,
			final String codeEnd, final String messageStart, final String messageEnd) {
		String responseCode = GenericTools.responseRest(response, codeStart, codeEnd);
		String responseMessage = GenericTools.responseRest(response, messageStart, messageEnd);
		GenericTools.updateCassandra(obtainValueAddParams(cbsOcepEvent.getAdditionalsParams(), "transactionId"),
				responseCode, responseMessage);
	}

	/**
	 * Generate request complex.
	 *
	 * @param channelId the channel id
	 * @param subscriberId the subscriber id
	 * @param productId the product id
	 * @param quantity the quantity
	 * @param externalTransacionId the external transacion id
	 * @param comment the comment
	 * @param additionalParams the additional params
	 * @param header the header
	 * @param body the body
	 * @return the string
	 */
	public static String generateRequestComplex(final String channelId, final String subscriberId,
			final String productId, final String quantity, final String externalTransacionId, final String comment,
			final String additionalParams, final String header, final String body) {

		final StringBuilder xmlCommand = new StringBuilder(header);
		xmlCommand.append(body);

		return String.format(xmlCommand.toString(), channelId, externalTransacionId, comment, subscriberId, productId,
				quantity, additionalParams);
	}

}
