package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;
import java.util.List;

import org.json.JSONObject;

import com.huawei.bme.cbsinterface.arservices.AdjustmentResultMsg;
import com.huawei.bme.cbsinterface.bcservices.QueryCustomerInfoRequestMsg;

import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * When an external system invokes this interface, the QueryCustomerInfo
 * operation is executed in the CBSInterface_BC_Services.wsdl file. This
 * interface will be used for query a customer’s information.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @since 25/04/2018 11:38:50 AM 2018
 */
public class QueryCustomerInfoByIdentityOperation extends AbstractDriver<AdjustmentResultMsg> {

	/** Attribute that determine request. */
	private final QueryCustomerInfoRequestMsg request;

	/**
	 * Instantiates a new query customer info by identity operation.
	 *
	 * @param request
	 *            the request
	 */
	public QueryCustomerInfoByIdentityOperation(final QueryCustomerInfoRequestMsg request) {
		this.request = request;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.cbs.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		TaskResponseType responseDriver = null;

		try {
			String resultCode = null, resultDescription = null;

			final String requestStr = crearRequestHttp(request);
			final String body = cbsBc.invoke(requestStr, StandardCharsets.UTF_8);
			final JSONObject jsonResponse = getJsonResponse(body);
			final JSONObject qcimsg = jsonResponse.getJSONObject("bcs:QueryCustomerInfoResultMsg");
			final ParameterArray parameterArray = new ParameterArray();
			final List<ParameterType> parameters = parameterArray.getParameter();

			if (qcimsg.has("ResultHeader")) {
				final JSONObject resultHeader = qcimsg.getJSONObject("ResultHeader");
				resultCode = resultHeader.get("cbs:ResultCode").toString();
				resultDescription = resultHeader.getString("cbs:ResultDesc");

				if (qcimsg.has("QueryCustomerInfoResult")) {
					final JSONObject qcir = qcimsg.getJSONObject("QueryCustomerInfoResult");
					if (qcir.has("bcs:Customer")) {
						final JSONObject customer = qcir.getJSONObject("bcs:Customer");
						final String custKey = customer.get("bcs:CustKey").toString();
						parameters.add(buildNewParameter(CbsDriverConstants.CUSTKEY_PARAM, custKey));
					}

					if (qcir.has("bcs:Subscriber")) {
						final JSONObject subscriber = qcir.getJSONObject("bcs:Subscriber");
						final String paymentMode = subscriber.get("bcs:PaymentMode").toString();

						final JSONObject subscriberInfo = subscriber.getJSONObject("bcs:SubscriberInfo");
						final String status = subscriberInfo.get("bcc:Status").toString();

						if (subscriberInfo.has("bcs:ActivationTime")) {
							final String activationTime = subscriberInfo.get("bcs:ActivationTime").toString();
							parameters.add(
									buildNewParameter(CbsDriverConstants.SUB_ACTIVATION_TIME_PARAM, activationTime));
						}

						final JSONObject primaryOffering = subscriber.getJSONObject("bcs:PrimaryOffering");
						final JSONObject offeringKey = primaryOffering.getJSONObject("bcc:OfferingKey");
						final String offeringID = offeringKey.get("bcc:OfferingID").toString();
						final String primaryOfferingStatus = primaryOffering.get("bcc:Status").toString();

						parameters.add(buildNewParameter(CbsDriverConstants.PAYMENT_MODE_PARAM, paymentMode));
						parameters.add(buildNewParameter(CbsDriverConstants.SUB_STATUS_PARAM, status));						
						parameters.add(buildNewParameter(CbsDriverConstants.PRIMARY_OFFERING_ID_PARAM, offeringID));
						parameters.add(buildNewParameter(CbsDriverConstants.PRIMARY_OFFERING_STATUS_PARAM,
								primaryOfferingStatus));
					}
				}
				parameters.add(buildNewParameter(CbsDriverConstants.PARAM_JSON_RESPONSE, jsonResponse.toString()));
			} else {
				resultCode = CbsDriverConstants.ERROR_CODE_NO_DATA_FOUNT;
				resultDescription = CbsDriverConstants.ERROR_MESSAGE_NO_VALID;
			}

			responseDriver = createDriverToAdapterResponse(resultCode, resultDescription, parameterArray);
		} catch (HttpClientException e) {
			LOGGER.error(CbsDriverConstants.QUERY_CUSTOMER_INFO_IDENTITY_METHOD + CbsDriverConstants.ERROR_TOKEN
					+ e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}

		validateResponse(responseDriver);
		return responseDriver;
	}

}
