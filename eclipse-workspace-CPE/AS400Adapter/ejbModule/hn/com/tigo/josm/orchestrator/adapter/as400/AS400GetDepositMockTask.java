/**
 * Copyright (c) Tigo Honduras.
 */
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
import hn.com.tigo.josm.drivers.as400.core.GetDepositOperation;

/**
 * AS400GetDepositMockTask is responsible to execute As400 driver with
 * execution parameters to get Deposit information.
 * 
 * @author Leonardo Vijil
 * @version 1.0.0
 * @since 03/30/2017
 */
@WebService
@Stateless(mappedName = "AS400GetDepositMockTask")
public class AS400GetDepositMockTask extends AS400GetDepositTask implements Task {

	/** The Constant LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(AS400GetDepositMockTask.class);
	
	/** The Constant P_CODE_PLAN. */
	private static final String P_CODE_PLAN = "CODE_PLAN";
	
	@EJB
	private AS400Adapter _adapter;
	
	/**
	 * Instantiates a new gets the deposit mock task.
	 */
	public AS400GetDepositMockTask() {
		super();
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.as400.AS400GetDepositTask#executeDriverTask(hn.com.tigo.josm.drivers.as400.AS400Driver)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final AS400Driver as400Driver) throws AdapterException {

		final MockTaskConfig dType = super.findByTaskName(AS400GetDepositMockTask.class.getSimpleName());
		if (dType != null) {
			LOGGER.info("Executing mock task with delay of: " + dType.getTaskDelay());
			long now = System.currentTimeMillis();
			long top = System.currentTimeMillis() + dType.getTaskDelay();
			while (now < top) {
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
		final ParameterArray paramArray = new ParameterArray();
		paramArray.getParameter().add(createParameter(P_CODE_PLAN, "100"));
		
		final TaskResponseType response = new TaskResponseType();
		response.setResponseCode(0);
		response.setResponseDescription("Operation successfully.");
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
	 * @see hn.com.tigo.josm.orchestrator.adapter.as400.AS400GetDepositTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected GetDepositOperation createRequest(final TaskRequestType taskType) throws AdapterException {
		return super.createRequest(taskType);
	}

}
