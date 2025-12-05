package hn.com.tigo.josm.orchestrator.adapter.tertio.driver.operations;

import java.nio.charset.StandardCharsets;

import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.HttpClientException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.core.AbstractDriver;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.ServiceChangeOperationRequest;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.util.ActionRequestUtil;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.util.ModifiedServicesUtil;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.util.RequiredServiceUtil;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.util.TertioConstantsDriver;

/**
 * This class is necessary to generate the request to consume the rest service of Tertio, 
 * and also manages the obtained response.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 02:19:30 PM 2019
 */
public class ServiceChangeOperation extends AbstractDriver {

	/** Attribute that determine request. */
	private final ServiceChangeOperationRequest request;
	
	/**
	 * Instantiates a new service change operation.
	 *
	 * @param request the request
	 */
	public ServiceChangeOperation(final ServiceChangeOperationRequest request) {
		this.request = request;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.tertio.driver.core.AbstractDriver#execute()
	 */
	@Override
	public TaskResponseType execute() throws AdapterException {
		try {
					
			final String requestStr = this.generateRequest().replaceAll("null", "");
			LOGGER.info(requestStr);
			final String result = this.httpTertio.invoke(requestStr, StandardCharsets.UTF_8);
			LOGGER.info(result);
			if (result.contains(TertioConstantsDriver.FAULT)) {

				String valueResponse = getChain(result, TertioConstantsDriver.ERROR_START_TAG,
						TertioConstantsDriver.ERROR_END_TAG);
				String valueInfo = getChain(valueResponse, TertioConstantsDriver.INFO_START_TAG,
						TertioConstantsDriver.INFO_END_TAG);
				String errorMessage = String.format(TertioConstantsDriver.ERROR_MESSAGE, valueInfo);
				throw new AdapterException(TertioConstantsDriver.ERROR_CODE, errorMessage);
			} else {

				String valueCode = getChain(result, TertioConstantsDriver.CODE_START_TAG,
						TertioConstantsDriver.CODE_END_TAG);
				
				if (Integer.parseInt(valueCode) == TertioConstantsDriver.CODE_SUCCESS) {
					String description = TertioConstantsDriver.OPERATION_SUCCESSFULLY;

					String valueResponse = getChain(result, TertioConstantsDriver.RESPONSE_START_TAG,
							TertioConstantsDriver.RESPONSE_END_TAG);

					ParameterArray param = new ParameterArray();
					param.getParameter().add(getParameter(valueResponse, TertioConstantsDriver.PARAMETER_RESPONSE));

					return super.createResponse(TertioConstantsDriver.CODE_SUCCESS, description, param);
				} else {
					

					String valueResponse = getChain(result, TertioConstantsDriver.RESPONSE_START_TAG,
							TertioConstantsDriver.RESPONSE_END_TAG);
					ParameterType parameterResponse = getParameter(valueResponse,
							TertioConstantsDriver.PARAMETER_RESPONSE);

					String valueInfo = getChain(result, TertioConstantsDriver.INFO_START_TAG,
							TertioConstantsDriver.INFO_END_TAG);
					ParameterType parameterInfo = getParameter(valueInfo, TertioConstantsDriver.PARAMETER_INFO);
					
					String description = valueInfo;

					ParameterArray param = new ParameterArray();
					param.getParameter().add(parameterInfo);
					param.getParameter().add(parameterResponse);

					return super.createResponse(TertioConstantsDriver.CODE_FAILED, description, param);
				}

			}
		} catch (HttpClientException e) {
			LOGGER.error(e.getMessage());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, e.getMessage());
		}

	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.tertio.driver.core.AbstractDriver#generateRequest()
	 */
	@Override
	protected String generateRequest() throws AdapterException {
		
		if ( request.getServiceRequestResponse().getServiceRequest().getsOData().getServiceOrderRequests()
				.getRequest().getActionRequest() != null) {

			return ActionRequestUtil.getActionRequest(request);
		} else if ( request.getServiceRequestResponse().getServiceRequest().getsOData().getServiceOrderRequests()
				.getRequest().getServiceChangeRequest().getRequiredServices() != null) {

			return RequiredServiceUtil.getRequiredService(request);
		} else {

			return ModifiedServicesUtil.getModifiedServices(request);
		}
		

	}

	/**
	 * Gets the chain.
	 *
	 * @param result the result
	 * @param start the start
	 * @param end the end
	 * @return the chain
	 */
	private String getChain(final String result, final String start, final String end) {

		int chainStart = result.indexOf(start);
		chainStart = chainStart + start.length();
		int chainEnd = result.indexOf(end);
		return  result.substring(chainStart, chainEnd);
	}

	/**
	 * Gets the parameter.
	 *
	 * @param value the value
	 * @param constants the constants
	 * @return the parameter
	 */
	private ParameterType getParameter(final String value, final String constants) {

		ParameterType parameterResponse = new ParameterType();
		parameterResponse.setName(constants);
		parameterResponse.setValue(value);
		return parameterResponse;
	}
}
