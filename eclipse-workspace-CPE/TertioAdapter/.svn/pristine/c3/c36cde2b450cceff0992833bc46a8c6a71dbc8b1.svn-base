/**
 * ServiceChangeTask.java
 * TertioAdapter
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.adapter.tertio.task;

import hn.com.tigo.josm.common.adapter.AbstractAdapter;
import hn.com.tigo.josm.common.adapter.AdapterValidationType;
import hn.com.tigo.josm.common.adapter.dto.TaskRequestType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.AbstractTask;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.common.exceptions.enumerators.AdapterErrorCode;
import hn.com.tigo.josm.orchestrator.adapter.tertio.core.TertioAdapter;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.core.TertioDriver;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.entity.ApplicationKey;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.operations.ServiceChangeOperation;
import hn.com.tigo.josm.orchestrator.adapter.tertio.driver.request.ServiceChangeOperationRequest;
import hn.com.tigo.josm.orchestrator.adapter.tertio.utils.TertioAdapterConstants;

import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.jws.WebService;

import org.apache.log4j.Logger;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

/**
 * This class obtains ek taskType obtained from the web service, 
 * transforms it into a String and then sends it to the ServiceChangeOperation as an object.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 05-23-2019 02:38:21 PM 2019
 */
@WebService
@Stateless(mappedName = "ServiceChangeTask")
public class ServiceChangeTask extends AbstractTask<ServiceChangeOperation, TertioDriver> implements Task {

	/** Attribute that determine a Constant of LOGGER. */
	private static final transient Logger LOGGER = Logger.getLogger(ServiceChangeTask.class);
	
	/** Attribute that determine tertioAdapter. */
	@EJB
	private TertioAdapter tertioAdapter;

	/** (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<TertioDriver> getSingletonAdapter() {
		return tertioAdapter;
	}

	/** (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final TertioDriver driver) throws AdapterException {
		return driver.executeDriver(request);
	}

	/** (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected ServiceChangeOperation createRequest(final TaskRequestType taskType) throws AdapterException {

		ServiceChangeOperationRequest requestServiceChange = new ServiceChangeOperationRequest();
		final String json = TertioAdapter.getParameterValue(TertioAdapterConstants.JSON, taskType);
		printParameterValue(TertioAdapterConstants.JSON, json);
		validateParameter(TertioAdapterConstants.JSON, json, AdapterValidationType.ALL, true);

		try {
			Gson gson = new Gson();
			requestServiceChange = gson.fromJson(json, ServiceChangeOperationRequest.class);

			List<ApplicationKey> applicationKey = requestServiceChange.getServiceRequestResponse().getServiceRequest()
					.getApplicationKeys().getApplicationKey();
			for (int a = 0; a < applicationKey.size(); a++) {
				if (TertioAdapterConstants.PARAMETER_MSISDN.equals(applicationKey.get(a).getName())
						|| TertioAdapterConstants.PARAMETER_IMSI.equals(applicationKey.get(a).getName())) {
					validateParameter(applicationKey.get(a).getName(), applicationKey.get(a).getValue(),
							AdapterValidationType.NUMERIC, true);
				}
			}

		} catch (NullPointerException | JsonSyntaxException e) {
			LOGGER.error(e.getMessage(), e);
			throw new AdapterException(AdapterErrorCode.PARAMETERS_ERROR, TertioAdapterConstants.CORRECT_JSON_STRUCTURE,
					e);
		}
		return new ServiceChangeOperation(requestServiceChange);
	}
	
	
}
