package hn.com.tigo.josm.orchestrator.adapter.ms.task;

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
import hn.com.tigo.josm.orchestrator.adapter.ms.CpeMasterStatusAdapter;
import hn.com.tigo.josm.orchestrator.ms.driver.constants.MasterStatusConstants;
import hn.com.tigo.josm.orchestrator.ms.driver.core.Driver;
import hn.com.tigo.josm.orchestrator.ms.driver.operations.GetAttributesValuesOperation;
import hn.com.tigo.josm.orchestrator.ms.driver.utils.MasterStatusUtilities;

/**
 * This class provides a web service that obtains a file of type json with the attributes values of the subscriber,
 * the input parameters: subscriber and profile..
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 1.0.0
 * @see 
 * @since 19/06/2018 04:36:12 PM 2018
 */
@WebService
@Stateless(mappedName = "GetAttributesValuesTask")
public class GetAttributesValuesTask extends AbstractTask<GetAttributesValuesOperation, Driver> implements Task {

	/** Attribute that determine adapter. */
	@EJB
	private CpeMasterStatusAdapter adapter;
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#getSingletonAdapter()
	 */
	@Override
	protected AbstractAdapter<Driver> getSingletonAdapter() {
		return adapter;
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#executeDriverTask(java.lang.Object)
	 */
	@Override
	protected TaskResponseType executeDriverTask(Driver driver) throws AdapterException {
		return driver.execute(request);
	}

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.common.adapter.task.AbstractTask#createRequest(hn.com.tigo.josm.common.adapter.dto.TaskRequestType)
	 */
	@Override
	protected GetAttributesValuesOperation createRequest(TaskRequestType taskType) throws AdapterException {
		
		final String subscriber = CpeMasterStatusAdapter.getParameterValue(MasterStatusConstants.SUBSCRIBER, taskType);
		printParameterValue(MasterStatusConstants.SUBSCRIBER, subscriber);
		validateParameter(MasterStatusConstants.SUBSCRIBER, subscriber, AdapterValidationType.NUMERIC, true);
		MasterStatusUtilities.validateLong(subscriber);
		
		final String profile = CpeMasterStatusAdapter.getParameterValue(MasterStatusConstants.PROFILE, taskType);
		printParameterValue(MasterStatusConstants.PROFILE, profile);
		validateParameter(MasterStatusConstants.PROFILE, profile, AdapterValidationType.ALFANUMERIC, true);
						
		return new GetAttributesValuesOperation(Long.parseLong(subscriber), profile);
	}

}
