package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;
import java.util.List;

import org.json.JSONObject;

import com.huawei.bme.cbsinterface.arservices.QueryInvoiceRequestMsg;
import com.huawei.bme.cbsinterface.arservices.QueryInvoiceResultMsg;

import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * When an external system invokes this interface, the QueryInvoice operation is
 * executed in the CBSInterface_AR_Services.wsdl file.If Customer wants to get
 * the last N Invoices list, can still use this interface, and set the
 * TimePeriod parameter, and CBS will return all the invoice list during this
 * period, if need, TIGOAPI can filter the last N invoices for requirement. For
 * the unpaid invoice information, TIGO API can filter the response result with
 * outstandingAmount as the filter condition. This interface is used for query
 * invoice information.
 *
 * 
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see
 * @since 25/04/2018 11:39:30 AM 2018
 */
public class QueryInvoiceOperation extends AbstractDriver<QueryInvoiceResultMsg> {

	/** Attribute that determine request. */
	private final QueryInvoiceRequestMsg request;

	/**
	 * Instantiates a new query invoice operation.
	 *
	 * @param request
	 *            the request
	 */
	public QueryInvoiceOperation(final QueryInvoiceRequestMsg request) {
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
			final String serviceResponse = cbsAr.invoke(requestStr, StandardCharsets.UTF_8);
			final JSONObject jsonResponse = getJsonResponse(serviceResponse);
			final JSONObject qcimsg = jsonResponse.getJSONObject("ars:QueryInvoiceResultMsg");
			final ParameterArray parameterArray = new ParameterArray();
			final List<ParameterType> parameters = parameterArray.getParameter();

			if (qcimsg.has("ResultHeader")) {
				final JSONObject resultHeader = qcimsg.getJSONObject("ResultHeader");
				resultCode = resultHeader.get("cbs:ResultCode").toString();
				resultDescription = resultHeader.getString("cbs:ResultDesc");
				final String version = resultHeader.get("cbs:Version").toString();

				if (resultHeader.has("cbs:MsgLanguageCode")) {
					final String msgLanguageCode = resultHeader.get("cbs:MsgLanguageCode").toString();
					parameters.add(buildNewParameter(CbsDriverConstants.MSG_LANGUAGE_CODE, msgLanguageCode));
				}
				parameters.add(buildNewParameter(CbsDriverConstants.VERSION, version));
				parameters.add(buildNewParameter(CbsDriverConstants.PARAM_JSON_RESPONSE, jsonResponse.toString()));
			} else {
				resultCode = CbsDriverConstants.ERROR_CODE_NO_DATA_FOUNT;
				resultDescription = CbsDriverConstants.ERROR_MESSAGE_NO_VALID;
			}

			responseDriver = createDriverToAdapterResponse(resultCode, resultDescription, parameterArray);
		} catch (HttpClientException e) {
			LOGGER.error(CbsDriverConstants.QUERY_CUSTOMER_INFO_IDENTITY_METHOD + CbsDriverConstants.ERROR_TOKEN
					+ e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}

		validateResponse(responseDriver);
		return responseDriver;

	}

}
