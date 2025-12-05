package hn.com.tigo.cpe.siebel.driver.operation;

import java.nio.charset.StandardCharsets;

import org.apache.log4j.Logger;
import org.json.JSONObject;

import hn.com.tigo.cpe.siebel.driver.common.SiebelDriverConstants;
import hn.com.tigo.cpe.siebel.driver.common.SiebelResponse;
import hn.com.tigo.cpe.siebel.driver.core.AbstractDriver;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * GetSimcardInfo This class has the operation that will be used to obtain the simcard information.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 06-05-2019 11:42:03 AM 2019
 */
public class GetSimcardInfo extends AbstractDriver<Object> {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(GetSimcardInfo.class);
	
	/** Attribute that determine externalApplicationID. */
	private String externalApplicationID;
	
	/** Attribute that determine externalTransactionID. */
	private String externalTransactionID;
	
	/** Attribute that determine simCard. */
	private String simCard;

	/**
	 * Instantiates a new gets the simcard info.
	 *
	 * @param externalApplicationID the external application ID
	 * @param externalTransactionID the external transaction ID
	 * @param simCard the sim card
	 * @throws AdapterException the adapter exception
	 */
	public GetSimcardInfo(final String externalApplicationID, final String externalTransactionID, final String simCard)
			throws AdapterException {
		super();
		this.externalApplicationID = externalApplicationID;
		this.externalTransactionID = externalTransactionID;
		this.simCard = simCard;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.siebel.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		final TaskResponseType responseType = new TaskResponseType();
		String result = null;
		final String requestStr = this.generateRequest();
		try {
			result = this.httpConnectorGSCI.invoke(requestStr, StandardCharsets.UTF_8);
			LOGGER.info(result);
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage());
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, e.getMessage());
		}
		ParameterArray parameterArray = new ParameterArray();

		if (result != null && result.contains(SiebelDriverConstants.GENERAL_RESPONSE)) {

			parameterArray.getParameter().add(getParemeter(SiebelDriverConstants.CODE,
					getChain(result, SiebelDriverConstants.CODE_START_TAG, SiebelDriverConstants.CODE_END_TAG)));

			parameterArray.getParameter().add(getParemeter(SiebelDriverConstants.MESSAGE,
					getChain(result, SiebelDriverConstants.MESSAGE_START_TAG, SiebelDriverConstants.MESSAGE_END_TAG)));

			parameterArray.getParameter().add(getParemeter(SiebelDriverConstants.STATUS,
					getChain(result, SiebelDriverConstants.STATUS_START_TAG, SiebelDriverConstants.STATUS_END_TAG)));

			parameterArray.getParameter().add(getParemeter(SiebelDriverConstants.UTI,
					getChain(result, SiebelDriverConstants.UTI_START_TAG, SiebelDriverConstants.UTI_END_TAG)));

			final JSONObject jsonObject = super.getJsonResponse(
					getChain(result, SiebelDriverConstants.DETAILS_START_TAG, SiebelDriverConstants.DETAILS_END_TAG));

			parameterArray.getParameter().add(getParemeter(SiebelDriverConstants.DETAILS, jsonObject.toString()));

		}
		responseType.setResponseCode(SiebelResponse.SUCCES.getCode());
		responseType.setResponseDescription(SiebelResponse.SUCCES.getMessage());
		responseType.setParameters(parameterArray);
		return validateResponse(responseType);

	}

	/**
	 * Generate request.
	 *
	 * @return the string
	 */
	private String generateRequest() {
		final StringBuilder xmlCommand = new StringBuilder(SiebelDriverConstants.GSCI_HEADER);
		xmlCommand.append(SiebelDriverConstants.GSCI_BODY);
		return String.format(xmlCommand.toString(), this.externalApplicationID, this.externalTransactionID,
				this.simCard);
	}
	
	
}
