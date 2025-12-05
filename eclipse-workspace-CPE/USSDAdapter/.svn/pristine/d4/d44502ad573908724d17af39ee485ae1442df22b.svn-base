package hn.com.tigo.josm.orchestrator.adapter.ussd;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.constants.USSDConstantsAdapter;
import hn.com.tigo.josm.orchestrator.adapter.ussd.USSDDriver;
import hn.com.tigo.josm.orchestrator.adapter.ussd.utils.USSDPushSimpleRequest;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.log4j.Logger;

/**
 * The Class USSDPushTask is used to execute the method addScheduleSimpleTask (USSDDriver)
 *The response is an error or exito: Code , Description and parameters(Name:returnValue , Value: NUMBER)  
 * 
 * @author Edwin Zambrano
 * @version 1.0
 * @since 08/06/2015 
 */
@WebService
@Stateless(mappedName = "USSDPushTask")
public class USSDPushTask extends AbstractTask<USSDPushSimpleRequest, USSDDriver> implements Task {

	/** Attribute that determine log. */
	private static final transient Logger LOGGER = Logger.getLogger(USSDPushTask.class.getName());
	
	@EJB
	USSDAdapter adapter;
	
	/**
	 * Method used to get Singleton for ScheduleAdapter.
	 * 
	 * @return the singleton adapter
	 */
	@Override
	protected AbstractAdapter<USSDDriver> getSingletonAdapter() {
		return adapter;
	}

	
	
	/**
	 * Instantiates a new Schedule Get Info Task.
	 */
	public USSDPushTask() {
		super();
	}
	
	/**
	 * Method responsible to create the request for executeAddSchedule (USSDDriver)
	 * the incoming parameter.
	 * 
	 * @param taskType
	 *            the task type is an object with a set of parameters with pair
	 *            values.
	 * @return the ScheduleSimpleRequest.
	 * @throws AdapterException
	 *             exception controlled
	 */
	@Override
	protected USSDPushSimpleRequest createRequest(final TaskRequestType taskType) throws AdapterException {		
		USSDPushSimpleRequest commiRequest = new USSDPushSimpleRequest();		
		final String flag = USSDAdapter.getParameterValue(USSDConstantsAdapter.ATTRIBUTE_FLAG, taskType);
		validateParameter(USSDConstantsAdapter.ATTRIBUTE_FLAG, flag, AdapterValidationType.NUMERIC, true);
		printParameterValue(USSDConstantsAdapter.ATTRIBUTE_FLAG, flag);
		if(flag.equalsIgnoreCase("1")){
			commiRequest = CreateMenu(taskType);
		}else if(flag.equalsIgnoreCase("2")){
			commiRequest = CreateNotification(taskType);
		}else{
			throw new AdapterException(AdapterErrorCode.INTERNAL_EXECUTOR_ERROR, "invalid flag " + flag);
		}
		return commiRequest;
	}

