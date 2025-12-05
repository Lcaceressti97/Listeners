package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;

import org.json.JSONObject;

import com.huawei.bme.cbsinterface.bcservices.ChangeGroupOfferingRequestMsg;
import com.huawei.bme.cbsinterface.bcservices.ChangeGroupOfferingResultMsg;

import hn.com.tigo.josm.cbs.driver.common.ResponseParameter;
import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * Changing a group's offering includes subscribing to, changing, and
 * unsubscribing from an offering for a group. When an external system invokes
 * this interface, the ChangeGroupOffering operation is executed in the
 * CBSInterface_BC_Services.wsdl file. This interface is used for change a
 * group’s offering subscription
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 05:02:07 PM 2018
 */
public class ChangeGroupOfferingOperation extends AbstractDriver<ChangeGroupOfferingResultMsg> {

	/** Attribute that determine request. */
	private final ChangeGroupOfferingRequestMsg request;

	/**
	 * Instantiates a new operation for {@link ChangeGroupOfferingRequestMsg}
	 *
	 * @param request
	 *            the request
	 */
	public ChangeGroupOfferingOperation(final ChangeGroupOfferingRequestMsg request) {
		this.request = request;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.cbs.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		
		TaskResponseType response = null;

		try {
			String resultCode = null, resultDescription = null;
			final ParameterArray parameterArray = new ParameterArray();
			final String requestStr = this.crearRequestHttp(request);
			final String result = cbsBc.invoke(requestStr, StandardCharsets.UTF_8);
			final JSONObject jsonResponse = getJsonResponse(result);
			final JSONObject changeGroupOfferingResultMsg = jsonResponse
					.getJSONObject(ResponseParameter.CHANGEGROUPOFFERINGRESULTMSG.getValue());

			if (changeGroupOfferingResultMsg.has(ResponseParameter.RESULTHEADER.getValue())) {
				final JSONObject resultHeader = changeGroupOfferingResultMsg
						.getJSONObject(ResponseParameter.RESULTHEADER.getValue());
				resultCode = resultHeader.get(ResponseParameter.RESULTCODE.getValue()).toString();
				resultDescription = resultHeader.getString(ResponseParameter.RESULTDESC.getValue());

				if (changeGroupOfferingResultMsg.has(ResponseParameter.CHANGEGROUPOFFERINGRESULT.getValue())) {
					final String changeGroupOfferingResult = changeGroupOfferingResultMsg
							.get(ResponseParameter.CHANGEGROUPOFFERINGRESULT.getValue()).toString();
					parameterArray.getParameter()
							.add(buildNewParameter(CbsDriverConstants.PARAM_JSON_RESPONSE, changeGroupOfferingResult));
				}
			} else {
				resultCode = CbsDriverConstants.ERROR_CODE_NO_DATA_FOUNT;
				resultDescription = CbsDriverConstants.ERROR_MESSAGE_NO_VALID;
			}

			response = createDriverToAdapterResponse(resultCode, resultDescription, parameterArray);
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.COMMUNICATION_ERROR, e.getMessage());
		}

		return super.validateResponse(response);
	}

}
