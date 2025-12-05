package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;

import org.json.JSONObject;

import com.huawei.bme.cbsinterface.bcservices.ChangeCustOfferingRequestMsg;

import hn.com.tigo.josm.cbs.driver.common.ResponseParameter;
import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * This class the offers that are subscribed by customers are changed.
 *
 * @author Cindy Sarahi Lopez Argueta <mailto:cindyargueta05@gmail.com />
 * @version  1.0.0
 * @see 
 * @since 08-06-2018 09:12:12 AM 2018
 */
public class ChangeCustOfferingOperation extends AbstractDriver<ChangeCustOfferingRequestMsg> {

	/** Attribute that determine request. */
	private final ChangeCustOfferingRequestMsg request;

	/**
	 * Instantiates a new change cust offering operation.
	 *
	 * @param request the request
	 */
	public ChangeCustOfferingOperation(final ChangeCustOfferingRequestMsg request) {
		this.request = request;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.cbs.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		TaskResponseType response = null;

		try {
			String resultCode = null, resultDescription = null;
			final String requestStr = crearRequestHttp(request);
			final String result = cbsBc.invoke(requestStr, StandardCharsets.UTF_8);
			final JSONObject jsonResponse = getJsonResponse(result);
			final JSONObject changeCustOfferingResultMsg = jsonResponse
					.getJSONObject(ResponseParameter.CHANGECUSTOFFERINGRESULTMSG.getValue());

			if (changeCustOfferingResultMsg.has(ResponseParameter.RESULTHEADER.getValue())) {
				final JSONObject resultHeader = changeCustOfferingResultMsg
						.getJSONObject(ResponseParameter.RESULTHEADER.getValue());
				resultCode = resultHeader.get(ResponseParameter.RESULTCODE.getValue()).toString();
				resultDescription = resultHeader.getString(ResponseParameter.RESULTDESC.getValue());

			} else {
				resultCode = CbsDriverConstants.ERROR_CODE_NO_DATA_FOUNT;
				resultDescription = CbsDriverConstants.ERROR_MESSAGE_NO_VALID;
			}

			response = createDriverToAdapterResponse(resultCode, resultDescription, null);

		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, e.getMessage());
		}

		return super.validateResponse(response);
	}

}
