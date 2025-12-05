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
 * GetPersonalInformation This class has the operation that will be used to obtain the general information of the client.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 06-05-2019 11:41:55 AM 2019
 */
public class GetPersonalInformation extends AbstractDriver<Object> {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(GetPersonalInformation.class);

	/** Attribute that determine idApp. */
	private String idApp;

	/** Attribute that determine identidad. */
	private String identidad;

	/**
	 * Instantiates a new gets the personal information.
	 *
	 * @param idApp the id app
	 * @param identidad the identidad
	 * @throws AdapterException the adapter exception
	 */
	public GetPersonalInformation(final String idApp, final String identidad) throws AdapterException {
		super();
		this.idApp = idApp;
		this.identidad = identidad;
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
			result = this.httpConnectorGPI.invoke(requestStr, StandardCharsets.UTF_8);
			LOGGER.info(result);
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage());
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, e.getMessage());
		}
		ParameterArray parameterArray = new ParameterArray();

		if (result != null && result.contains(SiebelDriverConstants.GENERAL_RESPONSE_GPI)) {

			parameterArray.getParameter().add(getParemeter(SiebelDriverConstants.CODE, getChain(result,
					SiebelDriverConstants.CODE_GPI_START_TAG, SiebelDriverConstants.CODE_GPI_END_TAG)));

			parameterArray.getParameter().add(getParemeter(SiebelDriverConstants.MESSAGE, getChain(result,
					SiebelDriverConstants.MESSAGE_GPI_START_TAG, SiebelDriverConstants.MESSAGE_GPI_END_TAG)));

			parameterArray.getParameter().add(getParemeter(SiebelDriverConstants.STATUS, getChain(result,
					SiebelDriverConstants.STATUS_GPI_START_TAG, SiebelDriverConstants.STATUS_GPI_END_TAG)));

			parameterArray.getParameter().add(getParemeter(SiebelDriverConstants.UTI,
					getChain(result, SiebelDriverConstants.UTI_GPI_START_TAG, SiebelDriverConstants.UTI_GPI_END_TAG)));

			final JSONObject jsonObject = super.getJsonResponse(
					getChain(result, SiebelDriverConstants.RETURN_START_TAG, SiebelDriverConstants.RETURN_END_TAG));

			parameterArray.getParameter()
					.add(getParemeter(SiebelDriverConstants.INFORMATION, jsonObject.toString().replace("return", "details")));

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
		final StringBuilder xmlCommand = new StringBuilder(SiebelDriverConstants.GPI_HEADER);
		xmlCommand.append(SiebelDriverConstants.GPI_BODY);
		return String.format(xmlCommand.toString(), this.idApp, this.identidad);
	}

}
