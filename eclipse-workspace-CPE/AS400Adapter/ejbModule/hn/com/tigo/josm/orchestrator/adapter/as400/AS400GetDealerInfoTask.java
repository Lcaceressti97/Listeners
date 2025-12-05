/**
 * AS400GetDealerInfoTask.java
 * AS400Adapter
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.adapter.as400;

import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.MSISDN;
import static hn.com.tigo.josm.drivers.as400.AS400DriverParameter.CODIGO_PDV;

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
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.drivers.as400.AS400Driver;
import hn.com.tigo.josm.drivers.as400.core.GetDealerInfoOperation;
import hn.com.tigo.josm.orchestrator.adapter.as400.constants.AS400AdapterConstants;
import hn.com.tigo.josm.orchestrator.adapter.as400.dto.AS400AdapterConfigType;

/**
 * AS400GetDealerInfoTask is responsible to execute As400 driver with
 * execution parameters to get dealer information.
 * 
 * @author Leonardo Vijil
 * 
 * @version 1.0.0
 * @since 12/05/2019
 */
@WebService
@Stateless(mappedName = "AS400GetDealerInfoTask")
public class AS400GetDealerInfoTask extends AbstractTask<GetDealerInfoOperation, AS400Driver, AS400AdapterConfigType> implements Task {
	
	/**
	 * EJB instance of the adapter {@link AS400Adapter}.
	 */
	@EJB
	private AS400Adapter adapter;
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected GetDealerInfoOperation createRequest(final TaskRequestType taskType) throws AdapterException{
		final String msisdn = AS400Adapter.getParameterValue(MSISDN.name(), taskType);
		printParameterValue(MSISDN.name(), msisdn);
		validateParameter(MSISDN.name(), msisdn, AdapterValidationType.NUMERIC, false);
		
		final String codePdv = AS400Adapter.getParameterValue(CODIGO_PDV.name(), taskType);
		printParameterValue(CODIGO_PDV.name(), codePdv);
		validateParameter(CODIGO_PDV.name(), codePdv, AdapterValidationType.NUMERIC, false);
		if(msisdn == null && codePdv == null){
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, AS400AdapterConstants.MSG_NO_NULL);
		}else if (msisdn != null && codePdv != null){
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, AS400AdapterConstants.MSG_NULL_ALL);
		}
		return new GetDealerInfoOperation(msisdn, codePdv);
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
