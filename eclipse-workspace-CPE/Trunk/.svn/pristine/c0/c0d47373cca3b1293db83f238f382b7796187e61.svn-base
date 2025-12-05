package hn.com.tigo.cpe.siebel.driver.operation;

import java.nio.charset.StandardCharsets;

import org.apache.log4j.Logger;
import org.json.JSONObject;

import com.google.gson.JsonSyntaxException;

import hn.com.tigo.cpe.siebel.driver.common.SiebelDriverConstants;
import hn.com.tigo.cpe.siebel.driver.common.SiebelResponse;
import hn.com.tigo.cpe.siebel.driver.core.AbstractDriver;
import hn.com.tigo.cpe.siebel.driver.request.UpsertServiceRequest;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * UpsertServiceRequestOperation This task is to perform the SRT request in Siebel, 
 * these SRTs will be created by process management through external channels, 
 * and will consume the MDW upsert_service_request service.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 06-22-2019 02:12:36 AM 2019
 */
public class UpsertServiceRequestOperation extends AbstractDriver<Object> {

	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(GetScoring.class);
	
	/** Attribute that determine request. */
	private final UpsertServiceRequest request;

	/**
	 * Instantiates a new upsert service request operation.
	 *
	 * @param request the request
	 * @throws AdapterException the adapter exception
	 */
	public UpsertServiceRequestOperation(final UpsertServiceRequest request) throws AdapterException {

		this.request = request;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.cpe.siebel.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		final TaskResponseType responseType = new TaskResponseType();
		String result = null;
		final String requestStr = this.generateRequest().replaceAll("null", "");
		try {
			LOGGER.info(requestStr);
			result = this.httpConnectorUSR.invoke(requestStr, StandardCharsets.UTF_8);
			LOGGER.info(result);
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage());
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, SiebelDriverConstants.MESSAGE_FAIL_USR,
					String.valueOf(SiebelDriverConstants.CODE_FAIL), null);
		}
		ParameterArray parameterArray = new ParameterArray();

		if (result.contains(SiebelDriverConstants.SERVICE_REQUEST)) {

			parameterArray.getParameter()
					.add(getParemeter(SiebelDriverConstants.CODE, SiebelDriverConstants.CODE_SUCCES));

			parameterArray.getParameter()
					.add(getParemeter(SiebelDriverConstants.MESSAGE, SiebelDriverConstants.MESSAGE_SUCCESS));

			parameterArray.getParameter()
					.add(getParemeter(SiebelDriverConstants.STATUS, SiebelDriverConstants.STATUS_SUCCES));

			final JSONObject jsonObject = super.getJsonResponse(getChain(result,
					SiebelDriverConstants.SERVICE_REQUEST_START, SiebelDriverConstants.SERVICE_REQUEST_END));

			parameterArray.getParameter().add(getParemeter(SiebelDriverConstants.DETAILS, jsonObject.toString()));

			responseType.setResponseCode(SiebelResponse.SUCCES.getCode());
			responseType.setResponseDescription(SiebelResponse.SUCCES.getMessage());
			responseType.setParameters(parameterArray);
		} else {
			responseType.setResponseCode(SiebelDriverConstants.CODE_FAIL);
			responseType.setResponseDescription(SiebelDriverConstants.MESSAGE_FAIL_USR);

			if (result.contains(SiebelDriverConstants.MESSAGE_ERROR_START)) {
				responseType.setResponseCode(Integer.parseInt(getChain(result,
						SiebelDriverConstants.MESSAGE_ERROR_START, SiebelDriverConstants.MESSAGE_ERROR_END)));
				responseType.setResponseDescription(getChain(result, SiebelDriverConstants.MESSAGE_ERROR_START,
						SiebelDriverConstants.MESSAGE_ERROR_END));
			}

		}
		return validateResponse(responseType);
	}

	/**
	 * Generate request.
	 *
	 * @return the string
	 * @throws AdapterException the adapter exception
	 */
	private String generateRequest() throws AdapterException {
		final StringBuilder xmlCommand = new StringBuilder(SiebelDriverConstants.USR_HEADER);
		xmlCommand.append(SiebelDriverConstants.USR_BODY);
		try {
			return String.format(xmlCommand.toString(), request.getUpsertServiceRequest_Input().getsRNumber(),
					request.getUpsertServiceRequest_Input().getPrimaryOrganization(),
					request.getUpsertServiceRequest_Input().getIntegrationId(),
					request.getUpsertServiceRequest_Input().getAccount(),
					request.getUpsertServiceRequest_Input().getAccountLocation(),
					request.getUpsertServiceRequest_Input().getStatus(),
					request.getUpsertServiceRequest_Input().getSubStatus(),
					request.getUpsertServiceRequest_Input().getArea(),
					request.getUpsertServiceRequest_Input().getSubArea(),
					request.getUpsertServiceRequest_Input().getiNSProduct(),
					request.getUpsertServiceRequest_Input().getAbstractU(),
					request.getUpsertServiceRequest_Input().getDescription());
		} catch (NullPointerException | JsonSyntaxException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, SiebelDriverConstants.CORRECT_JSON_STRUCTURE,
					e);
		}
	}

}
