/**
 * AS400GetDepositTask.java
 * AS400Adapter
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.adapter.as400;

import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.CODE_PLAN;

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
import hn.com.tigo.josm.drivers.as400.core.GetDepositOperation;
import hn.com.tigo.josm.orchestrator.adapter.as400.dto.AS400AdapterConfigType;

/**
 * AS400GetDepositTask is responsible to execute As400 driver with
 * execution parameters to get Deposit information.
 * 
 * @author Leonardo Vijil
 * @author Harold Castillo
 * 
 * @version 1.0.0
 * @since 03/30/2017
 */
@WebService
@Stateless(mappedName = "AS400GetDepositTask")
public class AS400GetDepositTask extends AbstractTask<GetDepositOperation, AS400Driver, AS400AdapterConfigType> implements Task {
	
	/**
	 * EJB instance of the adapter {@link AS400Adapter}.
	 */
	@EJB
	private AS400Adapter adapter;
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected GetDepositOperation createRequest(final TaskRequestType taskType) throws AdapterException{
		final String codePlan = AS400Adapter.getParameterValue(CODE_PLAN.name(), taskType);
		printParameterValue(CODE_PLAN.name(), codePlan);
		validateParameter(CODE_PLAN.name(), codePlan, AdapterValidationType.NUMERIC, true);

		return new GetDepositOperation(codePlan);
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
