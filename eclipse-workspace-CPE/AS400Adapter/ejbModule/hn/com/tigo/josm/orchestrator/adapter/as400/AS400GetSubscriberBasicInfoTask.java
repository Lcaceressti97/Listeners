/**
 * GetSubscriberBasicInfoTask.java
 * AS400Adapter
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.adapter.as400;

import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.FETCH_TIME;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.MSISDN;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.drivers.as400.AS400Driver;
import hn.com.tigo.josm.drivers.as400.core.GetSubscriberBasicInfoOperation;
import hn.com.tigo.josm.orchestrator.adapter.as400.dto.AS400AdapterConfigType;

/**
 * GetSubscriberBasicInfoTask GetSubscriberBasicInfoMockTask is responsible to
 * execute As400 driver with execution parameters to get Subscriber basic
 * information.
 * 
 * @author Igor Zelaya
 * @author Andrés Felipe Hinestroza
 * @author Harold Castillo
 * 
 * @version 1.0
 * @since 9/03/2015 04:48:02 PM 2015
 */
@WebService
@Stateless(mappedName = "AS400GetSubscriberBasicInfoTask")
public class AS400GetSubscriberBasicInfoTask extends AbstractTask<GetSubscriberBasicInfoOperation, AS400Driver, AS400AdapterConfigType> implements Task {

	/**
	 * EJB instance of the adapter {@link AS400Adapter}.
	 */
	@EJB
	private AS400Adapter adapter;

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected GetSubscriberBasicInfoOperation createRequest(final TaskRequestType taskType) throws AdapterException {

		final GetSubscriberBasicInfoOperation operation = new GetSubscriberBasicInfoOperation();

		final String subscriberId = AS400Adapter.getParameterValue(MSISDN.name(), taskType);
		printParameterValue(MSISDN.name(), subscriberId);
		validateParameter(MSISDN.name(), subscriberId, AdapterValidationType.NUMERIC, true);
		operation.setSubscriberId(subscriberId);

		final String fetchTime = AS400Adapter.getParameterValue(FETCH_TIME.name(), taskType);
		printParameterValue(FETCH_TIME.name(), fetchTime);
		validateParameter(FETCH_TIME.name(), fetchTime, AdapterValidationType.BOOLEAN, false);

		if (fetchTime != null) {
			operation.setFetchTime(Boolean.valueOf(fetchTime));
		}

		return operation;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<AS400Driver, AS400AdapterConfigType> getSingletonAdapter() {
		return adapter;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final AS400Driver driver) throws AdapterException {
		return driver.execute(_request);
	}
	
}
