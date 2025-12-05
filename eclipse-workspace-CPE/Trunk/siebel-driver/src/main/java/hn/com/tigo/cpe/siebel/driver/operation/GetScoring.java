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
 * GetScoring This class has the necessary operation to obtain the credit history of the client.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 06-05-2019 11:41:13 AM 2019
 */
public class GetScoring extends AbstractDriver<Object> {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(GetScoring.class);

	/** Attribute that determine id. */
	private String id;

	/** Attribute that determine idType. */
	private String idType;

	/** Attribute that determine reason. */
	private String reason;

	/**
	 * Instantiates a new gets the scoring.
	 *
	 * @param id the id
	 * @param idType the id type
	 * @param reason the reason
	 * @throws AdapterException the adapter exception
	 */
	public GetScoring(final String id, final String idType, final String reason) throws AdapterException {
		super();
		this.id = id;
		this.idType = idType;
		this.reason = reason;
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
			LOGGER.info(requestStr);
			result = this.httpConnectorGS.invoke(requestStr, StandardCharsets.UTF_8);
			LOGGER.info(result);
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage());
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, e.getMessage());
		}
		ParameterArray parameterArray = new ParameterArray();

		if (result != null && result.contains(SiebelDriverConstants.GENERAL_RESPONSE_GS)) {

			parameterArray.getParameter().add(getParemeter(SiebelDriverConstants.CODE,
					getChain(result, SiebelDriverConstants.CODE_START_TAG, SiebelDriverConstants.CODE_END_TAG)));

			parameterArray.getParameter().add(getParemeter(SiebelDriverConstants.MESSAGE,
					getChain(result, SiebelDriverConstants.MESSAGE_START_TAG, SiebelDriverConstants.MESSAGE_END_TAG)));

			parameterArray.getParameter().add(getParemeter(SiebelDriverConstants.STATUS,
					getChain(result, SiebelDriverConstants.STATUS_START_TAG, SiebelDriverConstants.STATUS_END_TAG)));

			parameterArray.getParameter().add(getParemeter(SiebelDriverConstants.UTI,
					getChain(result, SiebelDriverConstants.UTI_START_TAG, SiebelDriverConstants.UTI_END_TAG)));

			final JSONObject jsonObject = super.getJsonResponse(
					getChain(result, SiebelDriverConstants.SCORING_START_TAG, SiebelDriverConstants.SCORING_END_TAG));

			parameterArray.getParameter().add(
					getParemeter(SiebelDriverConstants.DETAILS, jsonObject.toString().replace("sch:", "")));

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
		final StringBuilder xmlCommand = new StringBuilder(SiebelDriverConstants.GS_HEADER);
		xmlCommand.append(SiebelDriverConstants.GS_BODY);
		return String.format(xmlCommand.toString(), this.userName, this.password, this.id, this.idType, this.reason);
	}

}
