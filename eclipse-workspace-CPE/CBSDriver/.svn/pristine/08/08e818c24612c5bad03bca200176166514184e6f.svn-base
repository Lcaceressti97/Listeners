package hn.com.tigo.josm.cbs.driver.operations;

import java.nio.charset.StandardCharsets;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.huawei.bme.cbsinterface.arservices.QueryAdjustLogRequestMsg;
import com.huawei.bme.cbsinterface.arservices.QueryAdjustLogResultMsg;

import hn.com.tigo.josm.cbs.driver.core.AbstractDriver;
import hn.com.tigo.josm.cbs.driver.util.CbsDriverConstants;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;

/**
 * When an external system invokes this interface, the QueryAdjustLog operation
 * is executed in the CBSInterface_AR_Services.wsdl file. This interface is used
 * for subscriber or account’s adjustment log.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @since 25/04/2018 11:38:35 AM 2018
 */
public class QueryAdjustLogOperation extends AbstractDriver<QueryAdjustLogResultMsg> {

	/** Attribute that determine an instance of {@link QueryAdjustLogRequestMsg}. */
	private final QueryAdjustLogRequestMsg request;

	/**
	 * Instantiates a new query adjust log operation.
	 *
	 * @param request
	 *            the request
	 */
	public QueryAdjustLogOperation(final QueryAdjustLogRequestMsg request) {
		this.request = request;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.cbs.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {

		TaskResponseType responseDriver = null;

		try {
			final ParameterArray parameterArray = new ParameterArray();
			final String requestStr = crearRequestHttp(request);
			LOGGER.debug(CbsDriverConstants.QUERY_ADJUST_METHOD + CbsDriverConstants.REQUEST_TOKEN + requestStr);
			final String result = cbsAr.invoke(requestStr, StandardCharsets.UTF_8);
			LOGGER.info(CbsDriverConstants.QUERY_ADJUST_METHOD + CbsDriverConstants.RESPONSE_TOKEN + result);
			final QueryAdjustLogResultMsg responseService = this.getResult(result, QueryAdjustLogResultMsg.class);
			final String queryAdjustLogResult = objectFactoryCache.getObjectMapper()
					.writeValueAsString(responseService.getQueryAdjustLogResult());
			parameterArray.getParameter()
					.add(buildNewParameter(CbsDriverConstants.RESPONSE_PARAM, queryAdjustLogResult));
			responseDriver = createDriverToAdapterResponse(responseService.getResultHeader().getResultCode(),
					responseService.getResultHeader().getResultDesc(), parameterArray);
		} catch (HttpClientException | JsonProcessingException e) {
			LOGGER.error(CbsDriverConstants.QUERY_ADJUST_METHOD + CbsDriverConstants.ERROR_TOKEN + e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}

		return validateResponse(responseDriver);
	}

}
