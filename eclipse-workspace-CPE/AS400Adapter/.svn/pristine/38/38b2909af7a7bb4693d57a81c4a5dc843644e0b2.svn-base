package hn.com.tigo.josm.orchestrator.adapter.as400;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.log4j.Logger;

import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.ParameterArray;
import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.drivers.as400.AS400Driver;
import hn.com.tigo.josm.drivers.as400.core.GetSubscriberBasicInfoOperation;

/**
 * Mock class for the task {@link AS400GetSubscriberBasicInfoTask}.
 * 
 * @author Camilo Gutierrez <mailto:cgutierrez@stefanini.com />
 * @version 1.0
 * @since 12/03/2015 03:26:21 PM 2015
 */
@WebService
@Stateless(mappedName = "AS400GetSubscriberBasicInfoMockTask")
public class AS400GetSubscriberBasicInfoMockTask extends AS400GetSubscriberBasicInfoTask implements Task {

	/** The Constant of the LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(AS400GetSubscriberBasicInfoMockTask.class);
	
	/** The Constant parameter STATE. */
	private static final String P_STATE = "STATE";

	/** The Constant parameter SUBSCRIBER_TYPE. */
	private static final String P_SUBSCRIBER_TYPE = "SUBSCRIBER_TYPE";

	/** The Constant parameter PLAN_CODE. */
	private static final String P_PLAN_CODE = "PLAN_CODE";

	/** The Constant parameter ANEX. */
	private static final String P_ANEX = "ANEX";

	/** The Constant parameter MSISDN. */
	private static final String P_MSISDN = "MSISDN";
	
	@EJB
	private AS400Adapter _adapter;
	
	/**
	 * Instantiates a new gets the subscriber basic info mock task.
	 */
	public AS400GetSubscriberBasicInfoMockTask() {
		super();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.as400.AS400GetSubscriberBasicInfoTask#executeDriverTask(hn.com.tigo.josm.drivers.as400.AS400Driver)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final AS400Driver as400Driver) throws AdapterException {
		
			final MockTaskConfig dType = super.findByTaskName(AS400GetSubscriberBasicInfoMockTask.class.getSimpleName());
			if (dType != null) {
				LOGGER.info("Executing mock task with delay of: " + dType.getTaskDelay());
				long now = System.currentTimeMillis();
				long top = System.currentTimeMillis() + dType.getTaskDelay();
				while(now < top){
				    now = System.currentTimeMillis();
				}
			}
		

		return createResponse();
	}

	/**
	 * Creates a {@link TaskResponseType} instance.
	 *
	 * @return the task response type
	 */
	private TaskResponseType createResponse() {
		final TaskResponseType response = new TaskResponseType();
		response.setResponseCode(0);
		response.setResponseDescription("Operation successfully.");

		final ParameterArray paramArray = new ParameterArray();

		paramArray.getParameter().add(createParameter(P_MSISDN, "99999999"));
		paramArray.getParameter().add(createParameter(P_ANEX, "123456789"));
		paramArray.getParameter().add(createParameter(P_PLAN_CODE, "23"));
		paramArray.getParameter()
				.add(createParameter(P_SUBSCRIBER_TYPE, "PRE"));
		paramArray.getParameter().add(createParameter(P_STATE, "A"));

		response.setParameters(paramArray);
		return response;
	}

	/**
	 * Creates the parameter to builds the {@link ParameterType} object.
	 * 
	 * @param name
	 *            the name
	 * @param value
	 *            the value
	 * @return the parameter type
	 */
	private ParameterType createParameter(final String name, final String value) {
		final ParameterType parameter = new ParameterType();
		parameter.setName(name);
		parameter.setValue(value);
		return parameter;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.as400.AS400GetSubscriberBasicInfoTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected GetSubscriberBasicInfoOperation createRequest(final TaskRequestType taskType) throws AdapterException {
		return super.createRequest(taskType);
	}

}
