package hn.com.tigo.amsys.operations;

import java.nio.charset.StandardCharsets;

import org.json.JSONArray;
import org.json.JSONObject;

import com.tigo.commons.basicrequest.v1.schema.BasicRequestType;
import com.tigo.platform.activationsservices.getinactivenumberbymsisdnrequest.v1.schema.GetInactiveNumberByMSISDNType;

import hn.com.tigo.amsys.common.AmsysParameters;
import hn.com.tigo.amsys.core.AbstractHttpDriver;
import hn.com.tigo.amsys.util.AmsysConstantsDriver;
import hn.com.tigo.amsys.util.ClientInactive;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * Client generation class and Inactive number operation.
 *
 * @author Yuny Rene Rodriguez Perez <mailto:yunirene@hotmail.com />
 * @version 1.0.1
 * @see
 * @since 05-14-2018 10:38:15 AM 2018
 */
public class InactiveNumberOperation extends AbstractHttpDriver<GetInactiveNumberByMSISDNType> {

	/** Attribute that determine request. */
	private final GetInactiveNumberByMSISDNType request;

	/**
	 * Instantiates a new inactive number operation.
	 *
	 * @param request
	 *            the request
	 */
	public InactiveNumberOperation(final GetInactiveNumberByMSISDNType request) {
		this.request = request;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.amsys.core.AbstractHttpDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		TaskResponseType response = null;
		try {
			final BasicRequestType basic = new BasicRequestType();
			basic.setExternalApplicationID("ActivationsUser");
			basic.setExternalTransactionID("1");
			basic.setUtiReference("");

			this.request.setBasicRequest(basic);

			final ParameterArray arrayParam = new ParameterArray();
			String requestStr = createHttpRequest(this.request, GetInactiveNumberByMSISDNType.class,
					AmsysParameters.NAMESPACE_URI_INACTIVE_NUMBER.getValue(),
					AmsysParameters.GET_INACTIVE_NUMBER_BY_MSISDN_REQUEST.getValue());
			requestStr = this.replaceHeader(requestStr);

			final String result = this.activationsServices.invoke(requestStr, StandardCharsets.UTF_8);

			final JSONObject jsonResponse = getJsonResponse(result);
			final JSONObject getInactiveNumberByMSISDNResponse = jsonResponse
					.getJSONObject(AmsysParameters.GET_INACTIVE_NUMBER_BY_MSISDN_RESPONSE.getValue());
			final JSONObject generalResponse = getInactiveNumberByMSISDNResponse
					.getJSONObject(AmsysParameters.GENERAL_RESPONSE_INACTIVE_NUMBER.getValue());
			final JSONObject detailsResponse = getInactiveNumberByMSISDNResponse
					.getJSONObject(AmsysParameters.DETAILS_RESPONSE.getValue());

			if (detailsResponse.has(AmsysParameters.CLIENTS.getValue())
					&& detailsResponse.get(AmsysParameters.CLIENTS.getValue()) instanceof JSONObject) {
				final JSONObject clients = detailsResponse.getJSONObject(AmsysParameters.CLIENTS.getValue());

				ClientInactive clientInactive = null;
				if (clients.get(AmsysParameters.CLIENT.getValue()) instanceof JSONArray) {
					clientInactive = this.generateClients(clients.getJSONArray(AmsysParameters.CLIENT.getValue()));
				} else {
					clientInactive = this.generateClient(clients.getJSONObject(AmsysParameters.CLIENT.getValue()));
				}

				arrayParam.getParameter()
						.add(buildNewParameter(AmsysConstantsDriver.JSONRESPONSE, clientInactive.getCliente()));
			}

			final String code = generalResponse.getString(AmsysParameters.CODE.getValue());
			final String uti = generalResponse.getString(AmsysParameters.UTI.getValue());
			final String status = generalResponse.getString(AmsysParameters.STATUS.getValue());
			final String message = generalResponse.getString(AmsysParameters.MESSAGE.getValue());
			final int counter = detailsResponse.getInt(AmsysParameters.COUNTER.getValue());

			if (AmsysConstantsDriver.CODE_EXITO.equals(code)) {
				arrayParam.getParameter().add(buildNewParameter(AmsysConstantsDriver.PARAM_UTIL, uti));
				arrayParam.getParameter().add(buildNewParameter(AmsysConstantsDriver.PARAM_CODE, code));
				arrayParam.getParameter().add(buildNewParameter(AmsysConstantsDriver.PARAM_MESSAGE, message));
				arrayParam.getParameter().add(buildNewParameter(AmsysConstantsDriver.PARAM_STATUS, status));
				arrayParam.getParameter().add(buildNewParameter(AmsysConstantsDriver.COUNTER, String.valueOf(counter)));

				response = createResponse(AmsysConstantsDriver.CODE_SUCCESSFUL, AmsysConstantsDriver.TITLE_SUCCESSFUL,
						arrayParam);
			} else {
				LOGGER.error(message);
				throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message, code, null);
			}

		} catch (HttpClientException e) {
			final String message = super.getFaultMessage(e.getMessage());
			LOGGER.error(AmsysConstantsDriver.INCACTIVENUMBER_METHOD + AmsysConstantsDriver.ERROR_TOKEN + message);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, message, e.getMessage(), null);
		}
		this.validateResponse(response);
		return response;
	}

	/**
	 * Generate clients.
	 *
	 * @param clientsArray
	 *            the clients array
	 * @return the client inactive
	 */
	private ClientInactive generateClients(final JSONArray clientsArray) {
		final StringBuilder clientsNumbers = new StringBuilder();
		for (int i = 0; i < clientsArray.length(); i++) {
			final JSONObject clientType = (JSONObject) clientsArray.get(i);
			clientsNumbers.append(clientType.get(AmsysParameters.ID.getValue()));
			clientsNumbers.append(",");
		}
		final ClientInactive clientInactive = new ClientInactive();
		final String str = clientsNumbers.toString();
		clientInactive.setCliente(str.substring(0, str.length() - 1));
		return clientInactive;
	}

	/**
	 * Generate client.
	 *
	 * @param jsonObject
	 *            the json object
	 * @return the client inactive
	 */
	private ClientInactive generateClient(final JSONObject jsonObject) {
		final ClientInactive clientInactive = new ClientInactive();
		final String str = jsonObject.get(AmsysParameters.ID.getValue()).toString();
		clientInactive.setCliente(str);
		return clientInactive;
	}

	/**
	 * Replace header.
	 *
	 * @param requestJax
	 *            the request jax
	 * @return the string
	 */
	protected String replaceHeader(String requestJax) {
		String requestHeader = null;
		requestHeader = requestJax.replace("<env:Header/>",
				"<env:Header><wsse:Security xmlns:wsse=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\" xmlns:wsu=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd\" env:mustUnderstand=\"1\"><wsse:UsernameToken wsu:Id=\"UsernameToken-59ED5278C6E0EB25EA14540097661342\"><wsse:Username><USERNAME></wsse:Username><wsse:Password Type=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText\"><PASSW0RD></wsse:Password></wsse:UsernameToken></wsse:Security></env:Header>");
		requestHeader = requestHeader.replace("<USERNAME>",
				this.connections.get(AmsysParameters.ACTIVATIONS_SERVICES.getValue()).getParameters()
						.get(AmsysParameters.USER.getValue()));
		requestHeader = requestHeader.replace("<PASSW0RD>",
				this.connections.get(AmsysParameters.ACTIVATIONS_SERVICES.getValue()).getParameters()
						.get(AmsysParameters.PASS.getValue()));
		return requestHeader;
	}

}