	private USSDPushSimpleRequest CreateNotification(TaskRequestType taskType) throws AdapterException{
		final USSDPushSimpleRequest commiRequest = new USSDPushSimpleRequest();	
		/////////
		final String subscriber = USSDAdapter.getParameterValue(USSDConstantsAdapter.ATTRIBUTE_SUBSCRIBER, taskType);
		validateParameter(USSDConstantsAdapter.ATTRIBUTE_SUBSCRIBER, subscriber, AdapterValidationType.NUMERIC, true);
		printParameterValue(USSDConstantsAdapter.ATTRIBUTE_SUBSCRIBER, subscriber);
		commiRequest.setSUBSCRIBER(subscriber);		
		/////////
		final String title = USSDAdapter.getParameterValue(USSDConstantsAdapter.ATTRIBUTE_TITLE, taskType);
		validateParameter(USSDConstantsAdapter.ATTRIBUTE_TITLE, title, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(USSDConstantsAdapter.ATTRIBUTE_TITLE, title);
		commiRequest.setTITLE(title);	
		/////////
		final String flag = USSDAdapter.getParameterValue(USSDConstantsAdapter.ATTRIBUTE_FLAG, taskType);
		validateParameter(USSDConstantsAdapter.ATTRIBUTE_FLAG, flag, AdapterValidationType.NUMERIC, true);
		printParameterValue(USSDConstantsAdapter.ATTRIBUTE_FLAG, flag);
		commiRequest.setFLAG(flag);
		/////////
		final String shortcode = USSDAdapter.getParameterValue(USSDConstantsAdapter.ATTRIBUTE_SHORTCODE, taskType);
		validateParameter(USSDConstantsAdapter.ATTRIBUTE_SHORTCODE, shortcode, AdapterValidationType.ALFANUMERIC, true);
		printParameterValue(USSDConstantsAdapter.ATTRIBUTE_SHORTCODE, shortcode);
		commiRequest.setSHORTCODE(shortcode);;
		return commiRequest;
	}



	private USSDPushSimpleRequest CreateMenu(TaskRequestType taskType) throws AdapterException{
		final USSDPushSimpleRequest commiRequest = new USSDPushSimpleRequest();	
		final String subscriber = USSDAdapter.getParameterValue(USSDConstantsAdapter.ATTRIBUTE_SUBSCRIBER, taskType);
		validateParameter(USSDConstantsAdapter.ATTRIBUTE_SUBSCRIBER, subscriber, AdapterValidationType.NUMERIC, true);
		printParameterValue(USSDConstantsAdapter.ATTRIBUTE_SUBSCRIBER, subscriber);
		commiRequest.setSUBSCRIBER(subscriber);
		/////////
		final String message = USSDAdapter.getParameterValue(USSDConstantsAdapter.ATTRIBUTE_MESSAGE, taskType);
		validateParameter(USSDConstantsAdapter.ATTRIBUTE_MESSAGE, message, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(USSDConstantsAdapter.ATTRIBUTE_MESSAGE, message);
		commiRequest.setMESSAGE(message);
		/////////
		final String shortcode = USSDAdapter.getParameterValue(USSDConstantsAdapter.ATTRIBUTE_SHORTCODE, taskType);
		validateParameter(USSDConstantsAdapter.ATTRIBUTE_SHORTCODE, shortcode, AdapterValidationType.ALFANUMERIC, true);
		printParameterValue(USSDConstantsAdapter.ATTRIBUTE_SHORTCODE, shortcode);
		commiRequest.setSHORTCODE(shortcode);
		/////////
		final String flag = USSDAdapter.getParameterValue(USSDConstantsAdapter.ATTRIBUTE_FLAG, taskType);
		validateParameter(USSDConstantsAdapter.ATTRIBUTE_FLAG, flag, AdapterValidationType.NUMERIC, true);
		printParameterValue(USSDConstantsAdapter.ATTRIBUTE_FLAG, flag);
		commiRequest.setFLAG(flag);
		/////////
		final String title = USSDAdapter.getParameterValue(USSDConstantsAdapter.ATTRIBUTE_TITLE, taskType);
		validateParameter(USSDConstantsAdapter.ATTRIBUTE_TITLE, title, AdapterValidationType.ALFANUMERIC_EXTENDED, true);
		printParameterValue(USSDConstantsAdapter.ATTRIBUTE_TITLE, title);
		commiRequest.setTITLE(title);		
		/////////
		//**Menu**//
		int count =0;
		String[] correativoPrincipal = USSDAdapter.getParameterValue(USSDConstantsAdapter.ATTRIBUTE_CORRELATIVO, taskType).trim().split(";");
		if(correativoPrincipal == null){
			throw new AdapterException(AdapterErrorCode.INTERNAL_EXECUTOR_ERROR, "invalid CORRELATIVO" + count);
		}else{
			if(correativoPrincipal.length > 0){
				for (String p : correativoPrincipal) {
					final String value = p;
					if(value.trim().equalsIgnoreCase("")){
						throw new AdapterException(AdapterErrorCode.INTERNAL_EXECUTOR_ERROR, "invalid CORRELATIVO" + count);
					}else{
						String []menu = value.split(",");
						if(menu.length!=3){
							throw new AdapterException(AdapterErrorCode.INTERNAL_EXECUTOR_ERROR, "invalid CORRELATIVO" + count);
						}
						commiRequest.getCORRELATIVO().add(value);
					}
				}
			}else{
				throw new AdapterException(AdapterErrorCode.INTERNAL_EXECUTOR_ERROR, "invalid CORRELATIVO" + count);
			}
		}
		if(commiRequest.getCORRELATIVO().isEmpty()){
			throw new AdapterException(AdapterErrorCode.INTERNAL_EXECUTOR_ERROR, "invalid CORRELATIVO");
		}
		//**Fin Menu**//
		return commiRequest;
	}



	/**
	 * Method main responsible to execute USSDPushTask task. This method access method addScheduleSimpleTask (ScheduleService)
	 * 
	 * @return taskResponse is a object response with Code , Description and parameters(Name:returnValue , Value: NUMBER) 
	 *         attributes.
	 * @throws AdapterException
	 *             the adapter exception
	 */
	@Override
	protected TaskResponseType executeDriverTask(final USSDDriver driver) throws AdapterException {
		TaskResponseType response = new TaskResponseType();
		try {
			LOGGER.info("Init USSDPushTask");
			response = driver.USSDPush(_request);
		} catch (ClassCastException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.INVALID_AUTHENTICATION_ERROR,	AdapterErrorCode.INVALID_AUTHENTICATION_ERROR.getMessage());
		}
		return response;
	}

	
}
