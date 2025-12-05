package hn.com.tigo.josm.orchestrator.adapter.rnp.tasks;

import java.util.concurrent.ExecutorService;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.log4j.Logger;
import org.json.JSONException;
import org.json.JSONObject;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterConstants;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.adapter.task.TaskExecutor;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.rnp.RNPDriver;
import hn.com.tigo.josm.orchestrator.adapter.rnp.RnpAdapter;
import hn.com.tigo.josm.orchestrator.adapter.rnp.constants.RnpAdapterConstants;
import hn.com.tigo.josm.orchestrator.adapter.rnp.dto.RnpInformation;

/**
 * The RnpGetInformationTask is a bean that expose a service responsible to get
 * information from RNP platform sending the ID_NUMBER parameter.
 * 
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0
 * @since 22/05/2019
 */
@WebService
@Stateless(mappedName = "RnpGetInformationTask")
public class RnpGetInformationTask extends AbstractTask<String, RNPDriver> implements Task {

	/**
	 * Attribute that determine the value of LOGGER.
	 */
	private static final Logger LOGGER = Logger.getLogger(RnpGetInformationTask.class);
	
	/**
	 * Attribute that determine the singleton adapter injected.
	 */
	@EJB
	private RnpAdapter adapter;
	
	/**
	 * Method responsible for obtaining a singleton instance that manages the
	 * adapter.
	 * 
	 * @return the RNPDriver singleton instance
	 */
	@Override
	protected AbstractAdapter<RNPDriver> getSingletonAdapter() {
		return adapter;
	}

	/**
	 * Method responsible to execute RnpGetInformationTas.
	 *
	 * @param taskType
	 *            the request type instance for communication with the
	 *            implementation tasks
	 * @return the task response type
	 * @throws AdapterException
	 *             the {@link AdapterException} it's throw by the method when it
	 *             catch the await termination of the {@link ExecutorService} or
	 *             when the thread of the {@link TaskExecutor} it is interrupted or
	 *             if the task it's which throws the exception:
	 * @see AdapterException
	 * @see TaskExecutor
	 */
	@Override
	protected TaskResponseType executeDriverTask(RNPDriver driver) throws AdapterException {
		final RnpInformation rnpInformation = driver.getRnpInformation(request);
		if(!rnpInformation.getErrorCode().equals(RnpAdapterConstants.ERROR_CODE_SUCCESS) || !rnpInformation.getErrorOccured().equals(RnpAdapterConstants.ERROR_OCURRED)) {
			LOGGER.error(rnpInformation.getErrorText());
			throw new AdapterException(AdapterErrorCode.PLATFORM_ERROR, rnpInformation.getErrorText());
		}
		return generateResponse(rnpInformation, driver.getObjectFactoryCache().getObjectMapper());
	}

	/**
	 * Method responsible to create the request for RNP service.
	 *
	 * @return the request task as String.
	 */
	@Override
	protected String createRequest(TaskRequestType taskType) throws AdapterException {
		final String jsonString = RnpAdapter.getParameterValue(RnpAdapterConstants.JSON_PARAM, taskType);
		printParameterValue(RnpAdapterConstants.JSON_PARAM, jsonString);
		validateParameter(RnpAdapterConstants.JSON_PARAM, jsonString, AdapterValidationType.ALL, true);
		validateJson(jsonString);
		final JSONObject json = new JSONObject(jsonString);
		final String idNumber = json.getString(RnpAdapterConstants.ID_NUMBER_PARAM);
		validateParameter(RnpAdapterConstants.ID_NUMBER_PARAM, idNumber, AdapterValidationType.NUMERIC, true);
		
		return idNumber;
	}
	
	/**
	 * Method responsible to validate any json input.
	 * 
	 * @param jsonString
	 * @throws AdapterException
	 */
	private void validateJson(final String jsonString) throws AdapterException {
		try {
			new JSONObject(jsonString);
		} catch (JSONException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, e.getMessage());
		}
	}
	
	/**
	 * Method responsible to create the TaskResponseType.
	 * 
	 * @param rnpInformation
	 * @param objectMapper
	 * @return
	 * @throws AdapterException
	 */
	private TaskResponseType generateResponse(final RnpInformation rnpInformation, final ObjectMapper objectMapper) throws AdapterException {
		TaskResponseType responseType = new TaskResponseType();
		responseType.setResponseCode(AdapterConstants.ZERO);
		responseType.setResponseDescription("Operation Success");
		
		final ParameterType parameterType = new ParameterType();
		parameterType.setName(RnpAdapterConstants.JSON_RESPONSE);
				
		try {
			final String jsonResponse = objectMapper.writeValueAsString(rnpInformation);
			parameterType.setValue(jsonResponse);
		} catch (JsonProcessingException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.INTERNAL_EXECUTOR_ERROR, e.getMessage());
		}
		
		final ParameterArray parameterArray = new ParameterArray();
		parameterArray.getParameter().add(parameterType);
		responseType.setParameters(parameterArray);
		
		return responseType;
	}
	

}
